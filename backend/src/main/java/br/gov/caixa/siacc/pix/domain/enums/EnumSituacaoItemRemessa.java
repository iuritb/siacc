package br.gov.caixa.siacc.pix.domain.enums;

import br.gov.caixa.siacc.pix.suporte.db.Generated;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonValue;
import lombok.Getter;

@Getter
@JsonFormat(shape = JsonFormat.Shape.STRING)
@Generated
public enum EnumSituacaoItemRemessa {
    PENDENTE(1),
    ENVIANDO(2),
    SUCESSO(3),
    ERRO(4),
    AUXILIAR(5),
    INVALIDO(6),
    IGNORADO(7),
    DEPENDENTE(8);

    private final Integer id;

    @JsonValue
    public Integer getValue() {
        return id;
    }

    EnumSituacaoItemRemessa(Integer id) {
        this.id = id;
    }

    public static EnumSituacaoItemRemessa fromValue(Integer id) {
        for (EnumSituacaoItemRemessa tipo : EnumSituacaoItemRemessa.values()) {
            if (tipo.getId().equals(id)) {
                return tipo;
            }
        }
        return null;
    }
}
