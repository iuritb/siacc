# A1 v0.4 — Análise consolidada aprovada

**Estado:** APROVADA.

**Aprovação:** registrada em `approvals.md`, em 15/12/2026.

**Escopo técnico aprovado e vigente:** Contract-First. Esta aprovação não autoriza A2, A3, implementação ou validação real.

## Fontes e versões

- `user-story.md`: descrição vigente atualizada em 23/10/2026.
- `consolidado-dependencia.md`: dependência negocial da geração diária.
- `requirements-analysis.md`: análise Mock-First aprovada como A1 v0.3 em 19/11/2026.
- `scope-mock-first.md`: escopo histórico da A1 v0.3.
- `scope-contract-first.md`: proposta técnica consolidada desta revisão.
- `backend-contract.md`: contrato identificado estaticamente; nenhum HTTP executado.
- `backend-investigation.md`, `backend-divergences.md` e `integration-test-plan.md`: evidências e pendências estáticas.
- `figma-reference.png`: referência visual exclusiva.

## Objetivo

Analisar a inclusão dos consolidados na tela existente de Relatório de Remessas, com consulta por data, tabela de resultados, seleção de registro, card de retorno e download de arquivo. O escopo Contract-First exige implementar HTTP real em fases futuras, fundamentado no contrato identificado estaticamente, com mocks temporários isolados para desenvolvimento e testes.

## Atores e decisão de acesso

- Usuário Matriz.
- O acesso deverá respeitar `ACC_MATRIZ` e o mecanismo existente no frontend.
- Detalhes do mecanismo deverão ser investigados em A2.

## Decisões confirmadas DF-01 a DF-08

| ID | Decisão |
|---|---|
| DF-01 | Adotar Contract-First em substituição ao Mock-First exclusivamente. HTTP real a partir da implementação autorizada; mocks temporários compatíveis, isolados e jamais usados em produção ou como fallback silencioso. |
| DF-02 | Preservar a coluna Data/hora situação. Enquanto o backend fornecer `LocalTime`, apresentar somente a hora recebida, sem completar data artificialmente. D01 permanece pendência do backend. |
| DF-03 | Preparar o frontend para CNAB-750 e CNAB-150 pelo mesmo endpoint de download. Simular sucesso e falha para ambos sem declarar suporte real. D02/D03 impedem aceitação integral do CA01. |
| DF-04 | Preservar Tipo de Remessa. Como não há correspondência confirmada, indicar temporariamente informação indisponível usando o padrão SIACC a investigar em A2. Não usar `tipoArquivo` como equivalente nem criar campos fictícios. |
| DF-05 | Lista vazia preserva a tabela, apresenta estado vazio e mantém o card oculto. |
| DF-06 | Nova consulta limpa seleção e card. Alterar somente a data não limpa resultados anteriores. A implementação deverá evitar respostas assíncronas obsoletas. |
| DF-07 | Reutilizar padrões existentes de download, loading, notificações e erros. Diferenciar início do download da confirmação de salvamento pelo usuário. |
| DF-08 | Exibir o valor efetivamente retornado em Situação. Não criar equivalência entre `RETORNADO` e `DISPONÍVEL`. |

## Decisões anteriores preservadas

- Funcionalidade na tela existente de Relatório de Remessas.
- Separação por abas Remessas e Consolidados.
- Data inicial igual ao dia atual; não executar consulta automaticamente sem aprovação posterior.
- Consulta dos consolidados da data consultada.
- Campos da tabela da HU.
- Download na coluna Arquivo.
- Card Retorno Consolidado oculto até a seleção.
- Campos do card definidos pela HU.
- Arquitetura orientada a features.
- Figma exclusivamente como referência visual.

## Contrato identificado estaticamente

| Operação | Evidência | Dados conhecidos | Limitações |
|---|---|---|---|
| `GET /consulta/consolidado/{data}` | RemessaResource/consulta | `LocalDate`, formato `yyyy-MM-dd`, JSON 200 vazio permitido, 400, 403 | Base URL, serialização, CORS e exceções reais pendentes |
| `GET /consulta/consolidado/{id}/download` | RemessaResource/download | `Long`, conteúdo octet-stream, filename/attachment esperado | Blob, headers, 404, CORS e salvamento pelo navegador pendentes |
| Perfil | TokenClient | `ACC_MATRIZ` extraído de realm roles | Evidência ponta a ponta não validada |

Os campos efetivos são: `id`, `nomeArquivo`, `tipoArquivo`, `situacao`, `dataHoraProcessamento`, `dataHoraSituacao`, `convenio` e `sequencial`. A nulabilidade e a serialização HTTP ainda precisam ser validadas.

## Matriz de rastreabilidade final

| ID | Descrição | Fonte | Decisões | Contrato correspondente | Compatibilidade | Limitações conhecidas | Comportamento frontend autorizado | Validação |
|---|---|---|---|---|---|---|---|---|
| CA01 | Disponibilizar CNAB-750 e CNAB-150 ao usuário Matriz | HU/CA01 | DF-03, DF-07 | Download por `id` | Estrutural parcial; semântica 150 não comprovada | D02/D03; backend não disponível | Preparar ambos; testar sucesso/falha simulados; não bloquear artificialmente | Mock em A4/A5; real em A6; aceitação integral pendente |
| CA02 | Exibir Nome, Tipo, Situação, Data e Hora do processamento | HU/CA02 | DF-08 | Campos do DTO | Estrutural compatível | Datas/nulabilidade/ISO pendentes | Exibir dados recebidos sem calcular | Mock em A4/A5; serialização e rede em A6 |
| REQ-01 | Tabela antes do card com os cinco campos da HU | Descrição da HU | DF-02, DF-04, DF-05 | Consulta por data e campos DTO | Parcial: dataHoraSituacao e tipo remessa divergem | D01/D04 | Exibir hora recebida e indicação temporária para Tipo de Remessa | Mock em A4/A5; real em A6 |
| REQ-02 | Título `Retorno Consolidado` | Descrição da HU | Preservadas da A1 v0.3 | Nenhum campo específico | Compatível | Nenhuma estrutural | Card com título aprovado | Visual A5 |
| REQ-03 | Restringir o acesso ao perfil Matriz | HU | DF-01 | `ACC_MATRIZ` confirmado estaticamente | Estrutural compatível | Mecanismo frontend não investigado | Reutilizar padrão existente | Padrão A2; HTTP A6 |
| DEC-01 | Tela existente com abas Remessas/Consolidados | A1 v0.3 | Decisão anterior preservada | Sem contrato específico | Compatível | Estrutura visual/estado a investigar | Separar abas | A2/A5 |
| DEC-02 | Data inicial hoje e consulta pela data selecionada | A1 v0.3 | DF-06 | `{data}` `yyyy-MM-dd` | Compatível estruturalmente | Consulta inicial automática não aprovada | Inicializar hoje sem consultar automaticamente | A2/A5/A6 |
| DEC-03 | Datas/horas vêm da fonte | A1 v0.3 | DF-02 | `dataHoraProcessamento`, `dataHoraSituacao` | Parcial | D01 e serialização pendentes | Não calcular datas; mostrar somente hora em situação | A4/A5/A6 |
| DEC-04 | Card oculto até seleção | A1 v0.3 | DF-05, DF-06 | Registro da resposta da consulta | Compatível | Sem endpoint separado; estado ao trocar data autorizado | Ocultar inicialmente e após nova consulta; mostrar selecionado | A4/A5 |
| DEC-05 | Download na coluna Arquivo | A1 v0.3 | DF-03, DF-07 | `{id}/download` | Estrutural compatível | Conteúdo real e feedback pendentes | Iniciar download pelo padrão SIACC | Mock A4/A5; rede e arquivo em A6 |
| DEC-06 | Funcionalidade por arquitetura de features | A1 v0.3 | DF-01 | Consulta e gateway HTTP | Compatível | Padrões locais ainda não investigados | Organizar dentro da arquitetura existente | A2/A3 |
| DEC-07 | Figma sem requisitos adicionais | A1 v0.3 | Todas | Sem contrato | N/A | Nenhum elemento visual promove requisito por si só | Não criar campos ou ações extras | A5 |

## Estados documentados

Os itens acima estão: **requisitos identificados** e **decisões funcionais confirmadas**. Contratos identificados estão registrados apenas estaticamente. Nenhum item está implementado nesta etapa. Nenhum requisito foi validado integralmente por mocks ou backend real. Nenhuma aceitação integral foi atribuída.

## Adequações complementares UI-01 a UI-05

As seguintes adequações foram formalmente autorizadas pela atividade 38.1 e complementam o escopo vigente
sem substituir decisões anteriores que não foram expressamente substituídas.

| ID | Requisito complementar |
|---|---|
| UI-01 | Um único formulário de consulta por data no canto superior direito; a data compartilhada controla Remessas e Consolidados, sem consultas duplicadas ou não autorizadas. Esta decisão substitui datas independentes. |
| UI-02 | Tabela de Consolidados com as cinco colunas aprovadas, padrão visual de Remessas, largura responsiva, nomes extensos tratados e datas/horas formatadas sem frações. |
| UI-03 | Paginação local com 10 registros inicialmente e opções de 10, 25 e 50, sem novas requisições HTTP ao navegar. |
| UI-04 | Seleção pelo ID, destaque da linha inteira, persistência durante a paginação, limpeza em nova consulta e card atualizado sem seleção automática. |
| UI-05 | Rolagem suave até o card somente após seleção explícita e renderização no DOM, respeitando movimento reduzido e sem rolagem em download ou paginação. |

Os dados indisponíveis permanecem tratados por indicação visual; não são criados sequencial, data ou equivalência
semântica pelo frontend.

## Questões funcionais pendentes

Não há decisões funcionais pendentes já cobertas pelas respostas DF-01 a DF-08. Eventuais elementos visuais do padrão SIACC permanecem questões técnicas reservadas a A2.

## Gate A1

A análise consolidada está pronta para avaliação, com escopo Contract-First proposto e pendências externas explicitamente registradas. Ela não constitui aprovação automática nem implementação.
