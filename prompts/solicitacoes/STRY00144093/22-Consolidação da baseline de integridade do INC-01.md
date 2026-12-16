# STRY00144093 — Consolidação da baseline de integridade do INC-01

## 1. Objetivo

Atue como agente `feature-reviewer`, utilizando a skill `acceptance-validation`.

Realize exclusivamente o registro documental da aceitação da baseline de integridade do INC-01 como referência operacional para as futuras atividades de saneamento.

Esta atividade não constitui autorização para implementação, saneamento ou aprovação do INC-01.

## 2. Fontes obrigatórias

Consulte:

- `.github/copilot-instructions.md`;
- instruções específicas aplicáveis ao desenvolvimento incremental e à validação;
- `docs/context/feature-development-workflow.md`;
- `docs/work-items/STRY00144093/approvals.md`;
- `docs/work-items/STRY00144093/inc-01-implementation-plan.md`;
- relatório da complementação das evidências de integridade produzido anteriormente;
- manifesto de integridade original, caso permaneça disponível.

Confirme os estados vigentes.

Não invente informações ausentes.

## 3. Decisão do responsável

O responsável autoriza a aceitação da baseline coletada na atividade anterior como referência operacional para a preparação do saneamento do INC-01, com ressalvas quanto à comprovação histórica e à conferência independente da integridade dos artefatos.

O repositório local e os arquivos originais utilizados na coleta constituem a referência técnica para as verificações de integridade.

A execução do saneamento permanece condicionada à autorização específica do responsável e à confirmação dos hashes originais antes de qualquer alteração.

## 4. Resultados da coleta original

Preserve os resultados registrados na atividade anterior:

- Dez arquivos do INC-01 identificados.
- Tamanhos individuais registrados.
- Hashes SHA-256 registrados.
- Condição de rastreamento Git identificada.
- Baseline complementar do HTML legado registrada.
- LCOV identificado e analisado.
- XML identificado e analisado.
- Manifesto de integridade produzido.
- Pacote ZIP produzido e verificado.
- Preservação do workspace relatada.
- Igualdade dos hashes iniciais e finais relatada.

Preserve a identificação histórica da baseline:

- HU: STRY00144093.
- Branch: `feat/prototipo-consolidado`.
- HEAD: `ac858fca49ae4aab4d92b583eb936b42e30f9d16`.
- Pacote: `STRY00144093-INC01-baseline-pre-saneamento.zip`.
- Tamanho registrado: 154356 bytes.
- SHA-256 registrado: `FCFA683DAD13591D08FC5BC28A300F9303591CD870361FC68187B5169F81C850`.

Não declare que essas informações foram recalculadas nesta atividade.

## 5. Critérios de integridade

Estabeleça como critérios vigentes:

- Os hashes SHA-256 devem ser calculados diretamente sobre os arquivos originais do repositório.
- Cada hash deve possuir exatamente 64 caracteres hexadecimais.
- Os caminhos relativos e tamanhos dos arquivos devem ser registrados.
- O estado de rastreamento Git deve ser identificado.
- A comparação de integridade deve utilizar a baseline original.
- As verificações devem ocorrer antes e depois das alterações autorizadas.
- Divergências não autorizadas devem ser investigadas e reportadas antes do prosseguimento.

A baseline atual não comprova retroativamente a preservação dos arquivos durante todas as atividades anteriores.

A correspondência binária integral em conferência independente permanece não comprovada.

Preserve essa ressalva, sem atribuir causas não demonstradas.

Não declare que todas as divergências anteriormente identificadas foram resolvidas.

## 6. Classificação da baseline

Registre a seguinte classificação:

**BASELINE DO INC-01 ACEITA COMO REFERÊNCIA OPERACIONAL, COM RESSALVAS DE COMPROVAÇÃO DE INTEGRIDADE.**

A complementação das evidências é considerada suficiente para a preparação do saneamento.

A execução futura do saneamento permanece condicionada à confirmação dos hashes originais e à autorização expressa do responsável.

Não declare a baseline integralmente comprovada por revisão independente.

Não realize nova coleta nesta atividade.

## 7. Controles obrigatórios anteriores ao saneamento

Registre que o agente executor deverá, antes de qualquer alteração:

1. Identificar os dez arquivos autorizados do INC-01.
2. Recalcular individualmente seus hashes SHA-256.
3. Validar programaticamente o formato dos hashes.
4. Comparar os resultados com a baseline original.
5. Comparar os tamanhos individuais dos arquivos.
6. Verificar o estado Git.
7. Verificar o hash e o tamanho do HTML legado corrigido pela MC-01.
8. Identificar divergências existentes antes do saneamento.
9. Interromper a execução diante de divergências não autorizadas.
10. Reportar eventuais impedimentos ao responsável.

A confirmação deverá ocorrer antes da primeira alteração de código.

Nesta atividade, apenas registre essas exigências.

## 8. Controles obrigatórios posteriores ao saneamento

Registre que, após a futura execução autorizada, o agente deverá:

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

Esses controles não substituem os critérios estabelecidos no plano definitivo INC-01 v0.3.

## 9. Preservação da MC01-P02

Mantenha o encaminhamento documental da MC01-P02 ao SAN-08.

Preserve o diagnóstico registrado:

- Artefato: `reports/sonarqubeTestReport.xml`.
- Natureza: XML sintaticamente inválido.
- Presença de caractere U+0000.
- Associação identificada na revisão anterior: caso parametrizado C04 de `retorno-consolidado-http.config.spec.ts`.
- Impacto: impossibilidade de declarar válido o relatório XML destinado ao SonarQube.

A correção futura deverá preservar os valores testados, as asserções e a finalidade dos testes, evitando a inclusão de caracteres de controle em suas descrições.

Não implemente essa correção.

Não sanitize manualmente o XML.

Não altere o reporter ou a configuração Jest.

## 10. Preservação dos critérios técnicos

A aceitação operacional da baseline:

- Não altera o plano definitivo INC-01 v0.3.
- Não altera as decisões DI-01 a DI-07.
- Não elimina as pendências SAN-01 a SAN-08.
- Não reduz a cobertura mínima exigida.
- Não dispensa a compilação dos dez arquivos.
- Não dispensa os testes direcionados.
- Não dispensa a regressão integral.
- Não dispensa os builds previstos.
- Não dispensa a validação dos artefatos.
- Não dispensa a revisão técnica independente.
- Não constitui aprovação do INC-01.
- Não autoriza incrementos posteriores.

Preserve todas as decisões e ressalvas anteriormente aprovadas.

## 11. Escopo documental autorizado

Atualize exclusivamente:

`docs/work-items/STRY00144093/approvals.md`

Acrescente uma seção denominada:

### Consolidação da baseline de integridade do INC-01

Registre:

- Data efetiva da decisão.
- Aceitação operacional da baseline.
- Referências históricas da coleta.
- Critérios vigentes de integridade.
- Limitações da comprovação.
- Controles obrigatórios anteriores ao saneamento.
- Controles obrigatórios posteriores ao saneamento.
- Preservação da MC01-P02.
- Preservação dos gates.

Preserve integralmente o histórico existente.

Utilize linguagem estritamente técnica, objetiva e impessoal.

Não inclua informações que não sejam necessárias ao controle técnico da HU.

Não crie documentos adicionais.

Não altere o plano definitivo v0.3.

## 12. Estados vigentes

| Controle | Estado |
|---|---|
| A1 | Aprovada |
| A2 | Aprovada |
| A3 | Aprovada |
| A4 | Em andamento |
| MC-01 | Encerrada com ressalvas |
| Plano INC-01 v0.3 | Aprovado com ressalvas |
| Baseline INC-01 | Aceita operacionalmente com ressalvas |
| Confirmação dos hashes antes do saneamento | Obrigatória |
| Preparação do saneamento | Liberada |
| SAN-01 a SAN-08 | Execução não autorizada |
| INC-01 | Implementado, não aprovado |
| INC-02 a INC-06 | Bloqueados |
| A5 | Pendente |
| A6 | Pendente |

A aceitação operacional da baseline permite exclusivamente a preparação do saneamento.

Não autoriza sua execução.

## 13. Restrições absolutas

Não está autorizado:

- Alterar código-fonte.
- Alterar arquivos de teste.
- Alterar o HTML legado.
- Alterar configurações.
- Alterar dependências.
- Alterar thresholds de cobertura.
- Alterar o plano definitivo v0.3.
- Alterar instruções, agentes ou skills.
- Executar testes.
- Executar builds.
- Executar compilação TypeScript.
- Regenerar LCOV ou XML.
- Realizar nova coleta de hashes.
- Recriar a baseline.
- Gerar novos pacotes de evidências.
- Executar SAN-01 a SAN-08.
- Realizar chamadas HTTP reais.
- Instalar ferramentas.
- Realizar commit, push ou operações destrutivas.
- Aprovar o INC-01.
- Iniciar INC-02 a INC-06.
- Iniciar A5 ou A6.

A autorização é exclusivamente documental.

## 14. Verificação posterior à edição

Releia integralmente o `approvals.md` atualizado.

Confirme:

- Preservação do histórico.
- Registro correto da aceitação operacional da baseline.
- Preservação das limitações de integridade.
- Obrigatoriedade da confirmação dos hashes antes do saneamento.
- Registro dos controles posteriores ao saneamento.
- Preservação da MC01-P02 no SAN-08.
- Preservação dos critérios técnicos.
- Ausência de autorização de implementação.
- Preservação de todos os gates.

Não utilize exclusivamente `git diff` para comprovar a edição documental, considerando a possibilidade de documentos ignorados pelo Git.

Caso não consiga realizar a edição autorizada, informe o impedimento sem declarar o registro concluído.

## 15. Relatório final obrigatório

Apresente:

1. Resumo executivo.
2. Skills e instruções consultadas.
3. Documentos consultados.
4. Documento efetivamente modificado.
5. Classificação vigente da baseline.
6. Referências históricas preservadas.
7. Limitações de comprovação.
8. Controles anteriores ao saneamento.
9. Controles posteriores ao saneamento.
10. Preservação da MC01-P02.
11. Matriz atualizada dos gates.
12. Verificação posterior à edição.
13. Operações não realizadas.
14. Bloqueadores, divergências ou limitações.

Se o registro for concluído corretamente, finalize com:

**CONSOLIDAÇÃO DOCUMENTAL DA BASELINE CONCLUÍDA.**

**BASELINE DO INC-01 ACEITA COMO REFERÊNCIA OPERACIONAL, COM RESSALVAS DE COMPROVAÇÃO DE INTEGRIDADE.**

**PREPARAÇÃO DO SANEAMENTO LIBERADA — EXECUÇÃO NÃO AUTORIZADA.**

**INC-02 BLOQUEADO.**

Encerre sua atuação imediatamente após o relatório, aguardando nova instrução expressa do responsável.