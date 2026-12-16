# STRY00144093 — Preparação do saneamento do INC-01

## 1. Objetivo

Atue como agente `feature-architect`, utilizando as skills:

- `feature-design`;
- `acceptance-validation`;
- `backend-contract-analysis`.

Elabore o plano técnico de saneamento das pendências SAN-01 a SAN-08 do INC-01 da STRY00144093.

O plano deverá estabelecer as correções necessárias, os arquivos envolvidos, os critérios de aceitação e as evidências obrigatórias para uma futura execução supervisionada.

Esta atividade é exclusivamente investigativa e documental.

Não implemente nenhuma correção.

## 2. Estado vigente

- A1 v0.4 aprovada.
- A2 v0.2 aprovada com ressalvas.
- A3 v0.3 aprovada com ressalvas.
- A4 em andamento.
- Plano definitivo INC-01 v0.3 aprovado com ressalvas.
- INC-01 implementado, ainda não aprovado.
- MC-01 encerrada com ressalvas.
- MC01-P01 aceita pelo responsável.
- MC01-P02 encaminhada documentalmente ao SAN-08.
- Baseline aceita como referência operacional, com ressalvas de comprovação de integridade.
- Confirmação dos hashes originais obrigatória antes da execução do saneamento.
- SAN-01 a SAN-08 não autorizados para execução.
- INC-02 a INC-06 bloqueados.
- A5 e A6 pendentes.

Não altere esses estados.

## 3. Fontes obrigatórias

Consulte integralmente:

- `.github/copilot-instructions.md`;
- instruções específicas de arquitetura, TypeScript, Angular, testes, integração e desenvolvimento incremental;
- `docs/context/feature-development-workflow.md`;
- `docs/work-items/STRY00144093/approvals.md`;
- `docs/work-items/STRY00144093/inc-01-implementation-plan.md`;
- desenho técnico aprovado em A3;
- documentação do contrato backend;
- documentação das divergências do backend;
- configuração Jest;
- configuração TypeScript;
- `package.json`;
- `angular.json`;
- `sonar.properties`.

Consulte também, quando disponíveis, os registros anteriores de implementação e revisão independente do INC-01 e da MC-01.

Identifique os caminhos efetivamente existentes.

Não invente resultados históricos ou documentos ausentes.

O plano definitivo INC-01 v0.3 constitui a referência normativa principal para este saneamento.

## 4. Limites do saneamento

O escopo máximo de futuras alterações de código compreende os dez arquivos originalmente autorizados:

### Domain

1. `src/app/features/retorno-consolidado/domain/retorno-consolidado-dto.model.ts`
2. `src/app/features/retorno-consolidado/domain/retorno-consolidado.model.ts`
3. `src/app/features/retorno-consolidado/domain/retorno-consolidado.contracts.ts`
4. `src/app/features/retorno-consolidado/domain/retorno-consolidado-error.model.ts`
5. `src/app/features/retorno-consolidado/domain/retorno-consolidado.helpers.ts`
6. `src/app/features/retorno-consolidado/domain/retorno-consolidado.helpers.spec.ts`

### Configuração

7. `src/app/features/retorno-consolidado/config/retorno-consolidado-http.config.ts`
8. `src/app/features/retorno-consolidado/config/retorno-consolidado-http.config.spec.ts`

### Serviço

9. `src/app/services/retorno-consolidado/retorno-consolidado.service.ts`
10. `src/app/services/retorno-consolidado/retorno-consolidado.service.spec.ts`

Não presuma que todos precisarão ser modificados.

Identifique individualmente:

- Arquivos que necessitam de alteração.
- Arquivos que devem permanecer inalterados.
- Justificativa técnica de cada alteração proposta.
- Pendências atendidas por cada alteração.

Não proponha novos arquivos de código sem identificar explicitamente a necessidade de autorização adicional.

Não proponha alterações no HTML legado corrigido pela MC-01.

## 5. Investigação do estado atual

Leia integralmente os dez arquivos.

Compare a implementação com:

- Decisões DI-01 a DI-07.
- Contrato backend documentado.
- Matriz de validação do plano definitivo v0.3.
- Grupos de testes H01 a H15.
- Grupos de testes C01 a C05.
- Grupos de testes S01 a S13.
- Pendências da revisão independente.

Classifique cada constatação como:

- Conforme.
- Parcialmente conforme.
- Não conforme.
- Não comprovada.
- Não aplicável, mediante justificativa.

Não trate a quantidade de testes existentes como comprovação automática da cobertura da matriz funcional.

Não reproduza recomendações anteriores sem verificar sua aplicabilidade ao código atual.

## 6. SAN-01 — Valores explicitamente undefined

Investigue o tratamento de propriedades ausentes, nulas e explicitamente definidas como `undefined`.

A revisão anterior identificou que o helper de validação de textos opcionais aceita `undefined` como equivalente a `null`, contrariando a matriz aprovada.

O plano deverá garantir:

- Distinção entre propriedade ausente e propriedade presente com valor `undefined`.
- Rejeição de valores explicitamente `undefined`.
- Preservação das regras específicas de obrigatoriedade de cada campo.
- Normalização de campos ausentes somente quando autorizada.
- Preservação do tratamento aprovado para `null`.
- Preservação da normalização de textos em branco quando prevista.
- Rejeição integral de respostas estruturalmente inválidas.

Considere especialmente:

- `nomeArquivo`;
- `tipoArquivo`;
- `situacao`;
- campos numéricos;
- campos temporais.

Não transforme propriedades obrigatórias em opcionais.

Não introduza valores artificiais para substituir informações inválidas.

Identifique as alterações mínimas e os testes necessários.

## 7. SAN-02 — Utilização efetiva do contrato DTO

Investigue a ausência de utilização efetiva de `retorno-consolidado-dto.model.ts` na implementação.

A revisão anterior identificou que esse arquivo existe fisicamente, mas não integra a cadeia efetiva de compilação dos testes direcionados.

Proponha uma solução que:

- Preserve a distinção entre transporte, validação e modelo de domínio.
- Utilize efetivamente o contrato DTO.
- Preserve a entrada HTTP como `unknown`.
- Não trate respostas HTTP como previamente validadas.
- Não utilize assertions de tipo para substituir validação estrutural.
- Não introduza `any`.
- Não crie importações artificiais apenas para satisfazer a compilação.
- Preserve as responsabilidades aprovadas para o futuro Query/Gateway.

Apresente a estratégia de integração entre DTO, helpers e modelo de domínio.

Justifique por que a solução representa utilização efetiva do contrato, e não apenas uma referência nominal.

Não implemente Query, Gateway ou Store.

## 8. SAN-03 — Comprovação da compilação

Estabeleça os comandos e critérios necessários para comprovar que os dez arquivos integram a compilação TypeScript efetiva.

Considere os comandos previstos no plano:

```powershell
npx --no-install tsc --noEmit -p tsconfig.spec.json
npx --no-install tsc --noEmit -p tsconfig.spec.json --listFiles
```

Confirme sua compatibilidade com a configuração existente.

A futura evidência deverá apresentar:

- Código de saída de cada comando.
- Ausência ou presença de diagnósticos.
- Relação explícita dos dez arquivos na saída de `--listFiles`.
- Justificativa de sua inclusão na cadeia de compilação.

Não aceite a existência física dos arquivos como comprovação de compilação.

Não proponha alterações artificiais no tsconfig para incluir arquivos que deveriam integrar naturalmente a implementação.

Não execute os comandos nesta etapa.

## 9. SAN-04 — Complementação dos testes dos helpers

Revise individualmente os grupos H01 a H15.

Para cada grupo, apresente:

- Requisito original.
- Testes existentes.
- Evidência encontrada.
- Casos ainda não cobertos.
- Testes adicionais necessários.
- Critério objetivo de conclusão.

Investigue especialmente:

- H06: propriedades presentes com `undefined`.
- H08 e H09: formatos e limites temporais.
- H11: rejeição atômica de resposta contendo registros válidos e inválidos.
- H12: limites de inteiros seguros e regras de ausência.
- H13: limites de Java Integer e regras de ausência.
- H14: tratamento de propriedades ausentes, nulas e indefinidas.
- H15: campos adicionais e propriedades especiais.

Esses apontamentos são referências da revisão anterior e devem ser confrontados com o plano definitivo e o código atual.

Preserve todos os casos válidos existentes.

Não introduza testes sem relação com os requisitos aprovados.

## 10. SAN-05 — Complementação dos testes de configuração HTTP

Revise individualmente os grupos C01 a C05.

Investigue especialmente:

- URLs HTTP e HTTPS válidas.
- Normalização de espaços externos.
- Preservação do caminho de contexto.
- Remoção das barras finais.
- Rejeição de placeholders não resolvidos.
- Rejeição de credenciais embutidas.
- Rejeição de query string e fragmentos.
- Rejeição de caracteres de controle.
- Rejeição de barras invertidas.
- Rejeição de URLs estruturalmente inválidas.

Diferencie requisitos efetivamente aprovados de sugestões complementares.

Não amplie silenciosamente a política de validação.

Considere também a relação entre o caso C04 e a MC01-P02.

Preserve os valores inválidos efetivamente testados.

## 11. SAN-06 — Complementação dos testes do serviço HTTP

Revise individualmente os grupos S01 a S13.

Investigue especialmente:

- S01: ausência de requisição antes da inscrição, inclusive para argumentos inválidos.
- S04: erro de configuração, classificação correta e ausência de requisição.
- S10: propagação dos erros HTTP previstos para consulta e download.
- S12: cancelamento de consulta e download, sem emissão indevida.
- S13: independência das inscrições e encerramento das requisições de teste.

Confirme a utilização adequada do `HttpTestingController`.

Verifique se todas as requisições capturadas pelos testes são concluídas ou canceladas conforme o cenário.

Não considere `verify()` isoladamente suficiente quando requisições previamente capturadas por `match()` permanecem sem conclusão.

Preserve:

- Comportamento lazy por meio de Observable.
- Validação anterior ao transporte.
- Erros locais tipados.
- Propagação dos erros HTTP.
- Resposta de consulta como `unknown`.
- Resposta de download como `HttpResponse<Blob>`.
- Ausência de fallback silencioso.

Não introduza funcionalidades pertencentes a incrementos posteriores.

## 12. SAN-07 — Formatos e limites temporais

Compare os helpers existentes com a matriz temporal do plano definitivo.

Investigue:

- Datas no formato aprovado.
- Anos de 0001 a 9999.
- Meses e dias válidos.
- Anos bissextos.
- Limites de horas, minutos e segundos.
- Frações de segundo de um a nove dígitos, quando permitidas.
- Ausência e nulidade.
- Valores explicitamente `undefined`.
- Strings vazias.
- Espaços e caracteres adicionais.
- Sufixos UTC.
- Offsets de timezone.
- Formatos incompatíveis.

Não introduza conversões de timezone.

Não utilize a data de consulta para fabricar datas ausentes.

Não altere a semântica aprovada para `LocalDate`, `LocalDateTime` e `LocalTime`.

Não presuma que uma expressão regular possui determinado comportamento sem fundamentação.

Diferencie:

- Defeito comprovado no código.
- Lacuna de teste.
- Comportamento já conforme.
- Hipótese que necessita de confirmação durante a futura execução.

Proponha alterações de código somente quando necessárias para cumprir o contrato aprovado.

## 13. SAN-08 — Evidências e geração do XML

Contemple expressamente a MC01-P02.

O diagnóstico anterior identificou um caractere U+0000 inserido na descrição de um caso parametrizado C04, posteriormente reproduzido pelo reporter no XML de execução de testes.

Investigue a estrutura atual do teste.

Proponha uma solução que separe:

- Rótulo descritivo seguro.
- Valor efetivamente utilizado como entrada do teste.

Exemplo conceitual:

```typescript
{
  rotulo: 'URL contendo caractere NUL',
  valor: 'https://example.invalid/\u0000'
}
```

O nome do teste deverá utilizar o rótulo descritivo, enquanto a execução deverá continuar utilizando o valor original.

A solução deverá:

- Preservar os valores testados.
- Preservar as asserções.
- Preservar a finalidade dos cenários.
- Evitar caracteres de controle nas descrições dos testes.
- Permitir a geração natural de XML válido pelo reporter.

Investigue se outros testes apresentam o mesmo mecanismo.

Não proponha:

- Sanitização manual do XML.
- Remoção dos casos de teste.
- Alteração dos thresholds.
- Substituição do reporter.
- Alteração da configuração Jest.
- Instalação de dependências.

Estabeleça critérios para a futura validação do XML:

- Validade sintática.
- Elemento raiz esperado.
- Fechamento integral do documento.
- Ausência de caracteres NUL.
- Presença dos registros dos testes executados.
- Consistência com a execução correspondente.

A MC01-P01 permanece aceita e não integra o saneamento.

## 14. Matriz consolidada dos 33 grupos de testes

Produza uma matriz contendo todos os grupos:

- H01 a H15.
- C01 a C05.
- S01 a S13.

Para cada grupo, informe:

| Campo | Conteúdo esperado |
|---|---|
| Identificador | ID original |
| Requisito | Regra aprovada |
| Estado atual | Classificação fundamentada |
| Evidência | Arquivo, teste ou trecho identificado |
| Lacuna | O que ainda falta |
| Correção | Alteração proposta |
| Critério de aceite | Resultado verificável |
| SAN relacionado | Identificador da pendência |

Não omita grupos já conformes.

Não substitua a matriz por uma contagem de testes.

## 15. Pré-condição de integridade

A futura execução deverá começar obrigatoriamente pela comparação com a baseline original.

O manifesto temporário foi relatado como indisponível na consolidação documental.

Identifique, por leitura, se os hashes individuais originais permanecem disponíveis em:

- Relatórios históricos.
- Manifesto preservado.
- Registros documentais existentes.
- Evidências anteriores acessíveis.

Não recalcule hashes nesta atividade.

Não substitua valores históricos por valores atuais.

Não utilize hashes incompletos.

Não invente valores ausentes.

Se os dez hashes originais e a referência complementar do HTML legado não estiverem disponíveis, registre um bloqueador para a execução do saneamento.

Esse bloqueador não impede a elaboração do plano.

Estabeleça que a futura execução deverá verificar:

- SHA-256 individual dos dez arquivos.
- Tamanho individual.
- Condição de rastreamento Git.
- SHA-256 e tamanho do HTML legado.
- Estado inicial do workspace.

Divergências não autorizadas deverão interromper a execução antes da primeira alteração.

## 16. Estratégia de execução futura

Organize as correções em uma sequência tecnicamente coerente.

Considere:

1. Confirmação da baseline.
2. Correções contratuais e estruturais.
3. Complementação dos testes.
4. Correção das descrições dos testes relacionadas ao XML.
5. Compilação TypeScript.
6. Testes direcionados.
7. Cobertura individual.
8. Regressão integral.
9. Builds.
10. Validação dos artefatos.
11. Verificação final de integridade.
12. Revisão independente.

Identifique dependências entre SAN-01 a SAN-08.

Evite correções duplicadas quando uma mesma alteração atende mais de uma pendência.

Não transforme os saneamentos em novos incrementos funcionais.

## 17. Comandos de validação futura

Apresente os comandos completos e copiáveis, compatíveis com os scripts existentes.

Inclua:

- Compilação TypeScript sem emissão.
- Listagem dos arquivos efetivamente compilados.
- Execução direcionada das três specs.
- Cobertura direcionada dos quatro arquivos executáveis.
- Regressão integral.
- Build de produção Single-SPA.
- Build Angular complementar.

Considere os comandos previamente aprovados:

```powershell
npm test
npm run build:single-spa:siacc-pixautomatico-frontend
npm run ng -- build
```

Confirme sua aplicabilidade.

Não utilize `npm run build` como substituição automática dos comandos aprovados.

Não execute nenhum desses comandos nesta atividade.

## 18. Critérios de cobertura

Preserve o mínimo aprovado de 80% por arquivo executável, em cada métrica aplicável:

- Statements.
- Branches.
- Functions.
- Lines.

Arquivos executáveis previstos:

- `retorno-consolidado-error.model.ts`;
- `retorno-consolidado.helpers.ts`;
- `retorno-consolidado-http.config.ts`;
- `retorno-consolidado.service.ts`.

Confirme essa classificação diante da solução proposta.

Para cada arquivo, estabeleça a necessidade de apresentação dos percentuais individuais e dos contadores LCOV aplicáveis:

- LF e LH.
- BRF e BRH.
- FNF e FNH.

Métricas sem elementos mensuráveis deverão ser identificadas como não aplicáveis, mediante evidência.

Statements deverá ser comprovado pelo relatório de cobertura apropriado.

Não utilize cobertura global como substituição da cobertura individual.

Não declare aprovação do Quality Gate do SonarQube sem evidência própria.

## 19. Critérios de conclusão do saneamento

O plano deverá exigir:

- SAN-01 a SAN-08 atendidos.
- DI-01 a DI-07 preservadas.
- Matriz dos 33 grupos integralmente atendida.
- Dez arquivos efetivamente compilados.
- Três specs direcionadas aprovadas.
- Cobertura individual mínima atingida.
- Regressão integral aprovada.
- Ambos os builds aprovados.
- LCOV estruturalmente consistente.
- XML sintaticamente válido.
- MC01-P02 tecnicamente resolvida.
- HTML legado preservado.
- Arquivos não autorizados preservados.
- Alterações justificadas.
- Evidências suficientes para revisão independente.

A conclusão técnica da execução não constitui aprovação automática do INC-01.

## 20. Documento autorizado

Crie exclusivamente:

`docs/work-items/STRY00144093/inc-01-sanitation-plan.md`

Versão inicial: v0.1.

Estado:

**PROPOSTA — AGUARDANDO REVISÃO E APROVAÇÃO DO RESPONSÁVEL.**

O documento deverá conter:

1. Objetivo.
2. Referências normativas.
3. Estado vigente.
4. Diagnóstico do código atual.
5. Detalhamento SAN-01 a SAN-08.
6. Matriz dos 33 grupos de testes.
7. Relação exata dos arquivos envolvidos.
8. Alterações propostas por arquivo.
9. Sequência de execução.
10. Pré-condições de integridade.
11. Comandos de validação.
12. Critérios de cobertura.
13. Critérios de aceitação.
14. Estratégia de preservação e reversão.
15. Riscos, ressalvas e bloqueadores.
16. Controle de aprovação.

Não altere `approvals.md`.

Não altere o plano definitivo INC-01 v0.3.

Não altere documentos arquiteturais ou requisitos aprovados.

Não crie outros documentos.

## 21. Restrições absolutas

Não está autorizado:

- Implementar SAN-01 a SAN-08.
- Alterar código-fonte.
- Alterar arquivos de teste.
- Alterar o HTML legado.
- Alterar configurações ou dependências.
- Alterar thresholds.
- Executar testes, builds ou compilação.
- Regenerar artefatos.
- Recalcular hashes.
- Recriar a baseline.
- Realizar chamadas HTTP reais.
- Instalar ferramentas.
- Realizar commit, push ou operações destrutivas.
- Implementar Query, Gateway ou Store.
- Implementar autenticação ou autorização.
- Implementar mocks ou interceptors.
- Implementar interface ou download no navegador.
- Iniciar INC-02 a INC-06.
- Aprovar INC-01.
- Iniciar A5 ou A6.

Utilize linguagem técnica, objetiva e impessoal.

Inclua somente informações necessárias ao desenvolvimento e controle técnico da HU.

## 22. Relatório final obrigatório

Apresente:

1. Resumo executivo.
2. Skills e instruções consultadas.
3. Documentos e arquivos analisados.
4. Diagnóstico atualizado.
5. Matriz SAN-01 a SAN-08.
6. Matriz completa H01 a H15, C01 a C05 e S01 a S13.
7. Arquivos que necessitam de alteração futura.
8. Arquivos que deverão permanecer preservados.
9. Sequência proposta.
10. Comandos de validação futura.
11. Critérios de aceitação.
12. Situação das referências históricas da baseline.
13. Riscos e bloqueadores.
14. Documento criado.
15. Operações não realizadas.
16. Decisões que necessitam de aprovação do responsável.

Finalize com exatamente um dos seguintes pareceres:

**PLANO DE SANEAMENTO INC-01 v0.1 — APTO À REVISÃO DO RESPONSÁVEL.**

**PLANO DE SANEAMENTO INC-01 v0.1 — APTO À REVISÃO COM RESSALVAS.**

**PLANO DE SANEAMENTO INC-01 v0.1 — INCONCLUSIVO POR IMPEDIMENTO IDENTIFICADO.**

A elaboração do plano não autoriza sua execução.

Encerre a atividade após apresentar o relatório.

O INC-01 permanece não aprovado.

O INC-02 permanece bloqueado.