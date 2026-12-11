package br.gov.caixa.siacc.pix.dto;

import br.gov.caixa.siacc.pix.enums.EnumStatusAtualizacaoConsolidado;
import br.gov.caixa.siacc.pix.suporte.db.entity.ItemRemessa;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class DetalheArquivoConsolidadoDTO {
    private ItemRemessa itemRemessa;;
    private int ordem;
    private BigDecimal valor;
    private String conteudoLinha;
    private EnumStatusAtualizacaoConsolidado codigoAtualizacao;
}
