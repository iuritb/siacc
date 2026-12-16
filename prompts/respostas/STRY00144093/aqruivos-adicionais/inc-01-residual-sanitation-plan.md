# Plano residual de saneamento do INC-01 — SR-01

**HU:** STRY00144093
**Versão:** v0.2
**Estado:** APROVADO PELO RESPONSÁVEL — EXECUÇÃO NÃO AUTORIZADA
**Gate:** A4 — INC-01 implementado, não aprovado
**Estratégia:** preservação residual limitada; não repetir SAN-01 a SAN-08

## 1. Objetivo

Preparar o saneamento residual SR-01 das pendências remanescentes da revisão técnica independente pós-saneamento do INC-01.

O SR-01 limitar-se-á aos grupos parcialmente atendidos H15, C03, C04, S01, S04 e S12 e à complementação documental SAN-08/MC01-P02. Não inclui correções, execução de testes ou regeneração de artefatos.

## 2. Referências normativas

- `docs/work-items/STRY00144093/approvals.md`.
- `docs/work-items/STRY00144093/inc-01-implementation-plan.md`, v0.3.
- `docs/work-items/STRY00144093/inc-01-sanitation-plan.md`, v0.2.
- `docs/work-items/STRY00144093/feature-technical-design.md`.
- `docs/work-items/STRY00144093/backend-contract.md`.
- `docs/work-items/STRY00144093/backend-divergences.md`.
- DI-01 a DI-07.
- RF-01 a RF-03.
- Código e três specs atuais do INC-01.

## 3. Estado atual

Na revisão independente pós-saneamento foram informados:

- 27 dos 33 grupos integralmente atendidos.
- seis grupos parcialmente atendidos: H15, C03, C04, S01, S04 e S12.
- 162 testes direcionados aprovados.
- 157 suites e 2924 testes aprovados na regressão integral.
- compilação TypeScript aprovada.
- ambos os builds aprovados.
- XML integral válido, sem U+0000 e com 2924 elementos `testCase`.
- preservação dos dez arquivos durante a revisão independente.

Esses resultados não constituem aprovação formal do INC-01. Permanecem vigentes:

- INC-01 NÃO APROVADO.
- SR-01 NÃO AUTORIZADO PARA EXECUÇÃO.
- INC-02 A INC-06 BLOQUEADOS.
- A4 EM ANDAMENTO.
- A5 E A6 PENDENTES.

MC01-P02 permanece encaminhada ao SAN-08; seu encerramento formal depende de decisão expressa do responsável.

## 4. Matriz SR01-01 a SR01-07

| Item | Pendência | Investigação e alteração prevista | Evidência mínima | Arquivo SR-A | Arquivo condicional |
|---|---|---|---|---|---|
| SR01-01 / H15 | propriedade especial `__proto__` não comprovada como propriedade própria | Criar entrada JSON sintética com `JSON.parse('{"__proto__":"...","id":...}')`; confirmar com `hasOwnProperty("__proto__")` antes da validação. Confirmar oito campos, descarte de extras, ausência de propagação, semântica do modelo e RF-01. Não usar apenas um literal de objeto que possa alterar o protótipo. | entrada própria comprovada; resultado válido; oito keys exatas; chave extra e `__proto__` ausentes no modelo | `retorno-consolidado.helpers.spec.ts` | nenhum |
| SR01-02 / C03 | normalização da URL não individualizada | Confrontar implementação com RP-03/DI-06: a política autoriza normalizar espaços externos comuns, preservar o contexto, remover todas as barras finais e compor os endpoints exatamente. Diferenciar espaços externos comuns de caracteres de controle e espaços internos. Planejar casos independentes para espaços iniciais/finais, contexto, barra final única/múltipla e endpoints consulta/download. | base com contexto preservado; resultado normalizado; nenhum espaço externo comum remanescente; caracteres de controle e espaços internos continuam inválidos | `retorno-consolidado-http.config.spec.ts` | `retorno-consolidado-http.config.ts`, tecnicamente justificado por incompatibilidade normativa a confirmar |
| SR01-03 / C04 | matriz C04 incompleta e expectativa incompatível | Confirmar cada caso aprovado separadamente: base vazia/espaços, placeholder, relativo, protocolo inválido, host ausente, credenciais, query vazia/normal e fragmento vazio/normal, backslash, caracteres de controle, whitespace interno e URL malformada. Preservar rótulo seguro `URL contendo caractere NUL` e entregar efetivamente `\u0000` ao validador. Não considerar XML como código-fonte dos valores. | testes independentes; `ErroTecnicoConsolidado` kind `configuration`; NUL enviado à função; XML sem U+0000 em descrições | `retorno-consolidado-http.config.spec.ts` | `retorno-consolidado-http.config.ts`, somente se C03/C04 demonstrarem incompatibilidade funcional |
| SR01-04 / S01 | lazy insuficientemente demonstrado | Antes da inscrição criar Observables com argumentos válidos e inválidos; confirmar ausência de exceção síncrona, emissão e requisição HTTP. Inscrever separadamente os casos válidos e inválidos; inválidos emitirão erro reativo local kind `argument`, sem requisição. Não exigir agendamento assíncrono ou temporização. Preservar S05/S06 e RF-02. | sem throw na criação; `expectNone` pré-inscrição; erro argument entregue pelo canal reativo após a inscrição; nenhuma requisição | `retorno-consolidado.service.spec.ts` | nenhum |
| SR01-05 / S04 | configuração inválida incompleta | Criar casos separadamente para consulta e download com base inválida. Confirmar criação lazy sem exceção síncrona, ausência de requisição antes da inscrição, entrega reativa após a inscrição com kind `configuration`, ausência explícita de requisição por `expectNone` após a inscrição e ausência de fallback. Não exigir agendamento assíncrono ou temporização. | sem exceção durante a criação; nenhuma requisição antes da inscrição; erro reativo configuration após a inscrição; nenhuma requisição após a inscrição; comportamento lazy preservado | `retorno-consolidado.service.spec.ts` | nenhum |
| SR01-06 / S12 | cancelamento da consulta incompleto | Complementar consulta e preservar download. Após unsubscribe: request efetivamente `cancelled`; nenhuma emissão indevida; nenhuma conclusão ou erro tardio decorrente do cancelamento, no formato aplicável ao teste. | asserções em ambos os métodos, inclusive subscription sem emissão e estado terminal indevido ausente | `retorno-consolidado.service.spec.ts` | nenhum |
| SR01-07 / SAN-08 | evidências documentais incompletas | Complementar o registro da execução futura sem repetir G0. Separar textual, LCOV, XML, tamanho, SHA-256 e identificação da execução. Preservar evidências direcionadas e integrais isoladamente. Preservar o rótulo seguro já corrigido de MC01-P02 e comprovar que o valor U+0000 continua submetido ao validador. Ajustar o rótulo somente se houver incompatibilidade concreta na spec autorizada. Não declarar MC01-P02 formalmente encerrada. | manifesto por artefato; métricas separadas; validação estrutural; rótulo seguro; NUL efetivamente submetido; hashes históricos sem igualdade presumida | apenas registro documental futuro; não autoriza alteração manual de artefatos nesta atividade | nenhum |

## 5. Diagnóstico normativo de C03/C04

### C03

A política normativa aprovada está em `inc-01-implementation-plan.md`, seção 7/RP-03: “Política complementar: trim externo da base”; remover todas as barras finais; preservar o caminho/contexto existente; não reescrever host/contexto nem duplicar `/consulta`.

A implementação atual identifica incompatibilidade normativa por inspeção estática: `validarBaseUrl` rejeita valores quando `value !== value.trim()`, impedindo a normalização dos espaços externos comuns. Além disso, `temCaracterInvalido` utiliza `\s`, que também impede essa normalização ao tratar espaços externos como caracteres inválidos.

Essa ocorrência é uma incompatibilidade normativa identificada estaticamente, cuja confirmação executável ocorrerá no SR-01. Não se aplica indiscriminadamente `trim()` antes da rejeição dos elementos proibidos: devem ser distinguidos espaços externos comuns, espaços internos, caracteres de controle e demais elementos.

### C04

A política aprovada exige normalizar espaços externos comuns; rejeitar espaços internos e caracteres de controle, inclusive quando externos; e manter proibidos backslash, credenciais, placeholders, protocolos inválidos, host ausente, query, fragmento e URLs malformadas. Delimitadores vazios de query e fragmento são também proibidos.

A implementação atual não cria compatibilidade funcional clara para a normalização externa porque rejeita a entrada antes de normalizá-la. Os casos C04 precisam diferenciar o espaço externo comum do controle externo e interno. A correção poderá exigir spec e configuração:

- a alteração funcional é necessária se for demonstrado que `validarBaseUrl` deve aceitar e remover espaços externos comuns antes da validação estrutural;
- não basta alterar o teste C03/C04 para aceitar ou rejeitar silenciosamente;
- os casos de controle permanecerão inválidos, inclusive U+0000;
- uma mudança de configuração será proposta apenas mediante demonstração concreta desta incompatibilidade.

Os casos vazio de query e fragmento devem ser testados independentemente, por exemplos como `https://example.invalid?` e `https://example.invalid#`. O rótulo do NUL deve ser descritivo, seguro e separado do valor real submetido ao validador.

## 6. Arquivos previstos e condicionais

### Categoria SR-A — alterações previstas

- `src/app/features/retorno-consolidado/domain/retorno-consolidado.helpers.spec.ts`.
- `src/app/features/retorno-consolidado/config/retorno-consolidado-http.config.spec.ts`.
- `src/app/services/retorno-consolidado/retorno-consolidado.service.spec.ts`.

### Categoria SR-B — alteração condicional

- `src/app/features/retorno-consolidado/config/retorno-consolidado-http.config.ts`.

O SR-B está tecnicamente justificado para futura avaliação por incompatibilidade normativa identificada estaticamente em C03/C04. Sua inclusão só ocorrerá em execução futura com demonstração executável, justificativa técnica explícita e aprovação específica do responsável. Nenhuma alteração funcional será presumida somente para aprovação de testes.

### Categoria SR-C — preservação obrigatória

- DTO, modelo de domínio, contratos, modelo de erro, helpers funcionais, serviço HTTP e todas as categorias fora do SR-A/SR-B.
- HTML legado em `src/app/pages/relatorioremessa/relatorioremessa.component.html`.
- AppModule, rotas, environments, angular.json, Jest/Sonar/tsconfigs, package/lockfiles e documentos aprovados.

## 7. Referências de integridade

As seguintes referências são históricas da revisão independente; não foram recalculadas nesta atividade.

| Arquivo | Bytes | SHA-256 |
|---|---:|---|
| `retorno-consolidado-dto.model.ts` | 364 | `2CB2B62953A2DA483A93F4C4356891D6D213E35F4BA5E0D1FB0EDB2BDAF3DA54` |
| `retorno-consolidado.model.ts` | 353 | `A3C725ECF4B3842BC8DD4FFB70DB7FB6E6DA5F0C5B3B039264E802341DBF0E49` |
| `retorno-consolidado.contracts.ts` | 539 | `BD1FB7A7CA67245F7A641B64C5498E23249D4F6C4B328EC2B7CDD0CBD092B188` |
| `retorno-consolidado-error.model.ts` | 176 | `9B776014B7B17C7A621BCFAFC0BF88A2860135319841A89560E740810916AC24` |
| `retorno-consolidado.helpers.ts` | 7580 | `A728F618473C9A538160D595A6D321F2CB22CA38DB19D316CBCFF16A1F1A64FF` |
| `retorno-consolidado.helpers.spec.ts` | 9792 | `97A0039F13E9F81564BAA1C06B10EE133D3D29C2202EA5FA36C317C291140C85` |
| `retorno-consolidado-http.config.ts` | 2269 | `C3B77ACEDFE896C43FFFE33A26BBD1E2D54F68603C0120CA8190B0675688E457` |
| `retorno-consolidado-http.config.spec.ts` | 3427 | `D4B1C5478BD040E5CACC4DCC032DF12A62B6A28068D5292A3821BC523DEBBF07` |
| `retorno-consolidado.service.ts` | 1603 | `05069F40B88F50D75AE38DDBDA853F6830FCE612648C7F262E5620A8FB99A743` |
| `retorno-consolidado.service.spec.ts` | 10756 | `66D81215DFEAFDD10559396C2EC3EC2A51B8EAF25F5EBF88AA92DB3B011E7EB3` |

HTML legado: `src/app/pages/relatorioremessa/relatorioremessa.component.html`, 25703 bytes, SHA-256 `CA70D71005AEC8270498797652EA7CBA18488276BEBE2FBFCDBF90F3EF336893`.

As onze referências SHA-256 da seção — dez arquivos do INC-01 e o HTML legado — possuem exatamente 64 caracteres hexadecimais. A correção do hash de `retorno-consolidado-dto.model.ts` é uma correção de transcrição documental baseada na referência histórica informada pela revisão independente e não constitui nova comprovação de integridade desse arquivo.

Branch histórica: `feat/prototipo-consolidado`. HEAD histórico: `ac858fca49ae4aab4d92b583eb936b42e30f9d16`.

Antes da primeira alteração futura, o executor deverá recalcular individualmente os dez hashes e tamanhos, confirmar o HTML legado e o estado Git, e comparar com estas referências. Divergência não autorizada exige interrupção. Os valores não serão apresentados como recalculados nesta preparação.

## 8. Sequência futura de execução

1. Obter autorização expressa do responsável para SR-01 e confirmar baseline atual.
2. Comparar os dez arquivos e o HTML com as referências históricas.
3. Interromper diante de divergência não autorizada.
4. Preservar os artefatos existentes antes da primeira regeneração, quando necessária.
5. Completar H15, C03/C04, S01, S04 e S12.
6. Demonstrar qualquer incompatibilidade funcional antes de alterar SR-B.
7. Preservar o rótulo seguro de C04; ajustar o rótulo somente por incompatibilidade concreta na spec autorizada. O valor U+0000 continuará submetido ao validador.
8. Executar compilação TypeScript sem emissão.
9. Executar compilação com listagem efetiva dos dez arquivos.
10. Executar os testes direcionados das três specs.
11. Executar cobertura individual direcionada dos quatro executáveis.
12. Validar e preservar imediatamente as evidências direcionadas.
13. Executar a regressão integral.
14. Validar e preservar as evidências integrais.
15. Executar os dois builds.
16. Confirmar integridade final.
17. Submeter à revisão técnica independente.

## 9. Comandos de validação

Os comandos são os mesmos do plano definitivo e do plano de saneamento.

```powershell
npx --no-install tsc --noEmit -p tsconfig.spec.json
npx --no-install tsc --noEmit --listFiles -p tsconfig.spec.json
```

```powershell
npm test -- --runTestsByPath src/app/features/retorno-consolidado/domain/retorno-consolidado.helpers.spec.ts
npm test -- --runTestsByPath src/app/features/retorno-consolidado/config/retorno-consolidado-http.config.spec.ts
npm test -- --runTestsByPath src/app/services/retorno-consolidado/retorno-consolidado.service.spec.ts
npm test -- --runTestsByPath src/app/features/retorno-consolidado/domain/retorno-consolidado.helpers.spec.ts src/app/features/retorno-consolidado/config/retorno-consolidado-http.config.spec.ts src/app/services/retorno-consolidado/retorno-consolidado.service.spec.ts
```

```powershell
npm test -- --runTestsByPath src/app/features/retorno-consolidado/domain/retorno-consolidado.helpers.spec.ts src/app/features/retorno-consolidado/config/retorno-consolidado-http.config.spec.ts src/app/services/retorno-consolidado/retorno-consolidado.service.spec.ts --collectCoverageFrom=src/app/features/retorno-consolidado/domain/retorno-consolidado-error.model.ts --collectCoverageFrom=src/app/features/retorno-consolidado/domain/retorno-consolidado.helpers.ts --collectCoverageFrom=src/app/features/retorno-consolidado/config/retorno-consolidado-http.config.ts --collectCoverageFrom=src/app/services/retorno-consolidado/retorno-consolidado.service.ts
```

```powershell
npm test
npm run ng -- build
npm run build:single-spa:siacc-pixautomatico-frontend
```

Não usar `npm run build` como substituto dos três últimos comandos.

### Evidências de cobertura

- Statements: relatório textual do Jest individual.
- Lines: `LH`/`LF` do LCOV.
- Branches: `BRH`/`BRF` do LCOV.
- Functions: `FNH`/`FNF` do LCOV.
- Não usar `DA` como contador de statements.

Cada execução deverá registrar comando, código de saída, resultados, diagnósticos e relatório textual de cobertura correspondente. Evidências direcionadas e integrais deverão ser preservadas separadamente, antes que uma execução posterior possa sobrescrevê-las.

Cada artefato preservado deverá registrar tamanho, SHA-256, identificação da execução correspondente e resultado de validação. Cada um dos quatro executáveis deverá atingir pelo menos 80% em cada métrica aplicável.

Hashes distintos entre XMLs naturalmente regenerados não constituem corrupção nem critério de igualdade. Diferença de execução deve ser separada de alteração indevida de um artefato específico.

## 10. Critérios de encerramento

O SR-01 só poderá ser encerrado quando:

- H15, C03, C04, S01, S04 e S12 estiverem integralmente comprovados.
- os outros 27 grupos forem preservados.
- RF-01 a RF-03 forem atendidos.
- os quatro executáveis alcançarem cobertura mínima de 80% em todas as métricas aplicáveis.
- os dez arquivos forem efetivamente compilados.
- não houver regressão.
- ambos os builds forem aprovados.
- o XML estiver válido e sem U+0000.
- evidências direcionadas e integrais estiverem individualizadas.
- os arquivos protegidos forem preservados.
- não houver alteração fora do escopo.
- a revisão independente estiver concluída.

Não declarar INC-01 aprovado, Quality Gate SonarQube aprovado, A5 ou A6 iniciado por este plano.

## 11. Restrições

Esta atividade não autoriza:

- alteração de código ou specs;
- alteração de documentos existentes;
- atualização de `approvals.md`;
- alteração de configuração ou dependências;
- testes, compilação ou builds;
- regeneração de artefatos;
- chamadas HTTP reais;
- commit ou push;
- aprovação de pendências;
- INC-02 a INC-06;
- início de A5 ou A6.

A única alteração autorizada nesta atividade é a criação deste documento.

## 12. Histórico de revisão

| Versão | Estado | Conteúdo |
|---|---|---|
| v0.1 | PROPOSTA — AGUARDANDO REVISÃO E APROVAÇÃO DO RESPONSÁVEL | Plano residual dos seis grupos remanescentes e SAN-08/MC01-P02, sem implementação. |
| v0.2 | PROPOSTA CONSOLIDADA — AGUARDANDO REVISÃO E APROVAÇÃO DO RESPONSÁVEL | Consolidação AR-01 a AR-05: correção de transcrição do DTO, precisão normativa de C03/C04, semântica reativa de S04, preservação do rótulo seguro de MC01-P02 e sequência de preservação das evidências. |
| v0.2 — Aprovação | APROVADO PELO RESPONSÁVEL — EXECUÇÃO NÃO AUTORIZADA | Aprovado em 16/12/2026 pelo responsável, com AR-01 a AR-05 atendidos. Registro correspondente em `docs/work-items/STRY00144093/approvals.md`. Todas as condições técnicas permanecem vigentes; execução SR-01 e alteração funcional SR-B não autorizadas. |

## 13. Registro técnico da execução SR-B em 16/12/2026

| Controle | Resultado |
|---|---|
| SR-G0B | Confirmado; branch, HEAD, Node.js, npm, dez arquivos, HTML e artefatos preservados foram identificados. |
| SR-B | Confirmada a correção normativa C03 em `retorno-consolidado-http.config.ts`, sem alteração dos arquivos SR-C. |
| RA-01 | C04 passou a verificar instância de `ErroTecnicoConsolidado` e classificação `configuration`. |
| Compilação TypeScript | `tsc --noEmit` e `--listFiles` aprovados; os dez arquivos apareceram na listagem efetiva. |
| Testes direcionados | 182/182 aprovados. |
| Cobertura direcionada | Configuração HTTP: 93.1% statements, 89.47% branches, 100% functions, 93.1% lines. Helpers: 99.09% statements, 98.9% branches, 100% functions, 99.09% lines. Modelo de erro: 100% em todas as métricas aplicáveis. Serviço: 100% em todas as métricas aplicáveis. |
| Regressão integral | 157 suites e 2944 testes aprovados. |
| Builds | Build Angular e build Single SPA de produção aprovados, com avisos históricos de CommonJS e orçamento. |
| XML final | Raiz `testExecutions`, fechamento válido e ausência de U+0000 confirmados. |
| SR-G2B | Branch e HEAD preservados; arquivos protegidos preservados; dois arquivos autorizados alterados. |

Este registro não aprova o INC-01, não encerra o SR-01, não encerra formalmente MC01-P02 e não inicia A5 ou A6.
