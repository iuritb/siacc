package br.gov.caixa.siacc.pix.dto;

import java.time.LocalDateTime;
import java.time.LocalTime;

public record ConsolidadoConsultaDTO(
        Long id,
        String nomeArquivo,
        String tipoArquivo,
        String situacao,
        LocalDateTime dataHoraProcessamento,
        LocalTime dataHoraSituacao,
        Long convenio,
        Integer sequencial) {
}
