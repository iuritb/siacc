# STRY00144093 — Registro de aprovação do plano de saneamento INC-01 v0.2

## 1. Objetivo

Atue como agente `feature-architect`, utilizando as skills:

- `feature-design`;
- `acceptance-validation`.

Realize exclusivamente o registro documental da aprovação do plano de saneamento INC-01 v0.2, incorporando as ressalvas RF-01 a RF-03 expressamente aceitas pelo responsável.

Esta atividade não autoriza a execução do saneamento.

## 2. Fontes obrigatórias

Consulte:

- `.github/copilot-instructions.md`;
- instruções específicas aplicáveis;
- `docs/context/feature-development-workflow.md`;
- `docs/work-items/STRY00144093/approvals.md`;
- `docs/work-items/STRY00144093/inc-01-implementation-plan.md`;
- `docs/work-items/STRY00144093/inc-01-sanitation-plan.md`.

Confirme que o plano de saneamento está na versão v0.2 e que seu estado atual corresponde à proposta consolidada aguardando aprovação.

Caso exista divergência documental relevante, interrompa a atividade e informe o responsável.

## 3. Decisão expressa do responsável

Registre integralmente a seguinte decisão:

> Aprovo o plano de saneamento INC-01 v0.2 com as ressalvas RF-01 a RF-03. Autorizo exclusivamente o registro documental da aprovação. A execução do saneamento permanece não autorizada.

Data da aprovação: 16/12/2026.

Classificação:

**PLANO DE SANEAMENTO INC-01 v0.2 — APROVADO COM RESSALVAS RF-01 A RF-03.**

A aprovação não constitui autorização para alteração de código ou execução de qualquer saneamento.

## 4. RF-01 — Evidência insuficiente de H15

Preserve a ressalva referente à comprovação integral do grupo H15.

O teste existente demonstra o tratamento de campos adicionais, mas a evidência documental apresentada não comprova especificamente todos os comportamentos relacionados a propriedades especiais.

Estabeleça que:

- H15 permanece sob ressalva.
- O requisito original do plano definitivo v0.3 deverá prevalecer.
- A futura execução autorizada deverá verificar a suficiência dos testes existentes.
- Eventuais complementações deverão permanecer dentro do escopo originalmente aprovado.
- A revisão técnica independente deverá confirmar o atendimento integral do grupo.
- A classificação atual não poderá ser utilizada como justificativa para dispensar sua validação.

Não altere testes nesta atividade.

## 5. RF-02 — Interpretação correta de S05 e S06

Registre a interpretação normativa do comportamento lazy e dos erros reativos.

### Na criação do Observable

- Nenhuma exceção síncrona deverá ocorrer.
- Nenhuma requisição HTTP deverá ser iniciada.

### Antes da inscrição

- Nenhuma requisição deverá ocorrer.
- Nenhuma emissão deverá ocorrer.

### Após a inscrição com argumento inválido

- O Observable deverá emitir o erro reativo local esperado.
- O erro deverá possuir classificação `argument`.
- Nenhuma requisição HTTP deverá ser iniciada.

Essa interpretação prevalece sobre eventuais imprecisões de redação presentes na matriz do plano v0.2.

Não altere a implementação do serviço ou seus testes.

## 6. RF-03 — Confirmação obrigatória da baseline

Registre que as referências históricas de integridade foram incorporadas ao plano v0.2.

A disponibilidade documental dessas referências não comprova a correspondência binária com os arquivos atuais.

Antes da primeira alteração da futura execução autorizada, será obrigatório:

1. Identificar os dez arquivos do INC-01.
2. Recalcular individualmente seus hashes SHA-256.
3. Confirmar os tamanhos individuais.
4. Comparar os resultados com as referências históricas.
5. Confirmar o hash e o tamanho do HTML legado corrigido pela MC-01.
6. Registrar o estado Git e o estado inicial do workspace.
7. Identificar eventuais divergências.
8. Interromper a execução diante de divergências não autorizadas.
9. Submeter os impedimentos ao responsável.

Não substitua silenciosamente os valores históricos.

Não recrie a baseline.

Não execute essas verificações nesta atividade.

## 7. Preservação do escopo aprovado

Registre a aprovação das categorias de alteração estabelecidas no plano v0.2.

### Categoria A — Alterações previstas

- `retorno-consolidado.helpers.ts`;
- `retorno-consolidado.helpers.spec.ts`;
- `retorno-consolidado-http.config.spec.ts`;
- `retorno-consolidado.service.spec.ts`.

### Categoria B — Alterações condicionais

- `retorno-consolidado-dto.model.ts`;
- `retorno-consolidado-http.config.ts`.

As futuras alterações nesses arquivos dependerão de necessidade técnica demonstrada e autorização de execução do saneamento.

### Categoria C — Preservação obrigatória

- `retorno-consolidado.model.ts`;
- `retorno-consolidado.contracts.ts`;
- `retorno-consolidado-error.model.ts`;
- `retorno-consolidado.service.ts`.

Qualquer alteração futura nesses arquivos exigirá autorização complementar.

O HTML legado corrigido pela MC-01 e os arquivos externos ao escopo permanecem protegidos.

A aprovação das categorias não autoriza sua alteração imediata.

## 8. Preservação dos critérios técnicos

A aprovação do plano v0.2 não modifica:

- O plano definitivo INC-01 v0.3.
- As decisões DI-01 a DI-07.
- A arquitetura aprovada em A3.
- O contrato backend documentado.
- A obrigatoriedade de tratamento de SAN-01 a SAN-08.
- A matriz dos 33 grupos de testes.
- A compilação efetiva dos dez arquivos.
- A cobertura mínima de 80% por arquivo executável e métrica aplicável.
- A regressão integral.
- Os dois builds previstos.
- A validação dos artefatos LCOV e XML.
- A obrigatoriedade da revisão técnica independente.
- As ressalvas anteriormente aprovadas.

Preserve a MC01-P01 como aceita.

Preserve a MC01-P02 como pendência encaminhada ao SAN-08.

Não declare aprovação do Quality Gate do SonarQube.

## 9. Atualizações documentais autorizadas

Somente os dois documentos abaixo poderão ser modificados.

### 9.1 approvals.md

Caminho:

`docs/work-items/STRY00144093/approvals.md`

Acrescente uma seção denominada:

### Aprovação do plano de saneamento INC-01 v0.2

Registre:

- Data da aprovação.
- Decisão expressa do responsável.
- Classificação do plano.
- Ressalvas RF-01 a RF-03.
- Categorias A, B e C.
- Preservação dos critérios técnicos.
- Pré-condição obrigatória de integridade.
- Ausência de autorização de execução.
- Estados vigentes dos gates.

Preserve integralmente o histórico anterior.

Atualize somente os controles de estado vigente diretamente afetados pela aprovação.

### 9.2 inc-01-sanitation-plan.md

Caminho:

`docs/work-items/STRY00144093/inc-01-sanitation-plan.md`

Mantenha a versão v0.2.

Atualize o estado para:

**APROVADO COM RESSALVAS RF-01 A RF-03 — EXECUÇÃO NÃO AUTORIZADA.**

Atualize a seção de controle de aprovação com:

- Data.
- Decisão expressa do responsável.
- Ressalvas RF-01 a RF-03.
- Referência ao registro correspondente em `approvals.md`.
- Indicação de que a autorização de execução permanece pendente.

Atualize o histórico documental para registrar a aprovação, sem criar uma nova versão técnica.

Não reescreva as seções técnicas do plano.

As ressalvas registradas deverão prevalecer sobre eventuais imprecisões de redação existentes.

## 10. Estados vigentes após o registro

| Controle | Estado |
|---|---|
| A1 | Aprovada |
| A2 | Aprovada com ressalvas |
| A3 | Aprovada com ressalvas |
| A4 | Em andamento |
| MC-01 | Encerrada com ressalvas |
| Plano definitivo INC-01 v0.3 | Aprovado com ressalvas |
| Baseline INC-01 | Aceita operacionalmente com ressalvas |
| Plano de saneamento INC-01 v0.2 | Aprovado com RF-01 a RF-03 |
| Autorização de execução | Pendente |
| Confirmação da integridade inicial | Obrigatória e pendente |
| SAN-01 a SAN-08 | Execução não autorizada |
| INC-01 | Implementado, não aprovado |
| INC-02 a INC-06 | Bloqueados |
| A5 | Pendente |
| A6 | Pendente |

Não antecipe nenhuma transição adicional.

## 11. Restrições absolutas

Não está autorizado:

- Alterar código-fonte.
- Alterar arquivos de teste.
- Alterar o HTML legado.
- Alterar configurações.
- Alterar dependências.
- Alterar thresholds.
- Alterar o plano definitivo INC-01 v0.3.
- Alterar instruções, agentes ou skills.
- Alterar seções técnicas do plano de saneamento.
- Executar testes.
- Executar builds.
- Executar compilação.
- Recalcular hashes.
- Recriar a baseline.
- Regenerar LCOV ou XML.
- Executar SAN-01 a SAN-08.
- Realizar chamadas HTTP reais.
- Instalar ferramentas.
- Realizar commit, push ou operações destrutivas.
- Aprovar o INC-01.
- Iniciar INC-02 a INC-06.
- Iniciar A5 ou A6.

Não crie documentos adicionais no repositório.

Utilize linguagem estritamente técnica, objetiva e impessoal.

Inclua somente informações necessárias ao controle técnico da HU.

## 12. Verificação posterior

Releia integralmente os dois documentos atualizados.

Confirme:

- Preservação do histórico de aprovações.
- Registro fiel da decisão do responsável.
- Manutenção da versão v0.2.
- Registro integral das três ressalvas.
- Preservação das seções técnicas.
- Preservação das categorias A, B e C.
- Preservação das referências históricas da baseline.
- Ausência de autorização de execução.
- Preservação dos gates.
- Ausência de alterações documentais não autorizadas.

Não utilize exclusivamente `git diff` para comprovar alterações documentais, considerando a possibilidade de arquivos ignorados pelo Git.

Caso não consiga concluir alguma edição autorizada, informe o impedimento sem declarar o registro integralmente concluído.

## 13. Relatório final obrigatório

Apresente:

1. Resumo executivo.
2. Skills e instruções consultadas.
3. Documentos consultados.
4. Documentos efetivamente modificados.
5. Decisão registrada.
6. Ressalvas RF-01 a RF-03.
7. Categorias de alteração preservadas.
8. Critérios técnicos preservados.
9. Situação da pré-condição de integridade.
10. Matriz atualizada dos gates.
11. Verificação posterior à edição.
12. Operações não realizadas.
13. Divergências, limitações ou bloqueadores.

Caso o registro seja concluído corretamente, finalize com:

**REGISTRO DOCUMENTAL DA APROVAÇÃO CONCLUÍDO.**

**PLANO DE SANEAMENTO INC-01 v0.2 APROVADO COM RESSALVAS RF-01 A RF-03.**

**EXECUÇÃO DO SANEAMENTO NÃO AUTORIZADA.**

**INC-01 NÃO APROVADO.**

**INC-02 BLOQUEADO.**

Encerre a atividade imediatamente após o relatório, aguardando nova autorização expressa do responsável.