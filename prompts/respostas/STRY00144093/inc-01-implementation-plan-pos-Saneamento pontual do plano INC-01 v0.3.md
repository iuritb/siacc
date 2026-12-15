# INC-01 - Preparação de Contratos e Integração HTTP - v0.3

**HU:** STRY00144093 - Tela de consulta e Download de arquivo consolidado CNAB no HUB
**Incremento:** INC-01 - Contratos e integração HTTP
**Versão:** v0.3
**Estado:** AGUARDANDO APROVAÇÃO
**Gate:** A4 - preparação documental; não autoriza implementação

## Histórico da revisão

Versão anterior: INC-01 v0.1. Versão consolidada anterior: INC-01 v0.2.

A revisão v0.3 incorpora DI-01 a DI-07 e consolida os controles executáveis exigidos. O documento preserva A1 v0.4, A2 v0.2 e A3 v0.3. Nenhuma decisão funcional aprovada foi reaberta.

## Objetivo

Preparar exclusivamente um plano executável para:

- modelos e DTO;
- validação defensiva;
- configuração injetável;
- serviço HttpClient;
- testes unitários HTTP e de validação.

Não entrega UI, Store, Query/Gateway, interceptor, mocks, AppModule, legado ou download pelo navegador.

## Pré-condições

- A1 v0.4 aprovada.
- A2 v0.2 aprovada.
- A3 v0.3 aprovada com ressalvas.
- A4 sem incremento autorizado.
- Contract-First vigente.
- Nenhum endpoint real publicado é necessário para testes unitários.
- Nenhuma implementação ou alteração de configuração está autorizada.
- RP-02, RP-03 e o bloco RP-06 do INC-01 permanecem pendentes de aprovação antes da implementação.

## Verificação da integridade da A3

Conclusão: **ESTADO ATUAL CONSISTENTE — não há evidência suficiente de que uma revisão anterior tenha alterado a A3.**

Evidências verificadas diretamente:

- `feature-technical-design.md` identificado como A3 v0.3, estado APROVADA COM RESSALVAS.
- `approvals.md` registra A3 v0.3 aprovada com ressalvas.
- DA-C01 a DA-C08 e DF-01 a DF-08 preservadas.
- RP-01 a RP-08 preservadas.
- D01 a D06 preservadas.
- A sequência INC-01 a INC-06 preservada.
- Nenhum incremento registrado como autorizado.

Não foi localizado mecanismo de comparação histórica Git ou checkpoints aprovados nesta sessão. Não se declara integridade histórica comparativa integral.

## Decisões DI-01 a DI-07

| DI | Decisão confirmada |
|---|---|
| DI-01 | InjectionToken root/factory/useValue; validação reativa da URL ao inscrever; sem alteração do AppModule |
| DI-02 | nomeArquivo nullable no DTO e no modelo |
| DI-03 | data consulta yyyy-MM-dd; LocalDateTime e LocalTime com formatos locais determinísticos |
| DI-04 | id positivo seguro; convenio inteiro seguro/null; sequencial Integer/null |
| DI-05 | service transporta; helpers validam; Query pertence ao INC-02 |
| DI-06 | unsubscribe cancela; erros técnicos, contrato e transporte ficam separados |
| DI-07 | testes direcionados, cobertura individual e compilação fundamentada |

## Evidências consultadas

- `package.json`: scripts `test`, `test:coverage`, `ng`, `build:single-spa` e `serve`.
- `angular.json`: custom webpack, file replacement de environment e ausência de target Angular test.
- `tsconfig.json`, `tsconfig.app.json`, `tsconfig.spec.json`: strict TypeScript e Jest.
- `jest.config.ts`: Jest, jest-preset-angular e thresholds globais.
- `setup-jest.ts`: setupZoneTestEnv.
- `sonar.properties`: LCOV e relatório Sonar.
- `src/app/app.module.ts`: HttpClientModule registrado sem registro consolidado da feature.
- `src/environments/environment.ts`: backendBatchRemessa DES.
- `src/environments/environment.prod.ts`: placeholder `__SIACC_BATCH_REMESSA_URL__`.
- Contrato estático: dois endpoints, DTO Java, Long/Integer, datas, 400/403/404/500.
- Divergências D01 a D06.

Não há HTTP observado, HttpTestingController existente, interceptor, token HTTP ou configuração de autenticação localizada.

# ANEXO NORMATIVO — CONTROLES EXECUTÁVEIS DO INC-01

## Bloco A - Matriz integral de validação

| Campo | Tipo Java | Tipo TypeScript | Campo ausente | Null | Valor vazio | Valor válido | Valor inválido | Decisão/evidência |
|---|---|---|---|---|---|---|---|---|
| id | Long | number | erro estrutural | rejeitar | rejeitar | inteiro positivo seguro | zero, negativo, fração, NaN, Infinity, string, inseguro, duplicado | contrato estático; DI-04; rejeitar resposta integral |
| nomeArquivo | String | string or null | erro estrutural | preservar null | normalizar para null | texto não vazio seguro para dados | tipo não textual não nulo; controles podem ser rejeitados no INC-05 | DI-02; não fabricar nome |
| tipoArquivo | String | string or null | normalizar para null | preservar null | normalizar para null | texto conhecido ou desconhecido válido | tipo não textual não nulo | nulabilidade não confirmada; não mapear Tipo de Remessa |
| situacao | String | string or null | normalizar para null | preservar null | normalizar para null | texto não vazio/RETORNADO etc. | tipo não textual não nulo | não mapear RETORNADO/DISPONÍVEL |
| dataHoraProcessamento | LocalDateTime | string or null | normalizar para null | preservar null | erro de contrato | yyyy-MM-ddTHH:mm, segundos opcionais, fração até nove dígitos sem offset/Z | offset, Z, espaços, data/hora inexistente, tipo incompatível | DI-03; serialização real pendente A6 |
| dataHoraSituacao | LocalTime | string or null | normalizar para null | preservar null | erro de contrato | HH:mm, segundos opcionais, fração até nove dígitos | offset, Z, data anexada, espaço, hora inválida | D01; não fabricar data |
| convenio | Long | number or null | normalizar para null | preservar null | rejeitar | inteiro seguro dentro do range seguro | fração, NaN/Infinity, string, inseguro | nulabilidade/positividade não confirmada |
| sequencial | Integer | number or null | normalizar para null | preservar null | rejeitar | inteiro entre -2147483648 e 2147483647 | string, fração, fora dos limites, inseguro | nulabilidade/range confirmado pelo Java; regra de negócio pendente |

Payload não-array, registro estruturalmente inválido e ID duplicado invalidam a resposta integral. Array vazio é válido.

Propriedades adicionais desconhecidas não podem sobrescrever campos validados.

## Bloco B - Contratos e responsabilidades

### DTO

```typescript
export interface ConsolidadoConsultaDto {
  readonly id: number;
  readonly nomeArquivo: string | null;
  readonly tipoArquivo: string | null;
  readonly situacao: string | null;
  readonly dataHoraProcessamento: string | null;
  readonly dataHoraSituacao: string | null;
  readonly convenio: number | null;
  readonly sequencial: number | null;
}
```

### Modelo interno

```typescript
export interface ModeloConsolidado {
  readonly id: number;
  readonly nomeArquivo: string | null;
  readonly tipoArquivo: string | null;
  readonly situacao: string | null;
  readonly dataHoraProcessamento: string | null;
  readonly dataHoraSituacao: string | null;
  readonly convenio: number | null;
  readonly sequencial: number | null;
}
```

### Resultado da validação

```typescript
export type ValidacaoConsolidadosResult =
  | { readonly type: 'valid'; readonly data: readonly ModeloConsolidado[] }
  | { readonly type: 'empty'; readonly data: readonly [] }
  | { readonly type: 'invalid'; readonly error: ErroConsolidadoSeguro };
```

### Erro técnico local

```typescript
export interface ErroConsolidadoSeguro {
  readonly kind:
    | 'configuration'
    | 'argument'
    | 'contract'
    | 'unauthorized'
    | 'not-found'
    | 'bad-request'
    | 'http'
    | 'network';
  readonly message: string;
}
```

`ErroConsolidadoSeguro` não contém stack, causa, token ou dados sensíveis.

### Arquivo recebido

```typescript
export interface ArquivoConsolidadoRecebido {
  readonly blob: Blob;
  readonly filename: string;
}

export type RecebimentoConsolidadoResult =
  | { readonly type: 'received'; readonly file: ArquivoConsolidadoRecebido }
  | { readonly type: 'error'; readonly error: ErroConsolidadoSeguro };
```

### Disparo reservado

```typescript
export type DisparoDownloadConsolidadoResult =
  | { readonly type: 'dispatched' }
  | { readonly type: 'error'; readonly error: ErroConsolidadoSeguro };
```

Este contrato é reservado ao INC-05.

### Serviço

```typescript
consultarPorData(data: string): Observable<unknown>

baixarPorId(id: number): Observable<HttpResponse<Blob>>
```

O serviço valida configuração e argumentos, executa GET e:

- preserva `unknown` da consulta;
- preserva `HttpResponse<Blob>`;
- utiliza `responseType: 'blob'`;
- utiliza `observe: 'response'`;
- propaga erros de transporte;
- não valida payload integral;
- não produz empty/contract;
- não produz resultado de Query.

### Arquivos responsáveis

- `domain/retorno-consolidado-dto.model.ts`: DTO.
- `domain/retorno-consolidado.model.ts`: modelo interno.
- `domain/retorno-consolidado.contracts.ts`: unions e contratos.
- `domain/retorno-consolidado-error.model.ts`: erro seguro.
- `domain/retorno-consolidado.helpers.ts`: validação.
- `config/retorno-consolidado-http.config.ts`: DI da URL.
- `src/app/services/retorno-consolidado/retorno-consolidado.service.ts`: transporte.

## Bloco C - Matriz de arquivos e ordem

Arquivos iniciais a criar:

| Caminho | Operação | Responsabilidade | Natureza | Exportações principais | Spec |
|---|---|---|---|---|---|
| `src/app/features/retorno-consolidado/domain/retorno-consolidado-dto.model.ts` | criar | DTO externo | tipos | ConsolidadoConsultaDto | helpers.spec |
| `src/app/features/retorno-consolidado/domain/retorno-consolidado.model.ts` | criar | modelo interno | tipos | ModeloConsolidado | helpers.spec |
| `src/app/features/retorno-consolidado/domain/retorno-consolidado.contracts.ts` | criar | unions e resultados | tipos | Consulta/validação/recebimento | helpers/service spec |
| `src/app/features/retorno-consolidado/domain/retorno-consolidado-error.model.ts` | criar | erro seguro | tipos | ErroConsolidadoSeguro | service/spec |
| `src/app/features/retorno-consolidado/domain/retorno-consolidado.helpers.ts` | criar | validar payload/datas/números/nome | executável | validarPayload, validarData, validarId | helpers.spec |
| `src/app/features/retorno-consolidado/domain/retorno-consolidado.helpers.spec.ts` | criar | testes dos helpers | executável | suites | própria |
| `src/app/features/retorno-consolidado/config/retorno-consolidado-http.config.ts` | criar | token/factory/URL | executável | config e factory | config.spec |
| `src/app/features/retorno-consolidado/config/retorno-consolidado-http.config.spec.ts` | criar | testes do token/URL | executável | suites | própria |
| `src/app/services/retorno-consolidado/retorno-consolidado.service.ts` | criar | HttpClient | executável | consultarPorData, baixarPorId | service.spec |
| `src/app/services/retorno-consolidado/retorno-consolidado.service.spec.ts` | criar | HTTP unitário | executável | suites | própria |

Arquivos protegidos:

- `src/app/app.module.ts`
- `src/app/app-routing.module.ts`
- `src/main.single-spa.ts`
- `src/environments/environment.ts`
- `src/environments/environment.prod.ts`
- `angular.json`
- `package.json`
- Jest/Sonar/tsconfigs
- protótipo
- legados

Ordem obrigatória:

1. Verificar arquivos existentes e alterações locais.
2. Criar DTO e modelo.
3. Criar contratos necessários.
4. Criar helpers.
5. Criar testes dos helpers.
6. Criar configuração HTTP.
7. Criar testes da configuração.
8. Criar serviço HTTP.
9. Criar testes do serviço.
10. Verificar compilação.
11. Verificar cobertura individual.
12. Executar regressão aplicável.
13. Consolidar evidências.

Esta ordem é planejamento. Nenhuma etapa será executada nesta atividade.

## Bloco D - Matriz de testes

| ID | Spec | Cenário | Entrada | Resultado esperado | Decisão |
|---|---|---|---|---|---|
| T01 | helpers.spec | payload válido | objeto completo sintético | ModeloConsolidado | DI-02/04 |
| T02 | helpers.spec | array vazio | [] | valid empty | DI-02 |
| T03 | helpers.spec | payload não-array | {} | Erro contract | DI-02 |
| T04 | helpers.spec | corpo ausente | null/undefined | Erro contract | DI-02 |
| T05 | helpers.spec | campo ausente/null/tipo | variações por campo | política por campo | DI-02 |
| T06 | helpers.spec | id inválido | zero/negativo/fração/inseguro/string/null | rejeição integral | DI-04 |
| T07 | helpers.spec | IDs duplicados | dois registros iguais id | rejeição integral | DI-04 |
| T08 | helpers.spec | sequencial inválido | fora Integer/string/fracao/null | rejeição ou null conforme política | DI-04 |
| T09 | helpers.spec | data consulta | datas inexistentes/bissextos | válida ou Erro contract | DI-03 |
| T10 | helpers.spec | LocalDateTime | formatos válidos/inválidos | string preservada ou erro | DI-03 |
| T11 | helpers.spec | LocalTime | formatos válidos/inválidos | hora sem data ou erro | DI-03 |
| T12 | helpers.spec | nomeArquivo | null, vazio, espaços, não-string | preservado/null/erro | DI-02 |
| T13 | service.spec | resposta preservada | [] ou objeto inesperado | serviço não produz empty/contract | DI-05 |
| T14 | config.spec | factory padrão | environment sem placeholder | configuração esperada | DI-01 |
| T15 | service.spec | HTTP 400/403/404/500 | status correspondentes | Erro de transporte | DI-06 |
| T16 | service.spec | rede | HttpErrorResponse/status zero | Erro network | DI-06 |
| T17 | service.spec | unsubscribe | requisição pendente | cancelada/sem pending | DI-06 |
| T18 | service/config spec | configuração inválida | placeholder/relativa/credencial | nenhuma requisição emitida | DI-01 |
| T19 | config.spec | override useValue | config sintética | token substituído | DI-01 |
| T20 | service.spec | Blob/headers | 200 blob + header | HttpResponse preservado | DI-05 |

Preservar T01, T13, T15, T16, T17 e T18.

## Bloco E - Comandos e cobertura

Comandos de cada spec:

```bash
npm test -- --runTestsByPath src/app/features/retorno-consolidado/domain/retorno-consolidado.helpers.spec.ts
npm test -- --runTestsByPath src/app/features/retorno-consolidado/config/retorno-consolidado-http.config.spec.ts
npm test -- --runTestsByPath src/app/services/retorno-consolidado/retorno-consolidado.service.spec.ts
```

Comando conjunto completo:

```bash
npm test -- --runTestsByPath src/app/features/retorno-consolidado/domain/retorno-consolidado.helpers.spec.ts src/app/features/retorno-consolidado/config/retorno-consolidado-http.config.spec.ts src/app/services/retorno-consolidado/retorno-consolidado.service.spec.ts
```

Cobertura direcionada:

```bash
npm run test:coverage
```

Builds:

```bash
npm run ng -- build
npm run build:single-spa:siacc-pixautomatico-frontend
```

TypeScript:

```bash
npx --no-install tsc --noEmit -p tsconfig.spec.json
```

A aplicabilidade real desse comando depende de includes/dependências do tsconfig. O build é necessário para confirmar alcance pelo grafo.

Não modificar Jest.

Cobertura individual:

- LCOV: `coverage/lcov.info`
- Sonar: `reports/sonarqubeTestReport.xml`
- linhas: LH/LF.
- branches: BRH/BRF.
- funções: FNH/FNF.
- percentual = componente / denominador * 100.
- denominador zero = métrica não aplicável.

Requisito: 80% por arquivo executável alterado. Cobertura global não substitui a métrica individual.

## Bloco F - Conclusão e reversão

Critérios de conclusão futuros:

- escopo respeitado;
- DI-01 a DI-07 implementadas;
- três specs aprovadas;
- compilação efetiva;
- cobertura individual >=80%;
- endpoints corretos;
- erros reativos;
- cancelamento correto;
- nenhum arquivo protegido alterado;
- nenhuma dependência nova;
- nenhuma chamada real;
- evidências para feature-reviewer;
- aprovação explícita do responsável.

Reversão segura:

- remover somente os dez arquivos criados pelo INC-01;
- desfazer somente alterações aprovadas do incremento;
- preservar alterações locais;
- não usar reset, clean, checkout, restore ou reversão indiscriminada.

## Bloco G - Rastreabilidade e ressalvas

Matriz RP-01 a RP-08:

| RP | Estado no plano |
|---|---|
| RP-01 | contratos ModeloConsolidado, nome/recebimento/disparo tratados sem redundância |
| RP-02 | matriz por campo definida; nulabilidade real pendente A6 |
| RP-03 | InjectionToken root/factory/useValue e URL definidos |
| RP-04 | autorização pertence INC-02/INC-06 |
| RP-05 | isolamento dos mocks pertence INC-03 |
| RP-06 | arquivos, specs, comandos e cobertura detalhados |
| RP-07 | download pertence INC-05 |
| RP-08 | rastreabilidade atualizada sem alterar a A3 |

Divergências D01 a D06:

- D01: LocalTime sem data; exibirá hora.
- D02: CNAB-150 não demonstrado; não bloqueia frontend.
- D03: suporte efetivo 150 pendente de backend/A6.
- D04: Tipo Remessa indisponível.
- D05: datas movimento/geração não serão calculadas.
- D06: situação efetiva do backend; não mapear para DISPONÍVEL.

CA01 e CA02 não serão declarados integralmente atendidos.

## Bloco H - Gate

Plano v0.3 definido.

- A1/A2/A3 preservadas.
- INC-01 não autorizado.
- INC-02 a INC-06 não autorizados.
- A5/A6 pendentes.
- Nenhum código criado.
- Nenhuma configuração alterada.
- Nenhum comando executado nesta revisão.

Próxima ação: aprovação explícita do plano INC-01 v0.3 e autorização própria do INC-01.
