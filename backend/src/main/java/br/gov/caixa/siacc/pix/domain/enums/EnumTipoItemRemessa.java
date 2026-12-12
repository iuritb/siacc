package br.gov.caixa.siacc.pix.domain.enums;

import br.gov.caixa.siacc.pix.suporte.db.Generated;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonValue;
import lombok.Getter;

@Getter
@JsonFormat(shape = JsonFormat.Shape.STRING)
@Generated
public enum EnumTipoItemRemessa {
    HEADER(0),
    REC(1),
    SOLICREC(2),
    COBR(3),
    COB(4),
    COBV(5),
    PAYLOADLOCATION(6),
    PAYLOADLOCREC(7),
    WEBHOOK(8),
    WEBHOOKREC(9),
    WEBHOOKCOBR(10),
    FOOTER(99);

    private final Integer id;

    @JsonValue
    public Integer getValue() {
        return id;
    }

    EnumTipoItemRemessa(Integer id) {
        this.id = id;
    }
    
    public static EnumTipoItemRemessa fromName(String name) {
        for (EnumTipoItemRemessa tipo : EnumTipoItemRemessa.values()) {
            if (tipo.name().equals(name)) {
                return tipo;
            }
        }
        return null;
    }

    public static EnumTipoItemRemessa fromValue(Integer id) {
        for (EnumTipoItemRemessa tipo : EnumTipoItemRemessa.values()) {
            if (tipo.getId().equals(id)) {
                return tipo;
            }
        }
        return null;
    }
}
