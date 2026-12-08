package br.gov.caixa.siacc.pix.service;

import br.gov.caixa.siacc.pix.suporte.db.entity.Convenio;
import br.gov.caixa.siacc.pix.suporte.db.entity.ItemRemessa;
import br.gov.caixa.siacc.pix.suporte.db.entity.Remessa;
import br.gov.caixa.siacc.pix.suporte.db.entity.TipoArquivoRemessa;
import br.gov.caixa.siacc.pix.suporte.db.entity.ConsolidadoPixAutomatico;
import br.gov.caixa.siacc.pix.suporte.db.entity.ItemArquivoConsolidado;
import br.gov.caixa.siacc.pix.suporte.db.entity.ItemArquivoConsolidadoId;
import br.gov.caixa.siacc.pix.suporte.db.entity.EvolucaoSituacaoConsolidado;
import br.gov.caixa.siacc.pix.suporte.db.entity.EvolucaoSituacaoConsolidadoId;
import br.gov.caixa.siacc.pix.suporte.db.entity.TipoSituacaoArquivoConsolidado;
import br.gov.caixa.siacc.pix.dto.DetalheArquivoConsolidadoDTO;
import br.gov.caixa.siacc.pix.dto.ConsolidadoConsultaDTO;
import br.gov.caixa.siacc.pix.dto.ResultadoProcessamentoConsolidadoDTO;
import br.gov.caixa.siacc.pix.suporte.exception.SiaccException;
import br.gov.caixa.siacc.pix.suporte.db.enums.EnumSituacaoRemessa;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;
import lombok.Getter;
import lombok.extern.slf4j.Slf4j;

import java.util.List;
import java.util.LinkedHashMap;
import java.util.Optional;
import java.util.Map;
import java.util.HashMap;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Slf4j
@ApplicationScoped
public class RepositorioConsolidadoService {

    static final String MSG_SITUACAO_NAO_CADASTRADA = "Situação RETORNADO do consolidado não cadastrada";
    static final String MSG_DADOS_INVALIDOS = "Dados do consolidado incompatíveis com o banco. Convênio: {}";
    static final String MSG_ITEM_NAO_ENCONTRADO = "Item de remessa não encontrado para persistir consolidado. Item: {}";
    static final String MSG_TIPO_NAO_ENCONTRADO = "Tipo de arquivo não encontrado para persistir consolidado. Tipo: {}";
    static final String MSG_DATA_CONSULTA_NAO_INFORMADA = "Data de consulta dos consolidados não informada";

    @Getter
    private final EntityManager entityManager;

    @Inject
    public RepositorioConsolidadoService(
            EntityManager entityManager){
        this.entityManager = entityManager;
    }

    public List<Long> buscarConveniosQueTiveramRemessa() throws RuntimeException{
        log.info("buscarConveniosQueTiveramRemessa()");

        String query = "SELECT distinct remessa.convenio FROM Remessa remessa WHERE remessa.convenio IS NOT NULL ORDER BY remessa.convenio ASC";
        return getEntityManager()
                .createQuery(query, Long.class)
                .getResultList();
    }

    public List<Remessa> buscarRemessasConvennio750(Long convenio) throws RuntimeException{
        log.info("buscarRemessasConvennio750({})", convenio);
        return Remessa.list(
                "convenio = ?1 AND situacao = ?2 AND tipoArquivo = ?3",
                convenio,
                EnumSituacaoRemessa.RETORNADO,
                TipoArquivoRemessa.CNAB_750
        );
    }

    public List<ItemRemessa> buscarItensRemessaPorRemessa(Long remessa) throws RuntimeException{
        log.info("buscarItensRemessaPorRemessa({})", remessa);
        return ItemRemessa.list(
                "remessa.id = ?1",
                remessa
        );
    }

    public List<ItemArquivoConsolidado> buscarItensArquivoConsolidado(Long idConsolidado) {
        return ItemArquivoConsolidado.list("consolidado.id = ?1 ORDER BY ordem ASC", idConsolidado);
    }

    public Convenio buscarConvenioPorConvenio(Long idConvenio) throws RuntimeException{
        log.info("buscarConvenioPorConvenio({})", idConvenio);
        Optional<Convenio> convenio =  Convenio.consultarPorIdOptional(idConvenio);
        return convenio.orElse(null);
    }

    @Transactional
    public Map<Long, ConsolidadoPixAutomatico> persistir(
            Map<Long, ResultadoProcessamentoConsolidadoDTO> processamento, LocalDateTime dataAtual) {
        Map<Long, ConsolidadoPixAutomatico> consolidados = new LinkedHashMap<>();
        if (processamento.isEmpty()) {
            return consolidados;
        }

        TipoSituacaoArquivoConsolidado situacao = TipoSituacaoArquivoConsolidado
                .<TipoSituacaoArquivoConsolidado>find("nome = ?1", EnumSituacaoRemessa.RETORNADO.name())
                .firstResultOptional()
                .orElseThrow(() -> SiaccException.builder().mensagem(MSG_SITUACAO_NAO_CADASTRADA).build());
        for (Map.Entry<Long, ResultadoProcessamentoConsolidadoDTO> entrada : processamento.entrySet()) {
            ResultadoProcessamentoConsolidadoDTO resultado = entrada.getValue();
            List<DetalheArquivoConsolidadoDTO> detalhes = validarDados(entrada.getKey(), resultado);
            TipoArquivoRemessa tipoArquivo = TipoArquivoRemessa.findById(resultado.getTipoArquivo().getId());
            if (tipoArquivo == null) {
                throw SiaccException.builder()
                        .mensagem(MSG_TIPO_NAO_ENCONTRADO, resultado.getTipoArquivo().getId()).build();
            }

            BigDecimal valorTotal = detalhes.stream().map(DetalheArquivoConsolidadoDTO::getValor)
                    .reduce(BigDecimal.ZERO, BigDecimal::add);
            ConsolidadoPixAutomatico consolidado = ConsolidadoPixAutomatico.builder()
                    .nome(resultado.getNomeArquivoRetorno())
                    .dataHoraMovimento(dataAtual).dataHoraGeracao(dataAtual)
                    .sequencialRetorno(Math.toIntExact(resultado.getSequencialRetorno()))
                    .quantidadeItens(detalhes.size()).valorTotal(valorTotal)
                    .nomeArquivoEnvio(resultado.getNomeArquivoControle())
                    .nomeArquivoResultado(resultado.getNomeArquivoResultadoScript())
                    .tipoArquivo(tipoArquivo).build();
            consolidado.persist();

            for (DetalheArquivoConsolidadoDTO detalhe : detalhes) {
                Long itemId = detalhe.getItemRemessa().getId();
                ItemRemessa itemGerenciado = ItemRemessa.findById(itemId);
                if (itemGerenciado == null) {
                    throw SiaccException.builder().mensagem(MSG_ITEM_NAO_ENCONTRADO, itemId).build();
                }

                ItemArquivoConsolidado.builder()
                        .id(new ItemArquivoConsolidadoId(itemId, consolidado.getId()))
                        .itemRemessa(itemGerenciado).consolidado(consolidado)
                        .ordem(detalhe.getOrdem()).valor(detalhe.getValor())
                        .conteudoLinha(detalhe.getConteudoLinha()).build().persist();
            }

            EvolucaoSituacaoConsolidado.builder()
                    .id(new EvolucaoSituacaoConsolidadoId(consolidado.getId(), dataAtual, situacao.getId()))
                    .consolidado(consolidado).situacao(situacao).build().persist();
            resultado.setIdConsolidado(consolidado.getId());
            consolidados.put(entrada.getKey(), consolidado);
            log.info("[CONSOLIDADO] Dados persistidos. Convênio: {}, Consolidado: {}",
                    entrada.getKey(), consolidado.getId());
        }
        return consolidados;
    }

    //REVISAR O POR QUE DESSE VALIDAR CAMPOS, NÃO VEJO MOTIVO PARA O SIZE MAIOR DE X, MENOR PODE DEIXAR E NULOS TAMBEM
    private List<DetalheArquivoConsolidadoDTO> validarDados(
            Long numeroConvenio, ResultadoProcessamentoConsolidadoDTO resultado) {
        var conteudo = resultado.getConteudoArquivoConsolidadoPorConvenio().get(numeroConvenio);
        if (conteudo == null || conteudo.getDetalhes() == null /*|| conteudo.getDetalhes().size() > 9999*/
                || resultado.getTipoArquivo() == null || resultado.getSequencialRetorno() == null
                || resultado.getSequencialRetorno() < 0 /*|| resultado.getSequencialRetorno() > 99*/) {
            throw SiaccException.builder().mensagem(MSG_DADOS_INVALIDOS, numeroConvenio).build();
        }

        for (DetalheArquivoConsolidadoDTO detalhe : conteudo.getDetalhes()) {
            if (detalhe == null || detalhe.getItemRemessa() == null || detalhe.getItemRemessa().getId() == null
                    || detalhe.getValor() == null || detalhe.getOrdem() < 0 /*|| detalhe.getOrdem() > 9999*/) {
                throw SiaccException.builder().mensagem(MSG_DADOS_INVALIDOS, numeroConvenio).build();
            }
        }

        return conteudo.getDetalhes();
    }

    @Transactional
    public List<ConsolidadoConsultaDTO> buscarConsolidadosPorData(LocalDate dataProcessamento) {
        if (dataProcessamento == null) {
            throw SiaccException.builder().mensagem(MSG_DATA_CONSULTA_NAO_INFORMADA).build();
        }

        LocalDateTime inicio = dataProcessamento.atStartOfDay();
        LocalDateTime fim = dataProcessamento.plusDays(1).atStartOfDay();

        List<ConsolidadoPixAutomatico> consolidados = ConsolidadoPixAutomatico.list(
                "dataHoraGeracao >= ?1 AND dataHoraGeracao < ?2 "
                        + "AND tipoArquivo.nome IN ?3 ORDER BY dataHoraGeracao DESC, id DESC",
                inicio, fim, List.of("CNAB-750", "CNAB-150"));

        if (consolidados.isEmpty()) {
            return List.of();
        }

        List<Long> ids = consolidados.stream().map(ConsolidadoPixAutomatico::getId).toList();
        Map<Long, EvolucaoSituacaoConsolidado> situacoesRecentes = new HashMap<>();

        for (EvolucaoSituacaoConsolidado evolucao : EvolucaoSituacaoConsolidado
                .<EvolucaoSituacaoConsolidado>list(
                "consolidado.id IN ?1 ORDER BY id.dataHoraSituacao DESC", ids)) {
            situacoesRecentes.putIfAbsent(evolucao.getConsolidado().getId(), evolucao);
        }

        Map<Long, Long> convenios = new HashMap<>();

        for (ItemArquivoConsolidado item : ItemArquivoConsolidado.<ItemArquivoConsolidado>list(
                "consolidado.id IN ?1", ids)) {
            Long convenio = item.getItemRemessa().getRemessa().getConvenio();
            convenios.putIfAbsent(item.getConsolidado().getId(), convenio);
        }

        return consolidados.stream()
                .map(consolidado -> {
                    EvolucaoSituacaoConsolidado evolucao = situacoesRecentes.get(consolidado.getId());
                    return new ConsolidadoConsultaDTO(
                            consolidado.getId(),
                            consolidado.getNome(),
                            consolidado.getTipoArquivo().getNome(),
                            evolucao == null ? null : evolucao.getSituacao().getNome(),
                            consolidado.getDataHoraGeracao(),
                            evolucao == null ? null : evolucao.getId().getDataHoraSituacao().toLocalTime(),
                            convenios.get(consolidado.getId()),
                            consolidado.getSequencialRetorno());
                })
                .toList();
    }
}
