package br.gov.caixa.siacc.pix.service;
import br.gov.caixa.siacc.pix.dto.ConteudoArquivoConsolidadoDTO;
import br.gov.caixa.siacc.pix.dto.ResultadoProcessamentoConsolidadoDTO;
import br.gov.caixa.siacc.pix.dto.RecordDTO;
import br.gov.caixa.siacc.pix.dto.ConsultaCobrancaAnaliticoResponseDTO;
import br.gov.caixa.siacc.pix.dto.ConsultaRecorrenciaAnaliticoResponseDTO;
import br.gov.caixa.siacc.pix.enums.EnumTipoRegistro;
import br.gov.caixa.siacc.pix.suporte.exception.SiaccException;
import br.gov.caixa.siacc.pix.suporte.db.entity.IntegracaoItemRemessa;
import br.gov.caixa.siacc.pix.suporte.db.entity.ItemRemessa;
import br.gov.caixa.siacc.pix.suporte.db.entity.ItemArquivoConsolidado;
import br.gov.caixa.siacc.pix.suporte.db.entity.ConsolidadoPixAutomatico;
import br.gov.caixa.siacc.pix.suporte.db.entity.TipoArquivoRemessa;
import br.gov.caixa.siacc.pix.suporte.db.entity.Remessa;
import br.gov.caixa.siacc.pix.suporte.db.enums.EnumSituacaoItemRemessa;
import br.gov.caixa.siacc.pix.suporte.db.enums.EnumTipoItemRemessa;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mockito;
import org.mockito.Spy;
import org.mockito.junit.jupiter.MockitoExtension;
import org.mockito.junit.jupiter.MockitoSettings;
import org.mockito.quality.Strictness;

import java.time.LocalDateTime;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@ExtendWith(MockitoExtension.class)
@MockitoSettings(strictness = Strictness.LENIENT)
@DisplayName("É necessario que o arquivo consolidado tenha conteudo vindo a partir do retorno do Sispx")
public class ProcessarConteudoArquivoRetornoTest {

    private LocalDateTime dataHora = LocalDateTime.parse("2026-11-03T11:15:10.784188900");
    @Spy
    private Remessa remessa;
    @Spy
    private ItemRemessa itemCobr;
    @Spy
    private ItemRemessa itemRec;
    private BeanService beanService;
    private IntegracaoItemRemessa integracaoItemRemessaCobr;
    private IntegracaoItemRemessa integracaoItemRemessaRec;

    @BeforeEach
    public void setup() {
        remessa = Remessa.builder()
                .id(5L)
                .convenio(123456L)
                .dataHoraEntrada(dataHora)
                .dataHoraRetorno(dataHora)
                .build();
        itemCobr = ItemRemessa.builder()
                .id(1L)
                .remessa(remessa)
                .tipo(EnumTipoItemRemessa.COBR)
                .nome("COBRANCA RECORRENTE:INCLUSAO")
                .dadosRequisicao("C019708012682              RR0036030520260806dc7b32ac14e                                    12.00           202608091Servicos de Streamming de Musica e Filmes.                                                                                                  EXCLUSIVO PSP RECEBEDOR                                                                                                                                                                                                                                                                                                                                                                                                                                                                                000003")
                .conteudoRetorno("C271234123456              RR0036030520260806dc7b32ac14ePA20260807000000000996Ouw5Kpf3c0jMN1200             202608091Servicos de Streamming de Musica e Filmes.                                                                                                  20260807                                               EXCLUSIVO PSP RECEBEDOR                                                                                                                                                                                                                                                                                                                                                                                                                         000003")
                .situacao(EnumSituacaoItemRemessa.SUCESSO)
                .build();
        itemRec = ItemRemessa.builder()
                .id(2L)
                .remessa(remessa)
                .tipo(EnumTipoItemRemessa.REC)
                .nome("RECORRENCIA:EMISSAO")
                .dadosRequisicao("A0110112345678909   NOME USUARIO DEVEDOR                                                                                                                                                           CONTRATO                           OBJETO                             1120260806202608301            12.001                 2                                                                                                          EXCLUSIVO PSP RECEBEDOR                                                                                                                                                                                                                                                                                                       000003")
                .conteudoRetorno("A1110112345678909   NOME USUARIO DEVEDOR                                                                                                                                                           CONTRATO                           OBJETO                             11202608062026083011200             1                 2RR0036030520260806dc7b32ac14epix-qrcode-h.caixa.gov.br/api/v2/rec/8ce2ff80342b452991651434604ff48a        EXCLUSIVO PSP RECEBEDOR                                                                             20260806                                                                                                                                                                                                                  000003")
                .situacao(EnumSituacaoItemRemessa.SUCESSO)
                .build();


        integracaoItemRemessaCobr =  new IntegracaoItemRemessa();
        integracaoItemRemessaCobr.setConteudoRetorno("{\"idRec\":\"RN0036030520260806580a76a71c1\",\"txid\":\"PA20260807000000000996jhnj4VOSLfJ2Y\",\"infoAdicional\":\"Servicos de Streamming de Musica e Filmes.\",\"calendario\":{\"dataDeVencimento\":\"2026-08-09\",\"criacao\":\"2026-08-07\"},\"valor\":{\"original\":\"11.00\"},\"ajusteDiaUtil\":true,\"recebedor\":{\"conta\":\"123456\",\"tipoConta\":\"CORRENTE\",\"agencia\":\"1234\",\"cnpj\":\"00360305000104\",\"nome\":\"CAIXA ECONOMICA FEDERAL MATRIZ\"},\"status\":\"CRIADA\",\"devedor\":{}}");
        integracaoItemRemessaCobr.setConteudoRequisicao("{\"sistema\":\"SISPX\",\"nome\":\"COBR\",\"descricao\":\"Criar cobrança recorrente\",\"headers\":{\"apiKey\":\"l73d2c2aebb40d479083fa48d018530d92\",\"convenio\":\"996\"},\"path\":\"/cobr/PA20260807000000000996jhnj4VOSLfJ2Y\",\"method\":\"PUT\",\"body\":{\"idRec\":\"RN0036030520260806580a76a71c1\",\"infoAdicional\":\"Servicos de Streamming de Musica e Filmes.\",\"calendario\":{\"dataDeVencimento\":\"2026-08-09\"},\"valor\":{\"original\":\"11.00\"},\"ajusteDiaUtil\":true,\"recebedor\":{\"agencia\":\"1234\",\"conta\":\"123456\",\"tipoConta\":\"CORRENTE\"}}}");
        integracaoItemRemessaRec = new IntegracaoItemRemessa();
        integracaoItemRemessaRec.setConteudoRetorno("{\"idRec\":\"RN00360305202609044478a021a8d\",\"vinculo\":{\"objeto\":\"OBJETO\",\"devedor\":{\"nome\":\"NOME USUARIO DEVEDOR\",\"cpf\":\"12345678909\"},\"contrato\":\"CONTRATO\"},\"calendario\":{\"dataInicial\":\"2026-09-10\",\"dataFinal\":\"2029-06-30\",\"periodicidade\":\"ANUAL\"},\"politicaRetentativa\":\"NAO_PERMITE\",\"recebedor\":{\"cnpj\":\"00360305000104\",\"nome\":\"CAIXA ECONOMICA FEDERAL MAT\",\"convenio\":\"996\"},\"valor\":{\"valorRec\":\"35\"},\"status\":\"CRIADA\",\"loc\":{\"id\":1275839,\"location\":\"pix-qrcode-h.caixa.gov.br/api/v2/rec/c480bac999744d759e2a7b17484f655f\",\"criacao\":\"2026-09-04T14:48:53-03:00\",\"idRec\":\"RN00360305202609044478a021a8d\"},\"ativacao\":{\"tipoJornada\":\"AGUARDANDO_DEFINICAO\"},\"atualizacao\":[{\"data\":\"2026-09-04T14:48:54-03:00\",\"status\":\"CRIADA\"}],\"dadosQR\":{\"jornada\":\"JORNADA_2\",\"pixCopiaECola\":\"00020126180014br.gov.bcb.pix5204000053039865802BR5924CAIXA ECONOMICA FEDERAL 6008BRASILIA62070503***80910014br.gov.bcb.pix2569pix-qrcode-h.caixa.gov.br/api/v2/rec/c480bac999744d759e2a7b17484f655f63048403\",\"pixQrcode\":\"iVBORw0KGgoAAAANSUhEUgAAAV4AAAFeAQAAAADlUEq3AAAEEklEQVR4Xu2aS46jQBBE0/KCpY/ATdwXswSSLwY34QheskCuiRdF92A8GvU2LVIyw+dhyVn5iayeKL+3JfZ3/mMHvLUD3toBb+2At3bAWzvgrSWGh4honnGe5q9HtM346KaISynzNbqiZ9Emh0d9muFy1z+PW/gyTjqLr8e5NMLSw/iglL6N66Vv51MpU5zK3Qd9S9w+Ah5YVc60+t1Unpcl4iruY+CnArjhaiaAdXmfdNb92xvZ4EI8k5kn5Woz6r5S99Yqnrv3eE4Iw6kO3ShGbwe+Izu82qKEJZTxhi77qOH98zgvLG+0WunzRI0liqOdvwTroIW/uhbnhpWcOvQuRsXxXJsmPQXntNnhqGEb7iRGGtpn4BI3luQwVgvttz6YGvyieJZznrgpOayfb2fMJzJ0RBVIHwSdU5eseXKY5DxRY3VKZN/xwdo09/GcEy5qlfrRrj7WdQS1CpSe8AW2xPC4puSkDz6gQD0RO8MFfVBe4jkj7Opz4p7End6Q9nFPkTeW2Ou6jDCFZ0WQsO4p1zo8KgQI9OQwydkwa/hWENTSBzfOlnadKnPD64KSob2juJ2tChDqe9mTER4Vu1pkpSlKVaFc7JzW36K6+9JTMsJKWO51hRrrnjI1tTY5nt8qUjr4qXtS5hqwyFrn7+zJn1pM+zSVGP7uKcWzlZsmSUypireekhHW1MHkrxKEFvCw7L2b2WVpF88ZYWtvIRzW2coJqzXXPfYAksNI06a6hADm6c9sVYM6OWxhowN1txDPS3g61ruqux8Aj/xyGiQZSvH1tr9yVUHNxUs8Z4QZHpkbrebqRGUdW18b9w0oH4w3vmcrzcQsvHOVdlJbTHK4ELG8of6BZvXlepgoUG12+GHFc6f4ql/KqlCnsYQ1Q3LYdYh+yWzFTocnf/cUMvnVGxnhwsg4KDl9y8NUg184EAc71+WD63joNX9YBugsgNd45mlqeO0pZ84El1pjewt1xOyLN1LC+r3Ec/npKcRzqRIWPcS7mWFXHzfNr0cVrn9VEB7qTCWGMXdJz1YuvvRLXut548UbOeEFAb7gjTPbwn14rNKhm+ZdPGeEn+icYMdmYDqWUp14w8NjG36QG2asaiivlCVv4PD3qL7uMbIrbiox/JQUd0WqyTkwVgmZrNYbgiE5jHCtO8LqKShzEJQCcYDlh2WDopieUkuuzu5rD32rSPlg//yBwkN30SLfQtyatQ2rnxymN/q/JqIF2BZevYGYffNGSpjYpSLV2QrnfI8etttHwCy3lbm84REZv/AHAEf2B8DrCEUTIbLXnoL22W2iZoT1sTfq+rKLE2xTqV8qlNHtyeFBj/DGVHvKyG4jfqEisdvYZYd/Zwe8tQPe2gFv7YC3dsBbO+CtHfDWlj9EVS2jMJ6xowAAAABJRU5ErkJggg==\"}}");
        integracaoItemRemessaRec.setConteudoRequisicao("{\"sistema\":\"SISPX\",\"nome\":\"REC\",\"descricao\":\"Consulta recorrência\",\"headers\":{\"Nome-cnpj-recebedor\":\"Pix Tester 918\",\"Cnpj-recebedor\":\"00360305000104\",\"convenio\":\"996\"},\"path\":\"/rec/RN00360305202609044478a021a8d\"}");
    }

    @Test
    @DisplayName("Deve processar o conteudo do arquivo de retorno e gerar o arquivo consolidado")
    public void testProcessarConteudoArquivoRetornoSucesso() {
        int tamEsperadoDetalhes = 2;
        itemCobr.setId(101L);
        itemRec.setId(205L);

        beanService = Mockito.spy(new BeanService());
        beanService.setConfigFileCnab("beanio_map_cnab.xml");
        beanService.onStart(null);

        List<ItemRemessa> itens = new ArrayList<>();
        itens.add(itemCobr);
        itens.add(itemRec);

        Map<Remessa, List<ItemRemessa>> mapa = new HashMap<>();
        mapa.put(remessa, itens);

        List<Map<Remessa, List<ItemRemessa>>> retorno = new ArrayList<>();
        retorno.add(mapa);
        ResultadoProcessamentoConsolidadoDTO resultado = ResultadoProcessamentoConsolidadoDTO.builder()
                .remessasComItens(retorno)
                .build();

        Mockito.doReturn(integracaoItemRemessaCobr).when(beanService).localizarItemRemessaMaisRecente(itemCobr);
        Mockito.doReturn(integracaoItemRemessaRec).when(beanService).localizarItemRemessaMaisRecente(itemRec);
        Mockito.doReturn(new ArrayList<>()).when(beanService).localizarOcorrencias(itemCobr);
        Mockito.doReturn(new ArrayList<>()).when(beanService).localizarOcorrencias(itemRec);
        RecordDTO registroCobr = RecordDTO.builder().itemRemessa(itemCobr).build();
        RecordDTO registroRec = RecordDTO.builder().itemRemessa(itemRec).build();
        beanService.processaRetorno(registroCobr, 0L, new HashMap<>());
        beanService.processaRetorno(registroRec, 0L, new HashMap<>());
        resultado.setRegistrosPorItemId(Map.of(itemCobr.getId(), registroCobr, itemRec.getId(), registroRec));
        var cobranca = new ConsultaCobrancaAnaliticoResponseDTO.Cobranca();
        cobranca.setTxid(registroCobr.getResponseFields().get("IDENTIFICADOR DA COBRANÇA"));
        cobranca.setAtualizacao(List.of());
        var consultaCobr = new ConsultaCobrancaAnaliticoResponseDTO();
        consultaCobr.setCobrs(List.of(cobranca));
        var recorrencia = new ConsultaRecorrenciaAnaliticoResponseDTO.Recorrencia();
        recorrencia.setIdRec(registroRec.getResponseFields().get("ID DA RECORRÊNCIA"));
        recorrencia.setAtualizacao(List.of(
                ConsultaRecorrenciaAnaliticoResponseDTO.Atualizacao.builder()
                        .status("APROVADA")
                        .data(java.time.OffsetDateTime.parse("2026-11-03T10:00:00-03:00"))
                        .build()));
        var consultaRec = new ConsultaRecorrenciaAnaliticoResponseDTO();
        consultaRec.setRecs(List.of(recorrencia));
        resultado.setConsultasPorItemId(Map.of(itemCobr.getId(), consultaCobr, itemRec.getId(), consultaRec));
        Mockito.clearInvocations(beanService);
        ProcessarConteudoArquivoRetorno processarConteudoArquivoRetorno = new ProcessarConteudoArquivoRetorno(beanService);

        ConteudoArquivoConsolidadoDTO arquivoConsolidado = Assertions.assertDoesNotThrow(() ->
                processarConteudoArquivoRetorno.processar(
                        resultado,
                        remessa.getConvenio(),
                        dataHora));

        Assertions.assertNotNull(arquivoConsolidado.getCabecalho(), "O arquivo consolidado deve conter o cabeçalho");
        Assertions.assertNotNull(arquivoConsolidado.getRodape(), "O arquivo consolidado deve conter o rodapé");
        Assertions.assertNotNull(arquivoConsolidado.getDetalhes(), "O arquivo consolidado deve conter os detalhes");
        Assertions.assertEquals(tamEsperadoDetalhes, arquivoConsolidado.getDetalhes().size(), "O arquivo consolidado deve conter "+tamEsperadoDetalhes+" linhas: cabeçalho, itens e rodapé");
        Mockito.verify(beanService, Mockito.never()).processaRetorno(
                Mockito.any(RecordDTO.class), Mockito.anyLong(), Mockito.anyMap());
        Mockito.verify(beanService).writerMap(
                itemCobr.getNome(), EnumTipoRegistro.SUCESSO.name(), registroCobr.getResponseFields());
        Mockito.verify(beanService).writerMap(
                itemRec.getNome(), EnumTipoRegistro.SUCESSO.name(), registroRec.getResponseFields());
        Assertions.assertEquals("000001", registroCobr.getResponseFields().get("NÚMERO SEQUENCIAL"));
        Assertions.assertEquals("000002", registroRec.getResponseFields().get("NÚMERO SEQUENCIAL"));
        Assertions.assertEquals("000001",
                arquivoConsolidado.getDetalhes().get(0).getConteudoLinha().substring(744, 750));
        Assertions.assertEquals("000002",
                arquivoConsolidado.getDetalhes().get(1).getConteudoLinha().substring(744, 750));
        Assertions.assertEquals("APROVADA",
                registroRec.getResponseFields().get("STATUS ATUALIZAÇÃO DA RECORRÊNCIA"));
        Assertions.assertEquals("18",
                arquivoConsolidado.getDetalhes().get(1).getConteudoLinha().substring(1, 3));
        Assertions.assertEquals(br.gov.caixa.siacc.pix.enums.EnumStatusAtualizacaoConsolidado.APROVADA,
                arquivoConsolidado.getDetalhes().get(1).getCodigoAtualizacao());

        var detalhesPersistidos = arquivoConsolidado.getDetalhes().stream()
                .map(detalhe -> ItemArquivoConsolidado.builder()
                        .itemRemessa(detalhe.getItemRemessa()).ordem(detalhe.getOrdem())
                        .valor(detalhe.getValor()).conteudoLinha(detalhe.getConteudoLinha()).build())
                .toList();
        BigDecimal total = detalhesPersistidos.stream().map(ItemArquivoConsolidado::getValor)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        var consolidado = ConsolidadoPixAutomatico.builder().id(10L)
                .tipoArquivo(TipoArquivoRemessa.builder().nome("CNAB-750").build())
                .dataHoraGeracao(dataHora).quantidadeItens(2).valorTotal(total).build();

        for (int i = 0; i < detalhesPersistidos.size(); i++) {
            var detalhe = detalhesPersistidos.get(i);
            Assertions.assertEquals(i + 1, detalhe.getOrdem());
            Assertions.assertEquals(750, detalhe.getConteudoLinha().replaceAll("\r$", "").length());
            Assertions.assertEquals(123456L, detalhe.getItemRemessa().getRemessa().getConvenio());
        }
        Assertions.assertEquals(arquivoConsolidado.getConteudoArquivoConsolidado(),
                processarConteudoArquivoRetorno.reconstruir(consolidado, detalhesPersistidos));
    }

    @Test
    @DisplayName("Deve rejeitar consolidado com quantidade inconsistente")
    void deveRejeitarConsolidadoIncompleto() {
        var consolidado = ConsolidadoPixAutomatico.builder().id(10L)
                .tipoArquivo(TipoArquivoRemessa.builder().nome("CNAB-750").build())
                .dataHoraGeracao(dataHora).quantidadeItens(1).valorTotal(BigDecimal.ZERO).build();

        Assertions.assertThrows(SiaccException.class,
                () -> new ProcessarConteudoArquivoRetorno(Mockito.mock(BeanService.class))
                        .reconstruir(consolidado, List.of()));
    }

    @Test
    @DisplayName("Deve rejeitar linhas inválidas, ordem incorreta, total ou convênio inconsistente")
    void deveRejeitarDadosInconsistentes() {
        var primeiro = ItemArquivoConsolidado.builder().ordem(1).itemRemessa(itemCobr)
                .valor(BigDecimal.ONE).conteudoLinha("A".repeat(750)).build();
        var segundo = ItemArquivoConsolidado.builder().ordem(2).itemRemessa(itemRec)
                .valor(BigDecimal.TEN).conteudoLinha("B".repeat(750)).build();
        var consolidado = ConsolidadoPixAutomatico.builder().id(10L)
                .tipoArquivo(TipoArquivoRemessa.builder().nome("CNAB-750").build())
                .dataHoraGeracao(dataHora).quantidadeItens(2).valorTotal(new BigDecimal("11")).build();
        var processador = new ProcessarConteudoArquivoRetorno(Mockito.mock(BeanService.class));

        Assertions.assertThrows(SiaccException.class, () -> processador.reconstruir(consolidado, List.of(segundo, primeiro)));
        primeiro.setConteudoLinha("linha incompleta");
        Assertions.assertThrows(SiaccException.class, () -> processador.reconstruir(consolidado, List.of(primeiro, segundo)));
        primeiro.setConteudoLinha("A".repeat(750));
        consolidado.setValorTotal(BigDecimal.ZERO);
        Assertions.assertThrows(SiaccException.class, () -> processador.reconstruir(consolidado, List.of(primeiro, segundo)));
        consolidado.setValorTotal(new BigDecimal("11"));
        segundo.setItemRemessa(ItemRemessa.builder().remessa(Remessa.builder().convenio(999L).build()).build());
        Assertions.assertThrows(SiaccException.class, () -> processador.reconstruir(consolidado, List.of(primeiro, segundo)));
        consolidado.setTipoArquivo(TipoArquivoRemessa.builder().nome("CNAB-150").build());
        Assertions.assertThrows(SiaccException.class, () -> processador.reconstruir(consolidado, List.of(primeiro, segundo)));
    }

    @Test
    @DisplayName("Deve falhar explicitamente quando o item não possui registro preparado")
    void deveRejeitarRegistroAusente() {
        BeanService bean = Mockito.mock(BeanService.class);
        var resultado = ResultadoProcessamentoConsolidadoDTO.builder()
                .remessasComItens(List.of(Map.of(remessa, List.of(itemCobr)))).build();

        Assertions.assertThrows(SiaccException.class, () ->
                new ProcessarConteudoArquivoRetorno(bean).processar(resultado, remessa.getConvenio(), dataHora));
        Mockito.verifyNoInteractions(bean);
    }

    @Test
    @DisplayName("Deve falhar explicitamente quando os campos preparados estão ausentes ou vazios")
    void deveRejeitarCamposAusentes() {
        BeanService bean = Mockito.mock(BeanService.class);
        RecordDTO registro = RecordDTO.builder().itemRemessa(itemCobr).build();
        var resultado = ResultadoProcessamentoConsolidadoDTO.builder()
                .remessasComItens(List.of(Map.of(remessa, List.of(itemCobr))))
                .registrosPorItemId(Map.of(itemCobr.getId(), registro)).build();
        var processador = new ProcessarConteudoArquivoRetorno(bean);

        Assertions.assertThrows(SiaccException.class,
                () -> processador.processar(resultado, remessa.getConvenio(), dataHora));
        registro.setResponseFields(Map.of());
        Assertions.assertThrows(SiaccException.class,
                () -> processador.processar(resultado, remessa.getConvenio(), dataHora));
        Mockito.verifyNoInteractions(bean);
    }

    @Test
    @DisplayName("Deve rejeitar linha vazia gerada a partir dos campos preparados")
    void deveRejeitarLinhaVazia() {
        BeanService bean = Mockito.mock(BeanService.class);
        RecordDTO registro = RecordDTO.builder().itemRemessa(itemCobr)
                .responseFields(new HashMap<>(Map.of("VALOR", "12.00",
                        "IDENTIFICADOR DA COBRANÇA", "cobranca-teste"))).build();
        var cobranca = new ConsultaCobrancaAnaliticoResponseDTO.Cobranca();
        cobranca.setTxid("cobranca-teste");
        cobranca.setAtualizacao(List.of());
        var consulta = new ConsultaCobrancaAnaliticoResponseDTO();
        consulta.setCobrs(List.of(cobranca));
        var resultado = ResultadoProcessamentoConsolidadoDTO.builder()
                .remessasComItens(List.of(Map.of(remessa, List.of(itemCobr))))
                .consultasPorItemId(Map.of(itemCobr.getId(), consulta))
                .registrosPorItemId(Map.of(itemCobr.getId(), registro)).build();
        Mockito.when(bean.writerMap(itemCobr.getNome(), EnumTipoRegistro.SUCESSO.name(),
                registro.getResponseFields())).thenReturn("linha");
        Mockito.when(bean.processaOffset("linha")).thenReturn(List.of());

        Assertions.assertThrows(SiaccException.class, () ->
                new ProcessarConteudoArquivoRetorno(bean).processar(resultado, remessa.getConvenio(), dataHora));
        Mockito.verify(bean, Mockito.never()).processaRetorno(
                Mockito.any(RecordDTO.class), Mockito.anyLong(), Mockito.anyMap());
    }

}
