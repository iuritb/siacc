package br.gov.caixa.siacc.pix.service;

import br.gov.caixa.siacc.pix.dto.ResultadoProcessamentoConsolidadoDTO;
import io.quarkus.runtime.StartupEvent;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.event.Observes;
import jakarta.inject.Inject;
import lombok.extern.slf4j.Slf4j;

import java.time.LocalDateTime;
import java.util.*;

@Slf4j
@ApplicationScoped
public class GeradorRelatorioRemessaConsolidadoService {

    private final ProcessarItemRemessaConsolidadoService processarItemRemessaConsolidadoService;
    private final GeradorArquivoConsolidado geradorArquivoConsolidado;
    private final ValidacaoProcessoConsolidado validacaoProcessoConsolidado;
    private final ConveniosElegiveisConsolidadoService conveniosElegiveisConsolidadoService;
    private final DatasProcessamentoConsolidado datasProcessamentoConsolidado;

    @Inject
    public GeradorRelatorioRemessaConsolidadoService(
            ProcessarItemRemessaConsolidadoService processarItemRemessaConsolidadoService,
            GeradorArquivoConsolidado geradorArquivoConsolidado,
            ValidacaoProcessoConsolidado validacaoProcessoConsolidado,
            ConveniosElegiveisConsolidadoService conveniosElegiveisConsolidadoService,
            DatasProcessamentoConsolidado datasProcessamentoConsolidado){
        this.processarItemRemessaConsolidadoService = processarItemRemessaConsolidadoService;
        this.geradorArquivoConsolidado = geradorArquivoConsolidado;
        this.validacaoProcessoConsolidado = validacaoProcessoConsolidado;
        this.conveniosElegiveisConsolidadoService = conveniosElegiveisConsolidadoService;
        this.datasProcessamentoConsolidado = datasProcessamentoConsolidado;
    }

    void onStart(@Observes StartupEvent ev) {
        log.info("onStart()");
        validacaoProcessoConsolidado.validarCaminhos750();
    }

    public void executar(){
        log.info("executar()");
        LocalDateTime dataAtual = datasProcessamentoConsolidado.obterDataAtual();
        LocalDateTime dataFinalPesquisa = datasProcessamentoConsolidado.calcularDataFinalPesquisa(dataAtual);

        List<Long> conveniosElegiveis = conveniosElegiveisConsolidadoService.buscarConveniosElegiveis(dataAtual);
        Map<Long, ResultadoProcessamentoConsolidadoDTO> processamento = processarItemRemessaConsolidadoService.processar(
                conveniosElegiveis, dataAtual, dataFinalPesquisa);
        geradorArquivoConsolidado.gravarArquivoConsolidado(processamento, dataAtual);
        log.info("executar():fim");
    }
}
