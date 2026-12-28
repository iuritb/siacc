# Registro de aprovações — STRY00144093

| Gate | Versão | Status | Evidência |
|---|---|---|---|
| A1 | v0.3 | Aprovado em 19/11/2026 | Aprovação explícita do desenvolvedor para a revisão A1 v0.3, considerando o escopo frontend mock-first e as decisões complementares registradas. |
| A1 | v0.4 | APROVADA em 15/12/2026 | Aprovação explícita do responsável pela análise consolidada. Estratégia Contract-First aprovada e vigente. Decisões DF-01 a DF-08 confirmadas. Ressalvas D01 a D06 e pendências externas preservadas. Não representa aprovação de A2 a A6, validação real ou aceitação integral da HU. |
| A2 | v0.2 | APROVADA em 15/12/2026 | Aprovação explícita do responsável pela etapa A2 da HU STRY00144093. Investigação aprovada com as ressalvas técnicas e dependências externas documentadas em `technical-investigation.md`. Não representa aprovação arquitetural, autorização de implementação, validação real do backend ou aceitação integral da HU. |
| A3 | v0.3 | APROVADA COM RESSALVAS em 15/12/2026 | Aprovação explícita do responsável pela etapa A3 da HU STRY00144093. Arquitetura e planejamento incremental consolidados com RP-01 a RP-08. Não constitui autorização de implementação, aprovação de nenhum incremento, validação real do backend ou aceite funcional da HU. |
| Plano INC-01 | v0.3 definitiva | APROVADO COM RESSALVAS em 15/12/2026 | Aprovação explícita do responsável pela HU STRY00144093 do documento `inc-01-implementation-plan.md`. DI-01 a DI-07 e as definições técnicas complementares do plano foram aprovadas. Verificação documental: COMPATÍVEL COM RESSALVAS — SEM BLOQUEADOR MATERIAL. RESS-01 e OBS-01 a OBS-04 foram aceitas. RP-08 permanece parcialmente pendente. Não autoriza implementação, não comprova funcionamento, não aprova o INC-01 implementado e não constitui aprovação integral de A4. |
| Plano de saneamento INC-01 | v0.2 | APROVADO COM RESSALVAS RF-01 A RF-03 em 16/12/2026 | Aprovação expressa do responsável pelo plano documental; execução do saneamento não autorizada. |
| Plano residual SR-01 | v0.2 | APROVADO em 16/12/2026 | Aprovação expressa do responsável pelo plano residual. AR-01 a AR-05 considerados atendidos. Registro documental autorizado exclusivamente; execução do SR-01 não autorizada. Confirmação de integridade inicial pendente; alteração funcional SR-B não autorizada. INC-01 não aprovado e INC-02 a INC-06 bloqueados. |
| A4 — INC-01 | v0.3 definitiva | EM ANDAMENTO desde 15/12/2026 | Autorização explícita do responsável concedida em 15/12/2026 para implementação exclusiva do INC-01 da STRY00144093, conforme o plano definitivo v0.3 aprovado com ressalvas. A implementação está autorizada; o código e o incremento ainda aguardam aprovação técnica independente. INC-02 a INC-06 não estão autorizados. |
| MC-01 | Revisão técnica independente | APROVADA COM RESSALVAS EXPRESSAS DO RESPONSÁVEL em 16/12/2026 | Aprovação formal do responsável pela manutenção corretiva do template legado do Relatório de Remessas. Objetivo comprovado: eliminação dos erros NG5002, remoção da duplicação estrutural e preservação das funcionalidades legadas e do protótipo Consolidados. A aprovação encerra a MC-01 quanto ao objetivo corretivo, mantém a A4 do INC-01 em andamento e não aprova o INC-01 nem autoriza INC-02 a INC-06. |
| Evidências de integridade da MC-01 | Complementação concluída | ACEITA COMO REFERÊNCIA OPERACIONAL, COM RESSALVAS | Baseline histórica da complementação registrada em 16/12/2026. A confirmação dos hashes originais é obrigatória antes de qualquer saneamento. |
| SAN-08 | MC01-P02 | ENCAMINHAMENTO DOCUMENTAL AUTORIZADO; EXECUÇÃO NÃO AUTORIZADA | MC01-P02 encaminhada ao SAN-08. Nenhum saneamento foi autorizado ou iniciado por este registro. |
| A5 | — | Pendente | — |
| A6 — Validação da integração real com o backend | — | PENDENTE | Exige A5 aprovada e autorização explícita própria; a aprovação de A5 não implica aprovação automática de A6. |
| Modelo consolidado INC-02 a INC-06 | — | AUTORIZADO EM 16/12/2026, EXECUÇÃO CONDICIONADA AO GATE DO INC-01 | O responsável autorizou a execução sequencial completa de INC-02 a INC-06 após verificação técnica satisfatória do INC-01. A aprovação formal da implementação completa permanece condicionada à revisão técnica independente final e à decisão expressa do responsável. A5 e A6 permanecem pendentes. |

**Correção do bloqueio do gate inicial — 16/12/2026**

O diagnóstico que comparou os arquivos pós-SR-A com as referências pré-SR-A foi
retificado. Os onze arquivos protegidos correspondem integralmente às referências
definitivas de tamanho e SHA-256 após SR-A/SR-B.

Resultados do recontrole:

- Branch: `feat/prototipo-consolidado`.
- HEAD: `ac858fca49ae4aab4d92b583eb936b42e30f9d16`.
- Os dez arquivos do INC-01 e o HTML legado corresponderam às referências completas.
- `npx --no-install tsc --noEmit -p tsconfig.spec.json`: aprovado.
- `npx --no-install tsc --noEmit --listFiles -p tsconfig.spec.json`: aprovado.
- Três specs do INC-01: 182 testes aprovados em 3 suites.
- Cobertura dirigida: configuração HTTP acima de 80% em todas as métricas aplicáveis;
  helpers acima de 80%; modelo de erro e serviço com 100%.

O bloqueio anterior foi resolvido sem alteração dos arquivos protegidos. A
autorização consolidada vigente permite prosseguir diretamente para INC-02.

**Registro da autorização consolidada — 16/12/2026**

O responsável aceitou as ressalvas documentais RFN-01 a RFN-04 da atividade 33 e
autorizou a mudança para o modelo consolidado de implementação da STRY00144093 e a
execução sequencial completa dos incrementos INC-02 a INC-06.

Esta autorização está condicionada à verificação técnica inicial satisfatória do
INC-01, à preservação da integridade dos arquivos protegidos e à preservação dos
critérios técnicos, contratuais e arquiteturais aprovados.

O prosseguimento não exige aprovações intermediárias individuais de INC-02 a INC-06,
desde que não existam bloqueadores materiais. Aprovação formal da implementação
completa permanece condicionada à revisão técnica independente e à decisão expressa
do responsável. A5 e A6 permanecem pendentes.

**Estado efetivo do A4 em 15/12/2026:** INC-01 IMPLEMENTADO COM PENDÊNCIAS — NÃO APTO À APROVAÇÃO. O código autorizado foi criado nos dez arquivos previstos, as três specs passaram integralmente e a cobertura direcionada atingiu o mínimo aprovado nos quatro arquivos executáveis. A compilação TypeScript noEmit passou. A regressão integral ficou bloqueada pela spec legada de `RelatorioRemessaComponent`, com erros de template em `section`/`ng-template`; ambos os builds Angular falharam pelos mesmos erros de template existente. O incremento não está aprovado. A4 permanece em andamento. INC-02 a INC-06 não autorizados. A5 e A6 pendentes.

**Autorização explícita de implementação — HU STRY00144093 / INC-01:**

- Plano aplicado: `docs/work-items/STRY00144093/inc-01-implementation-plan.md`, versão v0.3 definitiva.
- Aprovação do plano preservada: APROVADO COM RESSALVAS em 15/12/2026.
- Data efetiva da autorização: 15/12/2026.
- Responsável autoriza exclusivamente a implementação do INC-01.
- Implementação INC-01 autorizada.
- Aprovação do código produzido e do incremento INC-01 ainda pendente.
- INC-02 a INC-06 não autorizados.
- A4 em andamento.
- A5 e A6 pendentes.

**Registro específico do plano:** HU STRY00144093; etapa A4 — implementação do INC-01; documento `inc-01-implementation-plan.md`; versão v0.3 definitiva; decisão APROVADO COM RESSALVAS; responsável pela HU; data 15/12/2026. A aprovação contempla DI-01 a DI-07 e todas as definições técnicas complementares da consolidação definitiva. Foram preservadas RESS-01 e OBS-01 a OBS-04. RP-08 permanece parcialmente pendente. A implementação exclusiva do INC-01 foi autorizada em 15/12/2026. A aprovação do código e do incremento permanece pendente. INC-02 a INC-06, A5 e A6 permanecem não autorizados ou pendentes conforme o gate vigente.

A aprovação de A1 não autoriza o início automático das etapas seguintes.

**Próxima etapa:** A4 — implementação exclusiva do INC-01 em andamento; revisão técnica independente e aprovação do incremento ainda pendentes.

A aprovação de A2 não autoriza A3, implementação, validação real do backend ou A6.

A aprovação de A3 não autoriza INC-01 a INC-06, A5 ou A6.

## Registro formal da aprovação da MC-01

**HU:** STRY00144093  
**Identificador:** MC-01  
**Natureza:** manutenção corretiva do componente legado Relatório de Remessas.  
**Decisão:** APROVADA COM RESSALVAS EXPRESSAS DO RESPONSÁVEL.  
**Data efetiva:** 16/12/2026.  
**Responsável:** responsável pela HU STRY00144093.  
**Fundamento:** parecer favorável da revisão técnica independente da MC-01.

O escopo aprovado foi exclusivamente a correção estrutural do template legado de
[relatorioremessa.component.html](/C:/desenvolvimento/ssh/SIACC-pixautomatico-frontend/src/app/pages/relatorioremessa/relatorioremessa.component.html),
preservando suas funcionalidades e o protótipo Consolidados. A aprovação encerra a
MC-01 quanto ao seu objetivo corretivo.

Não são declarados válidos todos os artefatos de execução e não foi aprovado o
Quality Gate do SonarQube.

### Evidências verificadas pela revisão independente

- Eliminação dos erros NG5002.
- Remoção da duplicação estrutural do HTML.
- Preservação das funcionalidades legadas.
- Preservação integral do protótipo Consolidados.
- Teste funcional direcionado sem cobertura: 117 testes aprovados, código de saída 0.
- Regressão integral: 157 suites e 2906 testes aprovados, código de saída 0.
- Build de produção Single-SPA: código de saída 0.
- Build Angular complementar: código de saída 0.
- Ausência dos erros NG5002 nos dois builds.

Resultados globais da execução integral com cobertura:

| Métrica | Resultado |
|---|---:|
| Statements | 83,63% |
| Branches | 74,14% |
| Functions | 81,26% |
| Lines | 84,32% |

Cobertura global não comprova automaticamente a cobertura individual exigida para o
INC-01.

### MC01-P01 — LIMITAÇÃO ACEITA PELO RESPONSÁVEL

- Natureza: limitação da execução direcionada com cobertura.
- Resultado original: 117 testes aprovados e código de saída 1.
- Causa identificada: cobertura global de funções de 57,4%, inferior ao limiar global
  de 70%, em execução isolada.
- Execução funcional complementar: 117 testes aprovados, código de saída 0, sem
  cobertura.
- Regressão integral com cobertura: código de saída 0.
- Decisão do responsável: limitação expressamente aceita.

Este resultado não é reclassificado como código de saída 0 e não foi transferido
para o SAN-08. Thresholds, configuração Jest e testes legados não foram alterados.

### MC01-P02 — ENCAMINHADA DOCUMENTALMENTE AO SAN-08

- Natureza: XML de execução de testes sintaticamente inválido.
- Artefato: `reports/sonarqubeTestReport.xml`.
- Origem identificada: caso parametrizado C04 de
  `src/app/features/retorno-consolidado/config/retorno-consolidado-http.config.spec.ts`.
- Mecanismo observado: interpolação de um valor contendo U+0000 na descrição do
  teste por meio de `it.each` e `%p`, posteriormente incorporada ao XML pelo
  reporter.
- Impacto: não é possível declarar válido o relatório XML destinado ao SonarQube.
- Relação com INC-01: direta.
- Estado: aguardando autorização posterior de saneamento.

O saneamento futuro deve separar o rótulo descritivo do valor efetivamente testado,
mantendo valores, asserções e finalidade dos testes. O encaminhamento documental não
autoriza implementação, remoção de teste, sanitização manual do XML ou alteração do
reporter/configuração.

### Evidências de integridade e pré-condição do saneamento

A revisão independente relatou preservação dos dez arquivos do INC-01, mas apresentou
hashes SHA-256 incompletos para parte deles. A análise externa dos artefatos enviados
identificou divergências de tamanho e hash em relação aos arquivos descritos no
parecer do Copilot. O XML recebido externamente apresentou truncamento; a causa da
divergência durante a transferência não foi comprovada.

Essas limitações não constituem evidência de alteração indevida dos arquivos.

Antes de qualquer saneamento do INC-01, o responsável exige:

- identificação individual dos dez arquivos autorizados;
- caminho completo relativo à raiz do repositório;
- hash SHA-256 completo de exatamente 64 caracteres hexadecimais por arquivo;
- tamanho em bytes por arquivo;
- condição de rastreamento pelo Git;
- estabelecimento de baseline anterior ao saneamento;
- identificação dos artefatos LCOV e XML com tamanhos e hashes respectivos;
- preservação dos bytes originais dos artefatos durante transferência, preferencialmente por ZIP.

**Estado: PENDENTE — COMPLEMENTAÇÃO OBRIGATÓRIA ANTES DO SANEAMENTO.**

Nesta revisão documental não foi realizada a coleta dos hashes nem foi gerado o baseline.

### Ressalvas preservadas

| Identificador | Ressalva | Tratamento |
|---|---|---|
| MC01-R01 | Node.js 24 fora da faixa suportada pelo Angular 16 | Risco de ambiente registrado |
| MC01-R02 | Avisos relacionados a timers | Sem ampliação de escopo |
| MC01-R03 | Orçamento de bundle excedido | Análise técnica separada |
| MC01-R04 | Avisos de dependências CommonJS | Análise técnica separada |
| MC01-R05 | Quality Gate do SonarQube não comprovado | Validação externa pendente |

Não foi comprovada baseline anterior à MC-01 para classificar automaticamente
MC01-R03 ou MC01-R04 como preexistentes. Nenhuma causalidade foi atribuída ao INC-01
ou à MC-01 sem evidência.

### Preservação dos gates

| Controle | Estado |
|---|---|
| A1 | Aprovação vigente preservada |
| A2 | Aprovação vigente preservada |
| A3 | Aprovação vigente preservada |
| A4 | Em andamento |
| MC-01 | Aprovada com ressalvas |
| Plano definitivo INC-01 v0.3 | Aprovação vigente preservada |
| Baseline INC-01 | Aceita operacionalmente com ressalvas |
| Plano de saneamento INC-01 v0.2 | Aprovado com RF-01 a RF-03 |
| Autorização de execução | Pendente |
| Confirmação dos hashes antes do saneamento | Obrigatória |
| Confirmação da integridade inicial | Obrigatória e pendente |
| Preparação do saneamento | Liberada |
| INC-01 | Implementado, não aprovado |
| SAN-01 a SAN-08 | Execução não autorizada |
| SAN-08 | Encaminhamento documental autorizado; execução não autorizada |
| Demais pendências de saneamento | Estados anteriores preservados |
| INC-02 a INC-06 | Bloqueados |
| A5 | Pendente |
| A6 | Pendente |

## Registro complementar — Atividade 38

### A4 — Atividade 38 / UI-01 a UI-05

**Estado:** AUTORIZADA EM 17/12/2026.

**Autorização expressa:** o responsável pela aprovação da implementação autorizou a etapa A4 da HU
STRY00144093 para a atividade 38, "Adequação visual e funcional da interface Retorno Consolidado",
com o incremento complementar UI-01 a UI-05 na versão v1.0 correspondente ao conteúdo integral do
prompt da atividade 38.

**Modelo aprovado:** implementação consolidada dos cinco requisitos complementares:

- UI-01: formulário compartilhado entre Remessas e Consolidados, com uma única fonte de verdade para a data.
- UI-02: adequação visual da tabela ao padrão de Remessas e à referência visual Figma.
- UI-03: paginação local com 10, 25 e 50 registros por página.
- UI-04: seleção por ID, destaque da linha e atualização do card.
- UI-05: rolagem suave até o card após seleção explícita.

Foi aprovada expressamente a substituição da decisão anterior de datas independentes pela data compartilhada
entre as abas. Esta autorização complementa a implementação já realizada de INC-01 a INC-06 e não invalida
decisões anteriores não substituídas expressamente.

A autorização não representa aprovação técnica definitiva, não encerra A4 e não representa aprovação de A5 ou A6.

### Registro da aprovação — Atividade 39 / UI-06 a UI-08

**Estado:** AUTORIZADA EM 17/12/2026.

**Atividade:** 39 — Refinamento funcional da interface Retorno Consolidado.

**Gate:** A4 — Implementação.

**Autorização expressa:** o responsável aprovou a implementação consolidada de
UI-06, UI-07 e UI-08, preservando A4 em andamento e sem aprovar A5 ou A6.

**Escopo aprovado:**

- UI-06: utilizar `tipoArquivo` na coluna Tipo de Remessa e substituir a restrição DF-04;
- UI-07: manter datas independentes para Remessas e Consolidados em um único datepicker;
- UI-08: apresentar Interação e Automático exclusivamente na aba Remessas.

A presente autorização complementa INC-01 a INC-06 e UI-01 a UI-05. Não aprova
tecnicamente a funcionalidade, não encerra A4 e não representa homologação negocial
nem autorização automática de A5/A6.

### Registro da antecipação da etapa A6 — 16/12/2026

**HU:** STRY00144093

**Decisão expressa do responsável:** antecipar a etapa A6 — Integração real
com o backend — em relação à revisão técnica independente consolidada e à
aceitação técnica A5.

**Finalidade autorizada:** estabelecer e validar a comunicação efetiva da
funcionalidade Retorno Consolidado com o backend publicado do Pix Automático,
limitada às operações de consulta e download previstas no contrato.

**Preservações obrigatórias:**

- A antecipação não elimina ou substitui A4, a revisão técnica independente
  consolidada ou A5.
- A antecipação não aprova formalmente A4, A5 ou A6.
- Não foram autorizadas operações de geração, alteração ou exclusão no backend.
- Não foram autorizados commit, push, instalação de dependências ou alteração
  do backend.

**Estado registrado:**

| Controle | Estado após a antecipação |
|---|---|
| A4 | Em andamento |
| Revisão técnica independente consolidada | Não iniciada |
| A5 | Pendente |
| A6 | Antecipada para execução; validação integral ainda não comprovada |

### Registro da integração definitiva — 17/12/2026

**HU:** STRY00144093

**Atividade:** integração definitiva do transporte HTTP de Consolidados.

**Decisão técnica registrada:**

- O transporte oficial existente das consultas funcionais de Remessas foi
  identificado como `fetch`.
- `RetornoConsolidadoService` passou a usar `fetch` para consulta e download.
- `withCredentials: true` foi removido porque não adiciona Authorization
  Bearer e não é parte do transporte observado nas chamadas funcionais.
- Nenhum Bearer foi extraído de `tokenParsed`, fixado no código ou propagado
  manualmente. `tokenParsed` continua sendo utilizado somente para perfil.
- O cancelamento foi preservado por `AbortController` e os contratos reativos
  da feature permaneceram como `Observable`.

**Estado das ressalvas:**

| Ressalva | Estado |
|---|---|
| RI-01 — autenticação HTTP real comprovada | Correção implementada; prova real pendente no host |
| RI-02 — withCredentials incompatível | Resolvida por remoção da configuração |
| RI-03 — cobertura do componente pai | Pendente; testes comportamentais adicionados |
| RI-04 — correções dependem de execução real | Pendente de validação no host |

**Preservações:**

- A4, A5 e a aprovação formal de A6 permanecem pendentes.
- Nenhum backend, endpoint ou operação mutável foi alterado.
- Não houve commit, push ou publicação.

### Registro das correções funcionais CF-01 a CF-06 — 16/12/2026

**HU:** STRY00144093

**Atividade:** correções consolidadas após a execução funcional no host SIACC DES.

**Escopo autorizado:** aproveitar a implementação existente e corrigir somente
autenticação/credenciais, autorização da aba, controles de simulação, consulta
automática, largura da feature e integração real.

**Correções registradas:**

- Consulta consolidada e download passaram a solicitar credenciais HTTP com
  `withCredentials: true`, sem criar mecanismo paralelo de autenticação e sem
  adicionar tokens ou credenciais ao código.
- A validação de `ACC_MATRIZ` passou a reutilizar o utilitário compartilhado,
  com contexto ausente ou inválido resultando em acesso negado.
- A aba Consolidados utiliza o mesmo contexto do utilitário compartilhado da
  feature e sai da aba após resposta 403, permanecendo também invisível sem
  `ACC_MATRIZ`.
- Os controles de simulação foram removidos da interface funcional.
- A consulta passa a ocorrer ao abrir a aba; alteração da data e atualização
  manual também consultam.
- A feature passou a ocupar a largura útil local e as tabelas/card passaram a
  usar largura de 100%.

**Preservações:**

- Nenhum endpoint, regra de backend ou operação mutável foi alterado.
- Não foi removida a infraestrutura de simulação nem alterado o artefato produtivo.
- Não foi declarada integração integral com o backend.
- A4 permanece em andamento.
- A5 não foi iniciada.
- A6 permanece pendente de evidência real conclusiva.

### Registro técnico pós-SR-B em 16/12/2026

A execução técnica do segundo momento SR-B foi concluída com o escopo autorizado:

- SR-G0B confirmado antes das alterações.
- Correção normativa C03 aplicada exclusivamente em `src/app/features/retorno-consolidado/config/retorno-consolidado-http.config.ts`.
- RA-01 resolvida em `src/app/features/retorno-consolidado/config/retorno-consolidado-http.config.spec.ts`.
- Três specs direcionadas: 182/182 testes aprovados.
- Cobertura individual dos quatro executáveis: atendida em statements, branches, functions e lines.
- Regressão integral: 157 suites e 2944 testes aprovados.
- Compilação TypeScript sem emissão: aprovada.
- Build Angular padrão: aprovado.
- Build Single SPA de produção: aprovado.
- SR-G2B confirmado; os arquivos SR-C preservaram seus hashes pós-SR-A.

Estados preservados:

- INC-01 NÃO APROVADO.
- INC-02 A INC-06 BLOQUEADOS.
- A4 EM ANDAMENTO.
- A5 E A6 PENDENTES.
- MC01-P02 COM ENCERRAMENTO FORMAL PENDENTE.
- SR-01 aguardando revisão independente e decisão formal.

A aprovação da MC-01 não encerra A4, não aprova o INC-01 e não autoriza incrementos
posteriores, A5 ou A6.

### Consolidação da baseline de integridade do INC-01

**Data efetiva da decisão:** 16/12/2026.

O responsável autorizou a aceitação da baseline coletada na complementação anterior
como referência operacional para a preparação do saneamento do INC-01, com ressalvas
quanto à comprovação histórica e à conferência independente da integridade dos
artefatos.

**Classificação vigente:**

**BASELINE DO INC-01 ACEITA COMO REFERÊNCIA OPERACIONAL, COM RESSALVAS DE COMPROVAÇÃO DE INTEGRIDADE.**

#### Referências históricas da coleta

- HU: `STRY00144093`.
- Branch: `feat/prototipo-consolidado`.
- HEAD: `ac858fca49ae4aab4d92b583eb936b42e30f9d16`.
- Pacote: `STRY00144093-INC01-baseline-pre-saneamento.zip`.
- Tamanho registrado do pacote: `154356` bytes.
- SHA-256 registrado do pacote:
  `FCFA683DAD13591D08FC5BC28A300F9303591CD870361FC68187B5169F81C850`.
- Os dez arquivos do INC-01 foram identificados individualmente, com tamanhos,
  hashes SHA-256 completos e condição de rastreamento pelo Git registrada na
  complementação anterior.
- A baseline complementar do HTML legado da MC-01, o LCOV existente e o XML existente
  foram identificados e analisados na complementação anterior.
- O manifesto de integridade e o pacote ZIP foram produzidos e verificados na
  complementação anterior.

Estas informações foram preservadas como resultados históricos da coleta original.
Não foi realizada nova coleta nesta consolidação documental.

#### Critérios vigentes de integridade

- Os hashes SHA-256 devem ser calculados diretamente sobre os arquivos originais do
  repositório local.
- Cada hash deve possuir exatamente 64 caracteres hexadecimais.
- Os caminhos relativos e tamanhos dos dez arquivos devem ser registrados.
- O estado de rastreamento pelo Git deve ser identificado.
- A comparação de integridade deve utilizar a baseline original.
- As verificações devem ocorrer antes e depois das alterações futuramente autorizadas.
- Divergências não autorizadas devem ser investigadas e reportadas antes do
  prosseguimento.

A correspondência binária integral em conferência independente permanece não
comprovada. A baseline atual não comprova retroativamente a preservação dos arquivos
durante todas as atividades anteriores. Nenhuma causa foi atribuída às divergências
identificadas anteriormente.

#### Controles obrigatórios anteriores ao saneamento

Antes de qualquer alteração, o agente executor deverá:

1. Identificar os dez arquivos autorizados do INC-01.
2. Recalcular individualmente seus hashes SHA-256 diretamente dos arquivos originais.
3. Validar programaticamente o formato dos hashes.
4. Comparar os resultados com a baseline original.
5. Comparar os tamanhos individuais dos arquivos.
6. Verificar o estado Git.
7. Verificar o hash e o tamanho do HTML legado corrigido pela MC-01.
8. Identificar divergências existentes antes do saneamento.
9. Interromper a execução diante de divergências não autorizadas.
10. Reportar eventuais impedimentos ao responsável.

A confirmação deverá ocorrer antes da primeira alteração de código.

#### Controles obrigatórios posteriores ao saneamento

Após uma execução futura expressamente autorizada, o agente executor deverá:

1. Recalcular os hashes dos arquivos.
2. Identificar exatamente os arquivos modificados.
3. Justificar cada alteração em relação às pendências autorizadas.
4. Confirmar a preservação dos arquivos não autorizados.
5. Confirmar a preservação do HTML legado.
6. Verificar o estado Git.
7. Apresentar evidências de compilação.
8. Apresentar evidências de execução dos testes.
9. Apresentar cobertura individual dos arquivos executáveis.
10. Validar os artefatos LCOV e XML regenerados.
11. Submeter os resultados à revisão técnica independente.

#### Preservação da MC01-P02

O encaminhamento documental da MC01-P02 ao SAN-08 permanece preservado.

- Artefato: `reports/sonarqubeTestReport.xml`.
- Natureza: XML sintaticamente inválido.
- Diagnóstico: presença de caractere U+0000.
- Associação identificada na revisão anterior: caso parametrizado C04 de
  `src/app/features/retorno-consolidado/config/retorno-consolidado-http.config.spec.ts`.
- Impacto: impossibilidade de declarar válido o relatório XML destinado ao SonarQube.

A correção futura deverá preservar os valores testados, as asserções e a finalidade dos
testes, evitando a inclusão de caracteres de controle em suas descrições. Não está
autorizada a implementação dessa correção, a sanitização manual do XML, nem a alteração
do reporter ou da configuração Jest.

#### Preservação dos gates e critérios técnicos

Esta consolidação documental não altera:

- o plano definitivo INC-01 v0.3;
- as decisões DI-01 a DI-07;
- as pendências SAN-01 a SAN-08;
- a cobertura mínima exigida de 80% por arquivo;
- a necessidade de compilação dos dez arquivos;
- a necessidade de testes direcionados;
- a necessidade de regressão integral;
- a necessidade dos builds previstos;
- a necessidade de validação dos artefatos;
- a necessidade de revisão técnica independente;
- o estado não aprovado do INC-01;
- o bloqueio do INC-02 a INC-06;
- o estado pendente de A5 e A6.

A aceitação operacional permite exclusivamente a preparação do saneamento.

**CONFIRMAÇÃO DOS HASHES ORIGINAIS ANTES DO SANEAMENTO: OBRIGATÓRIA.**

**PREPARAÇÃO DO SANEAMENTO: LIBERADA.**

**EXECUÇÃO DO SANEAMENTO: NÃO AUTORIZADA.**

### Aprovação do plano de saneamento INC-01 v0.2

**Data da aprovação:** 16/12/2026.

**Decisão expressa do responsável:**

O plano de saneamento INC-01 v0.2 foi aprovado com as ressalvas RF-01 a RF-03. A aprovação autoriza exclusivamente o registro documental da aprovação. A execução do saneamento permanece não autorizada.

**Classificação vigente:**

**PLANO DE SANEAMENTO INC-01 v0.2 — APROVADO COM RESSALVAS RF-01 A RF-03.**

#### RF-01 — Evidência insuficiente de H15

H15 permanece sob ressalva. O teste existente demonstra tratamento de campos adicionais, mas não comprova documentalmente todos os comportamentos relacionados a propriedades especiais. O requisito original do plano definitivo INC-01 v0.3 prevalece. A futura execução autorizada deverá verificar a suficiência dos testes existentes e realizar eventuais complementações estritamente dentro do escopo aprovado. A revisão técnica independente deverá confirmar o atendimento integral do grupo; a classificação atual não dispensa essa validação.

#### RF-02 — Interpretação normativa de S05 e S06

Na criação dos Observables, não ocorrerá exceção síncrona e nenhuma requisição HTTP será iniciada. Antes da inscrição, não ocorrerá requisição nem emissão. Após a inscrição com argumento inválido, o Observable deverá emitir o erro reativo local esperado, com classificação `argument`, sem iniciar requisição HTTP. Essa interpretação prevalece sobre imprecisões eventuais de redação na matriz do plano v0.2.

#### RF-03 — Confirmação obrigatória da baseline

As referências históricas de integridade foram incorporadas ao plano v0.2. Sua disponibilidade documental não comprova correspondência binária com os arquivos atuais. Antes da primeira alteração da futura execução autorizada, serão obrigatórios:

1. identificação dos dez arquivos do INC-01;
2. recálculo individual dos hashes SHA-256;
3. confirmação dos tamanhos individuais;
4. comparação com as referências históricas;
5. confirmação do hash e do tamanho do HTML legado corrigido pela MC-01;
6. registro do estado Git e do estado inicial do workspace;
7. identificação de divergências;
8. interrupção diante de divergência não autorizada;
9. encaminhamento de impedimentos ao responsável.

Os valores históricos não serão substituídos silenciosamente. A baseline não será recriada por este registro.

#### Categorias de alteração

- Categoria A — alterações previstas: `retorno-consolidado.helpers.ts`, `retorno-consolidado.helpers.spec.ts`, `retorno-consolidado-http.config.spec.ts` e `retorno-consolidado.service.spec.ts`.
- Categoria B — alterações condicionais: `retorno-consolidado-dto.model.ts` e `retorno-consolidado-http.config.ts`. Alterações dependerão de necessidade técnica demonstrada e autorização específica da execução.
- Categoria C — preservação obrigatória: `retorno-consolidado.model.ts`, `retorno-consolidado.contracts.ts`, `retorno-consolidado-error.model.ts` e `retorno-consolidado.service.ts`. Qualquer alteração futura exigirá autorização complementar.

O HTML legado corrigido pela MC-01 e todos os arquivos externos ao escopo permanecem protegidos.

#### Preservação dos critérios técnicos

A aprovação do plano v0.2 não altera o plano definitivo INC-01 v0.3, as decisões DI-01 a DI-07, a arquitetura aprovada em A3, o contrato backend documentado, o tratamento de SAN-01 a SAN-08, a matriz dos 33 grupos, a compilação efetiva dos dez arquivos, a cobertura mínima de 80% por arquivo executável e métrica aplicável, a regressão integral, os dois builds previstos, a validação LCOV/XML e a revisão técnica independente.

MC01-P01 permanece aceita. MC01-P02 permanece pendente e encaminhada ao SAN-08. Não é declarado aprovado o Quality Gate do SonarQube.

A aprovação das categorias não autoriza alteração imediata de código. A execução do saneamento permanece condicionada à confirmação da integridade inicial e à autorização expressa específica do responsável.

### Registro da execução autorizada do saneamento — 16/12/2026

Autorização expressa aplicada: execução exclusiva de SAN-01 a SAN-08 do INC-01,
conforme o plano de saneamento v0.2 aprovado com RF-01 a RF-03 e condicionada à
integridade inicial.

**G0 — INTEGRIDADE INICIAL CONFIRMADA.**

- Branch inicial: `feat/prototipo-consolidado`.
- HEAD inicial: `ac858fca49ae4aab4d92b583eb936b42e30f9d16`.
- Os dez arquivos do INC-01 tiveram tamanho e SHA-256 correspondentes às referências históricas.
- Os dez hashes iniciais possuíam 64 caracteres hexadecimais.
- Os dez arquivos eram não rastreados, não ignorados e sem alteração staged.
- O HTML legado manteve 25703 bytes e SHA-256
  `CA70D71005AEC8270498797652EA7CBA18488276BEBE2FBFCDBF90F3EF336893`.
- Não havia arquivos ignorados relevantes.
- Alterações pré-existentes foram identificadas em LCOV, XML e HTML legado; o
  saneamento não alterou manualmente esses artefatos.
- Node.js inicial: `v24.16.0`.
- npm inicial: `11.13.0`.

Alterações realizadas:

- Categoria B: `retorno-consolidado-dto.model.ts` alterado para representar campos
  opcionais do transporte e participar da construção tipada; não houve alteração
  funcional adicional.
- Categoria A: helpers, spec dos helpers, spec de configuração HTTP e spec do serviço
  complementados conforme SAN-01, SAN-02, SAN-04, SAN-05, SAN-07 e SAN-08.
- Categoria C preservada integralmente: modelo, contratos, erro e serviço HTTP
  não tiveram alteração de tamanho nem hash.
- Arquivos externos protegidos não tiveram alteração manual.

Validações:

- Compilação `tsc --noEmit`: código de saída 0.
- Compilação `--listFiles`: código de saída 0 e presença individual dos dez arquivos.
- Testes direcionados: 3 suites e 162 testes aprovados, código de saída 0.
- Cobertura direcionada: config HTTP 88,46% statements, 89,47% branches,
  100% functions e 88,46% lines; helpers 99,09% statements, 98,90% branches,
  100% functions e 99,09% lines; erro 100% nas métricas aplicáveis; serviço
  100% nas quatro métricas.
- Regressão integral: 157 suites e 2924 testes aprovados, código de saída 0.
- Build Angular: código de saída 0.
- Build Single SPA: código de saída 0.
- LCOV final: 339 registros `SF`, 339 `end_of_record`, quatro arquivos executáveis presentes.
- XML final: sintaxe válida, raiz `testExecutions`, ausência de U+0000.

**G2 — INTEGRIDADE FINAL CONFIRMADA.**

Arquivos efetivamente alterados pelo saneamento:

- `retorno-consolidado-dto.model.ts`;
- `retorno-consolidado.helpers.ts`;
- `retorno-consolidado.helpers.spec.ts`;
- `retorno-consolidado-http.config.spec.ts`;
- `retorno-consolidado.service.spec.ts`.

A regeneração natural produziu alterações em `coverage/lcov.info` e
`reports/sonarqubeTestReport.xml`. O XML não contém U+0000 após a correção do
rótulo C04. O HTML legado permanece com o hash inicial.

Estado dos gates após a execução:

- INC-01 não aprovado.
- INC-02 a INC-06 bloqueados.
- A4 em andamento.
- A5 e A6 pendentes.
- Necessária revisão técnica independente dos resultados.

## Registro formal da aprovação do plano residual SR-01 v0.2

**HU:** STRY00144093  
**Atividade:** SR-01 — Saneamento residual do INC-01  
**Documento:** `docs/work-items/STRY00144093/inc-01-residual-sanitation-plan.md`  
**Versão aprovada:** v0.2  
**Data:** 16/12/2026  
**Decisão:** APROVADO  
**AR-01 a AR-05:** ATENDIDOS

**Autorização concedida:** exclusivamente o registro documental desta aprovação.

**Autorização de execução:** NÃO CONCEDIDA.

**Alteração funcional SR-B:** NÃO AUTORIZADA.

**Confirmação de integridade inicial:** PENDENTE e obrigatória antes da primeira alteração da futura execução SR-01.

**Estados preservados:** INC-01 não aprovado; INC-02 a INC-06 bloqueados; A4 em andamento; A5 e A6 pendentes.

### Declaração expressa do responsável

> Aprovo o plano residual SR-01 v0.2, considerando AR-01 a AR-05 atendidos. Autorizo exclusivamente o registro documental da aprovação. Todas as restrições, categorias de alteração e critérios técnicos permanecem vigentes. A execução do SR-01 permanece não autorizada, INC-01 não aprovado e INC-02 a INC-06 bloqueados.

### Consolidação documental de AR-01 a AR-05

| Ajuste | Resultado |
|---|---|
| AR-01 | Referência histórica SHA-256 do DTO corrigida e validada documentalmente. |
| AR-02 | Política normativa de normalização e validação da URL consolidada. |
| AR-03 | Semântica reativa de S04 corrigida no planejamento. |
| AR-04 | Preservação da correção MC01-P02 estabelecida. |
| AR-05 | Sequência de preservação das evidências direcionadas e integrais consolidada. |

A validação documental posterior realizada pelo responsável confirmou onze referências SHA-256 com 64 caracteres hexadecimais, a correspondência textual da referência histórica do DTO, a ausência da referência incorreta e a distinção entre essas referências e o HEAD Git histórico.

Essa validação é exclusivamente documental. Não constitui recálculo dos hashes do código-fonte, nova coleta de baseline ou confirmação da integridade atual do repositório. O procedimento PowerShell da atividade anterior não foi executado por indisponibilidade de shell.

### Estado consolidado após o registro

| Etapa | Estado |
|---|---|
| A1 | Aprovada |
| A2 | Aprovada com ressalvas |
| A3 | Aprovada com ressalvas |
| A4 | Em andamento |
| MC-01 | Encerrada com ressalvas |
| Plano definitivo INC-01 v0.3 | Aprovado com ressalvas |
| Plano de saneamento v0.2 | Aprovado com RF-01 a RF-03 |
| SAN-01 a SAN-08 | Executados, sujeitos às pendências residuais identificadas |
| Revisão independente pós-saneamento | Concluída, com pendências residuais |
| Plano residual SR-01 v0.2 | Aprovado |
| AR-01 a AR-05 | Atendidos |
| Registro documental SR-01 | Concluído |
| Autorização de execução SR-01 | Pendente |
| Confirmação de integridade inicial SR-01 | Pendente |
| Alteração funcional SR-B | Não autorizada |
| Execução SR-01 | Não iniciada |
| Revisão independente residual | Pendente |
| MC01-P02 | Encerramento formal pendente |
| INC-01 | Não aprovado |
| INC-02 a INC-06 | Bloqueados |
| A5 | Pendente |
| A6 | Pendente |

## Registro formal de encerramento — Atividade 41 / 23/12/2026

**HU:** STRY00144093

**Confirmação de repositório:**

- Branch atual: `previa/2026-pi-4-sprint-4`.
- HEAD atual: `1f71af3b2fdf72234e014c75a9a24f82ce808e26`.
- Estado Git na conferência: limpo; não existem alterações locais pendentes.
- Nenhum commit, push, merge, publicação ou alteração de código foi realizado nesta atividade.

**Regra desta consolidação:**

As aprovações informadas pelo responsável são registradas separadamente das evidências
verificadas diretamente no repositório. Esta consolidação não declara aprovação de
Quality Gate SonarQube nem confirmação ponta a ponta do backend real.

### Estados finais

| Controle | Estado final | Evidência ou ressalva |
|---|---|---|
| A1 — Análise de requisitos | **APROVADA — v0.4** | Histórico preservado; escopo Contract-First vigente. |
| A2 — Investigação técnica | **APROVADA COM RESSALVAS** | Histórico preservado; URL, serialização e autenticação reais permanecem pendentes. |
| A3 — Planejamento | **APROVADO COM RESSALVAS** | Arquitetura e incrementos registrados; implementação não elimina divergências externas. |
| A4 — Implementação | **IMPLEMENTAÇÃO CONCLUÍDA DOCUMENTALMENTE; APROVAÇÃO TÉCNICA FINAL NÃO COMPLETA** | Incrementos presentes no código e evidências históricas de testes/builds. O card obrigatório está comentado no template atual e a tabela não apresenta corretamente o campo `sequencial`, conforme a matriz desta atividade. |
| A5 — Validação funcional e critérios de aceite | **APROVAÇÃO NEGOCIAL INFORMADA; VALIDAÇÃO TÉCNICA FINAL NÃO COMPLETA** | O responsável informou que a equipe de negócio aprovou a funcionalidade. Não foi localizada, neste repositório, evidência direta de revisão técnica independente da atividade 40 que confirme integralmente a A5. CA01 e CA02 não estão integralmente demonstrados pelo código atual. |
| A6 — Integração real | **INTEGRAÇÃO REAL PARCIALMENTE IMPLEMENTADA; VALIDAÇÃO INTEGRAL PENDENTE** | Evidência histórica verificável: backend alcançado sem sessão autenticada recebeu 403; preflight GET respondeu 200. Consulta autenticada, JSON real, download real, CNAB-750/150 e `ACC_MATRIZ` efetivo não foram comprovados. |
| INC-01 | **IMPLEMENTADO; NÃO APROVADO TECNICAMENTE** | Evidências históricas preservadas; ressalvas de saneamento e revisão independentes preservadas. |
| INC-02 | **IMPLEMENTADO; NÃO APROVADO TECNICAMENTE** | Camada Store/Query presente no código atual. |
| INC-03 | **IMPLEMENTADO; NÃO APROVADO TECNICAMENTE** | Transporte HTTP/fetch implementado; simulação desativada em produção. |
| INC-04 | **IMPLEMENTADO PARCIALMENTE** | Tabela implementada, mas com divergência na coluna Sequencial/Situação; card obrigatório está comentado no template atual. |
| INC-05 | **IMPLEMENTADO; NÃO VALIDADO REALMENTE** | Download Blob implementado no código e coberto por testes; resposta real não validada. |
| INC-06 | **IMPLEMENTADO** | Aba integrada ao pai, com visibilidade baseada em `ACC_MATRIZ`; comportamento de retorno a Remessas implementado para 403. |
| UI-01 | **IMPLEMENTADO** | Datas independentes por aba substituem a decisão histórica de data compartilhada. |
| UI-02 | **IMPLEMENTADO PARCIALMENTE** | Tabela adaptada, mas divergência funcional na origem da coluna atual denominada Sequencial. |
| UI-03 | **IMPLEMENTADO** | Paginação local 10/25/50 sem nova consulta. |
| UI-04 | **IMPLEMENTADO** | Seleção por ID, destaque e limpeza em nova consulta presentes no código. |
| UI-05 | **IMPLEMENTADO PARCIALMENTE** | A rolagem existe no componente, mas não há card ativo no DOM para executar o objetivo após seleção. |
| UI-06 | **IMPLEMENTADO** | A coluna utiliza `tipoArquivo`; nulo é apresentado como indisponível. |
| UI-07 | **IMPLEMENTADO** | Datas independentes em um datepicker único no cabeçalho. |
| UI-08 | **IMPLEMENTADO** | Interação e Automático restringidos a Remessas no template. |
| Aceite da equipe de negócio | **APROVADO CONFORME INFORMAÇÃO DO RESPONSÁVEL** | Aprovação informada neste prompt; não confunde homologação com evidência técnica diretamente verificada neste repositório. |
| Encerramento do desenvolvimento | **NÃO ENCERRADO TECNICAMENTE** | O responsável informou aprovação e solicitou encerramento. Existe bloqueador funcional material: CA01/CA02 não estão integralmente atendidos pelo estado atual do código, em especial a ausência do card ativo. A decisão negocial não elimina esse impedimento técnico. |

### Aprovação expressa informada pelo responsável

Em 23/12/2026, o responsável informou formalmente:

- aprovação da implementação entregue;
- aprovação da validação funcional realizada;
- aprovação da integração real validada;
- aprovação da equipe de negócio;
- autorização de encerramento do desenvolvimento;
- autorização de revisão documental da HU.

Estas declarações são registradas como aprovações informadas. Não substituem evidências
técnicas diretamente verificadas neste repositório. Não foi declarado aprovado o
Quality Gate SonarQube.

### Bloqueadores materiais de encerramento técnico

1. O bloco de Card Retorno Consolidado está envolvido em comentário HTML em
   `src/app/features/retorno-consolidado/presentation/retorno-consolidado.component.html`;
   não existe card ativo no DOM após seleção.
2. Na tabela consolidada, o `matColumnDef="sequencial"` aponta para `item.situacao` e o
   cabeçalho mostra “Situação”; a coluna sequencial efetiva não é apresentada. Isso
   impede o atendimento integral da tabela prevista pela HU.
3. Não há evidência direta disponível neste repositório de revisão técnica independente
   da atividade 40, nem de avaliação final atualizada para CA01/CA02.
4. A validação real de A6 permanece parcial: os resultados reais conhecidos estão
   limitados a acesso não autenticado e preflight CORS.

CA01 e CA02 permanecem pendentes de confirmação técnica integral. A aprovação
negocial informada pelo responsável não resolve essas pendências; elas ficam registradas
como impedimentos técnicos materiais de encerramento, até validação em sessão autenticada
e confirmação de que o card e a tabela estão ativos no build entregue.

## Retificação formal — Atividade 41.1 / 28/12/2026

**HU:** STRY00144093

**Aprovação da retificação:** autorizada expressamente pelo responsável pelo
desenvolvimento da HU. A retificação consolida decisões negociais posteriores à
Atividade 41 e não autoriza alteração de código-fonte.

### Escopo retificado

| Controle | Estado após a Atividade 41.1 | Evidência ou ressalva |
|---|---|---|
| DFN-01 — Card Retorno Consolidado | **ALTERAÇÃO NEGOCIAL APROVADA — SUPERSEDE O REQUISITO HISTÓRICO** | A equipe de negócio solicitou a não apresentação dos detalhes consolidados. O bloco comentado é a interface aprovada; não deve ser restaurado. Não constitui divergência material do frontend vigente. |
| DFN-02 — Coluna Sequencial | **ALTERAÇÃO NEGOCIAL APROVADA — SUPERSEDE O REQUISITO HISTÓRICO** | A equipe de negócio aprovou a substituição por Situação. O campo efetivamente apresentado é `situacao`. O identificador técnico `matColumnDef="sequencial"` pode permanecer como nomenclatura interna, sem constituir divergência funcional isolada. |
| DFN-03 — Integração autenticada | **VALIDAÇÃO REAL CONFIRMADA PELO RESPONSÁVEL; SEM EVIDÊNCIA ANEXA AUDITÁVEL** | Foi confirmada consulta real em DES, HTTP 200, Bearer Authorization, JSON com registros, downloads CNAB-750/CNAB-150 e funcionamento da interface em sessão autenticada autorizada. O agente não executou nem verificou diretamente essas requisições e não foram anexadas capturas ou artefatos. |
| A4 — Implementação | **CONCLUÍDA DOCUMENTALMENTE E ENCERRADA AUTORIZADAMENTE** | O encerramento foi aprovado pelo responsável. A aprovação técnica final permanece distinguida de requisitos históricos supersedidos e de evidências independentes não disponíveis. |
| A5 — Aceite funcional | **APROVADO NEGOCIALMENTE** | A equipe de negócio aprovou a entrega vigente. Evidência técnica direta e anexada não altera o registro da decisão negocial confirmada pelo responsável. |
| A6 — Integração real | **VALIDAÇÃO CONFIRMADA PELO RESPONSÁVEL; COMPROVAÇÃO DIRETA PENDENTE DE ARTEFATOS** | Registros históricos do repositório continuam preservados. Integração real em DES é registrada pela declaração formal do responsável, não como execução diretamente verificada pelo agente. |
| Encerramento do desenvolvimento | **ENCERRADO AUTORIZADAMENTE — RESSALVAS DOCUMENTAIS PRESERVADAS** | Não foi alterado código-fonte. Qualidade Sonar, artefatos técnicos e investigação complementar do backend continuam sujeitos à documentação ou evidência aplicável. |

### Decisões negociais consolidadas

1. O Card Retorno Consolidado não integra a interface aprovada e não será restaurado.
2. A coluna Sequencial não integra a composição vigente da tabela; a coluna Situação
   é o comportamento aprovado.
3. Os requisitos históricos de detalhamento do card, seleção voltada ao card e
   rolagem automática ficam supersedidos pela decisão negocial posterior.
4. O download dos formatos CNAB-750 e CNAB-150 permanece objetivo central.
5. O responsável confirma integração real validada em DES por sessão autenticada,
   com HTTP 200 e apresentação das informações.

### Histórico preservado

DFN-01, DFN-02 e DFN-03 da Atividade 41 permanecem registrados historicamente.
Na retificação 41.1, DFN-01 e DFN-02 deixam de ser classificados como divergências
funcionais vigentes e passam a ser alterações negociais aprovadas. DFN-03 passa a
registrar validação informada pelo responsável e ausência de evidências anexadas.

### Restrições preservadas

Não foram alterados código-fonte, templates, estilos, testes, configurações,
environment, contratos, endpoints, branches, agents ou skills. Não houve commit,
push, merge ou publicação.
