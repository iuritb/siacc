package br.gov.caixa.siacc.pix.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ConteudoArquivoConsolidadoDTO {
    @Builder.Default
    private String cabecalho = null;
    @Builder.Default
    private List<DetalheArquivoConsolidadoDTO> detalhes = null;
    @Builder.Default
    private String rodape = null;

    public List<String> getConteudoArquivoConsolidado() {
        List<String> conteudo = new ArrayList<>();

        if (cabecalho != null) {
            conteudo.add(cabecalho);
        }

        if (detalhes != null) {
            detalhes.stream()
                    .filter(detalhe -> detalhe != null && detalhe.getConteudoLinha() != null)
                    .map(DetalheArquivoConsolidadoDTO::getConteudoLinha)
                    .forEach(conteudo::add);
        }

        if (rodape != null) {
            conteudo.add(rodape);
        }

        return conteudo;
    }
}
