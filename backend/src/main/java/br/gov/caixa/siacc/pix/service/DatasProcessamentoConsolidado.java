package br.gov.caixa.siacc.pix.service;

import jakarta.enterprise.context.ApplicationScoped;

import java.time.LocalDateTime;

@ApplicationScoped
public class DatasProcessamentoConsolidado {

    public LocalDateTime obterDataAtual() {
        return LocalDateTime.now();
    }

    public LocalDateTime calcularDataFinalPesquisa(LocalDateTime dataReferencia) {
        return dataReferencia.toLocalDate().atTime(23, 59, 59);
    }
}
