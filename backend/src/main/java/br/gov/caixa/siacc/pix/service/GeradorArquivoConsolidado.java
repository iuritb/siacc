package br.gov.caixa.siacc.pix.service;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

import java.time.LocalDateTime;
import java.util.Map;

import lombok.extern.slf4j.Slf4j;

import br.gov.caixa.siacc.pix.dto.ResultadoProcessamentoConsolidadoDTO;
import br.gov.caixa.siacc.pix.suporte.client.dto.ResponsavelDTO;
import br.gov.caixa.siacc.pix.suporte.db.entity.ConsolidadoPixAutomatico;
import br.gov.caixa.siacc.pix.suporte.db.entity.TipoArquivoRemessa;
import br.gov.caixa.siacc.pix.suporte.enums.EnumTipoOperacao;
import br.gov.caixa.siacc.pix.suporte.service.AuditoriaService;

@Slf4j
@ApplicationScoped
public class GeradorArquivoConsolidado {

    private final ArquivoService arquivoService;
    private final ValidacaoProcessoConsolidado validacaoProcessoConsolidado;
    private final GravadorRetornoConsolidado gravadorRetorno;
    private final GravadorControleScriptConsolidado gravadorControleScript;
    private final RepositorioConsolidadoService persistencia;
    private final AuditoriaService auditoriaService;

    private static final ResponsavelDTO USUARIO_BATCH = ResponsavelDTO.getUnattended();
    static final String MSG_PROCESSAMENTO_CONCLUIDO = "Processamento de consolidado concluído. Convênio: {}, Consolidado: {}";

    @Inject
    public GeradorArquivoConsolidado(
            ArquivoService arquivoService,
            ValidacaoProcessoConsolidado validacaoProcessoConsolidado,
            GravadorRetornoConsolidado gravadorRetorno,
            GravadorControleScriptConsolidado gravadorControleScript,
            RepositorioConsolidadoService persistencia,
            AuditoriaService auditoriaService) {
        this.arquivoService = arquivoService;
        this.validacaoProcessoConsolidado = validacaoProcessoConsolidado;
        this.gravadorRetorno = gravadorRetorno;
        this.gravadorControleScript = gravadorControleScript;
        this.persistencia = persistencia;
        this.auditoriaService = auditoriaService;
    }

    public Map<Long, ResultadoProcessamentoConsolidadoDTO> gravarArquivoConsolidado(
            Map<Long, ResultadoProcessamentoConsolidadoDTO> processamento,
            LocalDateTime dataAtual) {
        log.info("[CONSOLIDADO] Gravando arquivos. Quantidade de convênios: {}", processamento.size());

        String caminhoRetorno = arquivoService.getCaminhoRetorno750();
        String caminhoCopiado = arquivoService.getCaminhoCopiado750();
        validacaoProcessoConsolidado.validarDiretorio(caminhoRetorno);
        TipoArquivoRemessa tipoArquivo = TipoArquivoRemessa.CNAB_750;
        Map<Long, ResultadoProcessamentoConsolidadoDTO> resultados = gravadorRetorno.gravarRetornos(
                processamento, caminhoRetorno, tipoArquivo);
        resultados = gravadorControleScript.gravarControleEScript(
                resultados, caminhoRetorno, caminhoCopiado, tipoArquivo);
        Map<Long, ConsolidadoPixAutomatico> consolidados = persistencia.persistir(resultados, dataAtual);
        for (Map.Entry<Long, ConsolidadoPixAutomatico> entrada : consolidados.entrySet()) {
            auditoriaService.trilhaAuditoria(EnumTipoOperacao.PROCESSAMENTO, USUARIO_BATCH,
                    MSG_PROCESSAMENTO_CONCLUIDO, entrada.getKey(), entrada.getValue());
        }

        return resultados;
    }
}
