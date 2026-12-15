# INC-01 - Preparação de Contratos e Integração HTTP - v0.3

**HU:** STRY00144093 - Tela de consulta e Download de arquivo consolidado CNAB no HUB
**Incremento:** INC-01 - Contratos e integração HTTP
**Versão:** v0.3
**Estado:** AGUARDANDO APROVAÇÃO
**Gate:** A4 - preparação documental; não autoriza implementação

## Histórico da revisão

Versão anterior registrada: INC-01 v0.1.

Versão imediatamente anterior consolidada: INC-01 v0.2.

RC-01 a RC-07 foram corrigidos na revisão v0.2. A revisão v0.3 consolida:

- origem efetiva da configuração HTTP;
- nulabilidade de `nomeArquivo`;
- formatos determinísticos de datas;
- restrições numéricas sem evidência;
- responsabilidades do serviço e da matriz de testes;
- contratos de erro;
- cobertura e compilação.

Este documento preserva a A1 v0.4, A2 v0.2 e A3 v0.3 aprovadas.

## Verificação da integridade da A3

Conclusão: **ESTADO ATUAL CONSISTENTE — não há evidência suficiente de que a revisão anterior alterou a A3.**

Verificações realizadas diretamente no workspace:

- `feature-technical-design.md` está identificado como A3 v0.3, estado APROVADA COM RESSALVAS.
- `approvals.md` registra A3 v0.3 aprovada com ressalvas.
- DA-C01 a DA-C08 permanecem registradas no A3.
- DF-01 a DF-08 permanecem registradas.
- RP-01 a RP-08 permanecem registradas.
- D01 a D06 permanecem documentadas.
- A sequência INC-01 a INC-06 permanece definida.
- Nenhum incremento está registrado como autorizado.
- Nenhuma alteração foi realizada em `feature-technical-design.md` ou `approvals.md` durante esta revisão.

Não foi localizado mecanismo de comparação histórica Git ou checkpoints aprovados nesta sessão. Portanto, não se declara integridade histórica comparativa integral.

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

## DI-01 - Configuração HTTP confirmada

O INC-01 usará um `InjectionToken` criado com `providedIn: 'root'` e factory própria:

```typescript
export interface RetornoConsolidadoHttpConfig {
  readonly baseUrl: string;
}

export const RETORNO_CONSOLIDADO_HTTP_CONFIG =
  new InjectionToken<RetornoConsolidadoHttpConfig>(
    'RETORNO_CONSOLIDADO_HTTP_CONFIG',
    {
      providedIn: 'root',
      factory: () => ({
        baseUrl: environment.backendBatchRemessa
      })
    }
  );
```

Não criar `RETORNO_CONSOLIDADO_HTTP_CONFIG_PROVIDER`.

Não alterar o `AppModule`.

Em testes, substituir o token por `useValue`.

A validação da URL ocorrerá ao inscrever uma operação HTTP, não na criação do token.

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

## DI-02 - Nulabilidade de nomeArquivo confirmada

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

A alteração é uma decisão confirmada para o INC-01. A mudança não altera a A3 e será aplicada somente após autorização própria do incremento.

## DI-03 - Datas e horários determinísticos

### Data da consulta

- Calendário local.
- Formato: `yyyy-MM-dd`.
- Datas inexistentes rejeitadas.
- Anos bissextos validados.
- Não converter para UTC.

### LocalDateTime

Formatos confirmados provisoriamente para o INC-01:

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

## DI-04 - Restrições numéricas confirmadas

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

## DI-05 - Responsabilidades do serviço e testes confirmadas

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

## DI-06 - Cancelamento e contratos de erros confirmados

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

O cancelamento esperado será realizado por unsubscribe, sem variante abort.

Diferenças:

- configuração/argumento: erro técnico emitido pelo canal de erro do Observable, validados por defer no momento da inscrição.
- contrato: emitido por helper, não pelo service.
- HTTP: propagado pelo Observable e normalizado pela Query.
- rede: propagado pelo Observable.
- 403: mantém kind unauthorized para futuro controle.

Os erros não incluem stack, causa, token ou dados sensíveis.

O service não duplicará normalização da Query.

## DI-07 - Cobertura e compilação confirmadas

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

## Matriz DI-01 a DI-07

| DI | Decisão confirmada | Estado | Evidência/Limitação |
|---|---|---|---|
| DI-01 | InjectionToken root/factory/useValue e validação reativa da URL | CONFIRMADA PARA O INC-01 | URL publicada não confirmada |
| DI-02 | nomeArquivo nullable no DTO e no modelo | CONFIRMADA PARA O INC-01; execução pendente | nulabilidade real A6 |
| DI-03 | formatos determinísticos de consulta, LocalDateTime e LocalTime | CONFIRMADA PARA O INC-01 | JSON real A6 |
| DI-04 | id positivo seguro, convenio inteiro seguro ou null e sequencial Integer ou null | CONFIRMADA PARA O INC-01 | regra de convenio não comprovada |
| DI-05 | service transporta; helpers validam; Query pertence INC-02 | CONFIRMADA PARA O INC-01 | implementação posterior |
| DI-06 | unsubscribe cancela; configuração/argumento e contrato preservam erros separados | CONFIRMADA PARA O INC-01 | serialização HTTP real A6 |
| DI-07 | testes direcionados, cobertura individual e compilação fundamentada | CONFIRMADA PARA O INC-01 | execução não realizada |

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

Próxima ação: aprovação explícita do plano INC-01 v0.3 e posterior autorização própria do INC-01.
