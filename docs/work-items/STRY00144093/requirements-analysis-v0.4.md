# A1 v0.4 — proposta para aprovação
Fontes: user-story.md, consolidado-dependencia.md, respostas do desenvolvedor da revisão A1 v0.3, código/testes backend lotes 1–3. Escopo: scope-contract-first.md. A1 v0.3 foi reconhecida pelo Copilot, mas registro não gravado; mudança de escopo exige nova aprovação.

| ID | Requisito | Situação pré-implementação |
|---|---|---|
| CA01 | Matriz, download CNAB 750 e 150 quando processados | Parcial no backend; D02/D03; não homologado |
| CA02 | Nome, Tipo, Situação, Data e Hora processamento | DTO contém campos; serialização pendente |
| REQ-01 | Lista anterior ao card: Tipo de Remessa, Arquivo, Convênio, Sequencial, Data/hora situação | D01/D04; demais campos disponíveis |
| REQ-02 | Título Retorno Consolidado | Pendente implementação |
| REQ-03 | Usuário Matriz | ACC_MATRIZ confirmado estaticamente |
| DEC-01 | Tabs na tela existente, data inicial hoje, consulta por data | Preservado; A2 investiga |
| DEC-02 | Card após seleção de linha, download na coluna Arquivo | Preservado; confirmar interação link/linha |
| DEP-01 | Geração consolidado conforme HU dependente | D03/D05; fora do frontend |

Questões: tipo de remessa, data situação ausente, disponibilidade/feedback 150, relação CA01 com ação na lista, reset de seleção, consulta inicial automática ou não, formatação/fuso, estados e persistência entre tabs. Filtros extras Figma não aprovados. A2 verifica padrões; A3 decide propostas técnicas; lacunas negociais exigem resposta. URL, JSON real, CORS, mapper, branch/commit pendentes. A1 v0.4 aguarda aprovação explícita.
