# STRY00144093 — Consolidação do plano de saneamento INC-01 v0.2

## 1. Objetivo

Revise o documento `docs/work-items/STRY00144093/inc-01-sanitation-plan.md`, atualmente na versão v0.1, incorporando as ressalvas RS-01 a RS-08 identificadas pelo responsável durante a revisão documental.

Incorpore também as referências históricas de integridade fornecidas neste prompt.

Produza a versão v0.2 do plano.

Esta atividade é exclusivamente documental e investigativa.

Não execute o saneamento.

## 2. Referências normativas

Preserve:

- Plano definitivo INC-01 v0.3.
- Decisões DI-01 a DI-07.
- Arquitetura aprovada em A3.
- Contrato backend documentado.
- Matriz original dos 33 grupos de testes.
- Registro de aprovações vigente.
- Ressalvas da revisão independente do INC-01.
- Aprovação da MC-01.
- Encaminhamento da MC01-P02 ao SAN-08.

Não substitua requisitos aprovados por inferências.

## 3. RS-01 — Precisão do diagnóstico SAN-01

Corrija a seção de defeitos comprovados.

O comportamento inadequado de `validarTextoOpcional` relacionado à aceitação de `undefined` foi identificado nos campos:

- `nomeArquivo`;
- `tipoArquivo`;
- `situacao`.

Não atribua automaticamente esse defeito aos campos numéricos e temporais.

Para `dataHoraProcessamento`, `dataHoraSituacao`, `convenio` e `sequencial`, diferencie:

- Comportamento efetivamente observado no código.
- Lacunas de testes.
- Defeitos comprovados, caso existam.

Preserve a exigência de rejeição de propriedades explicitamente indefinidas em todos os campos aplicáveis.

## 4. RS-02 — Classificação de S01

Reclassifique S01 como parcialmente conforme enquanto não estiver comprovada a totalidade dos cenários previstos.

A complementação deverá demonstrar que:

- A criação do Observable não dispara requisições.
- Argumentos válidos não disparam requisições antes da inscrição.
- Argumentos inválidos não provocam exceção síncrona na criação do Observable.
- Argumentos inválidos não disparam requisições antes da inscrição.
- Consulta e download respeitam o comportamento lazy aprovado.

Não trate a complementação como opcional.

## 5. RS-03 — Classificação de S04

Reclassifique S04 como parcialmente conforme.

Exija evidências explícitas de:

- Erro reativo local.
- Classificação `configuration`.
- Ausência de requisição HTTP.
- Comportamento equivalente em consulta e download.
- Ausência de fallback silencioso.

Não considere suficiente a mera verificação de que o erro pertence à classe esperada.

Confronte também S05 e S06 com as exigências originais de classificação de erro, sem ampliar arbitrariamente a matriz.

## 6. RS-04 — Responsabilidade de S07

Corrija a classificação de S07.

A ausência de validação estrutural ou integração do DTO no serviço HTTP não constitui defeito desse grupo.

O serviço HTTP deve preservar a resposta de consulta como `unknown`.

A validação estrutural pertence aos helpers.

A utilização efetiva do DTO deverá ser resolvida pelo SAN-02 na cadeia de validação, sem modificar indevidamente a responsabilidade do serviço.

Classifique S07 como conforme caso os requisitos originais estejam integralmente comprovados.

Não implemente Query, Gateway ou Store.

## 7. RS-05 — Reavaliação de H15

Reavalie a classificação de H15.

Identifique os casos existentes relacionados a:

- Campos adicionais.
- Preservação dos oito campos previstos.
- Ausência de propagação de propriedades extras.
- Ausência de sobrescrita por propriedades especiais.

Confronte o apontamento anterior relacionado a `__proto__` com o requisito original.

Se a conformidade integral estiver comprovada, apresente a evidência específica.

Caso contrário, classifique H15 como parcialmente conforme e estabeleça a complementação necessária.

Não transforme o teste em uma ampliação de escopo sem relação com o plano aprovado.

## 8. RS-06 — Evidências de cobertura

Corrija a associação entre métricas e fontes de evidência:

| Métrica | Fonte |
|---|---|
| Statements | Relatório textual de cobertura individual |
| Lines | LF e LH do LCOV |
| Branches | BRF e BRH do LCOV |
| Functions | FNF e FNH do LCOV |

Não declare que o LCOV convencional comprova diretamente Statements.

Preserve o mínimo de 80% por arquivo executável, em cada métrica aplicável.

Quando não houver denominador mensurável, registre a métrica como não aplicável mediante evidência.

Preserve separadamente as evidências da execução direcionada e da regressão integral, evitando que a regeneração dos relatórios elimine a identificação dos resultados anteriores.

## 9. RS-07 — Obrigatoriedade dos saneamentos

Substitua a redação que admite classificar SAN-01 a SAN-08 genericamente como não aplicáveis.

Todas as oito pendências deverão ser tratadas e possuir conclusão fundamentada.

Uma alteração de código poderá ser considerada desnecessária quando o comportamento existente estiver conforme.

Entretanto, a comprovação do requisito continuará obrigatória.

Exemplo:

SAN-07 poderá ser concluído mediante complementação de testes e comprovação dos comportamentos temporais, sem alteração dos validadores, caso não exista defeito comprovado.

Nenhum saneamento poderá ser dispensado unilateralmente.

## 10. RS-08 — Delimitação das alterações futuras

Estabeleça três categorias.

### Categoria A — Alterações previstas

- `retorno-consolidado.helpers.ts`;
- `retorno-consolidado.helpers.spec.ts`;
- `retorno-consolidado-http.config.spec.ts`;
- `retorno-consolidado.service.spec.ts`.

### Categoria B — Alterações condicionais

- `retorno-consolidado-dto.model.ts`;
- `retorno-consolidado-http.config.ts`.

Esses arquivos somente poderão ser modificados durante uma execução futura autorizada se houver necessidade técnica demonstrada e compatibilidade com o plano aprovado.

A justificativa deverá identificar a pendência atendida.

### Categoria C — Arquivos a preservar

- `retorno-consolidado.model.ts`;
- `retorno-consolidado.contracts.ts`;
- `retorno-consolidado-error.model.ts`;
- `retorno-consolidado.service.ts`.

Qualquer necessidade de alteração nesses arquivos exigirá autorização complementar do responsável.

O HTML legado corrigido pela MC-01 e todos os arquivos externos ao escopo permanecem protegidos contra alterações.

Não interprete esta classificação como autorização de execução.

## 11. Revisão da matriz dos 33 grupos

Revise integralmente:

- H01 a H15.
- C01 a C05.
- S01 a S13.

Corrija as classificações inconsistentes identificadas nas ressalvas anteriores.

Verifique também se os grupos H08, H09, H12, H13, C03 e C04 possuem todos os casos explicitamente previstos no plano definitivo v0.3.

Identifique os casos faltantes individualmente.

Não utilize descrições genéricas como substituição da matriz original.

Cada classificação deverá apresentar:

- Requisito.
- Evidência identificável.
- Estado atual.
- Lacuna.
- Correção proposta.
- Critério objetivo de aceitação.
- SAN relacionado.

Não declare conformidade integral quando houver casos obrigatórios ainda não comprovados.

## 12. Referências históricas de integridade

O responsável disponibiliza os valores históricos registrados no manifesto da complementação das evidências de integridade.

Esses valores não foram recalculados nesta atividade.

### Identificação da coleta

- HU: STRY00144093.
- Data e horário UTC: 2026-12-16T11:14:23.0629001Z.
- Branch: `feat/prototipo-consolidado`.
- HEAD: `ac858fca49ae4aab4d92b583eb936b42e30f9d16`.
- Pacote original: `STRY00144093-INC01-baseline-pre-saneamento.zip`.
- Tamanho registrado: 154356 bytes.
- SHA-256 registrado: `FCFA683DAD13591D08FC5BC28A300F9303591CD870361FC68187B5169F81C850`.

### Dez arquivos do INC-01

| Caminho relativo | Bytes | SHA-256 |
|---|---:|---|
| src/app/features/retorno-consolidado/domain/retorno-consolidado-dto.model.ts | 358 | 5DDDDBEF0744440990F559D2492E9C4B9C7AE970988D5FF063F876F2CA6B0BD2 |
| src/app/features/retorno-consolidado/domain/retorno-consolidado.model.ts | 353 | A3C725ECF4B3842BC8DD4FFB70DB7FB6E6DA5F0C5B3B039264E802341DBF0E49 |
| src/app/features/retorno-consolidado/domain/retorno-consolidado.contracts.ts | 539 | BD1FB7A7CA67245F7A641B64C5498E23249D4F6C4B328EC2B7CDD0CBD092B188 |
| src/app/features/retorno-consolidado/domain/retorno-consolidado-error.model.ts | 176 | 9B776014B7B17C7A621BCFAFC0BF88A2860135319841A89560E740810916AC24 |
| src/app/features/retorno-consolidado/domain/retorno-consolidado.helpers.ts | 7068 | B7A9B18B956AD4B4CF26D612900FAB14D82CE724D6A17EA15127357F22893368 |
| src/app/features/retorno-consolidado/domain/retorno-consolidado.helpers.spec.ts | 7614 | F66F7412F6B158AC283CC7AD0316F050FA745AB85566327186113C03E3C210F8 |
| src/app/features/retorno-consolidado/config/retorno-consolidado-http.config.ts | 2269 | C3B77ACEDFE896C43FFFE33A26BBD1E2D54F68603C0120CA8190B0675688E457 |
| src/app/features/retorno-consolidado/config/retorno-consolidado-http.config.spec.ts | 2380 | 160C47FE874333B389A67C54A017EED0FD056FCE611F16C257CFA265A0F27435 |
| src/app/services/retorno-consolidado/retorno-consolidado.service.ts | 1603 | 05069F40B88F50D75AE38DDBDA853F6830FCE612648C7F262E5620A8FB99A743 |
| src/app/services/retorno-consolidado/retorno-consolidado.service.spec.ts | 8217 | 387E32F34ACDE023E91CF8DA611A6E0E8174E7F46E78D18A68ECF54290B75DC5 |

Estado Git histórico dos dez arquivos:

- Não rastreados.
- Não ignorados.
- Sem alterações staged.
- Sem alterações unstaged em arquivos rastreados.

### HTML legado MC-01

- Caminho: `src/app/pages/relatorioremessa/relatorioremessa.component.html`.
- Tamanho: 25703 bytes.
- SHA-256: `CA70D71005AEC8270498797652EA7CBA18488276BEBE2FBFCDBF90F3EF336893`.
- Rastreado pelo Git.
- Alteração unstaged.
- Sem alteração staged.
- Não ignorado.

### Artefatos históricos

| Artefato | Bytes | SHA-256 |
|---|---:|---|
| coverage/lcov.info | 329759 | 750983F0FD0E1527ABE5918905D87EBE97338E2E58F3A890C9391F515AE24CE0 |
| reports/sonarqubeTestReport.xml | 423670 | EAA2A49DF0C8E54FB2092BC2774012B41D885292133C912C0023796114FA7AA7 |

Estado histórico dos dois artefatos:

- Rastreados pelo Git.
- Alterações unstaged.
- Sem alterações staged.
- Não ignorados.

LCOV histórico:

- 339 registros SF.
- 339 registros end_of_record.
- Referências aos quatro arquivos executáveis presentes.

XML histórico:

- Sintaticamente inválido.
- Um caractere U+0000.
- Primeiro erro registrado na linha 3068, coluna 73.
- Associação com o caso parametrizado C04.

## 13. Tratamento das referências recuperadas

Incorpore integralmente os valores históricos ao plano v0.2.

Identifique sua procedência como:

**Referências históricas do manifesto de integridade disponibilizadas pelo responsável.**

Não declare que o manifesto original foi localizado nesta atividade.

Não declare que os valores foram recalculados ou conferidos com os arquivos atuais.

Verifique documentalmente:

- Existência dos dez registros.
- Existência do registro complementar do HTML.
- Formato dos hashes.
- Correspondência dos caminhos com o escopo autorizado.
- Ausência de duplicidades.

A indisponibilidade anterior dos valores individuais deixa de constituir bloqueador documental.

Entretanto, a confirmação da correspondência com os arquivos atuais permanece pré-condição obrigatória da execução.

Classifique:

**REFERÊNCIAS HISTÓRICAS DISPONÍVEIS — CORRESPONDÊNCIA ATUAL A CONFIRMAR ANTES DO SANEAMENTO.**

Preserve as ressalvas de comprovação histórica e conferência independente.

Não recrie a baseline.

Não recalcule hashes dos arquivos nesta atividade.

## 14. Preservação da MC01-P02

Mantenha a solução de separação entre rótulo seguro e valor efetivamente testado.

Confirme que:

- O valor contendo U+0000 deverá permanecer no teste.
- O nome do teste não deverá conter U+0000.
- As asserções deverão ser preservadas.
- Outros casos que utilizem valores de controle em descrições deverão ser identificados.
- O XML deverá ser regenerado naturalmente pelo reporter durante a execução futura.

Não altere o reporter.

Não sanitize manualmente o XML.

Não altere Jest ou thresholds.

## 15. Comandos e evidências

Preserve os comandos previstos na versão v0.1, confrontando-os com os scripts e configurações existentes.

Estabeleça que cada execução futura deverá registrar:

- Comando executado.
- Código de saída.
- Resultado dos testes.
- Diagnósticos.
- Cobertura individual.
- Identificação dos artefatos produzidos.
- Ressalvas observadas.

Preserve a exigência de compilação efetiva dos dez arquivos.

Preserve os dois builds.

Não declare aprovação do Quality Gate do SonarQube sem evidência própria.

Não execute os comandos nesta atividade.

## 16. Atualização documental autorizada

Atualize exclusivamente:

`docs/work-items/STRY00144093/inc-01-sanitation-plan.md`

Nova versão:

**v0.2**

Estado:

**PROPOSTA CONSOLIDADA — AGUARDANDO REVISÃO E APROVAÇÃO DO RESPONSÁVEL.**

Inclua um histórico de revisão contendo:

- Versão v0.1.
- Versão v0.2.
- Ressalvas RS-01 a RS-08.
- Alterações documentais correspondentes.
- Incorporação das referências históricas da baseline.
- Preservação do plano definitivo v0.3.

Não altere `approvals.md`.

Não altere outros documentos.

## 17. Restrições absolutas

Não está autorizado:

- Alterar código-fonte.
- Alterar testes.
- Alterar configurações.
- Alterar dependências.
- Alterar o HTML legado.
- Alterar thresholds.
- Executar testes.
- Executar builds.
- Executar compilação.
- Regenerar artefatos.
- Recalcular hashes dos arquivos.
- Recriar a baseline.
- Executar SAN-01 a SAN-08.
- Implementar funcionalidades posteriores.
- Realizar chamadas HTTP reais.
- Instalar ferramentas.
- Realizar commit, push ou operações destrutivas.
- Aprovar o INC-01.
- Iniciar INC-02 a INC-06.
- Iniciar A5 ou A6.

Utilize linguagem estritamente técnica, objetiva e impessoal.

## 18. Relatório final obrigatório

Apresente:

1. Resumo executivo.
2. Documento atualizado.
3. Matriz de tratamento RS-01 a RS-08.
4. Classificações revisadas dos 33 grupos.
5. Alterações previstas, condicionais e arquivos preservados.
6. Referências históricas incorporadas.
7. Situação atual da pré-condição de integridade.
8. Critérios de aceitação preservados.
9. Verificação documental posterior à edição.
10. Operações não realizadas.
11. Ressalvas e bloqueadores remanescentes.
12. Decisões pendentes do responsável.

Finalize com exatamente um dos pareceres:

**PLANO DE SANEAMENTO INC-01 v0.2 — APTO À REVISÃO DO RESPONSÁVEL.**

**PLANO DE SANEAMENTO INC-01 v0.2 — APTO À REVISÃO COM RESSALVAS.**

**PLANO DE SANEAMENTO INC-01 v0.2 — INCONCLUSIVO POR IMPEDIMENTO IDENTIFICADO.**

A elaboração da versão v0.2 não constitui autorização de execução.

O INC-01 permanece não aprovado.

O INC-02 permanece bloqueado.

Encerre a atividade após o relatório.