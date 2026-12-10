package br.gov.caixa.siacc.pix.service;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import br.gov.caixa.siacc.pix.dto.ConsultaCobrancaAnaliticoResponseDTO;
import br.gov.caixa.siacc.pix.dto.ConsultaRecorrenciaAnaliticoResponseDTO;
import br.gov.caixa.siacc.pix.dto.IConsultaAnaliticoResponseDTO;
import br.gov.caixa.siacc.pix.dto.RecordDTO;
import br.gov.caixa.siacc.pix.dto.ResultadoProcessamentoConsolidadoDTO;
import br.gov.caixa.siacc.pix.suporte.db.entity.ItemRemessa;
import br.gov.caixa.siacc.pix.suporte.db.entity.Remessa;
import br.gov.caixa.siacc.pix.suporte.exception.SiaccException;

@ApplicationScoped
public class PrapararRetornoProcessamentoConsolidado {

    private final BeanService beanService;

    static final String MSG_REGISTRO_SEM_ITEM = "Registro de retorno sem item identificado";
    static final String MSG_REGISTRO_SEM_CAMPOS = "Registro de retorno sem campos de resposta";
    static final String MSG_CONSULTA_INVALIDA = "Consulta analítica sem item identificado ou sem resposta";

    @Inject
    public PrapararRetornoProcessamentoConsolidado(BeanService beanService) {
        this.beanService = beanService;
    }

    public void prepararRegistros(
            List<ItemRemessa> itens,
            Map<ItemRemessa, IConsultaAnaliticoResponseDTO> consultas,
            Map<Long, RecordDTO> registrosPorItemId) {
        for (ItemRemessa item : itens) {
            if (!temRetornoAnalitico(consultas.get(item))) {
                continue;
            }
            if (item.getId() == null) {
                throw SiaccException.builder().mensagem(MSG_REGISTRO_SEM_ITEM).build();
            }
            if (!registrosPorItemId.containsKey(item.getId())) {
                RecordDTO registro = RecordDTO.builder().itemRemessa(item).build();
                beanService.processaRetorno(registro, 0L, new HashMap<>());
                if (registro.getResponseFields() == null) {
                    throw SiaccException.builder().mensagem(MSG_REGISTRO_SEM_CAMPOS).build();
                }
                registrosPorItemId.put(item.getId(), registro);
            }
        }
    }

    private boolean temRetornoAnalitico(IConsultaAnaliticoResponseDTO consulta) {
        if (consulta instanceof ConsultaCobrancaAnaliticoResponseDTO cobranca) {
            return cobranca.getCobrs() != null && !cobranca.getCobrs().isEmpty();
        }
        if (consulta instanceof ConsultaRecorrenciaAnaliticoResponseDTO recorrencia) {
            return recorrencia.getRecs() != null && !recorrencia.getRecs().isEmpty();
        }
        return false;
    }

    public ResultadoProcessamentoConsolidadoDTO criarResultado(
            List<Map<Remessa, List<ItemRemessa>>> remessasComItens,
            Map<ItemRemessa, IConsultaAnaliticoResponseDTO> consultasPorItem,
            Map<Long, RecordDTO> registrosPorItemId) {
        Map<Long, IConsultaAnaliticoResponseDTO> consultasPorItemId = new LinkedHashMap<>();
        Set<Long> itensMantidos = remessasComItens.stream()
                .flatMap(grupo -> grupo.values().stream())
                .flatMap(Collection::stream)
                .map(ItemRemessa::getId)
                .collect(Collectors.toSet());

        for (Map.Entry<ItemRemessa, IConsultaAnaliticoResponseDTO> entrada : consultasPorItem.entrySet()) {
            Long itemId = entrada.getKey().getId();
            if (!itensMantidos.contains(itemId)) {
                continue;
            }
            if (itemId == null || entrada.getValue() == null) {
                throw SiaccException.builder().mensagem(MSG_CONSULTA_INVALIDA).build();
            }
            consultasPorItemId.put(itemId, entrada.getValue());
        }

        return ResultadoProcessamentoConsolidadoDTO.builder()
                .remessasComItens(remessasComItens)
                .consultasPorItemId(consultasPorItemId)
                .registrosPorItemId(registrosPorItemId)
                .build();
    }
}
