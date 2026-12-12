package br.gov.caixa.siacc.pix.domain.enums;

import br.gov.caixa.siacc.pix.suporte.db.Generated;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonValue;
import lombok.Getter;

@Getter
@JsonFormat(shape = JsonFormat.Shape.STRING)
@Generated
public enum EnumSituacaoRemessa {
    INCLUIDO(1),
    INVALIDO(2),
    PROCESSANDO(3),
    PENDENTE(4),
    PROCESSADO(5),
    RETORNANDO(6),
    RETORNADO(7),
    CANCELAR(8),
    CANCELANDO(9),
    CANCELADO(10),
    CANCELADOPARC(11),
    ERRO(12);

    private final Integer id;

    @JsonValue
    public Integer getValue() {
        return id;
    }

    EnumSituacaoRemessa(Integer id) {
        this.id = id;
    }

    public static EnumSituacaoRemessa fromValue(Integer id) {
        for (EnumSituacaoRemessa tipo : EnumSituacaoRemessa.values()) {
            if (tipo.getId().equals(id)) {
                return tipo;
            }
        }
        return null;
    }
}
