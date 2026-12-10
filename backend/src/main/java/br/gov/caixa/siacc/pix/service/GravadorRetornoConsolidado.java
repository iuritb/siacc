package br.gov.caixa.siacc.pix.service;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.Writer;
import java.util.List;
import java.util.Map;

import lombok.extern.slf4j.Slf4j;

import br.gov.caixa.siacc.pix.dto.ResultadoProcessamentoConsolidadoDTO;
import br.gov.caixa.siacc.pix.suporte.db.entity.TipoArquivoRemessa;
import br.gov.caixa.siacc.pix.suporte.exception.SiaccException;

@ApplicationScoped
@Slf4j
public class GravadorRetornoConsolidado {

    private final ControleService controleService;

    static final String MSG_FALHA_GRAVACAO = "Falha ao gerar arquivo de retorno {}";

    @Inject
    public GravadorRetornoConsolidado(ControleService controleService) {
        this.controleService = controleService;
    }

    public Map<Long, ResultadoProcessamentoConsolidadoDTO> gravarRetornos(
            Map<Long, ResultadoProcessamentoConsolidadoDTO> processamento,
            String caminhoRetorno,
            TipoArquivoRemessa tipoArquivo) {
        for (Map.Entry<Long, ResultadoProcessamentoConsolidadoDTO> entrada : processamento.entrySet()) {
            Long numeroConvenio = entrada.getKey();
            Long sequencial = controleService.geradorSequencialConsolidado(
                    caminhoRetorno, tipoArquivo, numeroConvenio);
            String nomeArquivo = controleService.geradorArquivoRetorno(sequencial, tipoArquivo, numeroConvenio);
            List<String> registros = entrada.getValue().getConteudoArquivoConsolidadoPorConvenio()
                    .get(numeroConvenio).getConteudoArquivoConsolidado();
            gravarArquivo(caminhoRetorno, nomeArquivo, registros);

            ResultadoProcessamentoConsolidadoDTO resultado = entrada.getValue();
            resultado.setCaminhoRetorno(caminhoRetorno);
            resultado.setTipoArquivo(tipoArquivo);
            resultado.setSequencialRetorno(sequencial);
            resultado.setNomeArquivoRetorno(nomeArquivo);
        }

        return processamento;
    }

    private void gravarArquivo(String caminhoRetorno, String nomeArquivo, List<String> registros) {
        File arquivo = new File(caminhoRetorno, nomeArquivo);
        if (arquivo.exists()) {
            log.warn("[CONSOLIDADO] Sobrescrevendo arquivo de retorno: {}", nomeArquivo);
        }

        log.info("[CONSOLIDADO] Gravando arquivo de retorno: {}", nomeArquivo);
        try (Writer writer = new FileWriter(arquivo)) {
            for (String registro : registros) {
                writer.write(registro + "\n");
            }
        } catch (IOException e) {
            throw SiaccException.builder().mensagem(MSG_FALHA_GRAVACAO, nomeArquivo).exception(e).build();
        }
    }
}
