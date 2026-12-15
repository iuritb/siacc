# INC-01 - Preparacao de Contratos e Integracao HTTP - v0.1

**HU:** STRY00144093 - Tela de consulta e Download de arquivo consolidado CNAB no HUB
**Incremento:** INC-01 - Contratos e integracao HTTP
**Versão:** v0.1
**Estado:** AGUARDANDO APROVAÇÃO
**Gate:** A4 - Preparacao documental; nao autoriza implementacao

## Objetivo

Consolidar uma proposta executavel para o INC-01, fechando RP-02, RP-03 e a parte aplicavel de RP-06.

O incremento futuro deverá entregar somente contratos, validacao defensiva, configuração injetável e integração HttpClient para consulta/download. Não entregará UI, Store, Query/Gateway, interceptor, mocks, legado ou download pelo navegador.

## Pre-condicoes

- A1 v0.4 aprovada.
- A2 v0.2 aprovada.
- A3 v0.3 aprovada com ressalvas.
- A4 sem incrementos autorizados.
- Contract-First vigente.
- Nenhum endpoint real precisa estar publicado para testes unitarios.
- Nenhuma implementação ou alteração de configuração está autorizada.
- RP-02, RP-03 e o bloco do INC-01 de RP-06 deverão permanecer aprovados antes da implementação.

## Fora do escopo

- Componentes, template e SCSS.
- AppModule e rotas.
- Store e Query/Gateway.
- Interceptor e fixtures.
- Environments e angular.json.
- Object URL e utilitário de download.
- Controle Matriz operacional.
- Protótipo e aba Remessas.
- Backend real.
- Comandos de teste/build nesta preparação.

## Evidencias consultadas

### Configuracao

- `package.json`: scripts `ng`, `test`, `test:coverage`, `build:single-spa` e `serve`.
- `angular.json`: custom webpack, file replacement de environment, production/development e ausencia de target Angular test.
- `tsconfig.json`: strict, target ES2022, rootDir src e strict templates.
- `tsconfig.app.json`: entrada Single SPA e tipos Angular.
- `tsconfig.spec.json`: CommonJS, Jest e specs em src.
- `jest.config.ts`: jest-preset-angular, cobertura, reporters Sonar e thresholds globais.
- `setup-jest.ts`: setupZoneTestEnv.
- `sonar.properties`: LCOV e relatório Sonar.

### HTTP e DI

- `src/app/app.module.ts`: HttpClientModule já registrado e providers globais efetivos.
- Nenhum `HTTP_INTERCEPTORS` ou classe HttpInterceptor localizada.
- Nenhum HttpTestingController localizado no workspace.
- Nenhum InjectionToken localizado na pesquisa efetuada.
- `src/environments/environment.ts`: `backendBatchRemessa` DES.
- `src/environments/environment.prod.ts`: placeholder `__SIACC_BATCH_REMESSA_URL__`.
- `src/main.single-spa.ts`: host das props e bootstrap NgModule; não define autenticação HTTP.

### Padrões existentes

- Serviços usam fetch/AbortController em grande parte do legado.
- `src/app/services/debito-pendente/debito-manual-pendente.service.ts`: fetch e base URL por environment.
- `src/app/services/rec/rec.service.ts`: fetch e urlService.
- `src/app/shared/errors/erro-generico-api.ts`: erro existente não seguro para reutilização sem adaptação.
- `src/app/shared/utils/data/data.utils.ts`: helpers locais de data, sem validação local sem timezone presumido.

Não há evidência suficiente de HttpClient, token, interceptor ou bearer já definido para o novo serviço.

## Matriz RP-02 - Validacao por campo

| Campo | Java | TS provisório | Modelo interno | Presença | Null | String vazia | Formato | Limites | Ausente | Tipo incorreto | Evidência | Hipótese defensiva | A6 | Testes |
|---|---|---|---|---|---|---|---|---|---|---|---|---|---|---|
| id | Long | number | number | obrigatória | rejeitar | rejeitar | inteiro JSON seguro | `Number.isSafeInteger`, > 0 | rejeitar resposta | rejeitar | contrato estático | number seguro provisório | confirmar number/string e limites | ausente, null, string, fração, inseguro, negativo, zero, duplicado |
| nomeArquivo | String | string | string | obrigatória | rejeitar resposta | rejeitar | texto válido | sem limite de negócio confirmado | rejeitar resposta | rejeitar | contrato estático | presença obrigatória | confirmar tamanho/nulabilidade | ausente, null, vazio, controles |
| tipoArquivo | String | string or null | string or null | opcional provisória | preservar null | indisponível | texto sem enum fechado | sem limite confirmado | preservar null | rejeitar tipo | nulabilidade não confirmada | tolerancia defensiva provisória | confirmar valores/nulabilidade | válido, null, vazio, unknown, number |
| situacao | String | string or null | string or null | opcional provisória | preservar null | indisponível | texto sem enum fechado | sem limite confirmado | preservar null | rejeitar tipo | tabela preliminar permite null | não mapear RETORNADO/DISPONÍVEL | confirmar valores/nulabilidade | válido, unknown, vazio, null, ausente |
| dataHoraProcessamento | LocalDateTime | string or null | string or null | opcional provisória | preservar null | inválido | string ISO ou equivalente ainda não observado | sem timezone presumido | preservar null | rejeitar | tipo Java conhecido | hipótese string até A6 | confirmar serialização/frações/timezone | válido, inválido, vazio, null |
| dataHoraSituacao | LocalTime | string or null | string or null | opcional provisória | preservar null | inválido | `HH:mm[:ss[.fraction]]` provisório | sem timezone presumido | preservar null | rejeitar | D01 | somente hora recebida | confirmar formato/serialização | válido, fração, sem data, inválido, null |
| convenio | Long | number or null | number or null | opcional provisória | preservar null | rejeitar tipo | inteiro seguro | `Number.isSafeInteger`; negativo/zero provisoriamente rejeitados | preservar null | rejeitar | contrato/nulabilidade preliminar | number seguro provisório | confirmar range/nulabilidade | positivo, zero, negativo, inseguro, fração, string, null |
| sequencial | Integer | number or null | number or null | opcional provisória | preservar null | rejeitar tipo | Integer 32 bits | -2147483648 a 2147483647 | preservar null | rejeitar | contrato/nulabilidade preliminar | não inventar faixa positiva | confirmar nulabilidade/range | zero, positivo, negativo, limites, fora, fração, string, null |

Observações:

- Convenio zero/negativo são política defensiva provisória até evidência de regra; não significam regra negocial aprovada.
- Sequencial aceita range Integer completo; não se presume que negativos sejam válidos para o negócio.
- tipoArquivo não será convertido em Tipo de Remessa.
- situacao desconhecida será preservada; RETORNADO não será convertido em DISPONÍVEL.

## Politica deterministica

- Array vazio JSON: sucesso vazio.
- Payload não-array: erro de contrato.
- Corpo ausente sem semântica pública de vazio: erro de contrato.
- Registro estruturalmente inválido: rejeitar a resposta integral.
- id ou duplicidade inválida: rejeitar a resposta integral.
- nomeArquivo null/vazio/ausente: rejeitar resposta integral.
- tipoArquivo/situacao/datas/convenio/sequencial nulos: preservar apenas conforme política da matriz.
- Campos adicionais: ignorar sem adicionar atributos fictícios.
- Não omitir registros inválidos silenciosamente.
- Não fabricar valores.
- Não converter erro de contrato em lista vazia.

## Contratos finais propostos

```typescript
export interface ConsolidadoConsultaDto {
  readonly id: number;
  readonly nomeArquivo: string;
  readonly tipoArquivo: string | null;
  readonly situacao: string | null;
  readonly dataHoraProcessamento: string | null;
  readonly dataHoraSituacao: string | null;
  readonly convenio: number | null;
  readonly sequencial: number | null;
}

export interface ModeloConsolidado {
  readonly id: number;
  readonly nomeArquivo: string;
  readonly tipoArquivo: string | null;
  readonly situacao: string | null;
  readonly dataHoraProcessamento: string | null;
  readonly dataHoraSituacao: string | null;
  readonly convenio: number | null;
  readonly sequencial: number | null;
}

export type ConsultaConsolidadoResult =
  | { readonly type: 'success'; readonly data: readonly ModeloConsolidado[] }
  | { readonly type: 'empty'; readonly data: readonly [] }
  | { readonly type: 'error'; readonly error: ErroConsolidadoSeguro };

export interface ErroConsolidadoSeguro {
  readonly kind:
    | 'contract'
    | 'unauthorized'
    | 'not-found'
    | 'bad-request'
    | 'http'
    | 'network';
  readonly message: string;
}

export interface ArquivoConsolidadoRecebido {
  readonly blob: Blob;
  readonly filename: string;
}

export type RecebimentoConsolidadoResult =
  | { readonly type: 'received'; readonly file: ArquivoConsolidadoRecebido }
  | { readonly type: 'error'; readonly error: ErroConsolidadoSeguro };

export type DisparoDownloadConsolidadoResult =
  | { readonly type: 'dispatched' }
  | { readonly type: 'error'; readonly error: ErroConsolidadoSeguro };
```

`DisparoDownloadConsolidadoResult` é reservado ao INC-05. O INC-01 não implementará utilitário de disparo.

Não existe variante abort sem produtor concreto.

## RP-03 - Configuracao HTTP proposta

### Caminho

- `src/app/features/retorno-consolidado/config/retorno-consolidado-http.config.ts`

### InjectionToken

```typescript
export interface RetornoConsolidadoHttpConfig {
  readonly baseUrl: string;
}

export const RETORNO_CONSOLIDADO_HTTP_CONFIG =
  new InjectionToken<RetornoConsolidadoHttpConfig>('RETORNO_CONSOLIDADO_HTTP_CONFIG');
```

### Provider recomendado

Provider factory no mesmo arquivo:

```typescript
export const RETORNO_CONSOLIDADO_HTTP_CONFIG_PROVIDER: Provider = {
  provide: RETORNO_CONSOLIDADO_HTTP_CONFIG,
  useFactory: criarRetornoConsolidadoHttpConfig
};
```

Em testes, substituir por `useValue`.

O provider não deve alterar AppModule no INC-01. A solução final da escolha pode usar provider root ou provider local no serviço, mas o InjectionToken deve ser aplicado explicitamente.

### Origem

Candidato inicial: `environment.backendBatchRemessa`.

Não afirmar que o valor publicado corresponde aos endpoints consolidados.

Não substituir placeholder de produção nesta preparação.

### Validacao

- vazio/null: erro de configuração.
- apenas espaços: erro de configuração.
- placeholder `__SIACC_...__`: erro de configuração em ambiente real.
- sem protocolo válido: erro de configuração.
- barra final: normalizar uma barra final.
- contexto existente na base: preservar.
- URL malformada: não emitir HTTP.

### Endpoints

- `GET {baseUrl}/consulta/consolidado/{data}`
- `GET {baseUrl}/consulta/consolidado/{id}/download`

Sem query params, detalhe ou geração.

Data: yyyy-MM-dd validada.

Id: number seguro validado.

### HttpClient

Serviço:

- `src/app/services/retorno-consolidado/retorno-consolidado.service.ts`

Métodos propostos:

- `consultarPorData(data: string): Observable<unknown>`
- `baixarPorId(id: number): Observable<HttpResponse<Blob>>`

Download usa `responseType: 'blob'` e `observe: 'response'`.

Não criará headers, token ou credenciais.

Não valida payload no service; validação pode ficar em helper reservado ao INC-01 e uso pela Query no INC-02.

Erros 400/403/404/500/rede serão propagados sem dados sensíveis.

## Matriz de arquivos do INC-01

| Caminho completo | Operação | Responsabilidade | Dependências | Especificação |
|---|---|---|---|---|
| `src/app/features/retorno-consolidado/domain/retorno-consolidado-dto.model.ts` | criar | DTO | nenhum | helpers/spec |
| `src/app/features/retorno-consolidado/domain/retorno-consolidado.model.ts` | criar | ModeloConsolidado | DTO/contratos | helpers/spec |
| `src/app/features/retorno-consolidado/domain/retorno-consolidado.contracts.ts` | criar | resultados e erro | modelo/erro | helpers/service spec |
| `src/app/features/retorno-consolidado/domain/retorno-consolidado-error.model.ts` | criar | ErroSeguro | nenhum | service/spec |
| `src/app/features/retorno-consolidado/domain/retorno-consolidado.helpers.ts` | criar | validação pura de payload/data/id | DTO/modelo/contratos | helpers/spec |
| `src/app/features/retorno-consolidado/domain/retorno-consolidado.helpers.spec.ts` | criar | testes de validação | helper | própria |
| `src/app/features/retorno-consolidado/config/retorno-consolidado-http.config.ts` | criar | InjectionToken/factory/validação URL | Angular/environment | service/spec |
| `src/app/services/retorno-consolidado/retorno-consolidado.service.ts` | criar | HttpClient consulta/download | config/HttpClient | service/spec |
| `src/app/services/retorno-consolidado/retorno-consolidado.service.spec.ts` | criar | HttpTestingController | service/config | própria |

Arquivos protegidos:

- `src/app/app.module.ts`
- `src/app/app-routing.module.ts`
- `src/main.single-spa.ts`
- `src/environments/environment.ts`
- `src/environments/environment.prod.ts`
- `angular.json`
- `package.json`
- `jest.config.ts`
- `setup-jest.ts`
- `tsconfig.json`
- `tsconfig.app.json`
- `tsconfig.spec.json`
- `sonar.properties`
- protótipo e legado.

## Ordem interna

1. Contratos.
2. Helpers puros.
3. Configuração HTTP.
4. Serviço HttpClient.
5. Specs dos helpers.
6. Specs HttpTestingController.
7. Cobertura individual e compilação.

Não criar UI, Store, Query/Gateway, interceptor ou utilitário de download.

## Matriz de testes

| ID | Spec | Unidade | Cenário | Entrada | Resultado |
|---|---|---|---|---|---|
| T01 | helpers/spec | payload | completo válido | objeto | ModeloConsolidado |
| T02 | helpers/spec | payload | array vazio | [] | empty |
| T03 | helpers/spec | payload | não-array | {} | contract error |
| T04 | helpers/spec | payload | corpo ausente | null/undefined | contract error |
| T05 | helpers/spec | campos | faltante/null/tipo | variações por campo | política determinística |
| T06 | helpers/spec | id | válido/zero/negativo/fracionário/inseguro | number | válido/rejeição |
| T07 | helpers/spec | duplicidade | mesmos ids | lista | rejeição integral |
| T08 | helpers/spec | sequencial | limites/fora/string/null | valores | válido/rejeição |
| T09 | helpers/spec | datas/horas | válido/inválido/null | strings | válido/indisponível/erro |
| T10 | helpers/spec | nomeArquivo | null/vazio/controle | string/null | rejeição |
| T11 | service/spec | consulta | GET, path e data | data válida | requisição |
| T12 | service/spec | consulta | payload válido | HttpResponse JSON | unknown recebido |
| T13 | service/spec | consulta | []/{} | resposta | empty/contract |
| T14 | service/spec | download | GET Blob | id válido | HttpResponse<Blob> |
| T15 | service/spec | status | 400/403/404/500 | status | erro seguro |
| T16 | service/spec | rede | error | network | erro seguro |
| T17 | service/spec | cancelamento | unsubscribe | request pendente | sem pending |
| T18 | service/spec | config | URL vazia/placeholder/barras | config | erro seguro |

## Comandos exatos

- `npm test -- --runTestsByPath src/app/features/retorno-consolidado/domain/retorno-consolidado.helpers.spec.ts`
- `npm test -- --runTestsByPath src/app/services/retorno-consolidado/retorno-consolidado.service.spec.ts`
- `npm test -- --runTestsByPath src/app/features/retorno-consolidado/domain/retorno-consolidado.helpers.spec.ts src/app/services/retorno-consolidado/retorno-consolidado.service.spec.ts`
- `npm run test:coverage`
- `npm run ng -- build`
- `npm run build:single-spa:siacc-pixautomatico-frontend`

Nenhum comando será executado nesta preparação.

O comando combinado com dois specs pode depender da interpretação do Jest CLI; se não houver validação real executada, não será declarado como comportamento comprovado. Os dois comandos direcionados são a referência principal.

## Cobertura e compilacao

- 80% por arquivo executável alterado.
- LCOV em `coverage/lcov.info`.
- relatório Sonar em `reports/sonarqubeTestReport.xml`.
- thresholds globais não substituem cobertura individual.
- build não comprova arquivo não alcançado pelo grafo.
- specs compiladas por `tsconfig.spec.json`.
- não alterar tsconfigs.

## Criterios de conclusao

- arquivos exatamente na matriz;
- nenhum arquivo protegido alterado;
- contratos consistentes;
- matriz RP-02 implementada;
- config injetável sem URL fictícia;
- endpoints corretos;
- HttpClient/HttpResponse;
- cancelamento por unsubscribe;
- specs verdes;
- cobertura individual >=80%;
- build efetivamente alcança os arquivos;
- nenhuma chamada real.

## Reversao segura

Remover apenas arquivos criados pelo INC-01 e desfazer apenas alterações do INC-01. Não usar reset, clean, checkout ou restore. Preservar alterações locais.

## Gate

Nenhuma implementação está autorizada. Próxima ação: aprovação explícita do plano e autorização própria do INC-01.
