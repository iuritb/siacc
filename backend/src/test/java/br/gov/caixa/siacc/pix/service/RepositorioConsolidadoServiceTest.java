package br.gov.caixa.siacc.pix.service;

import jakarta.persistence.EntityManager;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import io.quarkus.arc.Arc;
import io.quarkus.arc.ArcContainer;
import io.quarkus.arc.InstanceHandle;
import io.quarkus.hibernate.orm.panache.PanacheEntityBase;
import io.quarkus.hibernate.orm.panache.PanacheQuery;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Mock;
import org.mockito.MockedStatic;
import org.mockito.junit.jupiter.MockitoExtension;

import br.gov.caixa.siacc.pix.dto.ConteudoArquivoConsolidadoDTO;
import br.gov.caixa.siacc.pix.dto.DetalheArquivoConsolidadoDTO;
import br.gov.caixa.siacc.pix.dto.ResultadoProcessamentoConsolidadoDTO;
import br.gov.caixa.siacc.pix.suporte.db.entity.ConsolidadoPixAutomatico;
import br.gov.caixa.siacc.pix.suporte.db.entity.EvolucaoSituacaoConsolidado;
import br.gov.caixa.siacc.pix.suporte.db.entity.ItemArquivoConsolidado;
import br.gov.caixa.siacc.pix.suporte.db.entity.ItemRemessa;
import br.gov.caixa.siacc.pix.suporte.db.entity.TipoArquivoRemessa;
import br.gov.caixa.siacc.pix.suporte.db.entity.TipoSituacaoArquivoConsolidado;
import br.gov.caixa.siacc.pix.suporte.exception.SiaccException;
import br.gov.caixa.siacc.pix.suporte.db.enums.EnumSituacaoRemessa;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@DisplayName("Persistência dos dados consolidados no repositório")
class RepositorioConsolidadoServiceTest {

    @Mock
    private EntityManager entityManager;
    @Mock
    private ArcContainer container;
    @Mock
    private InstanceHandle<EntityManager> handle;
    @Mock
    private PanacheQuery<TipoSituacaoArquivoConsolidado> consultaSituacao;
    private RepositorioConsolidadoService repositorio;
    private final LocalDateTime dataAtual = LocalDateTime.of(2026, 11, 5, 12, 0);
    private final TipoArquivoRemessa tipoGerenciado = TipoArquivoRemessa.builder().id(1).build();
    private final TipoSituacaoArquivoConsolidado situacao = TipoSituacaoArquivoConsolidado.builder()
            .id(2).nome(EnumSituacaoRemessa.RETORNADO.name()).build();
    private final ItemRemessa itemGerenciado = ItemRemessa.builder().id(700001L).build();

    @BeforeEach
    void preparar() {
        repositorio = new RepositorioConsolidadoService(entityManager);
    }

    @Test
    @DisplayName("Deve recarregar item e tipo na transação em vez de persistir associações detached do DTO")
    void devePersistirComAssociacoesGerenciadas() {
        var resultado = criarResultado();
        ItemRemessa itemDetached = resultado.getConteudoArquivoConsolidadoPorConvenio()
                .get(123L).getDetalhes().get(0).getItemRemessa();
        try (var panache = mockStatic(PanacheEntityBase.class, CALLS_REAL_METHODS);
                var arc = mockStatic(Arc.class)) {
            configurarConsultas(panache);
            configurarPersistencia(arc);
            doAnswer(invocacao -> {
                if (invocacao.getArgument(0) instanceof ConsolidadoPixAutomatico consolidado) {
                    assertNull(consolidado.getId());
                    consolidado.setId(41L);
                }
                if (invocacao.getArgument(0) instanceof ItemArquivoConsolidado detalhe) {
                    assertSame(itemGerenciado, detalhe.getItemRemessa());
                    assertNotSame(itemDetached, detalhe.getItemRemessa());
                }
                return null;
            }).when(entityManager).persist(any());

            var consolidados = repositorio.persistir(Map.of(123L, resultado), dataAtual);

            var entidades = ArgumentCaptor.forClass(Object.class);
            verify(entityManager, times(3)).persist(entidades.capture());
            ConsolidadoPixAutomatico consolidado = (ConsolidadoPixAutomatico) entidades.getAllValues().get(0);
            assertEquals(1, consolidados.size());
            assertSame(consolidado, consolidados.get(123L));
            ItemArquivoConsolidado detalhe = (ItemArquivoConsolidado) entidades.getAllValues().get(1);
            EvolucaoSituacaoConsolidado evolucao = (EvolucaoSituacaoConsolidado) entidades.getAllValues().get(2);
            assertEquals(41L, consolidado.getId());
            assertEquals("ret123", consolidado.getNome());
            assertEquals("controle", consolidado.getNomeArquivoEnvio());
            assertEquals("resultado", consolidado.getNomeArquivoResultado());
            assertEquals(dataAtual, consolidado.getDataHoraMovimento());
            assertEquals(dataAtual, consolidado.getDataHoraGeracao());
            assertEquals(2, consolidado.getSequencialRetorno());
            assertEquals(1, consolidado.getQuantidadeItens());
            assertEquals(new BigDecimal("100.50"), consolidado.getValorTotal());
            assertSame(tipoGerenciado, consolidado.getTipoArquivo());
            assertEquals(700001L, detalhe.getId().getItemRemessaId());
            assertEquals(41L, detalhe.getId().getConsolidadoId());
            assertEquals("LINHA1", detalhe.getConteudoLinha());
            assertEquals(1, detalhe.getOrdem());
            assertSame(consolidado, detalhe.getConsolidado());
            assertSame(consolidado, evolucao.getConsolidado());
            assertSame(situacao, evolucao.getSituacao());
            assertEquals(41L, resultado.getIdConsolidado());
            verify(entityManager, never()).persist(isA(ItemRemessa.class));
            panache.verify(() -> PanacheEntityBase.find(
                    "select max(c.id) from ConsolidadoPixAutomatico c"), never());
        }
    }

    @Test
    @DisplayName("Deve falhar explicitamente quando o item original não existir mais")
    void deveRejeitarItemInexistente() {
        var resultado = criarResultado();
        try (var panache = mockStatic(PanacheEntityBase.class, CALLS_REAL_METHODS);
                var arc = mockStatic(Arc.class)) {
            configurarConsultas(panache);
            panache.when(() -> PanacheEntityBase.findById(700001L)).thenReturn(null);
            configurarPersistencia(arc);

            SiaccException erro = assertThrows(SiaccException.class,
                    () -> repositorio.persistir(Map.of(123L, resultado), dataAtual));

            assertTrue(erro.getMessage().contains("700001"));
            assertNull(resultado.getIdConsolidado());
            verify(entityManager, times(1)).persist(any());
        }
    }

    @Test
    @DisplayName("Deve rejeitar tipo de arquivo não cadastrado")
    void deveRejeitarTipoInexistente() {
        try (var panache = mockStatic(PanacheEntityBase.class, CALLS_REAL_METHODS)) {
            configurarConsultas(panache);
            panache.when(() -> PanacheEntityBase.findById(1)).thenReturn(null);

            assertThrows(SiaccException.class,
                    () -> repositorio.persistir(Map.of(123L, criarResultado()), dataAtual));

            verifyNoInteractions(entityManager);
        }
    }

    @Test
    @DisplayName("Deve exigir a situação RETORNADO cadastrada")
    void deveRejeitarSituacaoAusente() {
        try (var panache = mockStatic(PanacheEntityBase.class)) {
            panache.when(() -> PanacheEntityBase.find("nome = ?1", EnumSituacaoRemessa.RETORNADO.name()))
                    .thenReturn(consultaSituacao);
            when(consultaSituacao.firstResultOptional()).thenReturn(Optional.empty());

            assertThrows(SiaccException.class,
                    () -> repositorio.persistir(Map.of(123L, criarResultado()), dataAtual));

            verifyNoInteractions(entityManager);
        }
    }

    @Test
    @DisplayName("Não deve acessar banco para processamento vazio")
    void deveIgnorarMapaVazio() {
        assertTrue(repositorio.persistir(Map.of(), dataAtual).isEmpty());

        verifyNoInteractions(entityManager);
    }

    @Test
    @DisplayName("Deve impedir sequencial negativo")
    void deveValidarSequencialNegativo() {
        var resultado = criarResultado();
        resultado.setSequencialRetorno(-1L);
        try (var panache = mockStatic(PanacheEntityBase.class, CALLS_REAL_METHODS)) {
            configurarConsultas(panache);

            assertThrows(SiaccException.class, () -> repositorio.persistir(Map.of(123L, resultado), dataAtual));
            verifyNoInteractions(entityManager);
        }
    }

    @Test
    @DisplayName("Deve propagar falha de persistência sem preencher o ID do resultado")
    void devePropagarFalhaDoBanco() {
        var resultado = criarResultado();
        try (var panache = mockStatic(PanacheEntityBase.class, CALLS_REAL_METHODS);
                var arc = mockStatic(Arc.class)) {
            configurarConsultas(panache);
            configurarPersistencia(arc);
            doThrow(new IllegalStateException("Falha no banco")).when(entityManager).persist(any());

            assertThrows(IllegalStateException.class,
                    () -> repositorio.persistir(Map.of(123L, resultado), dataAtual));

            assertNull(resultado.getIdConsolidado());
        }
    }

    @Test
    @DisplayName("Deve usar os IDs gerados pela sequence nos vínculos de cada convênio")
    void deveAtribuirIdsDistintos() {
        var primeiro = criarResultado();
        var segundo = criarResultado();
        segundo.setConteudoArquivoConsolidadoPorConvenio(
                Map.of(456L, segundo.getConteudoArquivoConsolidadoPorConvenio().get(123L)));
        try (var panache = mockStatic(PanacheEntityBase.class, CALLS_REAL_METHODS);
                var arc = mockStatic(Arc.class)) {
            configurarConsultas(panache);
            configurarPersistencia(arc);
            var proximoId = new java.util.concurrent.atomic.AtomicLong(80L);
            doAnswer(invocacao -> {
                if (invocacao.getArgument(0) instanceof ConsolidadoPixAutomatico consolidado) {
                    assertNull(consolidado.getId());
                    consolidado.setId(proximoId.addAndGet(5L));
                }
                return null;
            }).when(entityManager).persist(any());

            var consolidados = repositorio.persistir(Map.of(123L, primeiro, 456L, segundo), dataAtual);

            assertEquals(2, consolidados.size());
            assertEquals(java.util.Set.of(123L, 456L), consolidados.keySet());
            assertEquals(primeiro.getIdConsolidado(), consolidados.get(123L).getId());
            assertEquals(segundo.getIdConsolidado(), consolidados.get(456L).getId());
            assertEquals(java.util.Set.of(85L, 90L), consolidados.values().stream()
                    .map(ConsolidadoPixAutomatico::getId).collect(java.util.stream.Collectors.toSet()));
            assertEquals(java.util.Set.of(85L, 90L),
                    java.util.Set.of(primeiro.getIdConsolidado(), segundo.getIdConsolidado()));
            verify(entityManager, times(6)).persist(any());
            var detalhes = ArgumentCaptor.forClass(ItemArquivoConsolidado.class);
            verify(entityManager, times(2)).persist(detalhes.capture());
            detalhes.getAllValues().forEach(detalhe ->
                    assertEquals(detalhe.getConsolidado().getId(), detalhe.getId().getConsolidadoId()));
            var evolucoes = ArgumentCaptor.forClass(EvolucaoSituacaoConsolidado.class);
            verify(entityManager, times(2)).persist(evolucoes.capture());
            evolucoes.getAllValues().forEach(evolucao ->
                    assertEquals(evolucao.getConsolidado().getId(), evolucao.getId().getConsolidadoId()));
        }
    }

    private void configurarConsultas(MockedStatic<PanacheEntityBase> panache) {
        panache.when(() -> PanacheEntityBase.find("nome = ?1", EnumSituacaoRemessa.RETORNADO.name()))
                .thenReturn(consultaSituacao);
        when(consultaSituacao.firstResultOptional()).thenReturn(Optional.of(situacao));
        panache.when(() -> PanacheEntityBase.findById(1)).thenReturn(tipoGerenciado);
        panache.when(() -> PanacheEntityBase.findById(700001L)).thenReturn(itemGerenciado);
    }

    private void configurarPersistencia(MockedStatic<Arc> arc) {
        arc.when(Arc::container).thenReturn(container);
        when(container.instance(EntityManager.class)).thenReturn(handle);
        when(handle.isAvailable()).thenReturn(true);
        when(handle.get()).thenReturn(entityManager);
    }

    private ResultadoProcessamentoConsolidadoDTO criarResultado() {
        var detalhe = DetalheArquivoConsolidadoDTO.builder()
                .itemRemessa(ItemRemessa.builder().id(700001L).build())
                .ordem(1).valor(new BigDecimal("100.50")).conteudoLinha("LINHA1").build();
        return ResultadoProcessamentoConsolidadoDTO.builder()
                .tipoArquivo(TipoArquivoRemessa.builder().id(1).build())
                .sequencialRetorno(2L).nomeArquivoRetorno("ret123")
                .nomeArquivoControle("controle").nomeArquivoResultadoScript("resultado")
                .conteudoArquivoConsolidadoPorConvenio(Map.of(123L,
                        ConteudoArquivoConsolidadoDTO.builder().detalhes(List.of(detalhe)).build())).build();
    }

    @Test
    @DisplayName("Deve rejeitar consulta de consolidados sem data")
    void deveRejeitarDataNulaNaConsultaDeConsolidados() {
        SiaccException erro = assertThrows(
                SiaccException.class,
                () -> repositorio.buscarConsolidadosPorData(null));

        assertEquals(RepositorioConsolidadoService.MSG_DATA_CONSULTA_NAO_INFORMADA, erro.getMessage());
        verifyNoInteractions(entityManager);
    }

    @Test
    @DisplayName("Deve buscar as linhas do consolidado em ordem")
    void deveBuscarItensDoConsolidadoEmOrdem() {
        try (var panache = mockStatic(PanacheEntityBase.class)) {
            var itens = List.of(ItemArquivoConsolidado.builder().ordem(1).build());
            panache.when(() -> PanacheEntityBase.list(
                    "consolidado.id = ?1 ORDER BY ordem ASC", 10L)).thenReturn(itens);

            assertSame(itens, repositorio.buscarItensArquivoConsolidado(10L));
        }
    }
}
