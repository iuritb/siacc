# INC-01 — Contratos e integração HTTP — v0.3

**HU:** STRY00144093 — Tela de consulta e Download de arquivo consolidado CNAB no HUB  
**Revisão:** consolidação definitiva documental, 15/12/2026  
**Estado:** APROVADO COM RESSALVAS — INC-01 IMPLEMENTADO COM PENDÊNCIAS — NÃO APTO À APROVAÇÃO  
**Gate:** A4 — implementação exclusiva do INC-01 em andamento  
**Estratégia:** Contract-First; Development Kit v1.1.1.

**Registro da aprovação:** Plano v0.3 aprovado formalmente pelo responsável da HU em 15/12/2026. DI-01 a DI-07 e as definições técnicas complementares foram aprovadas no contexto deste plano. RESS-01 e OBS-01 a OBS-04 foram aceitas sem alteração das definições técnicas; a aprovação não autoriza implementação, não comprova funcionamento e não encerra RP-08.

## 1. Histórico, autoridade e evidências

A v0.1 estabeleceu escopo e controles; a v0.2 revisou RC-01 a RC-07; a v0.3 incorporou DI-01 a DI-07; o saneamento posterior recuperou os blocos A–H, mas perdeu definições. Esta consolidação substitui o texto do plano, não as aprovações. As decisões DI foram confirmadas pelo responsável; as definições complementares abaixo são propostas determinísticas sujeitas à aprovação deste plano. Em conflito com decisão funcional ou arquitetural aprovada, interromper e solicitar esclarecimento, sem editar a A3.

Fontes efetivamente consultadas: plano v0.1, plano v0.3 pós-saneamento e relatório 13; A3 v0.3 aprovada e registro de aprovações exportados; `ConsolidadoConsultaDTO.java`, `RemessaResource.java` (610–682), `RepositorioConsolidadoService.java` (168–219); `package.json`, `tsconfig.json`, `tsconfig.spec.json`, `jest.config.ts`, `angular.json`, `sonar.properties` fornecidos. São cópias, não inspeção do workspace vigente. A1 v0.4, A2 v0.2 e A3 v0.3 aprovadas conforme registro de 15/12/2026. A1 v0.3 mock-first é histórica. A3: ESTADO ATUAL CONSISTENTE conforme relatório anterior, sem comparação histórica integral; RP-08 permanece parcial. Verificar versões e caminhos no workspace antes de aprovar. Não afirmar que a A3 atual foi comparada integralmente.

## 2. Escopo e pré-condições

Entregar somente DTO validado, modelo, contratos de validação, helpers, configuração injetável e serviço HTTP com três specs. Não entregar Query/Gateway, Store, componentes, autorização operacional, interceptor, fixtures de desenvolvimento, browser download, rotas ou integração ao legado. Nenhum endpoint publicado é necessário para testes unitários. Antes de implementar: verificação somente leitura, aprovação explícita deste plano e autorização específica do INC-01; conferir alterações locais e inexistência de colisões nos caminhos. Se houver colisão ou incompatibilidade material, parar. A5 e A6 pendentes; A6 exige A5 e autorização própria.

## 3. Contrato estático e limites

`GET /consulta/consolidado/{data}` com data local yyyy-MM-dd, sem query params, retorna lista JSON; 400 data inválida, 403 não Matriz. `GET /consulta/consolidado/{id}/download` retorna octet-stream e Content-Disposition; 403 não Matriz, 404 inexistente, 400 se id nulo chegar ao método (não garante resposta para rota ausente), falhas internas possíveis. Backend exige ACC_MATRIZ; não inventar autenticação, bearer, interceptor, endpoint de detalhes ou geração. Consulta filtra dataHoraGeracao no dia, formatos CNAB-750/150, ordena geração e id decrescentes. Situação e hora podem ser nulas; hora perde a data; convênio pode ser nulo. Download reconstrói bytes, não base64. Não assumir que CNAB-150 funciona realmente. Não afirmar formato JSON real, URL publicada, CORS, headers acessíveis ou mapper de erros observados.

## 4. Decisões confirmadas

| DI | Decisão | Evidência futura |
|---|---|---|
| DI-01 | InjectionToken root com factory própria, sem AppModule | C01–C05, S01–S04 |
| DI-02 | nomeArquivo nullable; vazio vira null; ausente ou tipo incompatível invalida | H04–H06 |
| DI-03 | formatos locais explícitos; ausência/null temporal tolerados; inválidos rejeitados | H07–H09, S05 |
| DI-04 | id inteiro seguro positivo; convênio inteiro seguro; sequencial Integer | H10–H13, S06 |
| DI-05 | Service transporta, helpers validam, Query futura normaliza | H01–H03, S07–S09 |
| DI-06 | defer, erro local reativo, unsubscribe | S01, S04–S06, S10–S12 |
| DI-07 | três specs, compilação efetiva, 80% individual | seção 10 |

Todas CONFIRMADAS PELO RESPONSÁVEL — IMPLEMENTAÇÃO PENDENTE.

## 5. RP-02 — matriz normativa

Tipos TypeScript abaixo valem para DTO **após** validação e modelo interno; entrada HTTP é unknown. O record Java não prova presença JSON, nulabilidade ou serialização. Políticas de ausência de tipoArquivo, situacao, convenio e sequencial preservam a v0.1 e o saneamento: normalizar ausência para null, proposta defensiva complementar (não regra de negócio). Não adotar a sugestão anterior de rejeitar ausência numérica sem aprovação. 

| Campo | Java | TS DTO/modelo | Ausente | Null | Vazio/espaços | Válido | Inválido | Base/testes |
|---|---|---|---|---|---|---|---|---|
| id | Long | number | rejeitar | rejeitar | rejeitar | inteiro seguro >0 | zero, negativo, fração, string, NaN, infinito, inseguro, duplicado | DI-04; H10/H11 |
| nomeArquivo | String | string ou null | rejeitar | preservar | null | string não branca, preservar original | não string não nulo | DI-02; H04–H06 |
| tipoArquivo | String | string ou null | null | preservar | null | texto não branco, inclusive desconhecido | não string não nulo | v0.1; H14 |
| situacao | String | string ou null | null | preservar | null | texto não branco, inclusive desconhecido | não string não nulo | repo admite null; H14 |
| dataHoraProcessamento | LocalDateTime | string ou null | null | preservar | rejeitar | formato local abaixo | formato/tipo/calendário inválido | DI-03; H08 |
| dataHoraSituacao | LocalTime | string ou null | null | preservar | rejeitar | hora local abaixo | formato/tipo/hora inválida | DI-03/D01; H09 |
| convenio | Long | number ou null | null | preservar | rejeitar | inteiro seguro inclusive zero/negativo | fração, string, NaN, infinito, inseguro | DI-04; H12 |
| sequencial | Integer | number ou null | null | preservar | rejeitar | inteiro -2147483648 a 2147483647 | fração, string, NaN, infinito, fora da faixa | DI-04; H13 |

Presença: propriedade própria; propriedade explicitamente undefined não é JSON e é inválida (proposta complementar). Sem coerção, arredondamento, truncamento ou enum fechado. Strings não brancas são preservadas sem trim no modelo; segurança de filename fica no INC-05. Não mapear RETORNADO para DISPONÍVEL ou tipoArquivo para Tipo de Remessa. 

### 5.1 Datas

Data de consulta: exatamente quatro dígitos de ano, dois de mês e dia, yyyy-MM-dd. Política complementar: anos 0001–9999, calendário gregoriano, bissexto divisível por 4 salvo séculos não divisíveis por 400. LocalDateTime: data válida + T + HH:mm, opcional :ss, opcional ponto e 1–9 dígitos somente após segundos. LocalTime: HH:mm com mesmos segundos/fração. Hora 00–23, minuto/segundo 00–59. Rejeitar espaços externos/internos indevidos, Z, offset, timezone, data anexada ao LocalTime, fração sem segundos, data inexistente. Não usar Date.parse isoladamente, UTC ou conversão de fuso. Preservar texto válido; não inferir data de situação. Formatos provisórios até A6.

### 5.2 Payload

Somente array de objetos não nulos e não arrays; cada elemento validado, sem omissão silenciosa. Array vazio retorna valid com data []. Qualquer registro inválido ou id duplicado rejeita integralmente. Corpo null/undefined, objeto isolado e elementos primitivos inválidos. Construir modelo por campos explícitos, ignorar extras, não espalhar payload desconhecido. Preservar ordem. Erro de contrato sem valor bruto. Não transformar falha em vazio.

## 6. Contratos e responsabilidades (RP-01/DI-05/06)

DTO `ConsolidadoConsultaDto` e `ModeloConsolidado`: interfaces readonly com exatamente os oito campos e tipos da matriz. Não tipar HTTP bruto como DTO. Modelo interno único. Contratos conceituais (não código já implementado):

```typescript
export type CampoConsolidado = keyof ModeloConsolidado;
export interface ErroValidacaoConsolidado {
  readonly kind: 'contract';
  readonly reason: 'payload' | 'record' | 'field' | 'duplicate-id';
  readonly index?: number;
  readonly field?: CampoConsolidado;
}
export type ValidacaoConsolidadosResult =
  | { readonly type: 'valid'; readonly data: readonly ModeloConsolidado[] }
  | { readonly type: 'invalid'; readonly error: ErroValidacaoConsolidado };
export class ErroTecnicoConsolidado extends Error {
  constructor(readonly kind: 'configuration' | 'argument', message: string) { super(message); }
}
```

Erro técnico com mensagem fixa segura, sem URL/payload/token; não confundir com `ErroConsolidadoSeguro` de apresentação. Helpers retornam resultado discriminado, não empty. Assinaturas públicas propostas:

```typescript
export function validarDataConsulta(value: unknown): value is string;
export function validarIdConsolidado(value: unknown): value is number;
export function validarLocalDateTime(value: unknown): value is string;
export function validarLocalTime(value: unknown): value is string;
export function validarPayloadConsolidados(value: unknown): ValidacaoConsolidadosResult;
```

Helpers privados podem decompor calendário, hora, texto nullable e números; sem Angular/HTTP. Service injetável root com constructor DI de HttpClient e token; métodos `consultarPorData(data: string): Observable<unknown>` e `baixarPorId(id: number): Observable<HttpResponse<Blob>>`. Ambos usam defer: validar argumento e configuração por inscrição (ordem proposta: argumento primeiro), compor URL, retornar GET. Erros locais lançados **dentro** de defer tornam-se erro do Observable; nenhuma requisição inválida. HTTP e rede propagam HttpErrorResponse original, inclusive status 403/0; sem normalização, retry, fallback ou log de dados sensíveis. Download observe:'response', responseType:'blob'; preservar corpo e headers, sem interpretar filename, sem validar conteúdo para navegador neste incremento. Consulta preserva inclusive payload inesperado. Unsubscribe cancela requisição pendente; sem AbortController, variante abort, switchMap ou estado no serviço.

INC-02: Query interpreta valid [] como empty, demais valid como success, invalid como erro seguro; normaliza erros técnicos/HTTP/rede, preserva 403 para autorização. `ConsultaConsolidadoResult` referencia ModeloConsolidado. `ErroConsolidadoSeguro` e `RecebimentoConsolidadoResult`/`ArquivoConsolidadoRecebido` permanecem documentados para o INC-02 conforme necessidade real, sem implementar antecipadamente filename ou browser. `DisparoDownloadConsolidadoResult` reservado INC-05, sem Blob; preservar kind download quando necessário. Não criar DownloadConsolidadoResult redundante. INC-05 valida Blob, rejeita JSON/HTML identificável mesmo 200, filename* > filename > nomeArquivo seguro, sem nome genérico; se nenhum seguro, erro; revogar object URL e feedback de disparo, não salvamento. Não bloquear 150 artificialmente.

## 7. RP-03 — configuração HTTP

Arquivo `src/app/features/retorno-consolidado/config/retorno-consolidado-http.config.ts`:

```typescript
export interface RetornoConsolidadoHttpConfig { readonly baseUrl: string; }
export const RETORNO_CONSOLIDADO_HTTP_CONFIG =
  new InjectionToken<RetornoConsolidadoHttpConfig>('RETORNO_CONSOLIDADO_HTTP_CONFIG', {
    providedIn: 'root',
    factory: () => ({ baseUrl: environment.backendBatchRemessa })
  });
export function validarBaseUrl(value: unknown): string;
export function montarUrlConsulta(baseUrl: string, data: string): string;
export function montarUrlDownload(baseUrl: string, id: number): string;
```

Assinaturas conceituais; import do environment pelo caminho relativo correto (a conferir no workspace). Factory apenas lê configuração; sem provider separado, sem AppModule, override por useValue. Helpers de URL lançam ErroTecnicoConsolidado; composição recebe argumentos já validados pelo serviço, valida base e concatena segmentos fixos. Política complementar: trim externo da base; rejeitar vazio, placeholder `__SIACC_BATCH_REMESSA_URL__`, relativo, protocolo não HTTP(S), host ausente, URL malformada, credenciais, query ou fragmento (inclusive delimitadores vazios), whitespace interno, backslash e caracteres de controle. Usar URL para verificar estrutura, não reescrever host/contexto; remover todas as barras finais, preservar caminho existente; não duplicar /consulta por heurística. Se base já contiver contexto incompatível, reportar na verificação; não inventar contexto. Sem fallback. Não validar durante bootstrap. Exemplo exclusivamente sintético: `https://example.invalid/batch/` → `https://example.invalid/batch/consulta/consolidado/2026-12-15`; download `/consulta/consolidado/123/download`. URL real e autenticação pendentes A6.

## 8. RP-06 — matriz de arquivos e sequência

Todos novos, operação criar somente após autorização. Se existir arquivo, interromper e pedir revisão de escopo. Prefixos abaixo são caminhos exatos relativos à raiz.

| Caminho | Responsabilidade/exports | Dependências | Spec | Natureza |
|---|---|---|---|---|
| src/app/features/retorno-consolidado/domain/retorno-consolidado-dto.model.ts | ConsolidadoConsultaDto | nenhuma | H | tipos |
| src/app/features/retorno-consolidado/domain/retorno-consolidado.model.ts | ModeloConsolidado | nenhuma | H | tipos |
| src/app/features/retorno-consolidado/domain/retorno-consolidado.contracts.ts | CampoConsolidado, ErroValidacaoConsolidado, ValidacaoConsolidadosResult | modelo | H | tipos |
| src/app/features/retorno-consolidado/domain/retorno-consolidado-error.model.ts | ErroTecnicoConsolidado | Error nativo | C/S | executável |
| src/app/features/retorno-consolidado/domain/retorno-consolidado.helpers.ts | cinco helpers públicos da seção 6 | DTO, modelo, contracts | H | executável |
| src/app/features/retorno-consolidado/domain/retorno-consolidado.helpers.spec.ts | H | helpers, tipos | própria | teste |
| src/app/features/retorno-consolidado/config/retorno-consolidado-http.config.ts | token, interface e três helpers URL | Angular DI, environment, erro técnico | C | executável |
| src/app/features/retorno-consolidado/config/retorno-consolidado-http.config.spec.ts | C | TestBed, token, environment, erro | própria | teste |
| src/app/services/retorno-consolidado/retorno-consolidado.service.ts | RetornoConsolidadoService | HttpClient, RxJS, config, helpers, erro | S | executável |
| src/app/services/retorno-consolidado/retorno-consolidado.service.spec.ts | S | TestBed, HttpClientTestingModule, HttpTestingController, service, config, erro | própria | teste |

H/C/S são as três specs da tabela. Cada arquivo concluído quando exports e responsabilidades correspondem ao plano, compilam e têm evidência aplicável. DTO deve ser efetivamente usado pelo helper; não criar arquivo de tipo sem consumidor. Consumidores futuros Query/Store não serão criados. Nenhuma modificação em arquivo existente de código/configuração. Proteger AppModule, rotas, main.single-spa, environments, angular.json, package/lockfiles, Jest/Sonar/tsconfigs, serviços legados, protótipo, abas Remessas/Consolidados, docs aprovados, approvals, agents/skills/instructions. Reutilizar HttpClientModule existente, não alterar UrlService. Sem dependência nova.

Ordem: (1) verificar caminhos e alterações locais; (2) DTO/modelo; (3) contratos e erro técnico; (4) helpers; (5) spec H; (6) configuração; (7) spec C; (8) serviço; (9) spec S; (10) compilação; (11) testes/cobertura; (12) regressão/build; (13) evidências e revisão. Não executar nesta preparação.

## 9. Matriz executável de testes

H = helpers.spec, C = http.config.spec, S = service.spec (caminhos completos na seção 8). Casos agrupados devem ser parametrizados com expectativas individuais. Dados exclusivamente sintéticos. T01–T20 são referências históricas do saneamento; abaixo há IDs novos para evitar alterar silenciosamente seus significados. T01 corrigido para array, T13 preservação bruta, T15/T16 propagação original, T17 cancelamento, T18 erro local sem requisição.

| ID / spec | Entrada/cenário | Resultado esperado | DI / referência |
|---|---|---|---|
| H01 H | array de dois registros completos, CNAB-750/150 | valid, modelo com oito campos e ordem preservada | 05/T01 |
| H02 H | [] | valid data [] (não empty) | 05/T02 |
| H03 H | null, undefined, {}, string, número; array com null/array/primitivo | invalid payload ou record | 05/T03–04 |
| H04 H | nome válido, com espaços externos não brancos | preservar exatamente | 02/T12 |
| H05 H | nome null, '', '   ' | valid, nome null | 02/T12 |
| H06 H | nome ausente, undefined, number, objeto, boolean | invalid field nomeArquivo | 02/T05/T12 |
| H07 H | 2024-02-29, 2000-02-29, 2026-12-15; 1900-02-29, 2026-02-29, 2026-04-31, mês 00/13, dia 00, ano 0000, ano com 5 dígitos, espaços, formato BR, null, número | primeiros true, demais false | 03/T09 |
| H08 H | processamento com minuto, segundo, frações 1/9 dígitos; ausente/null; vazio, espaço, calendário inválido, hora 24, minuto/segundo 60, fração sem segundos/10 dígitos, Z, offset, timezone, tipo não textual, undefined | preservar válidos, ausência/null → null, demais invalid | 03/T10 |
| H09 H | situação 00:00, 23:59:59, frações 1/9; ausente/null; vazio, espaços, data anexada, hora 24, minuto/segundo 60, fração sem segundos/10 dígitos, Z, offset, timezone, tipo incompatível, undefined | preservar somente hora válida, ausência/null → null, demais invalid | 03/T11 |
| H10 H | id 1/MAX_SAFE_INTEGER; 0,-1,1.5,NaN,±Infinity,MAX_SAFE_INTEGER+1,'1',null,ausente,undefined | válidos aceitos, demais invalid; guard false | 04/T06 |
| H11 H | dois registros mesmo id; primeiro válido e segundo inválido | invalid duplicate-id ou field; sem dados parciais | 04/T07 |
| H12 H | convenio 0,-1,±MAX_SAFE_INTEGER,null,ausente; fração,NaN,±Infinity,inseguro,string,undefined | primeiros preservados/null; demais invalid | 04/T05 |
| H13 H | sequencial 0,-1,2147483647,-2147483648,null,ausente; limites ±1 fora, fração,NaN,Infinity,string,undefined | primeiros preservados/null; demais invalid | 04/T08 |
| H14 H | tipoArquivo/situacao conhecidos e desconhecidos, null, ausente, vazio, espaços; número, boolean, objeto, undefined | texto preservado sem mapeamento, indisponíveis null, tipos inválidos rejeitados | 05/T05 |
| H15 H | propriedades extras, incluindo chave __proto__ em JSON sintético | somente oito campos próprios, sem sobrescrita | 05 |
| C01 C | TestBed sem provider manual do token | factory resolve environment.backendBatchRemessa sem validar | 01/T14 |
| C02 C | override useValue com base sintética | valor substituído | 01/T19 |
| C03 C | http/https, contexto, barras finais múltiplas, trim externo | base válida preservando contexto; endpoints exatos sem barra duplicada | 01 |
| C04 C | vazio, espaços, placeholder, relativo, ftp, host ausente, credenciais, query/fragmento inclusive vazios, backslash, controle, whitespace interno, malformada | ErroTecnicoConsolidado configuration, mensagem fixa | 01/T18 |
| C05 C | factory com configuração padrão sem uso HTTP | não valida antecipadamente; testar igualdade ao environment real, não exigir URL publicada | 01 |
| S01 S | chamar ambos métodos sem subscribe | expectNone; sem erro síncrono | 06 |
| S02 S | consulta válida com base de contexto | GET URL exata, sem params, flush array | 01/05 |
| S03 S | download id válido | GET URL exata, responseType blob, resposta completa | 01/05 |
| S04 S | base inválida, ambos métodos | erro reativo configuration, expectNone | 01/06/T18 |
| S05 S | data inválida | erro reativo argument, expectNone | 03/06 |
| S06 S | id inválido | erro reativo argument, expectNone | 04/06 |
| S07 S | consulta flush [], {}, array completo | mesmo payload unknown; sem empty/contract | 05/T13 |
| S08 S | Blob sintético + Content-Disposition | HttpResponse com Blob e header preservados | 05/T20 |
| S09 S | Blob sem Content-Disposition | resposta preservada, sem inventar filename | 05/T20 |
| S10 S | 400/403/404/500 em consulta/download | HttpErrorResponse, status preservado; sem erro seguro | 06/T15 |
| S11 S | ProgressEvent de erro de rede em ambos | HttpErrorResponse status 0 | 06/T16 |
| S12 S | subscribe, capturar TestRequest, unsubscribe antes de flush | cancelled true; sem emissão funcional | 06/T17 |
| S13 S | duas inscrições no mesmo Observable | duas requisições independentes, sem estado/cache | 06 |

HttpClientTestingModule e HttpTestingController, verify no afterEach, capturar requisição antes de cancelar; não mascarar pendências com ignoreCancelled global. Verificar ausência de requisição e erro no subscribe separadamente. Nenhuma chamada real, fixture produtiva, token real ou conteúdo bancário. Testes de helpers não dependem de TestBed. Não exigir sucesso real CNAB-150; Blob sintético testa transporte apenas.

## 10. Comandos, compilação e cobertura (DI-07)

Comandos planejados para raiz do workspace, uma linha por comando, compatíveis com npm/Windows; validar scripts e versões vigentes em leitura. Não executar nesta preparação. Nenhuma instalação automática. Scripts observados: test = jest --no-cache --coverage; test:coverage = jest --coverage; ng = ng; build Single SPA = ng build siacc-pixautomatico-frontend --configuration production. Não usar npm run build (encadeia ng test sem target observado).

### 10.1 Testes direcionados e conjunto

```bash
npm test -- --runTestsByPath src/app/features/retorno-consolidado/domain/retorno-consolidado.helpers.spec.ts
npm test -- --runTestsByPath src/app/features/retorno-consolidado/config/retorno-consolidado-http.config.spec.ts
npm test -- --runTestsByPath src/app/services/retorno-consolidado/retorno-consolidado.service.spec.ts
npm test -- --runTestsByPath src/app/features/retorno-consolidado/domain/retorno-consolidado.helpers.spec.ts src/app/features/retorno-consolidado/config/retorno-consolidado-http.config.spec.ts src/app/services/retorno-consolidado/retorno-consolidado.service.spec.ts
```

Individuais úteis para diagnóstico; conjunto obrigatório. Cobertura direcionada obrigatória (Jest 29 aceita opção array repetida; conferir CLI local na execução, sem alterar configuração):

```bash
npm test -- --runTestsByPath src/app/features/retorno-consolidado/domain/retorno-consolidado.helpers.spec.ts src/app/features/retorno-consolidado/config/retorno-consolidado-http.config.spec.ts src/app/services/retorno-consolidado/retorno-consolidado.service.spec.ts --collectCoverageFrom=src/app/features/retorno-consolidado/domain/retorno-consolidado-error.model.ts --collectCoverageFrom=src/app/features/retorno-consolidado/domain/retorno-consolidado.helpers.ts --collectCoverageFrom=src/app/features/retorno-consolidado/config/retorno-consolidado-http.config.ts --collectCoverageFrom=src/app/services/retorno-consolidado/retorno-consolidado.service.ts
```

Quatro arquivos de produção executáveis; três specs não são alvo de cobertura de produção; interfaces puramente de tipos não têm métrica executável. Conferir presença dos quatro SF no LCOV; ausência não equivale a 100%. Não reduzir thresholds, excluir código ou modificar Jest. Thresholds globais observados branches50/functions70/lines40/statements40; não substituem 80% individual. Registrar exit code e falhas; não declarar aprovação com falha de threshold. Se falha de CLI, reportar e corrigir invocação com ferramentas locais sem mudar escopo.

### 10.2 Compilação efetiva

```bash
npx --no-install tsc --noEmit -p tsconfig.spec.json
npx --no-install tsc --noEmit --listFiles -p tsconfig.spec.json
```

Obrigatórios: primeira verificação de tipos e segunda evidência de alcance (saída pode ser extensa; registrar os dez caminhos). Cópia inspecionada de tsconfig.spec.json: `extends: "./tsconfig.json"`, `include: ["src/**/*.spec.ts", "src/**/*.d.ts"]`, module CommonJS, moduleResolution node, types jest/node; não declara files ou exclude. Base tsconfig.json: include src/**/*, rootDir ./src, strict true, target ES2022; não declara files/exclude. Include filho substitui include base; as três specs são raízes e seus imports transitivos alcançam os sete arquivos de produção se a matriz for seguida (H importa helpers e tipos; helpers importa DTO/modelo/contracts; C importa config e erro; S importa serviço/config/helpers/erro). Conferir efetivamente os dez no listFiles, inclusive imports de tipos. Se faltar arquivo, não considerar compilação concluída; corrigir dependência real prevista ou reportar necessidade de autorização, sem criar import artificial, rota ou alterar tsconfig. A compilação cobre também specs existentes; erros preexistentes devem ser documentados, não corrigidos fora de escopo. Não executar npx se ferramenta local ausente; não instalar.

### 10.3 Regressão e builds

```bash
npm test
npm run ng -- build
npm run build:single-spa:siacc-pixautomatico-frontend
```

Regressão completa e build Single SPA de produção obrigatórios como verificação de não regressão, condicionados ao ambiente disponível; bloqueio deve ser reportado e impede declarar evidência completa. Build Angular genérico complementar, pois angular.json observado tem default production e mesma entrada Single SPA; confirmar equivalência no workspace. Build não comprova inclusão dos novos arquivos não alcançados pelo grafo da aplicação; tsc/specs são a evidência específica. Não publicar nem servir aplicação. `npm run test:coverage` é cobertura geral complementar, não substitui comando direcionado.

### 10.4 Evidências individuais

Após cobertura direcionada, antes de outro Jest sobrescrever relatórios, registrar SF/LF/LH/BRF/BRH/FNF/FNH por arquivo de produção e percentuais: linhas = 100 LH/LF; branches = 100 BRH/BRF; funções = 100 FNH/FNF; denominador zero = N/A. Usar valores não arredondados para comparação; registrar também statements do relatório text por arquivo. Proposta conservadora até confirmação do quality gate: >=80% em cada métrica aplicável por arquivo (linhas, branches, funções, statements); não confundir com exigência Sonar de cobertura combinada. `sonar.properties` aponta coverage/lcov.info e reports/sonarqubeTestReport.xml; relatório XML é execução de testes, não cobertura. Sonar real depende de análise/quality gate não observado. Registrar tabela com arquivo, contagens, percentuais, N/A justificado, resultado; preservar evidência direcionada e depois regressão separadamente. Não afirmar aprovação Sonar sem resultado real. Não alterar configurações ou thresholds.

## 11. Critérios de conclusão e reversão

Plano pronto para aprovação somente após verificação de compatibilidade sem divergência material e confirmação das propostas complementares. Implementação futura concluída somente se: dez arquivos autorizados (ou mudança explicitamente aprovada), nenhuma alteração protegida, contratos/DI respeitados, três specs aprovadas, endpoints/headers/erros/cancelamento comprovados, compilação e alcance comprovados, cobertura individual >=80% conforme seção 10, regressão/build aplicáveis, sem dependência nova, sem HTTP real, sem mock produtivo, evidências e limitações registradas. Feature-reviewer revisa de forma independente; responsável aprova explicitamente INC-01. Não confundir plano aprovado, implementação autorizada, implementação concluída, testes aprovados, revisão e incremento aprovado.

Reversão somente mediante autorização: registrar estado inicial e diff/arquivos não rastreados antes de implementar; identificar alterações exclusivas do incremento; remover apenas arquivos comprovadamente novos e exclusivos, sem trabalho posterior de terceiros; se houver mistura de alterações, parar e solicitar orientação. Não remover automaticamente os dez caminhos; não usar reset/clean/checkout/restore destrutivo, não descartar trabalho preexistente. Não executar reversão nesta preparação.

## 12. Rastreabilidade e ressalvas

| RC | Correção consolidada | DI / seção | Estado |
|---|---|---|---|
| RC-01 | token root/factory e política URL | 01/7 | proposta consolidada; evidência futura |
| RC-02 | nome nullable com presença obrigatória | 02/5 | decisão confirmada |
| RC-03 | formatos locais determinísticos | 03/5.1 | decisão confirmada; wire A6 |
| RC-04 | números seguros, Integer | 04/5 | decisão confirmada; wire A6 |
| RC-05 | transporte/validação/Query separados | 05/6,9 | proposta consolidada |
| RC-06 | erro técnico distinto e defer | 06/6 | proposta consolidada |
| RC-07 | três specs, comandos, alcance, cobertura | 07/9–10 | proposta consolidada; execução futura |

| RP | Tratamento e estado |
|---|---|
| RP-01 | modelo único, sem resultado redundante/abort; corrigida documentalmente na A3; evidência futura INC-01/05 |
| RP-02 | matriz seção 5 pronta para aprovação; serialização/nulabilidade real A6 |
| RP-03 | seção 7 pronta para aprovação; URL publicada A6 |
| RP-04 | INC-02/06: helper ACC_MATRIZ seguro, 403 invalida e impede reabilitação pelo mesmo token; pai preserva rejeição no ciclo de vida; pendente |
| RP-05 | INC-03: fileReplacements, providers, cenários, indicador, default off, ausência direta/indireta em produção; pendente |
| RP-06 | seções 8–11 prontas para aprovação do INC-01 somente; demais incrementos pendentes |
| RP-07 | INC-05: conteúdo/filename/Blob/revogação/feedback/controle por id; pendente |
| RP-08 | parcial: plano recupera rastreabilidade; A3 exportada ainda parafraseia CA e contém referências/estados históricos inconsistentes; não modificar A3; conferir no workspace |

| Divergência | Evidência/impacto | Tratamento / incremento | Encerramento |
|---|---|---|---|
| D01 | LocalTime/toLocalTime perde data de situação | INC-01 preservar hora; INC-04 exibir apenas hora | backend disponibilizar data/hora e A6; aberta |
| D02 | reconstrução de download CNAB-150 não suportada no código investigado | INC-01/05 mesmo endpoint por id, sem bloqueio artificial | backend corrigido e download real A6; aberta |
| D03 | geração investigada CNAB-750 apenas | INC-01 aceita ambos formatos; INC-03 cenários atuais/futuros separados | geração 150 demonstrada no backend/A6; aberta |
| D04 | tipoArquivo é formato, não Tipo de Remessa | INC-01 preservar; INC-04 indicador indisponível | contrato de tipo de remessa confirmado; aberta |
| D05 | movimento e geração mesma data no backend vs HU dependente | INC-01 consulta data processamento, não calcular movimento | backend/regra confirmada e A6; aberta |
| D06 | RETORNADO backend vs DISPONÍVEL Figma | INC-01 preservar valor; INC-04 exibir valor | alinhamento funcional/backend, A6; aberta |

DF-01 Contract-First (INC-01); DF-02 hora apenas (INC-01/04); DF-03 ambos formatos sem bloqueio (INC-01/05); DF-04 tipo remessa indisponível (INC-04); DF-05 tabela vazia/card oculto (INC-02/04); DF-06 limpar seleção nova consulta (INC-02); DF-07 feedback existente (INC-05); DF-08 situação API (INC-01/04). DA-C01 ocultar aba não Matriz (INC-06); DA-C02 interceptor dev + unitários (INC-03/01); DA-C03 data independente (INC-02/04); DA-C04 limpar lista/seleção nova consulta (INC-02); DA-C05 fallback DTO seguro (INC-05); DA-C06 estado durante vida componente (INC-02/06); DA-C07 integração legado por último (INC-06); DA-C08 proveniência antes substituição (INC-06). Preservar DA-01–17, REQ-01–03, DEC-01–07 conforme A3/A1; este plano não os redefine. CA01 (download dos dois formatos processados para Matriz) e CA02 (Nome, Tipo, Situação, Data e Hora processamento) são aqui descritos resumidamente, não citação literal; conferir redação original em user-story.md no workspace. INC-01 não atende integralmente nenhum CA; A5 técnica não substitui A6 ou homologação.

Dependências externas: URL publicada, autenticação HUB, serialização JSON, nulabilidade, precisão Long, CORS, Content-Disposition, formato erros, geração/download 150, D01–06; proveniência protótipo INC-06. Nenhuma divergência encerrada por mock ou tratamento visual. Sem chamada real antes de autorização A6.

## 13. Gate e decisões complementares

**Registro de controle da implementação — A4:**

- HU: STRY00144093.
- Incremento: INC-01.
- Plano definitivo aplicado: v0.3.
- Aprovação do plano preservada: APROVADO COM RESSALVAS em 15/12/2026.
- Autorização explícita de implementação concedida pelo responsável em 15/12/2026.
- Implementação do INC-01 autorizada exclusivamente.
- Aprovação do código produzido e do incremento INC-01 ainda pendente.
- INC-02 a INC-06 não autorizados.
- A4 em andamento.
- A5 e A6 pendentes.

Definições complementares aprovadas pelo responsável em 15/12/2026: ausência tolerada de tipoArquivo/situacao/convenio/sequencial conforme v0.1 e saneamento; undefined explícito inválido; anos 0001–9999; política URL detalhada; assinaturas e erro técnico propostos; cobertura conservadora por métrica; regressão/build obrigatórios e build genérico complementar. Não são novas regras de negócio nem confirmação da API real. DI-01 a DI-07 estão aprovadas no contexto deste plano. RESS-01 e OBS-01 a OBS-04 foram aceitas; RP-08 permanece parcialmente pendente. A1/A2/A3 preservadas. Plano aprovado com ressalvas; INC-01 autorizado exclusivamente para implementação em A4. INC-02 a INC-06 não autorizados. A5/A6 pendentes. Aprovação do código e do incremento ainda pendente.

Estado efetivo registrado em 15/12/2026: INC-01 IMPLEMENTADO COM PENDÊNCIAS — NÃO APTO À APROVAÇÃO. A4 permanece em andamento.
