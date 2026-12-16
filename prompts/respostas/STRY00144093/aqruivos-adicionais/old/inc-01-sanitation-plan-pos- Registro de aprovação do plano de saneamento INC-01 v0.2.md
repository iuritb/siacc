# Plano de saneamento do INC-01 — STRY00144093

**Versão:** v0.2

**Estado:** APROVADO COM RESSALVAS RF-01 A RF-03 — EXECUÇÃO NÃO AUTORIZADA.

## Histórico de revisão

- v0.1: plano técnico inicial de preparação do saneamento.
- v0.2: consolidação das ressalvas RS-01 a RS-08, incorporação das referências históricas do manifesto de integridade disponibilizadas pelo responsável e reafirmação da prevalência do plano definitivo INC-01 v0.3.
- Aprovação de 16/12/2026: plano v0.2 aprovado pelo responsável com RF-01 a RF-03; execução não autorizada.

Alterações documentais da v0.2:

- correção de precisão do diagnóstico de `undefined`;
- reclassificação de S01 e S04;
- correção da responsabilidade e classificação de S07;
- reavaliação de H15;
- associação das métricas às fontes reais de evidência;
- obrigatoriedade de conclusão fundamentada das oito pendências SAN;
- delimitação das futuras alterações em categorias A, B e C;
- incorporação integral das referências históricas de integridade.

O plano definitivo INC-01 v0.3 permanece preservado e prevalente.

## 1. Objetivo

Estabelecer o plano técnico investigativo para futuras correções das pendências SAN-01 a SAN-08 do INC-01, sem implementar alterações de código, testes, configuração, artefatos ou HTML legado.

Este documento não autoriza a execução do saneamento, não aprova o INC-01 e não autoriza incrementos posteriores.

## 2. Referências normativas

Referências principais e complementares:

- Plano definitivo INC-01 v0.3: `docs/work-items/STRY00144093/inc-01-implementation-plan.md`.
- Registro de aprovações: `docs/work-items/STRY00144093/approvals.md`.
- Desenho técnico aprovado em A3: `docs/work-items/STRY00144093/feature-technical-design.md`.
- Contrato backend: `docs/work-items/STRY00144093/backend-contract.md`.
- Divergências backend: `docs/work-items/STRY00144093/backend-divergences.md`.
- Configuração Jest: `jest.config.ts`.
- Configuração TypeScript: `tsconfig.json` e `tsconfig.spec.json`.
- Scripts e dependências: `package.json`.
- Build Angular: `angular.json`.
- Integração Sonar: `sonar.properties`.

As decisões DI-01 a DI-07, o plano v0.3 e o registro de aprovações prevalecem sobre inferências deste plano.

## 3. Estado vigente

- A1 v0.4 aprovada.
- A2 v0.2 aprovada com ressalvas.
- A3 v0.3 aprovada com ressalvas.
- A4 em andamento.
- Plano definitivo INC-01 v0.3 aprovado com ressalvas.
- INC-01 implementado e não aprovado.
- MC-01 encerrada com ressalvas.
- MC01-P01 aceita pelo responsável.
- MC01-P02 encaminhada ao SAN-08.
- Baseline operacional aceita com ressalvas de integridade.
- Confirmação dos hashes originais obrigatória antes da primeira alteração.
- SAN-01 a SAN-08 não autorizados.
- INC-02 a INC-06 bloqueados.
- A5 e A6 pendentes.

## 4. Diagnóstico do código atual

### 4.1 Defeitos comprovados

- `validarTextoOpcional`, em `retorno-consolidado.helpers.ts`, aceita `undefined` como ausente/nullável. Esse comportamento foi identificado nos campos `nomeArquivo`, `tipoArquivo` e `situacao`. É incompatível com a exigência de rejeitar propriedades explicitamente indefinidas nesses campos.
- Não foi atribuído defeito comprovado a `dataHoraProcessamento`, `dataHoraSituacao`, `convenio` ou `sequencial` sem evidência específica no mesmo ponto do validador. Esses campos possuem ramificações próprias de validação; `undefined` ainda deve ser considerado como lacuna de teste ou defeito observado em cada execução futura, sem inferência automática da regra textual opcional.
- A implementação não utiliza efetivamente o contrato `ConsolidadoConsultaDto` em `validarPayloadConsolidados` ou no fluxo HTTP. O arquivo DTO existe, mas não participa do grafo funcional da cadeia de validação.
- O cenário C04 usa diretamente o caractere U+0000 na descrição parametrizada do Jest. Isso explica a associação documental da MC01-P02 e pode reproduzir o caractere no relatório XML.
- O teste S13 deixa as duas requisições criadas por `match()` sem fechamento, o que exige cancelamento ou flush conforme o cenário para evitar evidências de requisições pendentes.

### 4.2 Lacunas comprovadas

- Os testes H12 e H13 verificam `undefined`, mas não usam uma única semântica consistente para todas as propriedades ausentes/nulas/indefinidas.
- H11 cobre duplicidade, porém não combina registro válido e registro inválido para comprovar rejeição integral atomica.
- H14 não cobre explicitamente `undefined` em `tipoArquivo` e `situacao`.
- C04 contém o valor U+0000, mas o rótulo do teste não separa entrada e descrição.
- C03 não demonstra claramente normalização de espaços externos em comparação com a política aprovada.
- S12 cobre apenas cancelamento da consulta; o download não possui caso equivalente.
- S13 comprova independência da consulta, mas não cobre independência e encerramento do download.
- S10 cobre status HTTP em consulta e 404 em download; não cobre integralmente todos os status previstos para ambos os métodos.

### 4.3 Estados confirmados como conformes

- Payload array vazio, payload não array, registro inválido, id seguro positivo, duplicidade atual e campos extras são cobertos no nível dos helpers.
- Datas de consulta e formatos temporais locais possuem casos positivos e negativos relevantes.
- Configuração HTTP possui factory, override sintético e política de rejeição de URLs básicas.
- Service usa `defer`, argumento desconhecido como `unknown`, download como `HttpResponse<Blob>` e propagação original de `HttpErrorResponse`.
- Consulta não cria requisição antes da inscrição.
- Cancelamento de consulta existente é comprovado pelo código de serviço e pelo teste direcionado.

## 5. Detalhamento SAN-01 — valores explicitamente undefined

Alterações futuras mínimas:

- Alterar `validarTextoOpcional` para receber somente `null` e texto em propriedades opcionais já presentes.
- Se a propriedade estiver ausente, normalizar conforme a regra específica aprovada de cada campo; se estiver presente com `undefined`, rejeitar.
- Preservar `null` como ausência normalizada apenas nos campos em que o plano aprovado admite esse tratamento.
- Preservar espaços em branco: `nomeArquivo`, `tipoArquivo` e `situacao` mantêm a normalização de espaços vazios já aprovada para `null`.
- Preservar validação de `nomeArquivo` obrigatório: ausência e valor inválido continuam rejeitados.
- Data, hora, convenios e sequenciais presentes como `undefined` devem ser rejeitados, enquanto ausência pode seguir a normalização aprovada de cada campo.

Arquivos possíveis:

- `retorno-consolidado.helpers.ts`: correção da semântica de propriedades presentes.
- `retorno-consolidado.helpers.spec.ts`: casos H06, H08, H09, H12, H13 e H14 para `undefined`.

Critério objetivo: nenhuma propriedade presente como `undefined` produz `valid`; nenhuma propriedade ausente deixa de obedecer à política própria aprovada.

## 6. Detalhamento SAN-02 — utilização efetiva do DTO

O futuro saneamento deverá fazer `ConsolidadoConsultaDto` representar a fronteira de transporte antes da validação sem substituir essa validação.

Estratégia mínima:

- Manter entrada HTTP como `unknown`.
- Utilizar `ConsolidadoConsultaDto` em uma função ou tratamento tipado apenas após narrowing estrutural comprovado.
- Não usar `as ConsolidadoConsultaDto`, `as unknown as ConsolidadoConsultaDto`, `any` ou assertions para declarar uma resposta HTTP previamente válida.
- Construir `ModeloConsolidado` explicitamente após validar os oito campos.
- Impedir que o serviço envie um DTO HTTP diretamente como modelo de domínio.
- Não implementar Query, Gateway ou Store neste saneamento.

O DTO poderá ser integrado pela assinatura de funções privadas ou por uma função pública de validação que receba `unknown`, verifique propriedades próprias e use um tipo intermediário local após narrowing. Deve haver referência funcional a `ConsolidadoConsultaDto`; uma simples exportação ou importação nominal não será suficiente.

Arquivos possíveis:

- `retorno-consolidado-dto.model.ts`: ajustar apenas se a sua forma não corresponder aos campos validados.
- `retorno-consolidado.helpers.ts`: integrar o DTO ao fluxo de transporte e domínio sem validação implícita.
- `retorno-consolidado.helpers.spec.ts`: provar que o transporte desconhecido é validado antes da conversão.

## 7. Detalhamento SAN-03 — compilação efetiva

O futuro agente deverá executar, sem emissão:

```powershell
npx --no-install tsc --noEmit -p tsconfig.spec.json
npx --no-install tsc --noEmit --listFiles -p tsconfig.spec.json
```

O `tsconfig.spec.json` inclui `src/**/*.spec.ts` e `src/**/*.d.ts`. Os imports transitivos das três specs devem alcançar os dez arquivos. A segunda compilação deverá listar individualmente os dez arquivos. Se algum arquivo não aparecer, o bloqueio deverá ser registrado sem usar import artificial ou alteração do tsconfig.

A configuração atual usa `moduleResolution: node`, CommonJS e Jest/Node nos tipos no arquivo filho. A compatibilidade deverá ser confirmada pelo comando efetivo futuro.

## 8. Detalhamento SAN-04 — helpers

O saneamento deverá completar H01 a H15 sem remover casos válidos:

- Corrigir H06 para distinguir ausência e `undefined` em `nomeArquivo`.
- Completar H08 e H09 para undefined, anulidade, vazio, UTC, offsets, frações e formatos incompatíveis.
- Completar H11 para rejeitar registros válidos seguidos ou precedidos de registro inválido sem retornar dados parciais.
- Confirmar H12 para convenios seguros, ausência/nulidade e valores undefined.
- Confirmar H13 para limites de Java Integer, ausência/nulidade e valores undefined.
- Completar H14 para `tipoArquivo` e `situacao` presentes como undefined.
- Preservar H15 e impedir propagação ou sobrescrita de propriedades especiais.

H08 deverá demonstrar separadamente: minutos sem segundos; segundos opcionais; frações de um a nove dígitos; ano 0001 a 9999; meses/dias válidos e bissextos; ausência/null; undefined; vazio/espaço; Z; offsets; frações sem segundos; frações com dez dígitos e formatos incompatíveis.

H09 deverá demonstrar: `00:00`, `23:59:59`, frações de um a nove dígitos; ausência/null; undefined; vazio/espaço; data anexada; limites 24/60/60; Z; offset; fração sem segundos ou com dez dígitos e formatos incompatíveis.

H12 deverá demonstrar limites seguros de convenios, inclusive zero e negativo, ausência/nulidade e rejeição de undefined, fração, NaN, infinito, string e inteiro inseguro.

H13 deverá demonstrar limites -2147483648 a 2147483647, ausência/nulidade, rejeição de undefined, fração, NaN, infinito, string e limites externos.

## 9. Detalhamento SAN-05 — configuração HTTP

C01 a C05 devem ser revisados da seguinte forma:

- C01/C02: preservar factory e override.
- C03: confirmar HTTP/HTTPS, contexto, barras finais e definição de trim externo. Não ampliar a política aprovada.
- C04: preservar rejeição de placeholders, credenciais, query, fragmentos, backslashes, controles e URLs malformadas.
- C05: não validar antecipadamente na factory e não criar fallback.

Na correção C04, o caso com U+0000 deverá ser descrito por um rótulo seguro, enquanto o valor testado continua contendo o caractere:

```typescript
{
  rotulo: 'URL contendo caractere NUL',
  valor: 'https://example.invalid/\u0000'
}
```

Esta correção deve aplicar-se ao teste; não à sanitização do XML ou a configuração Jest.

## 10. Detalhamento SAN-06 — serviço HTTP

S01 a S13 deverão ser complementados sem alterar o contrato do serviço:

- S01: incluir argumentos inválidos antes da inscrição.
- S04: validar configuração em consulta e download e comprovar ausência de requisição.
- S05/S06: confirmar lazy, erro reativo local e ausência de requisição.
- S10: confirmar HttpErrorResponse para 400/403/404/500 em consulta e download.
- S11: confirmar status 0 em ambos.
- S12: testar unsubscribe em consulta e download.
- S13: duas inscrições independentes devem gerar duas requisições e todas devem ser concluídas ou canceladas.

O `HttpTestingController` deve capturar explicitamente cada requisição antes de flush ou cancelamento. `verify()` isoladamente não será considerado suficiente.

## 11. Detalhamento SAN-07 — formatos temporais

As alterações futuras serão necessárias somente se a implementação divergir da política aprovada:

- Manter data de consulta exatamente `yyyy-MM-dd`, anos 0001 a 9999 e calendário gregoriano.
- Manter LocalDateTime sem timezone/UTC.
- Manter LocalTime sem data anexada.
- Aceitar segundos opcionais e frações de 1 a 9 dígitos somente após segundos.
- Rejeitar fração sem segundos, fração com 10 dígitos, Z, offsets e espaços adicionais.
- Preservar strings temporais válidas sem conversão de timezone.
- Rejeitar `undefined` explícito e preservar ausência/nulidade apenas conforme a regra aprovada.

Não usar a data atual para completar campos temporais ausentes.

## 12. Detalhamento SAN-08 — XML e MC01-P02

O futuro saneamento corrigirá somente a estrutura descritiva do caso C04 em `retorno-consolidado-http.config.spec.ts`.

A correção deverá:

- Separar rótulo seguro e valor efetivamente testado.
- Preservar a URL com U+0000 como entrada.
- Evitar U+0000 em `it` ou descrição parametrizada.
- Preservar asserções e finalidade do cenário.
- Permitir que o reporter gere XML válido naturalmente.

Não serão realizadas sanitização manual, remoção de casos, alteração de thresholds, troca de reporter ou alteração de Jest.

A validação futura do XML exigirá:

- Documento sintaticamente válido.
- Elemento raiz esperado.
- Fechamento integral.
- Ausência de U+0000.
- Presença dos testes executados.
- Consistência com a execução correspondente.

Além do caso C04, a futura execução deverá pesquisar outros testes que utilizem caracteres de controle em rótulos ou descrições. Somente os casos relacionados a valores efetivamente testados deverão ser preservados; não haverá sanitização do XML nem alteração do reporter.

## Tratamento obrigatório de SAN-01 a SAN-08

Todas as oito pendências deverão possuir conclusão fundamentada. Nenhuma poderá ser dispensada genericamente por classificação não aplicável.

- SAN-01 será concluído por correção comprovada ou por evidência de conformidade dos campos diretamente observados.
- SAN-02 será concluído pela integração efetiva do DTO na cadeia de validação ou pela comprovação documental de que a utilização atual já atende sem alteração.
- SAN-03 será concluído pela compilação efetiva dos dez arquivos.
- SAN-04 será concluído pela matriz H01 a H15 integralmente coberta.
- SAN-05 será concluído pela matriz C01 a C05 integralmente coberta.
- SAN-06 será concluído pela matriz S01 a S13 integralmente coberta.
- SAN-07 poderá concluir por complementação de testes sem alteração dos validadores, desde que os formatos temporais existentes estejam comprovadamente conformes.
- SAN-08 será concluído pela validação sintática do XML regenerado naturalmente.

## 13. Matriz consolidada dos 33 grupos

| Identificador | Requisito | Estado atual | Evidência | Lacuna | Correção | Critério de aceite | SAN |
|---|---|---|---|---|---|---|---|
| H01 | Dois registros válidos, campos completos e ordem preservada | Conforme | `retorno-consolidado.helpers.spec.ts` | Nenhuma lacuna comprovada | Nenhuma, preservar | Dois registros válidos preservam ordem e oito campos | — |
| H02 | Array vazio retorna valid com [] | Conforme | `retorno-consolidado.helpers.spec.ts` | Nenhuma lacuna comprovada | Nenhuma, preservar | Resultado exato valid/data [] | — |
| H03 | Payload e registros estruturalmente inválidos rejeitados | Conforme | `retorno-consolidado.helpers.spec.ts` | Nenhuma lacuna comprovada | Nenhuma, preservar | Todos os tipos inválidos retornam invalid | — |
| H04 | nomeArquivo não branco preservado integralmente | Conforme | `retorno-consolidado.helpers.spec.ts` | Nenhuma lacuna comprovada | Nenhuma, preservar | Texto não alterado é preservado | — |
| H05 | nomeArquivo null, vazio ou espaços vira null | Conforme | `retorno-consolidado.helpers.spec.ts` | Nenhuma lacuna comprovada | Nenhuma, preservar | Resultado é null | — |
| H06 | nomeArquivo ausente ou explicitamente indefinido inválido | Não conforme | `retorno-consolidado.helpers.ts` e `.spec.ts` | undefined presente é normalizado como null | Ajustar presença/undefined | Ausência e undefined são diferentes; ambos rejeitados para nomeArquivo obrigatório | SAN-01 |
| H07 | Data de consulta e anos/bissextos | Conforme | `retorno-consolidado.helpers.spec.ts` | Nenhuma lacuna comprovada | Nenhuma, preservar | Datas válidas true e inválidas false | SAN-07 |
| H08 | LocalDateTime válido e limites temporais | Parcialmente conforme | `retorno-consolidado.helpers.ts` e `.spec.ts` | Undefined explícito não coberto em payload | Completar payload/undefined e casos temporais | Todas as entradas inválidas são rejeitadas e válidas são preservadas | SAN-01, SAN-07 |
| H09 | LocalTime válido e limites temporais | Parcialmente conforme | `retorno-consolidado.helpers.ts` e `.spec.ts` | Undefined explícito não coberto em payload | Completar payload/undefined e casos temporais | Todas as entradas inválidas são rejeitadas e válidas são preservadas | SAN-01, SAN-07 |
| H10 | id inteiro seguro positivo | Conforme | `retorno-consolidado.helpers.spec.ts` | Nenhuma lacuna comprovada | Nenhuma, preservar | Id válido true; demais false | — |
| H11 | Rejeição integral e duplicidade de id | Parcialmente conforme | `retorno-consolidado.helpers.ts` e `.spec.ts` | Falta combinação válido + inválido/duplicado | Complementar teste atomico | Nenhum dado parcial é emitido; erro identifica registro | SAN-04 |
| H12 | convenio seguro e ausência/nulidade | Parcialmente conforme | `retorno-consolidado.helpers.ts` e `.spec.ts` | Não há cobertura completa do uso explícito de undefined em payload | Completar casos | 0, -1 e seguros válidos; undefined rejeitado; null/ausência preservados | SAN-01, SAN-04 |
| H13 | sequencial Java Integer e ausência/nulidade | Parcialmente conforme | `retorno-consolidado.helpers.ts` e `.spec.ts` | Não há cobertura completa do uso explícito de undefined em payload | Completar casos | Limites Java aceitos; fora, fração e undefined inválidos | SAN-01, SAN-04 |
| H14 | tipoArquivo/situacao opcionais e textos desconhecidos | Não conforme | `retorno-consolidado.helpers.ts` e `.spec.ts` | undefined é aceito pelo validador opcional | Ajustar presença/undefined e completar testes | Textos válidos preservados; null/ausência conforme plano; undefined/não-string rejeitado | SAN-01, SAN-04 |
| H15 | Campos extras ignorados, oito campos previstos preservados e propriedades especiais não sobrescrevem modelo | Conforme | `retorno-consolidado.helpers.spec.ts`: teste `ignora extras sem propagar ou permitir sobrescrita` com `extra` e `sequencial` | Nenhuma lacuna comprovada quanto a extra, oito campos próprios e ausência de sobrescrita | Nenhuma alteração de alcance; preservar o teste existente e testar chave especial apenas se o plano exigir `__proto__` | Modelo contém somente oito campos próprios; extras não são propagados e propriedades especiais não substituem campos válidos | SAN-04 |
| C01 | Factory root usa environment sem validar antecipadamente | Conforme | `retorno-consolidado-http.config.spec.ts` | Nenhuma lacuna comprovada | Nenhuma, preservar | Factory resolve base configurada | — |
| C02 | Override useValue aceito | Conforme | `retorno-consolidado-http.config.spec.ts` | Nenhuma lacuna comprovada | Nenhuma, preservar | Override injetado sem alteração | — |
| C03 | HTTP/HTTPS válidos, trim externo, contexto preservado e barras finais removidas | Parcialmente conforme | `retorno-consolidado-http.config.ts` e `.spec.ts` | O teste verifica contexto e barras finais, mas não cobre explicitamente o trim externo como caso individual nem a preservação integral em todos os formatos | Confirmar e testar os casos aprovados sem ampliar HTTP/HTTPS | URLs válidas preservam contexto, removem barras finais e seguem para endpoints exatos | SAN-05 |
| C04 | Rejeição de placeholder, credenciais, query, fragmento, backslash, controle e URL malformada | Parcialmente conforme | `retorno-consolidado-http.config.ts` e `.spec.ts` | Casos existem em conjunto, mas o valor U+0000 entra na descrição parametrizada e não há separação individualizada dos rótulos | Separar rótulo seguro e valor efetivo; preservar cada requisito aprovado | Todas as URL inválidas listadas são rejeitadas; XML futuro não contém U+0000 na descrição | SAN-05, SAN-08 |
| C05 | Factory não valida nem cria fallback | Conforme | `retorno-consolidado-http.config.spec.ts` | Nenhuma lacuna comprovada | Nenhuma, preservar | Configuração padrão é preservada sem uso antecipado | — |
| S01 | Criação lazy e ausência de requisição antes da inscrição | Parcialmente conforme | `retorno-consolidado.service.spec.ts` | O teste cobre apenas métodos válidos sem inscrição; faltam argumentos inválidos sem exceção síncrona e download equivalente | Completar casos para consulta/download com argumentos válidos e inválidos | Nenhum Observable dispara requisição na criação; argumentos inválidos não lançam exceção síncrona e não disparam requisição antes da inscrição | SAN-06 |
| S02 | Consulta GET exata sem params | Conforme | `retorno-consolidado.service.spec.ts` | Nenhuma lacuna comprovada | Nenhuma, preservar | GET exato, sem params e payload unknown | — |
| S03 | Download blob e resposta completa | Conforme | `retorno-consolidado.service.spec.ts` | Nenhuma lacuna comprovada | Nenhuma, preservar | GET blob e HttpResponse completo | — |
| S04 | Base inválida gera erro local sem requisição | Parcialmente conforme | `retorno-consolidado.service.spec.ts` | O teste verifica a classe esperada, mas não comprova explicitamente a classificação, a ausência de fallback e o comportamento equivalente em ambos os métodos | Separar consulta/download, confirmar kind configuration, erro reativo e expectNone | Ambos os métodos emitem erro reativo configuration, sem requisição e sem fallback | SAN-06 |
| S05 | Data inválida gera erro argument sem requisição | Parcialmente conforme | `retorno-consolidado.service.spec.ts` | Falta comprovar explicitamente o kind/classificação reativa sem ampliar arbitrariamente S05 | Registrar o erro emitido e confirmar ErroTecnicoConsolidado kind argument antes da inscrição | Consulta emite erro reativo argument e não cria requisição | SAN-06 |
| S06 | Id inválido gera erro argument sem requisição | Parcialmente conforme | `retorno-consolidado.service.spec.ts` | Falta comprovar explicitamente o kind/classificação reativa antes da inscrição | Registrar o erro emitido e confirmar ErroTecnicoConsolidado kind argument | Download emite erro reativo argument e não cria requisição | SAN-06 |
| S07 | Consulta preserva payload como unknown | Conforme | `retorno-consolidado.service.ts` e `.spec.ts` | Nenhuma lacuna comprovada quanto à responsabilidade do serviço | Nenhuma alteração no serviço; resolver estrutura/DTO em SAN-02 nos helpers | Payload desconhecido é preservado integralmente sem validação ou conversão no serviço | SAN-02 |
| S08 | Download preserva Blob e filename | Conforme | `retorno-consolidado.service.spec.ts` | Nenhuma lacuna comprovada | Nenhuma, preservar transporte neste INC-01 | Blob e header são preservados | — |
| S09 | Download sem filename não fabrica nome | Conforme | `retorno-consolidado.service.spec.ts` | Nenhuma lacuna comprovada | Nenhuma, preservar | Header ausente permanece ausente | — |
| S10 | HttpErrorResponse previsto em consulta/download | Parcialmente conforme | `retorno-consolidado.service.spec.ts` | Cobertura não integral em ambos os métodos | Completar 400/403/404/500 por operação | Status original propagado em consulta/download | SAN-06 |
| S11 | Erro de rede status 0 em ambos | Conforme | `retorno-consolidado.service.spec.ts` | Nenhuma lacuna comprovada | Nenhuma, preservar | HttpErrorResponse status 0 em consulta/download | — |
| S12 | Cancelamento por unsubscribe | Parcialmente conforme | `retorno-consolidado.service.ts` e `.spec.ts` | Somente consulta possui teste | Completar download e conferir ausência de emissão | Request cancelada em ambas as operações | SAN-06 |
| S13 | Inscrições independentes | Parcialmente conforme | `retorno-consolidado.service.spec.ts` | Duas requisições não são concluídas/canceladas; download não coberto | Concluir/cancelar todas e completar download | Cada inscrição gera request independente e finaliza corretamente | SAN-06 |

## 14. Relação exata dos arquivos envolvidos

Os arquivos candidatos a alteração futura são apenas os dez autorizados:

1. `src/app/features/retorno-consolidado/domain/retorno-consolidado-dto.model.ts`
2. `src/app/features/retorno-consolidado/domain/retorno-consolidado.model.ts`
3. `src/app/features/retorno-consolidado/domain/retorno-consolidado.contracts.ts`
4. `src/app/features/retorno-consolidado/domain/retorno-consolidado-error.model.ts`
5. `src/app/features/retorno-consolidado/domain/retorno-consolidado.helpers.ts`
6. `src/app/features/retorno-consolidado/domain/retorno-consolidado.helpers.spec.ts`
7. `src/app/features/retorno-consolidado/config/retorno-consolidado-http.config.ts`
8. `src/app/features/retorno-consolidado/config/retorno-consolidado-http.config.spec.ts`
9. `src/app/services/retorno-consolidado/retorno-consolidado.service.ts`
10. `src/app/services/retorno-consolidado/retorno-consolidado.service.spec.ts`

### Categoria A — alterações previstas

- `retorno-consolidado.helpers.ts`;
- `retorno-consolidado.helpers.spec.ts`;
- `retorno-consolidado-http.config.spec.ts`;
- `retorno-consolidado.service.spec.ts`.

### Categoria B — alterações condicionais

- `retorno-consolidado-dto.model.ts`;
- `retorno-consolidado-http.config.ts`.

Esses arquivos só poderão ser modificados em execução futura autorizada quando houver necessidade técnica demonstrada e compatibilidade com o plano aprovado. A justificativa deverá indicar a pendência atendida.

### Categoria C — arquivos a preservar

- `retorno-consolidado.model.ts`;
- `retorno-consolidado.contracts.ts`;
- `retorno-consolidado-error.model.ts`;
- `retorno-consolidado.service.ts`.

Qualquer alteração futura em um arquivo da Categoria C exigirá autorização complementar do responsável.

O HTML legado da MC-01 deverá permanecer intacto. Não são propostas alterações em AppModule, rotas, environments, angular.json, Jest, tsconfigs, Sonar, package.json, dependências ou no relatório XML.

## 15. Sequência de execução futura

1. Confirmar autorização específica e obter baseline individual original.
2. Identificar os dez arquivos e verificar o HTML legado.
3. Recalcular hash/tamanho dos dez arquivos e validar formato hexadecimal.
4. Verificar estado Git e workspace inicial.
5. Interromper diante de divergência não autorizada.
6. Corrigir SAN-01 e SAN-02 no domínio/DTO.
7. Completar H01 a H15 em `retorno-consolidado.helpers.spec.ts`.
8. Ajustar SAN-05 em configuração somente se necessário.
9. Corrigir o rótulo C04 sem alterar o valor testado.
10. Completar SAN-06 no spec do serviço.
11. Executar compilação TypeScript e confirmar os dez arquivos em `--listFiles`.
12. Executar as três specs direcionadas.
13. Executar cobertura direcionada dos quatro executáveis.
14. Executar regressão integral.
15. Executar os dois builds previstos.
16. Validar LCOV e XML.
17. Recalcular hashes finais e comparar arquivos modificados.
18. Submeter resultados à revisão técnica independente.

SAN-01 depende da semântica H06/H14 e precede SAN-04. SAN-02 precede a validação integrada dos helpers. SAN-05 e SAN-08 são independentes na maior parte, mas o caso C04 está compartilhado. SAN-06 depende da estabilização da configuração e dos argumentos. SAN-07 pode ser confirmada junto com os helpers. SAN-03 ocorre após todas as alterações de código.

## 16. Pré-condições de integridade

**Referências históricas do manifesto de integridade disponibilizadas pelo responsável.**

Esses valores não foram recalculados nesta atividade e não são declarados como conferidos com os arquivos atuais. Os dez registros individuais, o HTML legado e os dois artefatos históricos estão disponíveis documentalmente abaixo.

### Identificação histórica da coleta

- HU: `STRY00144093`.
- Data e horário UTC: `2026-12-16T11:14:23.0629001Z`.
- Branch: `feat/prototipo-consolidado`.
- HEAD: `ac858fca49ae4aab4d92b583eb936b42e30f9d16`.
- Pacote: `STRY00144093-INC01-baseline-pre-saneamento.zip`.
- Tamanho: `154356` bytes.
- SHA-256:
  `FCFA683DAD13591D08FC5BC28A300F9303591CD870361FC68187B5169F81C850`.

### Dez arquivos do INC-01

| Caminho relativo | Bytes | SHA-256 |
|---|---:|---|
| `src/app/features/retorno-consolidado/domain/retorno-consolidado-dto.model.ts` | 358 | `5DDDDBEF0744440990F559D2492E9C4B9C7AE970988D5FF063F876F2CA6B0BD2` |
| `src/app/features/retorno-consolidado/domain/retorno-consolidado.model.ts` | 353 | `A3C725ECF4B3842BC8DD4FFB70DB7FB6E6DA5F0C5B3B039264E802341DBF0E49` |
| `src/app/features/retorno-consolidado/domain/retorno-consolidado.contracts.ts` | 539 | `BD1FB7A7CA67245F7A641B64C5498E23249D4F6C4B328EC2B7CDD0CBD092B188` |
| `src/app/features/retorno-consolidado/domain/retorno-consolidado-error.model.ts` | 176 | `9B776014B7B17C7A621BCFAFC0BF88A2860135319841A89560E740810916AC24` |
| `src/app/features/retorno-consolidado/domain/retorno-consolidado.helpers.ts` | 7068 | `B7A9B18B956AD4B4CF26D612900FAB14D82CE724D6A17EA15127357F22893368` |
| `src/app/features/retorno-consolidado/domain/retorno-consolidado.helpers.spec.ts` | 7614 | `F66F7412F6B158AC283CC7AD0316F050FA745AB85566327186113C03E3C210F8` |
| `src/app/features/retorno-consolidado/config/retorno-consolidado-http.config.ts` | 2269 | `C3B77ACEDFE896C43FFFE33A26BBD1E2D54F68603C0120CA8190B0675688E457` |
| `src/app/features/retorno-consolidado/config/retorno-consolidado-http.config.spec.ts` | 2380 | `160C47FE874333B389A67C54A017EED0FD056FCE611F16C257CFA265A0F27435` |
| `src/app/services/retorno-consolidado/retorno-consolidado.service.ts` | 1603 | `05069F40B88F50D75AE38DDBDA853F6830FCE612648C7F262E5620A8FB99A743` |
| `src/app/services/retorno-consolidado/retorno-consolidado.service.spec.ts` | 8217 | `387E32F34ACDE023E91CF8DA611A6E0E8174E7F46E78D18A68ECF54290B75DC5` |

Os dez registros possuem caminhos pertencentes ao escopo autorizado, hashes hexadecimais completos e não apresentam duplicidade documental. O estado histórico registrado foi não rastreados, não ignorados, sem alterações staged e sem alterações unstaged em arquivos rastreados.

### HTML legado da MC-01

- Caminho: `src/app/pages/relatorioremessa/relatorioremessa.component.html`.
- Tamanho: `25703` bytes.
- SHA-256: `CA70D71005AEC8270498797652EA7CBA18488276BEBE2FBFCDBF90F3EF336893`.
- Estado histórico: rastreado pelo Git, alteração unstaged, sem alteração staged e não ignorado.

### Artefatos históricos

| Artefato | Bytes | SHA-256 |
|---|---:|---|
| `coverage/lcov.info` | 329759 | `750983F0FD0E1527ABE5918905D87EBE97338E2E58F3A890C9391F515AE24CE0` |
| `reports/sonarqubeTestReport.xml` | 423670 | `EAA2A49DF0C8E54FB2092BC2774012B41D885292133C912C0023796114FA7AA7` |

Os dois artefatos históricos estavam rastreados pelo Git, sem alterações staged, com alterações unstaged e não ignorados.

LCOV histórico: 339 registros `SF` e 339 registros `end_of_record`, incluindo referências aos quatro arquivos executáveis. XML histórico: sintaticamente inválido, com um U+0000, primeiro erro registrado na linha 3068, coluna 73 e associação ao caso C04.

**REFERÊNCIAS HISTÓRICAS DISPONÍVEIS — CORRESPONDÊNCIA ATUAL A CONFIRMAR ANTES DO SANEAMENTO.**

As ressalvas de comprovação histórica e de conferência independente permanecem vigentes. A indisponibilidade anterior dos hashes individuais não constitui mais bloqueador documental, mas a correspondência com os arquivos atuais continua sendo pré-condição da execução.

Verificação futura obrigatória:

- SHA-256 individual dos dez arquivos, 64 caracteres hexadecimais.
- Tamanho individual dos dez arquivos.
- Estado de rastreamento Git.
- SHA-256 e tamanho do HTML legado corrigido pela MC-01.
- Estado inicial do workspace.
- Comparação com baseline original.
- Interrupção diante de divergência não autorizada.

## 17. Comandos de validação futura

Compilação:

```powershell
npx --no-install tsc --noEmit -p tsconfig.spec.json
npx --no-install tsc --noEmit --listFiles -p tsconfig.spec.json
```

Specs direcionadas:

```powershell
npm test -- --runTestsByPath src/app/features/retorno-consolidado/domain/retorno-consolidado.helpers.spec.ts
npm test -- --runTestsByPath src/app/features/retorno-consolidado/config/retorno-consolidado-http.config.spec.ts
npm test -- --runTestsByPath src/app/services/retorno-consolidado/retorno-consolidado.service.spec.ts
npm test -- --runTestsByPath src/app/features/retorno-consolidado/domain/retorno-consolidado.helpers.spec.ts src/app/features/retorno-consolidado/config/retorno-consolidado-http.config.spec.ts src/app/services/retorno-consolidado/retorno-consolidado.service.spec.ts
```

Cobertura direcionada:

```powershell
npm test -- --runTestsByPath src/app/features/retorno-consolidado/domain/retorno-consolidado.helpers.spec.ts src/app/features/retorno-consolidado/config/retorno-consolidado-http.config.spec.ts src/app/services/retorno-consolidado/retorno-consolidado.service.spec.ts --collectCoverageFrom=src/app/features/retorno-consolidado/domain/retorno-consolidado-error.model.ts --collectCoverageFrom=src/app/features/retorno-consolidado/domain/retorno-consolidado.helpers.ts --collectCoverageFrom=src/app/features/retorno-consolidado/config/retorno-consolidado-http.config.ts --collectCoverageFrom=src/app/services/retorno-consolidado/retorno-consolidado.service.ts
```

Regressão e builds:

```powershell
npm test
npm run ng -- build
npm run build:single-spa:siacc-pixautomatico-frontend
```

Não substituir este conjunto por `npm run build`.

Cada execução futura deverá registrar separadamente comando executado, código de saída, resultado dos testes, diagnósticos, cobertura individual, identificação dos artefatos produzidos e ressalvas observadas.

## 18. Critérios de cobertura

Arquivos executáveis previstos:

- `retorno-consolidado-error.model.ts`.
- `retorno-consolidado.helpers.ts`.
- `retorno-consolidado-http.config.ts`.
- `retorno-consolidado.service.ts`.

Cada arquivo deverá atingir:

- Statements >=80%.
- Branches >=80%.
- Functions >=80%.
- Lines >=80%.

A associação obrigatória das evidências será:

- Statements: relatório textual de cobertura individual.
- Lines: LF e LH do LCOV.
- Branches: BRF e BRH do LCOV.
- Functions: FNF e FNH do LCOV.

O LCOV convencional não comprova diretamente Statements. Métricas sem denominador mensurável serão registradas como não aplicáveis com evidência.

A evidência da execução direcionada e da regressão integral deverá ser preservada separadamente, evitando que uma regeneração subsequente elimine a identificação dos resultados anteriores.

Cobertura global não substituirá cobertura individual. Os thresholds globais atuais não substituem o mínimo aprovado por arquivo.

## 19. Critérios de aceitação

O saneamento futuro só poderá ser considerado concluído quando:

- Baseline e HTML forem confirmados antes da primeira alteração.
- SAN-01 a SAN-08 estiverem atendidas com conclusão fundamentada.
- Os dez arquivos tiverem sido efetivamente compilados.
- A matriz dos 33 grupos estiver integralmente atendida.
- As três specs forem aprovadas.
- A cobertura individual mínima for atingida em todas as métricas aplicáveis.
- A regressão integral e ambos os builds forem aprovados.
- LCOV e XML forem estruturalmente válidos.
- MC01-P02 estiver resolvida sem alteração manual do XML.
- HTML legado e arquivos não autorizados forem preservados.
- Todas as alterações forem justificadas por uma pendência autorizada.
- Resultados forem submetidos à revisão técnica independente.

A conclusão técnica não aprova automaticamente o INC-01.

## 20. Estratégia de preservação e reversão

Antes da execução futura, registrar estado Git, lista dos dez arquivos, tamanhos e hashes originais e hash/tamanho do HTML legado.

Durante a execução, editar apenas os arquivos necessários dentro dos dez autorizados. Não remover arquivos apenas por serem preexistentes ou não rastreados.

A reversão só poderá ocorrer após autorização específica. Não usar reset, clean, checkout, restore ou exclusão recursiva. Identificar arquivos novos exclusivos do incremento; diante de alterações misturadas ou trabalho posterior, interromper e solicitar orientação.

## 21. Riscos, ressalvas e bloqueadores

- Baseline atual não comprova retroativamente preservação histórica integral.
- Conferência binária independente não comprovada.
- A confirmação da correspondência dos dez arquivos e do HTML legado com os arquivos atuais continua obrigatória antes da primeira alteração.
- A correspondência real dos contratos JSON e das datas não foi observada por HTTP.
- URL base real, CORS, autenticação, Content-Disposition exposto e mapeamento de erros permanecem pendentes de A6.
- Suporte real a CNAB-150 permanece não comprovado.
- Cobertura global não substitui a cobertura individual.
- Sonar Quality Gate não pode ser declarado aprovado sem evidência própria.
- MC01-P01 não integra este saneamento.
- O relatório XML atual não deve ser sanitizado manualmente.

Nenhum risco acima autoriza alteração, expansão de escopo ou aprovação de gate.

## 22. Controle de aprovação

**Data da aprovação:** 16/12/2026.

**Decisão expressa do responsável:** Aprovação do plano de saneamento INC-01 v0.2 com as ressalvas RF-01 a RF-03, autorizando exclusivamente o registro documental da aprovação.

**Ressalvas vigentes:**

- RF-01: H15 permanece sob ressalva quanto à comprovação integral de propriedades especiais; prevalece o requisito do plano v0.3 e a revisão independente deverá confirmar seu atendimento.
- RF-02: na criação dos Observables não haverá exceção síncrona nem requisição; antes da inscrição não haverá requisição nem emissão; após inscrição com argumento inválido haverá erro reativo local com classificação `argument` e nenhuma requisição.
- RF-03: antes da primeira alteração será obrigatória a confirmação da integridade dos dez arquivos e do HTML legado pela comparação com as referências históricas.

O registro correspondente está em `docs/work-items/STRY00144093/approvals.md`, seção “Aprovação do plano de saneamento INC-01 v0.2”.

**Autorização de execução:** pendente.

Esta aprovação não inicia SAN-01 a SAN-08, não inicia A5, não inicia A6 e não autoriza alteração de código.
