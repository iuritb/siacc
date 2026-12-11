package br.gov.caixa.siacc.pix.dto;

import br.gov.caixa.siacc.pix.suporte.db.entity.ItemRemessa;
import br.gov.caixa.siacc.pix.suporte.db.entity.Remessa;
import br.gov.caixa.siacc.pix.suporte.db.entity.TipoArquivoRemessa;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ResultadoProcessamentoConsolidadoDTO {
    private String caminhoRetorno;
    private String caminhoCopiado;
    private TipoArquivoRemessa tipoArquivo;
    private Long sequencialRetorno;
    private String nomeArquivoRetorno;
    private Long sequencialControle;
    private String nomeArquivoControle;
    private String nomeArquivoScript;
    private String nomeArquivoResultadoScript;
    private Long idConsolidado;

    @Builder.Default
    private List<Map<Remessa, List<ItemRemessa>>> remessasComItens = new ArrayList<>();
    @Builder.Default
    private Map<Long, IConsultaAnaliticoResponseDTO> consultasPorItemId = new HashMap<>();
    @Builder.Default
    private Map<Long, RecordDTO> registrosPorItemId = new HashMap<>();
    @Builder.Default
    private Map<Long, ConteudoArquivoConsolidadoDTO> conteudoArquivoConsolidadoPorConvenio = new HashMap<>();
}
