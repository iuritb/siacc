# INC-01 - Preparação de Contratos e Integração HTTP - v0.2

**HU:** STRY00144093 - Tela de consulta e Download de arquivo consolidado CNAB no HUB
**Incremento:** INC-01 - Contratos e integração HTTP
**Versão:** v0.2
**Estado:** AGUARDANDO APROVAÇÃO
**Gate:** A4 - preparação documental; não autoriza implementação

## Histórico da revisão

Versão anterior: INC-01 v0.1.

RC-01 a RC-07 corrigem os seguintes pontos:

- origem efetiva da configuração HTTP;
- nulabilidade de `nomeArquivo`;
- formatos determinísticos de datas;
- restrições numéricas sem evidência;
- responsabilidades do serviço e da matriz de testes;
- contratos de erro;
- cobertura e compilação.

Este documento preserva a A1 v0.4, A2 v0.2 e A3 v0.3 aprovadas.

## Objetivo

Consolidar um plano executável do INC-01, sem implementação, para que contratos, validação, configuração HTTP e testes possam ser autorizados posteriormente.

O INC-01 entrega somente:

- DTO e modelo interno.
- Helpers de validação.
- Configuração injetável da URL.
- Serviço HttpClient.
- Specs unitárias HTTP e de validação.

Não entrega UI, Store, Query/Gateway, interceptor, mocks, AppModule, legado ou download pelo navegador.

## Pré-condições

- A1 v0.4 aprovada.
- A2 v0.2 aprovada.
- A3 v0.3 aprovada com ressalvas.
- A4 sem incremento autorizado.
- Contract-First vigente.
- Nenhum endpoint real precisa estar publicado para testes unitários.
- Nenhuma implementação ou alteração de configuração está autorizada.
- RP-02, RP-03 e o bloco RP-06 do INC-01 permanecem pendentes de aprovação antes da implementação.

## Evidências consultadas

### Configuração efetiva

- `package.json`: scripts `test`, `test:coverage`, `ng`, `build:single-spa` e `serve`.
- `angular.json`: custom webpack, file replacement de environment e ausência de target Angular test.
- `tsconfig.json`: strict, target ES2022 e strict templates.
- `tsconfig.app.json`: entrada Single SPA.
- `tsconfig.spec.json`: specs Jest em CommonJS.
- `jest.config.ts`: Jest, jest-preset-angular, cobertura e thresholds globais.
- `setup-jest.ts`: `setupZoneTestEnv()`.
- `sonar.properties`: LCOV e relatório Sonar.

### HTTP e DI

- `src/app/app.module.ts`: `HttpClientModule` registrado; não há registro HTTP consolidado de feature.
- `src/environments/environment.ts`: `backendBatchRemessa` DES.
- `src/environments/environment.prod.ts`: placeholder `__SIACC_BATCH_REMESSA_URL__`.
- Nenhum `HTTP_INTERCEPTORS`, interceptor ou `HttpTestingController` localizado no workspace.
- Nenhum `InjectionToken` ou factory HTTP localizado.
- `src/main.single-spa.ts`: bootstrap recebe props do host, mas não define autenticação HTTP.

### Padrões existentes

- Serviços legados usam fetch e `AbortController`.
- `src/app/services/debito-pendente/debito-manual-pendente.service.ts`: base URL por environment e fetch.
- `src/app/services/rec/rec.service.ts`: urlService e fetch.
- `src/app/shared/utils/data/data.utils.ts`: formatação de datas existentes.
- `src/app/shared/errors/erro-generico-api.ts`: erro legado não seguro para reutilizar diretamente sem adaptação.

## RC-01 - Configuração HTTP definitiva

O INC-01 usará:

- `providedIn: 'root'` no `InjectionToken` ou no provider factory.
- Nenhuma alteração do `AppModule`.
- Factory fornecendo o ambiente efetivamente carregado.
- `useValue` nos testes.
- Validação da URL no momento de criação da configuração e novamente antes da emissão da requisição.

### Contrato conceitual

```typescript
export interface RetornoConsolidadoHttpConfig {
  readonly baseUrl: string;
}

export const RETORNO_CONSOLIDADO_HTTP_CONFIG =
  new InjectionToken<RetornoConsolidadoHttpConfig>(
    'RETORNO_CONSOLIDADO_HTTP_CONFIG'
  );
```

### Provider

```typescript
export const RETORNO_CONSOLIDADO_HTTP_CONFIG_PROVIDER: Provider = {
  provide: RETORNO_CONSOLIDADO_HTTP_CONFIG,
  useFactory: criarRetornoConsolidadoHttpConfig
};
```

O provider será registrado por `providedIn: 'root'` no arquivo conceitual ou por provider local no serviço, desde que não altere o `AppModule`.

Não há evidência suficiente para preferir provider local em vez de root. A solução definitiva deste INC-01 recomenda:

- provider root da configuração;
- serviço root;
- substituição por `useValue` em testes.

### Origem da URL

Candidato inicial: `environment.backendBatchRemessa`.

Não afirmar que esse host publica os novos endpoints.

Não substituir placeholder produtivo.

Não inventar hostname, porta, prefixo ou contexto.

### Validação da URL

Comportamento determinístico:

- URL vazia, nula ou somente espaços: erro de configuração.
- placeholder `__SIACC_...__`: erro de configuração em ambiente real.
- URL relativa: erro de configuração.
- protocolo diferente de HTTP/HTTPS: erro de configuração.
- credenciais incorporadas na URL: rejeitar.
- query string na base: rejeitar.
- fragmento na base: rejeitar.
- barra final única: normalizar.
- contexto existente no caminho: preservar.

Com `useValue` em testes, a URL deverá ser sintética e válida.

Falha de configuração não ativa mocks e não realiza fallback.

## RC-02 - Nulabilidade de nomeArquivo

Os contratos ficam:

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

Política proposta:

- campo ausente: erro estrutural.
- null: normalizar para `null`, preservar o registro.
- string vazia ou somente espaços: normalizar para `null`.
- tipo não textual não nulo: erro estrutural.
- nome não será fabricado.
- nome inseguro não será usado como fallback.

A validação do nome para navegador permanece no INC-05.

Um registro com id válido e nome indisponível pode ser recebido pela consulta.

`nomeArquivo` indisponível não impede o recebimento binário pelo id.

A alteração é uma proposta pendente de aprovação. Não modifica o contrato aprovado da A3 v0.3 silenciosamente.

## RC-03 - Datas determinísticas

### Data da consulta

- Calendário local.
- Formato: `yyyy-MM-dd`.
- Datas inexistentes rejeitadas.
- Anos bissextos validados.
- Não converter para UTC.

### LocalDateTime

Formato provisório aceito:

- `yyyy-MM-ddTHH:mm`
- segundos opcionais: `:ss`
- fração opcional até nove dígitos.
- Offset: rejeitado provisoriamente.
- Sufixo Z: rejeitado provisoriamente.
- Espaços: rejeitados.
- String vazia/null: null ou erro conforme presença aprovada.
- Sem timezone: não aplicar deslocamento.

### LocalTime

- `HH:mm`
- segundos opcionais.
- fração até nove dígitos.
- limites HH 00-23, mm 00-59, ss 00-59.
- sem data.
- sem offset, Z ou timezone.
- string vazia/null não compõe data.

Não usar `Date.parse` como única validação.

A representação JSON real continua pendente de A6.

A formatação visual pt-BR é responsabilidade posterior à validação estruturada.

## RC-04 - Restrições numéricas

### id

- inteiro seguro positivo.
- zero rejeitado.
- negativo rejeitado.
- fracionário rejeitado.
- NaN/Infinity rejeitados.
- string numérica não aceita.
- valor inseguro rejeitado sem conversão em string.
- duplicidade rejeita a resposta integral.

### convenio

- inteiro seguro ou null.
- sem restrição de positividade definida por evidência.
- zero, negativos e positivos são considerados válidos provisoriamente enquanto não houver regra negocial contrária.
- fração, inseguro, NaN/Infinity e string rejeitados.

### sequencial

- inteiro dentro dos limites Java Integer.
- mínimo -2147483648.
- máximo 2147483647.
- ou null.
- zero aceito provisoriamente.
- fração, inseguro e string rejeitados.
- validade negocial não é inferida.

## RC-05 - Responsabilidades do serviço e testes

### Serviço

```typescript
consultarPorData(data: string): Observable<unknown>
baixarPorId(id: number): Observable<HttpResponse<Blob>>
```

O serviço é responsável por:

- validar argumentos necessários à emissão;
- validar configuração necessária;
- executar GET;
- preservar `unknown` da resposta de consulta;
- retornar `HttpResponse<Blob>` no download;
- preservar headers;
- propagar erros de transporte.

Não valida estrutura completa do payload.

Não produz `empty` ou `contract`.

Não produz resultado de Query/Gateway.

Não cria object URL.

Não altera seleção ou state.

### Helpers

Os helpers validam o payload:

- array ou não-array;
- campos obrigatórios;
- id/duplicidade;
- tipos;
- datas;
- números;
- nomeArquivo.

### Query/Gateway

Pertencente ao INC-02. Produz:

- `success`;
- `empty`;
- `error`;
- normalização funcional.

Não faz parte do INC-01.

### Matriz corrigida

T01: array válido com elementos esperados.

T13: o serviço preserva `[]` e objeto inesperado sem produzir `empty` ou `contract`; essa responsabilidade pertence ao helper/Query.

T15: propaga status HTTP 400/403/404/500 como erro de transporte.

T16: propaga erro de rede.

T17: unsubscribe cancela o HttpClient request e não deixa requisição pendente.

T18: configuração inválida não chama HttpClient nem mock.

## RC-06 - Contratos de erros

### Contrato local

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

Diferenças:

- configuração/argumento: erro técnico local síncrono ou Observable, conforme consistência reativa.
- contrato: emitido por helper, não pelo service.
- HTTP: propagado pelo Observable e normalizado pela Query.
- rede: propagado pelo Observable.
- 403: mantém kind unauthorized para futuro controle.

Os erros não incluem stack, causa, token ou dados sensíveis.

O service não duplicará normalização da Query.

## RC-07 - Cobertura e compilação

### Comandos direcionados

- `npm test -- --runTestsByPath src/app/features/retorno-consolidado/domain/retorno-consolidado.helpers.spec.ts`
- `npm test -- --runTestsByPath src/app/services/retorno-consolidado/retorno-consolidado.service.spec.ts`

### Cobertura

- `npm run test:coverage`
- LCOV: `coverage/lcov.info`
- reporte Sonar: `reports/sonarqubeTestReport.xml`
- comando direcionado não substitui métrica por arquivo.

### Compilação

- `npm run ng -- build`
- `npm run build:single-spa:siacc-pixautomatico-frontend`
- candidato TypeScript: `npx --no-install tsc --noEmit -p tsconfig.spec.json`

Não declarar que o comando tsc alcança todos os arquivos sem verificar includes/dependências. O build é necessário para confirmar arquivos alcançados pelo grafo.

Não alterar tsconfigs.

### Testes necessários

- factory padrão do InjectionToken;
- override por useValue;
- URL vazia/placeholder/barras;
- composição de endpoints;
- payload;
- HttpTestingController;
- subscribe/unsubscribe;
- arquivo Blob;
- headers;
- 400/403/404/500;
- rede;
- cobertura individual.

## Matriz revisada de arquivos

Arquivos novos:

- `src/app/features/retorno-consolidado/domain/retorno-consolidado-dto.model.ts`
- `src/app/features/retorno-consolidado/domain/retorno-consolidado.model.ts`
- `src/app/features/retorno-consolidado/domain/retorno-consolidado.contracts.ts`
- `src/app/features/retorno-consolidado/domain/retorno-consolidado-error.model.ts`
- `src/app/features/retorno-consolidado/domain/retorno-consolidado.helpers.ts`
- `src/app/features/retorno-consolidado/domain/retorno-consolidado.helpers.spec.ts`
- `src/app/features/retorno-consolidado/config/retorno-consolidado-http.config.ts`
- `src/app/features/retorno-consolidado/config/retorno-consolidado-http.config.spec.ts`
- `src/app/services/retorno-consolidado/retorno-consolidado.service.ts`
- `src/app/services/retorno-consolidado/retorno-consolidado.service.spec.ts`

Arquivos protegidos:

- `src/app/app.module.ts`
- `src/app/app-routing.module.ts`
- `src/main.single-spa.ts`
- `src/environments/environment.ts`
- `src/environments/environment.prod.ts`
- `angular.json`
- `package.json`
- Jest/Sonar/tsconfigs.
- protótipo e legado.

## Matriz RC-01 a RC-07

| RC | Correção | Estado | Evidência/Limitação |
|---|---|---|---|
| RC-01 | InjectionToken root/factory/useValue/URL segura | PROPOSTA PARA APROVAÇÃO | URL publicada não confirmada |
| RC-02 | nomeArquivo nullable | PROPOSTA PARA APROVAÇÃO | nulabilidade real A6 |
| RC-03 | formatos locais determinísticos | PROPOSTA PARA APROVAÇÃO | JSON real A6 |
| RC-04 | restrições numéricas revisadas | PROPOSTA PARA APROVAÇÃO | regras de convenio não confirmadas |
| RC-05 | responsabilidades service/helpers/Query | PROPOSTA PARA APROVAÇÃO | Query pertence INC-02 |
| RC-06 | contratos de erro separados | PROPOSTA PARA APROVAÇÃO | serialização HTTP real A6 |
| RC-07 | testes, cobertura e compilação | PROPOSTA PARA APROVAÇÃO | execução não realizada |

## Criterios de conclusão

- Arquivos exatos definidos.
- Nenhuma configuração protegida alterada.
- Política por campo documentada.
- Configuração HTTP definida.
- Erros separados.
- Helpers e service com responsabilidades claras.
- T13 corrigido.
- T15/T16/T17/T18 corrigidos.
- Nenhuma chamada real.
- Nenhuma implementação criada.

## Gate

Próxima ação: aprovação explícita do plano INC-01 v0.2 e posterior autorização própria do INC-01.
