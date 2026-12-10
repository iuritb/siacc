package br.gov.caixa.siacc.pix.service;

import br.gov.caixa.siacc.pix.dto.*;
import br.gov.caixa.siacc.pix.enums.EnumStatusAtualizacaoConsolidado;
import br.gov.caixa.siacc.pix.enums.EnumTipoRegistro;
import br.gov.caixa.siacc.pix.suporte.db.entity.ItemRemessa;
import br.gov.caixa.siacc.pix.suporte.db.entity.ItemArquivoConsolidado;
import br.gov.caixa.siacc.pix.suporte.db.entity.ConsolidadoPixAutomatico;
import br.gov.caixa.siacc.pix.suporte.db.entity.Remessa;
import br.gov.caixa.siacc.pix.suporte.db.enums.EnumTipoItemRemessa;
import br.gov.caixa.siacc.pix.suporte.exception.SiaccException;
import br.gov.caixa.siacc.pix.suporte.util.DateUtils;
import jakarta.enterprise.context.ApplicationScoped;
import lombok.extern.slf4j.Slf4j;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

@Slf4j
@ApplicationScoped
public class ProcessarConteudoArquivoRetorno {
    private static final String YYYY_MM_DD = "yyyyMMdd";
    private static final String NUMERO_SEQUENCIAL = "NÚMERO SEQUENCIAL";
    private static final String FORMATACAO_6_DIGITOS_PREENCHIDOS_ZERO_ESQUERDA = "%06d";
    private static final String CODIGO_DO_CONVENIO = "CÓDIGO DO CONVÊNIO";
    private static final String DATA_DE_GERACAO = "DATA DE GERAÇÃO";
    private static final String QUANTIDADE_DE_DETALHES = "QUANTIDADE DE DETALHES";
    public static final String CRIADA = "CRIADA";
    public static final String NUMERO_SEQUENCIAL_EMV = "NÚMERO SEQUENCIAL EMV";
    public static final String STATUS_ATUALIZACAO_DA_RECORRENCIA = "STATUS ATUALIZAÇÃO DA RECORRÊNCIA";
    public static final String STATUS_ATUALIZACAO_DA_COBRANCA_RECORRENTE = "STATUS ATUALIZAÇÃO DA COBRANÇA RECORRENTE";

    private final BeanService beanService;

    static final String MSG_REGISTRO_AUSENTE = "Registro de retorno ausente ou sem campos de resposta. Item: {}";
    static final String MSG_LINHA_AUSENTE = "Conteúdo de retorno vazio para o item: {}";
    static final String MSG_CONSOLIDADO_INVALIDO = "Dados inválidos para reconstruir o consolidado: {}";

    public ProcessarConteudoArquivoRetorno(
            BeanService beanService
    ) {
        this.beanService = beanService;
    }

    public ConteudoArquivoConsolidadoDTO processar(
            ResultadoProcessamentoConsolidadoDTO resultado,
            Long numeroConvenio,
            LocalDateTime dataAtual) {
        List<Map<Remessa, List<ItemRemessa>>> retorno = resultado.getRemessasComItens();
        List<DetalheArquivoConsolidadoDTO> detalhes = new ArrayList<>();
        if (retorno == null || retorno.isEmpty()) {
            return ConteudoArquivoConsolidadoDTO.builder()
                    .detalhes(detalhes)
                    .build();
        }

        long sequencial = 0L;
        BigDecimal valorTotal = BigDecimal.ZERO;

        for (Map<Remessa, List<ItemRemessa>> grupo : retorno) {
            for (Map.Entry<Remessa, List<ItemRemessa>> entrada : grupo.entrySet()) {
                for (ItemRemessa item : entrada.getValue()) {
                    RecordDTO registro = recuperarRegistro(resultado, item);
                    EnumStatusAtualizacaoConsolidado codigoAtualizacao = obterCodigoAtualizacao(resultado.getConsultasPorItemId(), item, registro);
                    preencherStatusAtualizacao(item, registro, codigoAtualizacao);
                    String conteudoLinha = gerarConteudoLinha(item, registro, sequencial);
                    BigDecimal valor = obterValor(registro.getResponseFields());
                    valorTotal = valorTotal.add(valor);

                    detalhes.add(DetalheArquivoConsolidadoDTO.builder()
                            .itemRemessa(item)
                            .ordem(detalhes.size() + 1)
                            .valor(valor)
                            .conteudoLinha(conteudoLinha)
                            .codigoAtualizacao(codigoAtualizacao)
                            .build());
                    sequencial++;
                }
            }
        }

        if (detalhes.isEmpty()) {
            return ConteudoArquivoConsolidadoDTO.builder()
                    .detalhes(detalhes)
                    .build();
        }

        String cabecalho = criarCabecalhoConsolidadoConteudo(
                numeroConvenio,
                0L,
                dataAtual);

        String rodape = criarRodapeConsolidadoConteudo(
                detalhes.size(),
                sequencial,
                valorTotal);

        return ConteudoArquivoConsolidadoDTO.builder()
                .cabecalho(cabecalho)
                .detalhes(detalhes)
                .rodape(rodape)
                .build();
    }

    public List<String> reconstruir(ConsolidadoPixAutomatico consolidado, List<ItemArquivoConsolidado> itens) {
        validarConsolidado(consolidado, itens);

        Long convenio = itens.get(0).getItemRemessa().getRemessa().getConvenio();
        List<String> linhas = new ArrayList<>();
        linhas.add(criarCabecalhoConsolidadoConteudo(convenio, 0L, consolidado.getDataHoraGeracao()));
        itens.forEach(item -> linhas.add(item.getConteudoLinha()));
        linhas.add(criarRodapeConsolidadoConteudo(itens.size(), (long) itens.size(), consolidado.getValorTotal()));

        if (linhas.stream().anyMatch(linha -> !linhaValida(linha))) {
            throw SiaccException.builder().mensagem(MSG_CONSOLIDADO_INVALIDO, consolidado.getId()).build();
        }
        return linhas;
    }

    private void validarConsolidado(ConsolidadoPixAutomatico consolidado, List<ItemArquivoConsolidado> itens) {
        if (consolidado == null || consolidado.getTipoArquivo() == null
                || !"CNAB-750".equals(consolidado.getTipoArquivo().getNome())
                || consolidado.getDataHoraGeracao() == null || consolidado.getValorTotal() == null
                || itens == null || itens.isEmpty()
                || !Objects.equals(consolidado.getQuantidadeItens(), itens.size())) {
            throw SiaccException.builder().mensagem(MSG_CONSOLIDADO_INVALIDO,
                    consolidado == null ? null : consolidado.getId()).build();
        }

        Long convenio = null;
        BigDecimal total = BigDecimal.ZERO;
        for (int indice = 0; indice < itens.size(); indice++) {
            ItemArquivoConsolidado item = itens.get(indice);
            if (item == null || !Objects.equals(item.getOrdem(), indice + 1)
                    || item.getValor() == null || !linhaValida(item.getConteudoLinha())
                    || item.getItemRemessa() == null || item.getItemRemessa().getRemessa() == null
                    || item.getItemRemessa().getRemessa().getConvenio() == null) {
                throw SiaccException.builder().mensagem(MSG_CONSOLIDADO_INVALIDO, consolidado.getId()).build();
            }
            Long convenioItem = item.getItemRemessa().getRemessa().getConvenio();
            if (convenio != null && !convenio.equals(convenioItem)) {
                throw SiaccException.builder().mensagem(MSG_CONSOLIDADO_INVALIDO, consolidado.getId()).build();
            }
            convenio = convenioItem;
            total = total.add(item.getValor());
        }
        if (total.compareTo(consolidado.getValorTotal()) != 0) {
            throw SiaccException.builder().mensagem(MSG_CONSOLIDADO_INVALIDO, consolidado.getId()).build();
        }
    }

    private boolean linhaValida(String linha) {
        if (linha == null || linha.contains("\n")) {
            return false;
        }
        String conteudo = linha.endsWith("\r") ? linha.substring(0, linha.length() - 1) : linha;
        return conteudo.length() == 750 && !conteudo.contains("\r");
    }

    private void preencherStatusAtualizacao(
            ItemRemessa item,
            RecordDTO registro,
            EnumStatusAtualizacaoConsolidado codigoAtualizacao) {
        if (item.getTipo() == EnumTipoItemRemessa.REC) {
            registro.getResponseFields().put(STATUS_ATUALIZACAO_DA_RECORRENCIA, codigoAtualizacao.name());
        } else if (item.getTipo() == EnumTipoItemRemessa.COBR) {
            registro.getResponseFields().put(STATUS_ATUALIZACAO_DA_COBRANCA_RECORRENTE, codigoAtualizacao.name());
        }
    }

    private RecordDTO recuperarRegistro(ResultadoProcessamentoConsolidadoDTO resultado, ItemRemessa item) {
        RecordDTO registro = resultado.getRegistrosPorItemId() == null
                ? null : resultado.getRegistrosPorItemId().get(item.getId());
        if (registro == null || registro.getResponseFields() == null || registro.getResponseFields().isEmpty()) {
            throw SiaccException.builder().mensagem(MSG_REGISTRO_AUSENTE, item.getId()).build();
        }
        return registro;
    }

    private String gerarConteudoLinha(ItemRemessa item, RecordDTO registro, long sequencial) {
        preencherNumeroSequencial(sequencial + 1, registro.getResponseFields());
        preencherNumeroSequencialEMV(registro, sequencial + 2, registro.getResponseFields());

        List<String> linhasProcessadas = beanService.processaOffset(beanService.writerMap(
                item.getNome(), EnumTipoRegistro.SUCESSO.name(), registro.getResponseFields()));
        if (linhasProcessadas == null || linhasProcessadas.isEmpty()
                || linhasProcessadas.get(0) == null || linhasProcessadas.get(0).isBlank()) {
            throw SiaccException.builder().mensagem(MSG_LINHA_AUSENTE, item.getId()).build();
        }
        return linhasProcessadas.get(0);
    }

    private EnumStatusAtualizacaoConsolidado obterCodigoAtualizacao(Map<Long, IConsultaAnaliticoResponseDTO> consultasPorItemId, ItemRemessa item, RecordDTO registro) {
        EnumStatusAtualizacaoConsolidado retorno = EnumStatusAtualizacaoConsolidado.CRIADA;
        IConsultaAnaliticoResponseDTO retornoSispx = consultasPorItemId.get(item.getId());

        if (registro.getResponseFields() == null || registro.getResponseFields().isEmpty()) {
            return EnumStatusAtualizacaoConsolidado.CRIADA;
        }

        if (item.getTipo().equals(EnumTipoItemRemessa.REC)){
            ConsultaRecorrenciaAnaliticoResponseDTO recorrenciaResponse = (ConsultaRecorrenciaAnaliticoResponseDTO) retornoSispx;
            ConsultaRecorrenciaAnaliticoResponseDTO.Recorrencia recorrenciaPesquisa = recorrenciaResponse.
                    getRecs()
                    .stream()
                    .filter(recorr -> recorr.getIdRec().equals(registro.getResponseFields().get("ID DA RECORRÊNCIA")))
                    .findFirst()
                    .orElse(null);
            List<ConsultaRecorrenciaAnaliticoResponseDTO.Atualizacao> atualizacoesSemCriacao = recorrenciaPesquisa.getAtualizacao()
                    .stream()
                    .filter(valor -> !valor.getStatus().equals(CRIADA)).collect(Collectors.toList());
            ConsultaRecorrenciaAnaliticoResponseDTO.Atualizacao ultimaAtualizacao = atualizacoesSemCriacao.stream().sorted(Comparator.comparing(ConsultaRecorrenciaAnaliticoResponseDTO.Atualizacao::getData).reversed())
                    .findFirst().orElse(null);
            if (ultimaAtualizacao == null){
                return EnumStatusAtualizacaoConsolidado.CRIADA;
            }
            retorno =  EnumStatusAtualizacaoConsolidado.get(ultimaAtualizacao.getStatus());
        }
        if (item.getTipo().equals(EnumTipoItemRemessa.COBR)){
            ConsultaCobrancaAnaliticoResponseDTO cobrancaResponse = (ConsultaCobrancaAnaliticoResponseDTO) retornoSispx;
            ConsultaCobrancaAnaliticoResponseDTO.Cobranca cobrancaPesquisa = cobrancaResponse.
                    getCobrs()
                    .stream()
                    .filter(cobr -> cobr.getTxid().equals(registro.getResponseFields().get("IDENTIFICADOR DA COBRANÇA")))
                    .findFirst()
                    .orElse(null);
            List<ConsultaCobrancaAnaliticoResponseDTO.Atualizacao> atualizacoesSemCriacao = cobrancaPesquisa.getAtualizacao()
                    .stream()
                    .filter(valor -> !valor.getStatus().equals(CRIADA)).collect(Collectors.toList());
            ConsultaCobrancaAnaliticoResponseDTO.Atualizacao ultimaAtualizacao = atualizacoesSemCriacao.stream().sorted(Comparator.comparing(ConsultaCobrancaAnaliticoResponseDTO.Atualizacao::getData).reversed())
                    .findFirst().orElse(null);
            if (ultimaAtualizacao == null){
                return EnumStatusAtualizacaoConsolidado.CRIADA;
            }
            retorno = EnumStatusAtualizacaoConsolidado.get(ultimaAtualizacao.getStatus());
        }
        return retorno;
    }

    private BigDecimal obterValor(Map<String, String> camposRetorno) {
        if (camposRetorno == null) {
            return BigDecimal.ZERO;
        }

        String valor = camposRetorno.get("VALOR");
        if (valor == null || valor.isBlank()) {
            valor = camposRetorno.get("VALOR DA RECORRÊNCIA");
        }

        if (valor == null || valor.isBlank()) {
            return BigDecimal.ZERO;
        }

        return new BigDecimal(valor.trim());
    }

    private String criarRodapeConsolidadoConteudo(
            int quantidadeDetalhes,
            Long sequencial,
            BigDecimal valorTotal) {

        Map<String, String> camposRodape = beanService.loadMap(
                "RODAPE",
                EnumTipoRegistro.CONSOLIDADO);

        preencherNumeroSequencial(sequencial + 1, camposRodape);
        preencherValorTotal(valorTotal, camposRodape);
        preencherQuantidadeDetalhes(quantidadeDetalhes+2, camposRodape);

        String registro = beanService.writerMap(
                "RODAPE",
                "CONSOLIDADO:RETORNO",
                camposRodape);

        return beanService.processaOffset(registro)
                .stream()
                .findFirst()
                .orElse("");
    }

    private void preencherValorTotal(
            BigDecimal valorTotal,
            Map<String, String> camposRodape) {

        BigDecimal total = valorTotal == null
                ? BigDecimal.ZERO
                : valorTotal.setScale(2, RoundingMode.HALF_UP);

        camposRodape.put(
                "VALOR TOTAL",
                String.format("%015.2f", total));
    }

    private String criarCabecalhoConsolidadoConteudo(
            Long numeroConvenio,
            Long sequencial,
            LocalDateTime dataAtual) {

        Map<String, String> camposCabecalho = beanService.loadMap(
                "CABECALHO",
                EnumTipoRegistro.CONSOLIDADO);

        preencherNumeroSequencial(sequencial, camposCabecalho);
        preencherNumeroConvenio(numeroConvenio, camposCabecalho);
        preencherDataCriacao(dataAtual, camposCabecalho);

        String registro = beanService.writerMap(
                "CABECALHO",
                "CONSOLIDADO:RETORNO",
                camposCabecalho);

        return beanService.processaOffset(registro)
                .stream()
                .findFirst()
                .orElse("");
    }

    private void preencherDataCriacao(LocalDateTime dataAtual, Map<String, String> responseFields) {
        String dataGeracaoStr = DateUtils.format(dataAtual, YYYY_MM_DD);
        responseFields.put(DATA_DE_GERACAO, dataGeracaoStr);
    }

    private void preencherNumeroConvenio(Long numeroConvenio, Map<String, String> responseFields) {
        String numeroConvenioStr = numeroConvenio.toString();
        responseFields.put(CODIGO_DO_CONVENIO, numeroConvenioStr);
    }

    private void preencherNumeroSequencial(Long sequencial, Map<String, String> responseFields) {
        String sequencialStr = String.format(FORMATACAO_6_DIGITOS_PREENCHIDOS_ZERO_ESQUERDA, sequencial);
        responseFields.put(NUMERO_SEQUENCIAL, sequencialStr);
    }

    private static void preencherNumeroSequencialEMV(RecordDTO registro, long sequencial, Map<String, String> responseFields) {
        String sequencialStr = String.format(FORMATACAO_6_DIGITOS_PREENCHIDOS_ZERO_ESQUERDA, sequencial);
        responseFields.put(NUMERO_SEQUENCIAL_EMV,sequencialStr);
    }

    private void preencherQuantidadeDetalhes(int quantidadeElementos, Map<String, String> responseFields) {
        String quantidadeElementosStr = Integer.toString(quantidadeElementos);
        responseFields.put(QUANTIDADE_DE_DETALHES, quantidadeElementosStr);
    }
}
