# Plano de saneamento do INC-01 — STRY00144093

**Versão:** v0.1

**Estado:** PROPOSTA — AGUARDANDO REVISÃO E APROVAÇÃO DO RESPONSÁVEL.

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

- `validarTextoOpcional`, em `retorno-consolidado.helpers.ts`, aceita `undefined` como ausente/nullável. Esse comportamento é incompatível com a definição complementar aprovada de que propriedade explícita com `undefined` é inválida. O defeito afeta `nomeArquivo`, `tipoArquivo`, `situacao`, `dataHoraProcessamento`, `dataHoraSituacao`, `convenio` e `sequencial`, conforme a estrutura de cada campo.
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
| H15 | Campos extras ignorados sem sobrescrita | Conforme | `retorno-consolidado.helpers.spec.ts` | Nenhuma lacuna comprovada | Nenhuma, preservar | Modelo não contém extras nem sobrescritas | — |
| C01 | Factory root usa environment sem validar antecipadamente | Conforme | `retorno-consolidado-http.config.spec.ts` | Nenhuma lacuna comprovada | Nenhuma, preservar | Factory resolve base configurada | — |
| C02 | Override useValue aceito | Conforme | `retorno-consolidado-http.config.spec.ts` | Nenhuma lacuna comprovada | Nenhuma, preservar | Override injetado sem alteração | — |
| C03 | Contexto, HTTP/HTTPS e barras finais | Parcialmente conforme | `retorno-consolidado-http.config.ts` e `.spec.ts` | Política de trim externo não está refletida no teste/código | Confirmar política sem ampliar | Base normaliza somente conforme contrato; endpoints são exatos | SAN-05 |
| C04 | Rejeição estrutural de URLs inválidas | Parcialmente conforme | `retorno-consolidado-http.config.ts` e `.spec.ts` | Valor U+0000 entra na descrição parametrizada | Separar rótulo e valor | Todas as URLs inválidas rejeitam; XML futuro não contém U+0000 | SAN-05, SAN-08 |
| C05 | Factory não valida nem cria fallback | Conforme | `retorno-consolidado-http.config.spec.ts` | Nenhuma lacuna comprovada | Nenhuma, preservar | Configuração padrão é preservada sem uso antecipado | — |
| S01 | Nenhuma requisição antes da inscrição | Conforme | `retorno-consolidado.service.spec.ts` | Falta cobrir argumentos inválidos antes da inscrição | Complementar apenas se necessário | Consulta/download não emitirão requisição sem inscrição válida | SAN-06 |
| S02 | Consulta GET exata sem params | Conforme | `retorno-consolidado.service.spec.ts` | Nenhuma lacuna comprovada | Nenhuma, preservar | GET exato, sem params e payload unknown | — |
| S03 | Download blob e resposta completa | Conforme | `retorno-consolidado.service.spec.ts` | Nenhuma lacuna comprovada | Nenhuma, preservar | GET blob e HttpResponse completo | — |
| S04 | Base inválida gera erro local sem requisição | Conforme | `retorno-consolidado.service.spec.ts` | Nenhuma lacuna comprovada | Nenhuma, preservar | Erro configuration reativo em ambos | — |
| S05 | Data inválida sem requisição | Conforme | `retorno-consolidado.service.spec.ts` | Nenhuma lacuna comprovada | Nenhuma, preservar | Erro argument reativo e nenhuma request | — |
| S06 | Id inválido sem requisição | Conforme | `retorno-consolidado.service.spec.ts` | Nenhuma lacuna comprovada | Nenhuma, preservar | Erro argument reativo e nenhuma request | — |
| S07 | Consulta preserva payload como unknown | Parcialmente conforme | `retorno-consolidado.service.ts` e `.spec.ts` | Não integra DTO nem validação | Integrar SAN-02 sem alterar transporte | Payload preservado até helpers validarem desconhecido | SAN-02 |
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

Alterações futuras previstas:

- Modelo/contratos: somente se o DTO efetivamente integrado exigir ajuste; não presumir alteração.
- Helpers: SAN-01, SAN-02, SAN-04 e SAN-07.
- Helpers spec: SAN-01, SAN-04 e SAN-07.
- Configuração HTTP: SAN-05 somente se o confronto futuro confirmar defeito além da lacuna documental.
- Config spec: SAN-05 e SAN-08.
- Service: sem alteração proposta; verificar se a implementação atual já atende S01 a S13.
- Service spec: SAN-06.

Arquivos que não necessitam de alteração com base no diagnóstico atual:

- `retorno-consolidado.model.ts`.
- `retorno-consolidado.contracts.ts`.
- `retorno-consolidado-error.model.ts`.
- `retorno-consolidado.service.ts`.

Essa classificação poderá mudar somente após a execução autorizada confirmar defeitos adicionais.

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

Os dez hashes individuais completos e o hash/tamanho do HTML legado não foram encontrados em documentos legíveis ou arquivos disponíveis no workspace consultado. O pacote ZIP e o manifesto temporário também não estão disponíveis.

Consequentemente, não existem nesta atividade valores individuais confiáveis para substituir a baseline histórica. Nenhum hash foi recalculado.

Bloqueador para execução: os dez hashes originais completos e a referência individual do HTML legado devem estar disponíveis e confirmados antes da primeira alteração.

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

A execução futura deverá registrar LF, LH, BRF, BRH, FNF e FNH. Statements será comprovado pelo relatório text/LCOV apropriado. Métricas sem denominador mensurável serão registradas como não aplicáveis com evidência.

Cobertura global não substituirá cobertura individual. Os thresholds globais atuais não substituem o mínimo aprovado por arquivo.

## 19. Critérios de aceitação

O saneamento futuro só poderá ser considerado concluído quando:

- Baseline e HTML forem confirmados antes da primeira alteração.
- SAN-01 a SAN-08 estiverem atendidas ou explicitamente tratadas como não aplicáveis.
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

- Bloqueador de integridade: dez hashes individuais e HTML legado não disponíveis em fontes legíveis.
- Baseline atual não comprova retroativamente preservação histórica integral.
- Conferência binária independente não comprovada.
- A correspondência real dos contratos JSON e das datas não foi observada por HTTP.
- URL base real, CORS, autenticação, Content-Disposition exposto e mapeamento de erros permanecem pendentes de A6.
- Suporte real a CNAB-150 permanece não comprovado.
- Cobertura global não substitui a cobertura individual.
- Sonar Quality Gate não pode ser declarado aprovado sem evidência própria.
- MC01-P01 não integra este saneamento.
- O relatório XML atual não deve ser sanitizado manualmente.

Nenhum risco acima autoriza alteração, expansão de escopo ou aprovação de gate.

## 22. Controle de aprovação

Este documento é uma proposta técnica de saneamento, não autorização.

Decisões pendentes do responsável:

- Aprovação deste plano v0.1.
- Autorização específica da execução futura.
- Confirmação ou entrega dos hashes individuais originais.
- Confirmação do HTML legado corrigido pela MC-01.
- Aprovação posterior de qualquer alteração que modifique o plano definitivo.
- Aprovação ou não aprovação do INC-01 após revisão independente.

A aprovação deste documento não inicia SAN-01 a SAN-08, não inicia A5 e não inicia A6.
