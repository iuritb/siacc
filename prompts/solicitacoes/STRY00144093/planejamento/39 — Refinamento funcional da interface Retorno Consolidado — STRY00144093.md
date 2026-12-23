# 39 — Refinamento funcional da interface Retorno Consolidado — STRY00144093

## 1. Objetivo

Implementar os ajustes complementares UI-06, UI-07 e UI-08 da funcionalidade Retorno Consolidado, considerando as novas definições funcionais do responsável pela HU após a implementação da atividade 38.1.

Aproveitar integralmente a implementação existente, evitando reconstrução da feature, alterações desnecessárias de arquitetura ou modificações no transporte HTTP real.

Executar os três ajustes de forma consolidada, mediante autorização expressa do responsável, sem aprovações intermediárias.

## 2. Referências obrigatórias

Consultar:

- Instruções e skills vigentes do projeto.
- `docs/work-items/STRY00144093/approvals.md`.
- `docs/work-items/STRY00144093/requirements-analysis-v0.4.md`.
- `docs/work-items/STRY00144093/ui-adjustments-report.md`.
- `docs/work-items/STRY00144093/real-backend-integration-report.md`.
- Implementação atual do RelatorioRemessaComponent.
- Implementação atual da feature Retorno Consolidado.
- Contrato vigente do backend.

As novas definições deste documento prevalecem exclusivamente sobre as decisões anteriores expressamente substituídas.

## 3. Verificação inicial

Antes da primeira alteração:

1. Verificar branch, HEAD e estado Git.
2. Identificar alterações preexistentes e preservá-las.
3. Investigar a implementação resultante da atividade 38.1.
4. Identificar os mecanismos atuais de controle da aba ativa, data de consulta, paginação, seleção e atualização.
5. Identificar os mecanismos legados de Interação e Automático.
6. Registrar os arquivos previstos para alteração.
7. Estabelecer referências de integridade dos arquivos protegidos.

Não restaurar versões antigas dos arquivos para realizar os ajustes.

## 4. UI-06 — Exibição do Tipo de Remessa

A coluna Tipo de Remessa da tabela de Consolidados deverá consumir diretamente a propriedade `tipoArquivo` do registro retornado pela consulta real.

### Regras

- Utilizar o campo existente no modelo normalizado da feature.
- Preservar o nome da coluna Tipo de Remessa.
- Exibir CNAB-750, CNAB-150 ou outro valor válido efetivamente retornado pelo backend.
- Não criar mapeamentos artificiais.
- Não extrair informações do nome do arquivo.
- Não substituir valores válidos por Informação indisponível.
- Preservar o tratamento existente para valores nulos ou ausentes.

Esta decisão substitui expressamente a restrição anterior DF-04 que impedia a utilização de `tipoArquivo` na coluna Tipo de Remessa.

Não alterar o DTO ou contrato HTTP quando o campo necessário já estiver disponível.

Preservar as demais colunas, sua ordem, formatação e comportamento.

## 5. UI-07 — Independência das datas de consulta

Manter um único datepicker no canto superior direito da tela Relatório de Remessas, reutilizando exatamente o componente visual já existente.

O componente visual deverá representar a data da aba ativa, sem compartilhar o estado funcional da data entre Remessas e Consolidados.

### 5.1. Estados independentes

Manter dois estados independentes:

- Data de consulta de Remessas.
- Data de consulta de Consolidados.

Os nomes das propriedades deverão seguir os padrões existentes no código.

Não utilizar uma única propriedade de data como fonte de verdade simultânea para ambas as abas.

Evitar duplicação desnecessária de estado entre o componente pai e a Store de Consolidados.

### 5.2. Inicialização

Preservar o comportamento legado de inicialização e restauração da data de Remessas.

Inicializar a data de Consolidados com o dia atual quando não houver estado anterior válido durante o ciclo de vida da tela.

A inicialização de uma aba não poderá sobrescrever a data da outra.

### 5.3. Alternância entre abas

Ao selecionar Remessas:

- Apresentar no datepicker a data armazenada de Remessas.
- Preservar a data de Consolidados.
- Preservar o comportamento legado de consulta.

Ao selecionar Consolidados:

- Apresentar no datepicker a data armazenada de Consolidados.
- Preservar a data de Remessas.
- Executar a consulta automática prevista no comportamento vigente, utilizando exclusivamente a data de Consolidados.
- Respeitar a autorização ACC_MATRIZ.

A atualização visual do datepicker durante a troca de abas não poderá disparar consultas duplicadas por eventos programáticos.

### 5.4. Alteração da data

Quando Remessas estiver ativa:

- Atualizar exclusivamente a data de Remessas.
- Executar o fluxo legado de consulta.
- Não modificar a data ou iniciar consulta de Consolidados.

Quando Consolidados estiver ativa:

- Atualizar exclusivamente a data de Consolidados.
- Executar a consulta correspondente.
- Não modificar a data ou iniciar consulta de Remessas em decorrência desse evento.
- Preservar cancelamento, proteção contra respostas obsoletas e limpeza de seleção em nova consulta.

### 5.5. Atualização manual

O botão de atualização existente no cabeçalho deverá consultar exclusivamente a aba ativa, utilizando sua respectiva data.

Não executar ambas as consultas simultaneamente como consequência desse botão.

### 5.6. Restrições

- Não criar um segundo datepicker.
- Não criar um segundo formulário de consulta.
- Não introduzir controles de data dentro da feature Consolidados.
- Não substituir o componente SIDSC existente por outro componente de data.
- Não criar novas chaves de sessionStorage sem necessidade e autorização.
- Não introduzir dependências.
- Preservar os mecanismos existentes de formatação de datas.

Esta decisão revisa UI-01 da atividade 38, mantendo o formulário visual único e substituindo exclusivamente o compartilhamento do estado da data.

## 6. UI-08 — Exclusividade dos controles de Remessas

Os checkboxes Interação e Automático deverão ser exibidos exclusivamente quando Remessas estiver ativa.

Quando Consolidados estiver ativa:

- Não renderizar os checkboxes Interação e Automático.
- Não apresentar espaços vazios reservados para esses controles.
- Manter o datepicker e o botão de atualização alinhados no canto superior direito.
- Não aplicar os estados desses checkboxes às consultas de Consolidados.

Ao retornar para Remessas:

- Restaurar a apresentação dos checkboxes.
- Preservar seus estados anteriores.
- Preservar suas funcionalidades legadas.

Investigar o comportamento dos timers, atualizações automáticas e mecanismos de interação existentes.

Não permitir que esses mecanismos alterem a data, seleção, paginação, resultados ou card de Consolidados.

Não modificar a política legada de atualização automática de Remessas além do estritamente necessário para garantir o isolamento entre as abas.

## 7. Preservação dos ajustes anteriores

Manter integralmente:

- UI-02: tabela Angular Material conforme padrão visual aprovado.
- UI-03: paginação local com opções 10, 25 e 50.
- UI-04: seleção por ID, destaque da linha e atualização do card.
- UI-05: rolagem automática após seleção explícita.
- Largura responsiva da feature.
- Formatação temporal sem frações de segundo.
- Card oculto antes da seleção.
- Download independente da seleção.
- Ausência de requisições adicionais durante paginação.
- Tratamento de carregamento, vazio, erro e autorização.

Não realizar regressões nos comportamentos já implementados.

## 8. Preservação da integração real

Preservar obrigatoriamente:

- Transporte fetch existente.
- Mecanismo oficial de autenticação do host.
- Endpoints reais de consulta e download.
- Base URL vigente.
- Contratos de transporte.
- Autorização ACC_MATRIZ.
- Tratamento de respostas 403.
- Ocultação da aba Consolidados para usuários não autorizados.
- Cancelamento por AbortController.
- Proteção contra respostas assíncronas obsoletas.
- Download binário para CNAB-750 e CNAB-150.
- Tratamento de nomes de arquivos.
- Ausência de fallback silencioso para simulação.

Não reintroduzir controles de simulação na interface funcional.

Não alterar o backend.

## 9. Escopo de arquivos

Priorizar alterações nos arquivos existentes do:

- RelatorioRemessaComponent: TypeScript, HTML, SCSS e spec, conforme necessidade.
- RetornoConsolidadoComponent: TypeScript, HTML, SCSS e spec, conforme necessidade.
- RetornoConsolidadoStore e sua spec, somente quando necessário.

Alterações adicionais deverão possuir justificativa técnica diretamente relacionada a UI-06, UI-07 ou UI-08.

Não realizar refatorações gerais do componente legado.

## 10. Testes obrigatórios

### UI-06

Validar:

- Exibição de CNAB-750.
- Exibição de CNAB-150.
- Exibição de outro valor válido recebido.
- Tratamento de valor nulo ou ausente.
- Preservação do valor original retornado.

### UI-07

Validar:

- Inicialização independente das datas.
- Preservação da restauração legada de Remessas.
- Alteração da data de Remessas sem modificar Consolidados.
- Alteração da data de Consolidados sem modificar Remessas.
- Restauração visual da data correta ao alternar abas.
- Alternâncias sucessivas preservando ambas as datas.
- Consulta automática de Consolidados com sua própria data.
- Atualização manual exclusiva da aba ativa.
- Ausência de consultas duplicadas.
- Ausência de consulta não autorizada.
- Proteção contra respostas obsoletas.
- Existência de apenas um datepicker funcional.

### UI-08

Validar:

- Checkboxes presentes em Remessas.
- Checkboxes ausentes em Consolidados.
- Preservação dos valores ao retornar para Remessas.
- Ausência de efeitos dos checkboxes sobre Consolidados.
- Isolamento dos mecanismos de atualização automática.
- Preservação do comportamento legado.

### Regressões

Validar novamente paginação, seleção, destaque, rolagem, card, download, autorização, tratamento de 403 e fluxos legados de Remessas.

Não remover testes válidos para acomodar a nova implementação.

Atualizar os testes da atividade 38.1 que verificavam o compartilhamento da data, pois essa expectativa foi expressamente substituída.

## 11. Validação técnica

Executar:

1. `npx --no-install tsc --noEmit -p tsconfig.app.json`
2. `npx --no-install tsc --noEmit -p tsconfig.spec.json`
3. Testes direcionados dos arquivos afetados.
4. Testes direcionados com cobertura.
5. `npm test`
6. `npm run ng -- build`
7. `npm run build:single-spa:siacc-pixautomatico-frontend`

Executar os builds sequencialmente para evitar interferência entre artefatos.

Utilizar como referência os resultados da atividade 38.1:

- 162 suítes aprovadas.
- 3011 testes aprovados.

Justificar alterações nas quantidades de testes.

Preservar as evidências direcionadas antes da execução integral.

## 12. Cobertura

Preservar o critério mínimo de 80% por arquivo executável alterado, em cada métrica aplicável.

A atividade anterior registrou no componente pai:

- Statements: 67,54%.
- Branches: 66,42%.
- Functions: 58,49%.
- Lines: 67,35%.

Não tratar essa pendência como automaticamente aceita ou resolvida.

Cobrir integralmente os novos comportamentos e identificar eventuais regressões de cobertura.

Não ampliar indiscriminadamente o escopo para refatorar responsabilidades legadas.

Caso o componente pai permaneça abaixo do critério, registrar a pendência explicitamente para decisão posterior do responsável.

Não modificar thresholds, configurações Jest ou SonarQube para obter aprovação artificial.

## 13. Atualização documental

Registrar a revisão funcional nos documentos pertinentes, preservando o histórico das decisões anteriores.

Identificar expressamente:

- UI-06: substituição da restrição DF-04.
- UI-07: revisão de UI-01 quanto ao compartilhamento do estado da data.
- UI-08: apresentação exclusiva dos checkboxes em Remessas.

Atualizar a matriz de rastreabilidade correspondente.

Distinguir decisões históricas de decisões vigentes.

A divergência D04 deverá ser reavaliada quanto ao mapeamento frontend autorizado, sem declarar alterações ou correções no backend que não tenham ocorrido.

Não modificar retroativamente aprovações históricas.

Registrar a autorização no `approvals.md` somente mediante declaração expressa do responsável.

## 14. Relatório final

Criar:

`docs/work-items/STRY00144093/ui-refinement-report.md`

O relatório deverá conter:

1. Objetivo e escopo.
2. Estado inicial do repositório.
3. Investigação técnica.
4. Arquivos modificados.
5. Implementação UI-06.
6. Implementação UI-07.
7. Implementação UI-08.
8. Preservação de UI-02 a UI-05.
9. Preservação da integração real.
10. Preservação de Remessas.
11. Testes direcionados.
12. Regressão integral.
13. Cobertura individual e global.
14. Resultados da compilação e builds.
15. Integridade dos artefatos LCOV e XML.
16. Matriz de rastreabilidade.
17. Pendências e ressalvas.
18. Roteiro de validação funcional.
19. Parecer técnico conclusivo.

Registrar tamanhos e hashes SHA-256 completos dos artefatos de evidência.

Validar a estrutura do LCOV e a integridade sintática do XML, incluindo ausência de U+0000.

## 15. Restrições finais

Não realizar:

- Commit ou push.
- Instalação de dependências.
- Alteração do backend.
- Alteração desnecessária de endpoints ou autenticação.
- Refatorações externas ao escopo.
- Operações destrutivas.
- Aprovação automática da implementação.
- Encerramento formal de A4, A5 ou A6.

Após autorização expressa, executar os três ajustes de forma consolidada, corrigindo eventuais falhas dentro do escopo autorizado.

Interromper somente diante de bloqueadores materiais ou necessidade de ampliação de escopo.

## 16. Parecer final

Apresentar uma das classificações:

- AJUSTES COMPLEMENTARES IMPLEMENTADOS — APTOS À VALIDAÇÃO FUNCIONAL.
- AJUSTES COMPLEMENTARES IMPLEMENTADOS COM PENDÊNCIAS.
- IMPLEMENTAÇÃO BLOQUEADA.

Fundamentar a classificação nas evidências efetivamente obtidas.

A aprovação definitiva permanece condicionada à validação funcional, revisão técnica independente e decisão expressa do responsável.