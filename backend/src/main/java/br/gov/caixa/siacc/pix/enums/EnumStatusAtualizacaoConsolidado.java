package br.gov.caixa.siacc.pix.enums;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import lombok.Getter;

public enum EnumStatusAtualizacaoConsolidado {
    CRIADA("CRIADA", 11, 27),
    REJEITADA("REJEITADA", 12, 28),
    APROVADA("APROVADA", 18, null),
    CANCELADA("CANCELADA", 21, 31),
    EXPIRADA("EXPIRADA", 26, 33),
    ATIVA("ATIVA", null, 29);

    private final String nome;
    @Getter
    private final Integer codigoRec;
    @Getter
    private final Integer codigoCobr;

    EnumStatusAtualizacaoConsolidado(String nome, Integer codigoRec, Integer codigoCobr) {
        this.nome = nome;
        this.codigoRec = codigoRec;
        this.codigoCobr = codigoCobr;
    }

    @JsonValue
    public String getNome() {
        return nome;
    }

    @JsonCreator
    public static EnumStatusAtualizacaoConsolidado get(String nome) {
        for (EnumStatusAtualizacaoConsolidado status : values()) {
            if (status.getNome().equalsIgnoreCase(nome)) {
                return status;
            }
        }
        throw new IllegalArgumentException("Tipo não reconhecido: " + nome);
    }
}
