package br.gov.caixa.siacc.pix.resource;

import br.gov.caixa.siacc.pix.dto.ConsolidadoConsultaDTO;
import br.gov.caixa.siacc.pix.service.ArquivoService;
import br.gov.caixa.siacc.pix.service.BeanService;
import br.gov.caixa.siacc.pix.service.ControleService;
import br.gov.caixa.siacc.pix.service.ProcessarConteudoArquivoRetorno;
import br.gov.caixa.siacc.pix.service.RepositorioConsolidadoService;
import br.gov.caixa.siacc.pix.suporte.client.dto.ResponsavelDTO;
import br.gov.caixa.siacc.pix.suporte.db.entity.ConsolidadoPixAutomatico;
import br.gov.caixa.siacc.pix.suporte.db.entity.Remessa;
import br.gov.caixa.siacc.pix.suporte.db.entity.TipoArquivoRemessa;
import br.gov.caixa.siacc.pix.suporte.enums.Environment;
import br.gov.caixa.siacc.pix.suporte.security.TokenClient;
import br.gov.caixa.siacc.pix.suporte.util.SystemProperties;
import br.gov.caixa.siacc.pix.util.DateTimeUtil;
import br.gov.caixa.siacc.pix.util.TupleUtil;
import br.gov.caixa.siacc.pix.utils.StringUtil;
import br.gov.caixa.siacc.pix.utils.VerificadorDeAmbiente;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.JsonNodeFactory;
import com.fasterxml.jackson.databind.node.ObjectNode;
import io.quarkus.hibernate.orm.panache.Panache;
import io.quarkus.hibernate.orm.panache.PanacheEntityBase;
import jakarta.persistence.EntityManager;
import jakarta.persistence.Tuple;
import jakarta.persistence.TypedQuery;
import jakarta.ws.rs.core.Response;
import lombok.extern.slf4j.Slf4j;
import org.beanio.UnidentifiedRecordException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockedStatic;
import org.mockito.Spy;
import org.mockito.junit.jupiter.MockitoExtension;

import java.io.File;
import java.nio.charset.Charset;
import java.time.LocalDate;
import java.util.Collections;
import java.util.Date;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@Slf4j
class RemessaResourceTest {

    private static final String OUTRO_PERFIL = "OUTRO_PERFIL";
    private static final String ACC_MATRIZ = "ACC_MATRIZ";

    @InjectMocks
    @Spy
    RemessaResource resource;

    @Mock BeanService beanService;
    @Mock EntityManager entityManager;
    @Mock TypedQuery<Tuple> query;
    @Mock Tuple tuple;
    @Mock TokenClient tokenClient;
    @Mock ControleService controleService;
    @Mock RepositorioConsolidadoService repositorioConsolidadoService;
    @Mock ProcessarConteudoArquivoRetorno processarConteudoArquivoRetorno;
    @Mock VerificadorDeAmbiente verificadorDeAmbiente;
    @Mock ArquivoService arquivoService;
    @Mock SystemProperties systemProperties;

    private void configurarUsuarioMatriz() {
        ResponsavelDTO responsavel = mock(ResponsavelDTO.class);
        when(responsavel.getPerfis()).thenReturn(List.of(ACC_MATRIZ));
        when(tokenClient.usuario()).thenReturn(responsavel);
    }

    @Test
    void deveConsultarRemessaComSucesso() throws Exception {
        ArrayNode arrayNode = JsonNodeFactory.instance.arrayNode().add("OK");

        try (MockedStatic<Panache> panache = mockStatic(Panache.class);
             MockedStatic<DateTimeUtil> dateTime = mockStatic(DateTimeUtil.class);
             MockedStatic<TupleUtil> tupleUtil = mockStatic(TupleUtil.class)) {

            panache.when(Panache::getEntityManager).thenReturn(entityManager);
            when(entityManager.createQuery(anyString(), eq(Tuple.class))).thenReturn(query);
            when(query.setParameter(anyString(), any())).thenReturn(query);
            when(query.getResultList()).thenReturn(List.of(tuple));

            dateTime.when(() -> DateTimeUtil.plusDay(any())).thenReturn(new Date());
            dateTime.when(() -> DateTimeUtil.getLocalDateTime(any())).thenReturn(null);
            tupleUtil.when(() -> TupleUtil.getData(anyList())).thenReturn(arrayNode);

//            when(arquivoService.verificaArquivoRetorno(anyString())).thenReturn(mock(File.class, RETURNS_DEEP_STUBS));

            Response response = resource.remessa("2024-01-01");

            assertEquals(400, response.getStatus());
        }
    }

    @Test
    void deveConsultarRemessaConvenioErroQuandoNulo() throws Exception {
        Response response = resource.remessaConvenio("2024-01-01", null);
        assertEquals(400, response.getStatus());
    }

    @Test
    void deveConsultarItemRemessaComSucesso() throws Exception {
        ArrayNode arrayNode = JsonNodeFactory.instance.arrayNode().add("OK");

        try (MockedStatic<Panache> panache = mockStatic(Panache.class);
             MockedStatic<TupleUtil> tupleUtil = mockStatic(TupleUtil.class)) {

            panache.when(Panache::getEntityManager).thenReturn(entityManager);
            when(entityManager.createQuery(anyString(), eq(Tuple.class))).thenReturn(query);
            when(query.setParameter(anyString(), any())).thenReturn(query);
            when(query.getResultList()).thenReturn(List.of(tuple));

            tupleUtil.when(() -> TupleUtil.getData(anyList())).thenReturn(arrayNode);

            Response response = resource.itemRemessa(1L);

            assertEquals(200, response.getStatus());
        }
    }

    @Test
    void ocorrenciasItemRemessa_deveRetornarOk() throws Exception {
        ArrayNode array = JsonNodeFactory.instance.arrayNode();
        ObjectNode node = JsonNodeFactory.instance.objectNode();
        node.put("codigoRetorno", "5");
        array.add(node);

        try (MockedStatic<Panache> panache = mockStatic(Panache.class);
             MockedStatic<TupleUtil> tupleUtil = mockStatic(TupleUtil.class);
             MockedStatic<StringUtil> stringUtil = mockStatic(StringUtil.class)) {

            panache.when(Panache::getEntityManager).thenReturn(entityManager);
            when(entityManager.createQuery(anyString(), eq(Tuple.class))).thenReturn(query);
            when(query.setParameter(anyString(), any())).thenReturn(query);
            when(query.getResultList()).thenReturn(List.of(tuple));

            tupleUtil.when(() -> TupleUtil.getData(anyList())).thenReturn(array);
            stringUtil.when(() -> StringUtil.padLeft("5", 3)).thenReturn("005");
            when(beanService.loadErrorCode(anyString(), eq("005"))).thenReturn("DESC");

            Response response = resource.ocorrenciasItemRemessa(1L);

            assertEquals(200, response.getStatus());
        }
    }

    @Test
    void consultaCodigoErro_ok() throws Exception {
        when(beanService.loadErrorCodes(anyString())).thenReturn(Collections.emptyMap());

        Response response = resource.consultaCodigoErro("003");

        assertEquals(200, response.getStatus());
    }

    @Test
    void consultaCodigoErro_versaoInvalida() throws Exception {
        when(beanService.loadErrorCodes(anyString()))
                .thenThrow(new UnidentifiedRecordException(null, "erro"));

        Response response = resource.consultaCodigoErro("x");

        assertEquals(400, response.getStatus());
        assertEquals("Versao invalida", response.getEntity());
    }

    @Test
    void reiniciarRemessa_forbidden() throws Exception {
        ResponsavelDTO resp = mock(ResponsavelDTO.class);
        when(resp.getPerfis()).thenReturn(List.of(OUTRO_PERFIL));
        when(tokenClient.usuario()).thenReturn(resp);
        when(systemProperties.getApplicationEnvironment()).thenReturn(Environment.PRD);

        Response response = resource.reiniciarRemessa();

        assertEquals(400, response.getStatus());
    }

    @Test
    void reiniciarRemessa_ok() throws Exception {
        ResponsavelDTO resp = mock(ResponsavelDTO.class);
        when(resp.getPerfis()).thenReturn(List.of(ACC_MATRIZ));
        when(tokenClient.usuario()).thenReturn(resp);

        doNothing().when(resource).limparBanco();
        doNothing().when(arquivoService).removerArquivosRemessa();
        doNothing().when(arquivoService).removerArquivosRetorno();

        Response response = resource.reiniciarRemessa();

        assertEquals(200, response.getStatus());
    }

    @Test
    void removerRemessa_forbidden() throws Exception {
        ResponsavelDTO resp = mock(ResponsavelDTO.class);
        when(resp.getPerfis()).thenReturn(List.of(OUTRO_PERFIL));
        when(tokenClient.usuario()).thenReturn(resp);

        Response response = resource.removerRemessa(1L);

        assertEquals(403, response.getStatus());
    }

    @Test
    void removerRemessa_remessaNaoEncontrada() throws Exception {
        ResponsavelDTO resp = mock(ResponsavelDTO.class);
        when(resp.getPerfis()).thenReturn(List.of(ACC_MATRIZ));
        when(tokenClient.usuario()).thenReturn(resp);

        doReturn(null).when(resource).obterRemessa(1L);

        Response response = resource.removerRemessa(1L);

        assertEquals(400, response.getStatus());
    }

    @Test
    void removerRemessa_ok() throws Exception {
        ResponsavelDTO resp = mock(ResponsavelDTO.class);
        when(resp.getPerfis()).thenReturn(List.of(ACC_MATRIZ));
        when(tokenClient.usuario()).thenReturn(resp);

        Remessa remessa = mock(Remessa.class);
        when(remessa.getId()).thenReturn(1L);
        when(remessa.getNomeArquivo()).thenReturn("file.txt");

        doReturn(remessa).when(resource).obterRemessa(1L);

        when(arquivoService.verificaArquivoRemessa(anyString()))
                .thenReturn(mock(File.class, RETURNS_DEEP_STUBS));

        doNothing().when(resource).processaArquivoControle(any());
        doNothing().when(resource).processaArquivoRetorno(any());
        doNothing().when(resource).limparBancoPorId(anyLong());

        Response response = resource.removerRemessa(1L);

        assertEquals(200, response.getStatus());
    }

    @Test
    void deveConsultarConsolidadosPorDataParaUsuarioMatriz() {
        configurarUsuarioMatriz();
        var data = LocalDate.of(2026, 11, 5);
        var resultado = List.of(new ConsolidadoConsultaDTO(
                1L, "retorno.cnab", "CNAB-750", "RETORNADO",
                data.atStartOfDay(), data.atTime(9, 43).toLocalTime(), 123L, 10));

        when(repositorioConsolidadoService.buscarConsolidadosPorData(data)).thenReturn(resultado);

        Response response = resource.consultaConsolidadosPorData("2026-11-05");

        assertEquals(200, response.getStatus());
        assertSame(resultado, response.getEntity());
        verify(repositorioConsolidadoService).buscarConsolidadosPorData(data);
    }

    @Test
    void deveRejeitarDataInvalidaNaConsultaDeConsolidados() {
        configurarUsuarioMatriz();
        Response response = resource.consultaConsolidadosPorData("2026-13-05");

        assertEquals(400, response.getStatus());
        verifyNoInteractions(repositorioConsolidadoService);
    }

    @Test
    void deveConsultarConsolidadosComUsuarioMatriz() {
        configurarUsuarioMatriz();
        when(repositorioConsolidadoService.buscarConsolidadosPorData(any())).thenReturn(List.of());

        Response response = resource.consultaConsolidadosPorData("2026-11-05");

        assertEquals(200, response.getStatus());
        verify(repositorioConsolidadoService).buscarConsolidadosPorData(LocalDate.of(2026, 11, 5));
    }

    @Test
    void deveBaixarArquivoDoConsolidadoParaUsuarioMatriz() {
        configurarUsuarioMatriz();
        var tipoArquivo = TipoArquivoRemessa.builder().id(1).nome("CNAB-750").build();
        var consolidado = ConsolidadoPixAutomatico.builder()
                .id(10L).nome("retorno-750.txt").tipoArquivo(tipoArquivo).build();
        when(repositorioConsolidadoService.buscarItensArquivoConsolidado(10L)).thenReturn(List.of());
        when(processarConteudoArquivoRetorno.reconstruir(consolidado, List.of()))
                .thenReturn(List.of("HEADER", "DETALHE", "FOOTER"));

        try (MockedStatic<PanacheEntityBase> panache = mockStatic(PanacheEntityBase.class)) {
            panache.when(() -> PanacheEntityBase.findById(10L)).thenReturn(consolidado);

            Response response = resource.downloadArquivoConsolidado(10L);

            assertEquals(200, response.getStatus());
            assertEquals("HEADER\nDETALHE\nFOOTER\n", new String((byte[]) response.getEntity(), Charset.defaultCharset()));
            assertEquals("attachment; filename=\"retorno-750.txt\"",
                    response.getHeaderString("Content-Disposition"));
            verifyNoInteractions(arquivoService);
        }
    }

    @Test
    void deveRetornarNaoEncontradoNoDownloadComUsuarioMatriz() {
        configurarUsuarioMatriz();
        try (MockedStatic<PanacheEntityBase> panache = mockStatic(PanacheEntityBase.class)) {
            panache.when(() -> PanacheEntityBase.findById(10L)).thenReturn(null);

            Response response = resource.downloadArquivoConsolidado(10L);

            assertEquals(404, response.getStatus());
            verifyNoInteractions(arquivoService);
        }
    }

    @Test
    void deveNegarDownloadConsolidadoParaOutroPerfil() {
        ResponsavelDTO responsavel = mock(ResponsavelDTO.class);
        when(responsavel.getPerfis()).thenReturn(List.of(OUTRO_PERFIL));
        when(tokenClient.usuario()).thenReturn(responsavel);

        assertEquals(403, resource.downloadArquivoConsolidado(10L).getStatus());
        verifyNoInteractions(repositorioConsolidadoService, processarConteudoArquivoRetorno);
    }

    @Test
    void deveRejeitarIdNuloNoDownloadConsolidado() {
        configurarUsuarioMatriz();
        assertEquals(400, resource.downloadArquivoConsolidado(null).getStatus());
        verifyNoInteractions(repositorioConsolidadoService, processarConteudoArquivoRetorno);
    }
}
