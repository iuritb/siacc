# A3 - Planejamento Arquitetural e Tecnico - v0.2

**HU:** STRY00144093 - Tela de consulta e Download de arquivo consolidado CNAB no HUB
**Estado:** AGUARDANDO APROVAÇÃO
**Versão:** v0.2
**Estratégia:** Contract-First
**Gate:** A3 - Planejamento; não autoriza implementação nem incrementos A4

## 1. Identificacao e pre-condicoes

Pre-condicoes confirmadas:

- A1 v0.4 aprovada em 15/12/2026.
- A2 v0.2 aprovada em 15/12/2026.
- A3 v0.1 aguardava aprovacao.
- Contract-First vigente.
- DF-01 a DF-08 preservadas.
- D01 a D06 rastreaveis.
- CD-01 a CD-03 vigentes.
- A4, A5 e A6 pendentes.
- Nenhum incremento autorizado.
- Nenhuma chamada HTTP, teste, build ou cobertura foi executado nesta revisao.
- approvals.md nao foi alterado.

Sem contradicao material que impeça o planejamento.

## 2. Historico da revisao

Versao anterior: A3 v0.1.

Motivacao:

- A2 v0.2 foi lida integralmente, incluindo secoes intermediarias e consolidacao CD-01 a CD-03.
- Foram consolidadas oito diretrizes confirmadas pelo responsável.
- A estrategia de mocks da v0.1 foi substituida por simulacao por interceptor HTTP.
- Os contratos provisórios foram corrigidos para exigir validacao defensiva.
- O fluxo de download foi separado em transporte, normalizacao, filename e acionamento.
- Os incrementos foram reordenados para isolar a feature antes da integracao ao legado.
- A proveniência do prototipo foi retirada dos incrementos iniciais.

### Matriz de resolucao RA-01 a RA-10

| RA | Problema original | Evidencia consultada | Correcao aplicada | Secoes | Decisao | Impacto | Estado | Limitacao |
|---|---|---|---|---|---|---|---|---|
| RA-01 | A2 nao havia sido lida integralmente | technical-investigation.md completo; rotas, modulos, features, HTTP, testes | Fundamentacao por evidencias intermediarias e finais | 3, 8, 9, 14, 20 | DA-C01 a DA-C08 | remove conjecturas da v0.1 | CONCLUIDO | origem Git do prototipo permanece externa |
| RA-02 | Mock source era anterior a diretriz confirmada | mock-scenarios.md; Angular HttpClient/HttpInterceptor | Interceptor HTTP realista de desenvolvimento, HttpTestingController e mock da store | 9, 15, 16 | DA-C02 | muda simulação | CONCLUIDO | isolamento físico dependerá da configuração aprovada |
| RA-03 | Contrato permitia id dual e precisao ambigua | backend-contract.md; Long/Integer | Regras defensivas: sequencial number, id seguro, texto compatível apenas se confirmado | 10 | DA-06 - proposta tecnica | bloqueia ids inválidos | CONCLUIDO | serialização real em A6 |
| RA-04 | Download misturava Blob, filename e browser | UrlService; relatorio/repasse | Responsabilidades separadas | 13 | DA-C05 | facilita teste | CONCLUIDO | CORS real pendente |
| RA-05 | Controle Matriz restrito ao card | A2 CD-01; backend 403 | Aba oculta e verificacao em consulta/seleção/download | 9 | DA-C01 | protege feature completa | CONCLUIDO | visibilidade DscTab final depende da API efetiva |
| RA-06 | Store nao reflectia todas as diretrizes | DA-C03 a DA-C06 | Estado independente, limpeza integral, destruição e concorrência | 14 | DA-C03/04/06 | reforça estados | CONCLUIDO | ciclo real do DscTab não confirmado |
| RA-07 | Incrementos permitiam prover proveniência cedo | v0.1; prototipo | Reordena para isolados, depois integração; Git somente no INC-06 | 18 | DA-C07/08 | protege alterações locais | CONCLUIDO | confirmação Git externa |
| RA-08 | Rastreabilidade continha identificadores herdados possivelmente ambíguos | requirements-analysis-v0.4.md | Matriz consolidada por CA, REQ, DEC, DF e D | 22 | todas | rastreabilidade corrigida | CONCLUIDO | CA01 permanece limitação externa |
| RA-09 | URL/autenticação nao estavam diferenciadas | environment.ts; A2; AppModule; main.single-spa | URL candidata explicitamente não confirmada; sem headers fictícios | 12 | DA-C02 | implementacao segura | CONCLUIDO | mecanismo real depende do HUB |
| RA-10 | Riscos nao refletiam o interceptor | angular.json; environment; AppModule | Risco de registro, scope e bundle no INC-03 | 24 | DA-C02 | exige configuração aprovada | CONCLUIDO | garantia física não confirmada nesta revisao |

## 3. Requisitos e decisoes preservadas

Requisitos aprovados: CA01, CA02, REQ-01 a REQ-03 e DEC-01 a DEC-07 da A1 v0.4.

DF preservadas:

- DF-01: HTTP real e mocks isolados.
- DF-02: somente hora de situação recebida.
- DF-03: ambos formatos preparados sem bloquear CNAB-150.
- DF-04: Tipo de Remessa como informação indisponível.
- DF-05: vazio mantem tabela vazia e card oculto.
- DF-06: nova consulta limpa selecao/card e evita obsoletos.
- DF-07: feedback seguro de download.
- DF-08: situacao efetivamente retornada.

## 4. Decisoes confirmadas pelo responsavel

### DA-C01 - Visibilidade da aba Consolidados

Ocultar a aba Consolidados sem ACC_MATRIZ. Não apresentar tabela, card, filtros ou ações. Não considerar ACC_ADMIN/ACC_GESTOR equivalentes. Remessas preservadas.

Estado: DIRETRIZ CONFIRMADA; forma técnica do DscTab será definida sem alterar a API presumida.

### DA-C02 - Estrategia definitiva de simulacao

Utilizar:

1. HttpInterceptor exclusivo de desenvolvimento para execução visual.
2. HttpTestingController para testes do serviço.
3. Mocks de gateway/query para store.
4. Mocks de dependências para componentes.

A execução visual mantém a cadeia:

```text
Componente -> Store -> Query/Gateway -> RetornoConsolidadoService -> HttpClient
  -> interceptor exclusivo -> HttpResponse/HttpErrorResponse simulada
```

O gateway real não será substituido durante a execução visual simulada.

Estado: DIRETRIZ CONFIRMADA.

### DA-C03 - Independencia da data

A feature terá data própria, inicializada com o dia atual. Alteração não consulta automaticamente e não modifica a aba Remessas.

Estado: DIRETRIZ CONFIRMADA.

### DA-C04 - Nova consulta

Ao consultar:

- cancelar/invalidação da operação anterior;
- limpar lista;
- limpar seleção;
- ocultar card;
- limpar erro;
- ativar loading.

Estado: DIRETRIZ CONFIRMADA.

### DA-C05 - Filename

Ordem:

1. `filename` ou `filename*` válido de Content-Disposition.
2. `nomeArquivo` válido do DTO.
3. Interromper e apresentar erro quando ambos forem inválidos.

Não gerar nome genérico ou extensão.

Estado: DIRETRIZ CONFIRMADA.

### DA-C06 - Ciclo de vida da aba

Preservar estado enquanto a instância existir. Se destruída, cancelar operações, invalidar resultados, liberar recursos e reiniciar na próxima instanciação. Sem store global, sessionStorage ou localStorage.

Estado: DIRETRIZ CONFIRMADA.

### DA-C07 - Ordem dos incrementos

A integração com RelatorioRemessaComponent ocorre somente após feature isolada com consulta, apresentação e download testado. Substituição do protótipo no último incremento.

Estado: DIRETRIZ CONFIRMADA.

### DA-C08 - Proveniencia do prototipo

Git status/diff/ls-files/log somente de leitura antes do INC-06. Não bloqueia INC-01 a INC-05. Trabalho local preservado.

Estado: DIRETRIZ CONFIRMADA.

## 5. Arquitetura consolidada

```mermaid
flowchart LR
  P[RelatorioRemessaComponent]
  T[DscTabGroup]
  C[RetornoConsolidadoComponent]
  S[RetornoConsolidadoStore]
  Q[RetornoConsolidadoQuery/Gateway]
  H[RetornoConsolidadoService / HttpClient]
  I[Interceptor dev opcional]
  B[Backend real]

  P --> T
  T --> C
  C --> S
  S --> Q
  Q --> H
  H --> I
  I -. desenvolvimento .-> I
  I -. sem mock .-> B
```

O diagrama não afirma que o interceptor envia resposta real. Em produção ele não deve ser registrado.

Fluxo de dados:

```text
usuario
  -> componente
  -> store
  -> query/gateway
  -> service HttpClient
  -> interceptor dev ou backend
  -> DTO validado
  -> modelo interno
  -> signal/computed
  -> apresentação/card
```

Recomendacao principal:

- feature dedicada `src/app/features/retorno-consolidado/`;
- componente OnPush;
- store local;
- gateway/query tipado;
- serviço em `src/app/services/retorno-consolidado/` ou dentro da feature, conforme responsabilidade efetiva;
- card separado somente por responsabilidade de apresentação concreta;
- integração no AppModule no INC-06.

Alternativas descartadas:

- Evolução direta do componente legado: alto acoplamento e risco de regressão.
- Shell/subfeatures: complexidade desnecessária.

## 6. Evidencias complementares RA-01

Leitura integral de A2 confirmada.

Referencias relevantes:

- `app-routing.module.ts:65-113`: BASE_ROUTES possui remessa interna.
- `main.single-spa.ts:1-36`: host, contexto e props Single SPA; `/remessa` não é necessariamente o endereço público composto pelo host.
- `app.module.ts:imports/providers`: NgModule central e HttpClientModule já registrado.
- `relatorioremessa.component.html:19-116`: DscTabGroup, abas e protótipo consolidado.
- `relatorioremessa.component.ts:84-125`: dados sintéticos.
- `relatorioremessa.component.ts:189-197`: alteração de data já limpa estado da Remessa.
- `relatorioremessa.component.ts:885-897`: filtro sintético de convenios.
- `relatorioremessa.component.ts:1116-1144`: autorizacao permissiva legado e funcao Matriz segura específica.
- `debito-manual-pendente`: provider local, store, gateway, AbortController e OnPush.
- `autorizacoes-agendamentos`: store root, resultados discriminados, cancelamento em troca de destino.
- `lote-agendamentos`: shell e providers locais das subfeatures.
- `UrlService`: object URL/link/revoke.
- `ExportacaoArquivoRelatorioRepasseService`: Content-Disposition e filename.
- `environment.ts/environment.prod.ts`: URL DES e placeholders.
- `angular.json`: custom webpack, file replacement, sem target test.
- `jest.config.ts`: Jest, cobertura e thresholds globais.

A rota interna remessa é confirmada. O endereço efetivo depende de host.basehref, host.caminho e route.

## 7. Estrutura consolidada de arquivos

```text
src/app/features/retorno-consolidado/
  retorno-consolidado.component.ts
  retorno-consolidado.component.html
  retorno-consolidado.component.scss
  retorno-consolidado.component.spec.ts
  application/
    query/
      retorno-consolidado-query.service.ts
      retorno-consolidado-query.service.spec.ts
    store/
      retorno-consolidado.store.ts
      retorno-consolidado.store.spec.ts
  domain/
    retorno-consolidado-dto.model.ts
    retorno-consolidado.model.ts
    retorno-consolidado.contracts.ts
    retorno-consolidado-error.model.ts
    retorno-consolidado.helpers.ts
    retorno-consolidado.helpers.spec.ts
  presentation/
    card-retorno-consolidado/
      card-retorno-consolidado.component.ts
      card-retorno-consolidado.component.html
      card-retorno-consolidado.component.scss
      card-retorno-consolidado.component.spec.ts
  simulation/
    retorno-consolidado-http.interceptor.ts
    retorno-consolidado-http.interceptor.spec.ts
    retorno-consolidado-fixtures.ts
    retorno-consolidado-fixtures.spec.ts

src/app/services/retorno-consolidado/
  retorno-consolidado.service.ts
  retorno-consolidado.service.spec.ts

src/app/pages/relatorioremessa/
  relatorioremessa.component.ts
  relatorioremessa.component.html
  relatorioremessa.component.scss
  relatorioremessa.component.spec.ts

src/app/app.module.ts
src/app/shared/utils/documento/documento.utils.ts
src/app/shared/constants/permissao.constants.ts
```

Fixtures unitarias e visuais não podem ficar no domain.

Arquivos existentes reutilizados sem alteração:

- PERMISSAO_ACC_MATRIZ.
- UrlService, quando seguro.
- DscTabGroup, DscTab, DscDatepicker, DscButton, DscInput, DscAlert.
- MatTableModule.
- DscSnackbarService/FeedbackGenerico.

Arquivos a modificar no INC-06:

- relatorioremessa.component.ts.
- relatorioremessa.component.html.
- relatorioremessa.component.scss, somente estilos exclusivos.
- relatorioremessa.component.spec.ts.
- app.module.ts, no momento de exposição.

Arquivos intactos:

- app-routing.module.ts.
- services e estado da Remessa.
- environment.ts, environment.prod.ts e angular.json durante planejamento.
- approvals.md.
- backend-contract.md/backend-divergences.md.

## 8. Localizacao do serviço HTTP

Recomendacao: manter `RetornoConsolidadoService` em `src/app/services/retorno-consolidado/`.

Justificativa:

- representa infraestrutura HTTP compartilhável e não depende de UI;
- segue os serviços existentes em `src/app/services/`;
- mantém a feature livre da construção direta de HttpClient;
- permite HttpTestingController diretamente no serviço.

O interceptor fica em `src/app/features/retorno-consolidado/simulation/`, pois é infraestrutura exclusiva da feature.

## 9. Estrategia definitiva de mocks

### 9.1. Interceptor

Classe de exemplo conceitual:

```typescript
@Injectable()
export class RetornoConsolidadoHttpInterceptor implements HttpInterceptor {
  intercept(request: HttpRequest<unknown>, next: HttpHandler): Observable<HttpEvent<unknown>> {
    // reconhece somente os dois endpoints consolidados
    return next.handle(request);
  }
}
```

O serviço continua usando HttpClient real, gateway real e store real.

### 9.2. Ativacao

Ativação explícita por configuração de desenvolvimento ou provider dedicado aprovado em A4. Não depender apenas de texto ou comentário.

Recomendações isoláveis:

- provider de interceptor em modulo/configuração de desenvolvimento;
- flag tipada em configuração de teste/desenvolvimento;
- ausência de provider em production;
- validação da URL base antes de considerar modo visual.

Não presuma que `environment.production` exclui fisicamente fixtures do bundle. A exclusão física exige file replacement/build ou configuração que impeça o provider/interceptor de entrar no build de produção.

Garantias possíveis:

- Ausência de ativação: necessário.
- Ausência de registro: necessário.
- Exclusão física: desejável, não confirmada pelas configs atuais.

O plano não altera angular.json, environments ou AppModule nesta etapa.

### 9.3. Escopo da interceptacao

Somente:

- GET `*/consulta/consolidado/{data}`;
- GET `*/consulta/consolidado/{id}/download`.

Data precisa corresponder a `yyyy-MM-dd`. Id precisa ser componente valido.

Não usar substring genérica.

Usar correspondencia por URL efetiva normalizada e path segmentado, não regex que capture endpoints legados.

Requisições fora do escopo passam para `next.handle(request)`.

### 9.4. Fixtures

Localização: `simulation/retorno-consolidado-fixtures.ts`.

Fixtures unitarias podem ser criadas em `src/test-helpers/` ou junto à spec, mas não devem virar dependência de domínio.

Preservar:

- 750;
- 150;
- ambos;
- vazio;
- nulos;
- payload inesperado;
- 400/403/404/500;
- erro de rede;
- latência controlada;
- concorrência;
- Blob;
- Content-Disposition presente/ausente/inválido.

Sucesso simulado de CNAB-150 não demonstra suporte real.

### 9.5. Respostas HTTP

Utilizar HttpResponse/HttpErrorResponse realistas.

Não simular autenticação Matriz em production.

Não afirmar CORS, rede ou serialização backend a partir do interceptor.

### 9.6. Testes da simulacao

- ativação;
- desativação;
- dois endpoints;
- passagem de outros endpoints;
- ausência em Remessas;
- ausência de fallback após falha real;
- isolation de produção;
- cadeia HttpClient completa.

## 10. Contratos TypeScript e validacao defensiva

### 10.1. Camadas

1. Contrato Java conhecido.
2. Representação JSON provisória.
3. Payload desconhecido.
4. Validador normalizador.
5. Modelo interno.
6. Modelo de apresentação.

Contrato Java conhecido:

- id: Long.
- nomeArquivo: String.
- tipoArquivo: String.
- situacao: String.
- dataHoraProcessamento: LocalDateTime.
- dataHoraSituacao: LocalTime.
- convenio: Long.
- sequencial: Integer.

### 10.2. DTO de transporte

```typescript
export interface ConsolidadoConsultaDto {
  readonly id: number | string;
  readonly nomeArquivo: string | null;
  readonly tipoArquivo: string | null;
  readonly situacao: string | null;
  readonly dataHoraProcessamento: string | null;
  readonly dataHoraSituacao: string | null;
  readonly convenio: number | null;
  readonly sequencial: number | null;
}
```

O uso de `string` em id é compatibilidade defensiva somente se houver evidência textual. Convenio não aceita texto normal sem evidência. Sequencial é number, nunca string normal.

Regras:

- `Number.isSafeInteger` em id/convenio numéricos.
- id/convenio fracionários ou inseguro são inválidos.
- não converter number inseguro em string.
- não arredondar.
- sequencial number inteiro; nulabilidade conforme payload validado.
- representação textual de id/convenio só será aceita se o formato textual e limites forem documentados e validados.

Registros com identificador inválido:

- não lista vazia bem-sucedida;
- política recomendada: rejeitar registro ou marcar resposta inválida total, sem perda silenciosa;
- decisão final será implementada em incrementos conforme teste aprovado.
- download nunca ocorre com id inseguro/invalido.

### 10.3. Payload recebido

Não usar o tipo generico HttpClient como validacao de runtime.

Validar:

- array ou resposta esperada;
- ausencia de corpo;
- elementos objeto;
- campos nulos;
- tipos inesperados;
- duplicidade de id;
- id inseguro;
- sequencial invalido;
- datas invalidas.

Payload não-array ou incompatível não vira lista vazia.

Lista vazia JSON válida continua sucesso vazio.

Erro de contrato será resultado tipado seguro, não lançamento de stack ao componente.

### 10.4. Datas

- Data de consulta: local calendar, `yyyy-MM-dd`, sem ISO UTC.
- LocalDateTime: string provisória até A6.
- LocalTime: somente hora recebida.
- não concatenar data da consulta/processamento com LocalTime.
- formato inválido/nulo é indisponível ou erro de dado conforme a política de validação.

### 10.5. Resultados

Consulta:

```typescript
export type ConsultaConsolidadoResult =
  | { type: 'success'; data: readonly Consolidado[] }
  | { type: 'empty'; data: readonly [] }
  | { type: 'error'; error: ErroConsolidadoSeguro }
  | { type: 'abort'; error: unknown };
```

Recomendacao: aborto será resultado explícito na store? Se HttpClient usa `switchMap`, unsubscribe cancela sem emitir resultado. A3 considera cancelamento esperado como encerramento silencioso de operação obsoleta, não erro funcional. Assinatura mantém `abort` para Query/Gateway que possam recebê-lo, mas a apresentação não o trata como erro.

Download:

```typescript
export type DownloadConsolidadoResult =
  | { type: 'ready'; blob: Blob; filename: string }
  | { type: 'download-dispatched' }
  | { type: 'error'; error: ErroConsolidadoSeguro }
  | { type: 'abort' };
```

`ready` significa resposta validada, não disparo.

`download-dispatched` representa chamada ao utilitário do navegador; não comprova salvamento.

Erros:

- tipo seguro discriminado por codigo/status/origem;
- captura em `unknown`;
- normalização antes da apresentação;
- sem stack, causa interna ou dados sensíveis.

## 11. Controle de acesso

Confirmado: ocultar aba sem ACC_MATRIZ.

### 11.1. Verificacao

Reutilizar:

- PERMISSAO_ACC_MATRIZ;
- um helper seguro compartilhado ou a função específica já localizada.

Não reutilizar o fallback permissivo de verificarUsuario().

Não autorizado:

- token ausente;
- JSON inválido;
- roles ausentes;
- role inválida;
- ausência de ACC_MATRIZ.

Uma única responsabilidade central de verificação por feature.

### 11.2. Operacoes

Antes de consulta, seleção operacional, download e aplicação de resultado assíncrono, verificar autorização.

Backend continua a autorização efetiva.

403 apresenta acesso negado seguro.

### 11.3. Perda de autorizacao

Na inicialização/remontagem e em HTTP 403:

- invalidar consultas;
- invalidar downloads;
- limpar lista/seleção/card;
- impedir operações;
- ignorar respostas tardias;
- reavaliar visibilidade da aba.

Não existe mecanismo reativo confirmado de mudança de usuário. Não criar polling/listener global sem necessidade.

## 12. Configuração HTTP e autenticação

### 12.1. URL

Candidato: environment.backendBatchRemessa.

Dimensões a confirmar em A6:

- projeto backend;
- propriedade frontend;
- URL ambiente;
- prefixos/contexto;
- disponibilidade dos endpoints.

Não declarar URL confirmada.

Planejar:

- origem do valor;
- rejeição de vazio/placeholder;
- barra final única;
- composição segura de path;
- configuração de testes;
- configuração de desenvolvimento;
- configuração real;
- sem mock como fallback.

### 12.2. Autenticacao

Não confirmado:

- interceptor existente;
- bearer;
- withCredentials;
- cookies;
- headers adicionais.

Não presumir que HttpClient reproduza fetch.

Abordagem provisória:

- não criar headers novos;
- preservar comportamento que o host/HUB propagar de forma existente;
- o incremento HTTP registra dependência externa até confirmação;
- A6 valida propagação real.

### 12.3. Endpoints

Somente:

- GET `/consulta/consolidado/{data}`;
- GET `/consulta/consolidado/{id}/download`.

Sem detalhe, paginacao, autenticacao ou geração CNAB.

Erros 400/403/404/500/rede/Blob são normalizados sem stack/causa.

## 13. Responsabilidades do download

### 13.1. Serviço HTTP

Responsável por:

- requisição por id;
- HttpResponse<Blob>;
- headers;
- cancelamento;
- propagacao de erro.

Não cria object URL.

### 13.2. Gateway

Responsável por:

- validar HttpResponse;
- validar Blob;
- validar id;
- interpretar headers;
- determinar filename seguro;
- normalizar erro.

Não chama o navegador.

### 13.3. Utilitario

Responsável por:

- criar object URL;
- criar elemento de link;
- disparar clique;
- remover elemento;
- revogar URL no momento seguro;
- converter falha em resultado tipado.

Reutilizar UrlService somente se validada a revogacao e testes. Caso inseguro, utilitário local específico sem alterar downloads legados.

### 13.4. Filename

Ordem DA-C05:

1. filename/filename* válido.
2. nomeArquivo válido.
3. erro.

Decodificação segura, caracteres de controle, separadores, aspas, tamanho e nomes vazios serão validados.

Não inventar nome/extensão.

CORS não será presumido.

### 13.5. Blob e feedback

Validar Blob ausente, vazio ou resposta inesperada. Não implementar parser CNAB.

Erros de rede/403/404/500 seguros.

Download iniciado não significa arquivo salvo.

Store coordena estado por id e bloqueia duplicidade do mesmo id.

## 14. Gestão de estado e concorrência

Store local `providedIn: null`.

State mínimo:

- data selecionada;
- data consultada;
- estado consulta;
- lista;
- identidade selecionada;
- erro seguro;
- downloads por id;
- autorizacao Matriz.

Computed:

- consolidado selecionado;
- exibir card;
- loading;
- vazio;
- pode consultar;
- pode baixar.

Não manter objeto selecionado paralelo à identidade.

### 14.1. Transições

Inicialização:

- data atual;
- nenhuma consulta;
- lista vazia;
- card oculto.

Alteração de data:

- atualiza apenas data selecionada;
- não consulta;
- resultados anteriores continuam identificados pela data consultada.

Início consulta:

- cancelar/invalidação;
- limpa lista;
- limpa seleção/card;
- limpa erro;
- loading.

Sucesso:

- atualiza lista/data consultada;
- card oculto.

Vazio:

- estado vazio;
- card oculto.

Erro:

- loading encerrado;
- mensagem segura;
- não restaura lista obsoleta.

Seleção:

- somente registro da lista vigente;
- card derivado.

Download:

- não altera lista/seleção;
- estado por id.

Perda de autorização:

- aplicar limpeza e bloqueio.

Destruição:

- cancelar;
- invalidar;
- liberar URLs;
- impedir atualizações.

### 14.2. Concorrência

Prioridade:

- RxJS switchMap para consultas;
- takeUntilDestroyed para destruição;
- identidade de operação para loading/finalização;
- download independente por id.

Não combinar switchMap, AbortController e tokens manuais sem responsabilidade definida.

Impede sucesso/erro/finalização obsoletos, loading incorreto, card obsoleto e update após destruição.

### 14.3. Ciclo de vida da aba

Não presumir preservação/destruição pelo DscTabGroup.

Com instância preservada: manter estado.

Com instância destruída: reiniciar.

Testes devem cobrir os dois cenários sem cache global.

## 15. Planejamento incremental da A4

Cada incremento exige autorização própria.

### INC-01 — Contratos e integracao HTTP

Escopo:

- DTO/validacao;
- modelos internos;
- resultados tipados;
- config URL injetável;
- serviço HttpClient;
- consulta;
- HttpResponse Blob/headers;
- HttpTestingController.

Arquivos novos:

- domain/retorno-consolidado-dto.model.ts
- domain/retorno-consolidado.model.ts
- domain/retorno-consolidado.contracts.ts
- domain/retorno-consolidado-error.model.ts
- domain/retorno-consolidado.helpers.ts
- domain/retorno-consolidado.helpers.spec.ts
- services/retorno-consolidado/retorno-consolidado.service.ts
- services/retorno-consolidado/retorno-consolidado.service.spec.ts

Não integra legado.

Não substitui protótipo.

Não exige proveniencia Git.

Dependencias externas: URL real não para testes unitarios.

Criterio: método, path, data, DTO, blob, headers, status, cancelamento e payload inválido testados.

### INC-02 — Camada de aplicacao

Escopo:

- query/gateway;
- mapper;
- normalização de erros;
- store local;
- seleção;
- concorrência;
- cancelamento;
- autorização operacional.

Arquivos:

- application/query/retorno-consolidado-query.service.ts/spec
- application/store/retorno-consolidado.store.ts/spec

Não expõe aba.

Dependencia: INC-01.

Criterio: transições, obsoletos, destruição e autorização testados.

### INC-03 — Simulacao Contract-First

Escopo:

- interceptor dev;
- fixtures;
- provider/config explicita;
- isolamento productive;
- testes do interceptor.

Arquivos:

- simulation/retorno-consolidado-http.interceptor.ts/spec
- simulation/retorno-consolidado-fixtures.ts/spec

Arquivos compartilhados somente se aprovados em incremento:

- app.module.ts ou configuração equivalente;
- angular.json/environment somente se necessário;

Nao substitui protótipo.

Nao expõe feature incompleta.

Dependência: INC-01.

Criterio: dois endpoints isolados, pass-through, sem fallback, sem registro production.

### INC-04 — Apresentacao

Escopo:

- componente OnPush;
- data consulta;
- tabela;
- card;
- estados;
- selecao;
- formatação;
- teste.

Arquivos:

- retorno-consolidado.component.ts/html/scss/spec
- presentation/card-retorno-consolidado.*.

Nao integrar ao legado.

Dependencia: INC-01/02.

Criterio: componente isolado funcional em mock/unit.

### INC-05 — Download e refinamentos

Escopo:

- filename;
- fallback DTO;
- objeto URL;
- disparo;
- duplicidade;
- feedback;
- acessibilidade;
- destruição.

Arquivos:

- alteracoes nos arquivos de service/query/store/componente/download helper necessários.

Dependencia: INC-01/02/04.

Critério: feature isolada funcional/testável; download real não afirmado.

### INC-06 — Integracao com legado

Escopo:

- verificar Git/status/diff/ls-files/log somente leitura;
- confirmar alterações locais;
- substituir protótipo;
- ocultar aba sem Matriz;
- registrar componentes;
- preservar Remessas;
- regressão.

Arquivos:

- relatorioremessa.component.ts/html/scss/spec;
- app.module.ts;
- possiveis arquivos de mock/provider, sem modificar documentos.

Pre-condicao: origem/prototipo confirmada.

Dependencia: INC-01 a INC-05.

Critério: integração testada e Remessas intactas.

Nenhuma etapa subsequente é autorizada automaticamente.

## 16. Matriz de rastreabilidade consolidada

| ID | Fonte | Contrato/Decisão | Arquivo principal | Incremento | A5 | A6 |
|---|---|---|---|---|---|---|
| CA01 | HU/A1 | DF-03 | service/store/component | INC-01/04/05 | mock 750/150, sem aceite real | download real, CA01 pendente até 150 |
| CA02 | HU/A1 | DF-08 | card/store | INC-04 | campos mockados | serialização real |
| REQ-01 | HU | DF-02/04/05 | tabela/store | INC-04 | spec | dados reais |
| REQ-02 | HU | titulo aprovado | card | INC-04 | renderização | N/A |
| REQ-03 | HU | ACC_MATRIZ completo | feature/store/tab | INC-02/06 | role/403 simulated | perfil real |
| DEC-01 | A1 | abas | pagina/app module | INC-06 | regressão | N/A |
| DEC-02 | A1 | data independente | store/component | INC-02/04 | sem request automático | N/A |
| DEC-03 | A1 | dados da fonte | helpers/card | INC-01/04 | fixture | serialização |
| DEC-04 | A1 | card por seleção | store/card | INC-02/04 | spec | N/A |
| DEC-05 | A1 | download por id | service/store | INC-01/05 | Blob mock | download real |
| DEC-06 | A1 | feature | estrutura | todos | build/spec | N/A |
| DEC-07 | A1 | Figma referencia | component | INC-04 | revisão visual | N/A |
| DF-01 | A1 | HTTP real/mocks isolados | service/interceptor | INC-01/03 | teste | desativacao |
| DF-02 | A1/D01 | hora somente | helper/card | INC-01/04 | spec | serialização |
| DF-03 | A1/D02/D03 | 750/150 | service/download | INC-01/05 | mock | suporte real |
| DF-04 | A1/D04 | indisponível | tabela | INC-04 | spec | contrato real |
| DF-05 | A1 | vazio/card oculto | store/component | INC-02/04 | spec | dados reais |
| DF-06 | A1 | nova consulta limpa | store | INC-02 | concorrência | N/A |
| DF-07 | A1 | feedback download | component/store | INC-05 | mock | browser real |
| DF-08 | A1/D06 | situacao efetiva | card/store | INC-04 | RETORNADO | valor real |

## 17. Divergencias D01 a D06

D01: LocalTime não fornece data da situação. Frontend mostra hora. Encerramento A6 apenas se o backend fornecer data correspondente ou confirmar a regra.

D02: reconstrução CNAB-150 limitada. Frontend não bloqueia formato. Aceitação integral depende de A6.

D03: geração CNAB-150 não demonstrada. Não declarar suporte efetivo.

D04: Tipo Remessa sem correspondencia. Indicação indisponível. Não derivar de tipoArquivo.

D05: datas movimento/geração incertas. Frontend não corrige regra nem associa à seleção.

D06: backend RETORNADO versus prototipo DISPONIVEL. Exibir valor efetivo.

Nenhuma divergencia é encerrada apenas por tratamento visual.

## 18. Testes e qualidade

Cobertura minima 80% por arquivo alterado, exigência de qualidade Sonar. Thresholds Jest permanecem independentes.

Testes adicionais obrigatórios:

- payload não-array;
- payload invalido;
- id inseguro/duplicado;
- sequencial invalido;
- data invalida;
- hora sem data;
- lista limpa no início;
- seleção por identidade;
- respostas/erros/finalizações obsoletos;
- perda de autorização;
- destruição;
- preservação/reinicialização da aba;
- filename válido/ausente/inválido;
- fallback DTO;
- ambas fontes inválidas;
- Blob vazio;
- falha de disparo;
- revogação de object URL;
- downloads duplicados;
- interceptação restrita;
- pass-through;
- sem fallback;
- isolamento produtivo;
- regressao Remessas.

Comandos:

- Jest por spec;
- npm test;
- npm run test:coverage;
- build Angular separado;
- build production Single SPA separado.

Não usar npm run build como única evidência por não haver target test Angular confirmado.

## 19. Planejamento da A5

A5 valida:

- arquitetura consolidada;
- DA-C01 a DA-C08;
- DF/D;
- testes por arquivo;
- cobertura individual;
- build Angular/Single SPA;
- HTTP simulado;
- isolamento interceptor;
- ausência de fallback;
- controle Matriz;
- perda autorização;
- concorrencia;
- download seguro;
- regressão Remessas;
- rastreabilidade.

A5 não valida rede real nem CA01 integral.

## 20. Planejamento da A6

A6 valida:

- propagacao de autenticação pelo HUB;
- HttpClient real;
- URL;
- serialização;
- nulabilidade;
- Long;
- CORS;
- Content-Disposition;
- filename;
- desativacao mocks;
- CNAB-750;
- CNAB-150;
- Tipo Remessa;
- D01 a D06;
- CA01/CA02.

Depende de A5 aprovada, ambiente e autorização própria.

## 21. Riscos, bloqueadores e dependencias

| ID | Descrição | Tipo | Probabilidade | Impacto | Mitigacao | Condição |
|---|---|---|---|---|---|---|
| R01 | URL real não confirmada | Dependência externa | Alta | Médio | injetavel, sem fallback | evidência A6 |
| R02 | autenticacao não confirmada | Dependência externa | Alta | Alto | não inventar headers | A6 |
| R03 | payload incompatível | Risco | Alta | Alto | validator normalizador | teste/A6 |
| R04 | Long inseguro | Risco/pendencia | Média | Alto | SafeInteger/texto somente confirmado | A6 |
| R05 | CORS/Content-Disposition | Dependência externa | Alta | Alto | filename DTO/falha segura | A6 |
| R06 | CNAB-150 | Impedimento aceitação | Confirmado | Alto | não bloquear frontend | backend/A6 |
| R07 | interceptor registra em produção | Bloqueador do INC-03 | Média | Alto | isolamento de provider/build | INC-03 |
| R08 | intercepta outros endpoints | Risco bloqueante de INC-03 | Média | Alto | matching exato | teste |
| R09 | ciclo do DscTab | Dependência técnica | Média | Médio | testar preserve/destroy | INC-04/06 |
| R10 | object URL vazando | Risco | Média | Médio | utilitário e teste | INC-05 |
| R11 | origem/prototipo | Bloqueador INC-06 | Alta até investigação | Médio | Git leitura/pre-condicao | responsável |
| R12 | regressao Remessas | Risco | Média | Alto | espec integração | A5 |

Nenhuma indisponibilidade backend bloqueia implementação frontend Contract-First.

Proveniencia não bloqueia INC-01 a INC-05.

## 22. Decisoes arquiteturais propostas

Todas possuem estado PROPOSTA - AGUARDANDO APROVAÇÃO, exceto DA-C01 a DA-C08, que são diretrizes confirmadas pelo responsável.

### DA-01 - Composição da feature

Diretriz confirmada relevante: feature dedicada no DscTabGroup existente.

### DA-02 - Estrutura

Proposta: application/domain/presentation e simulation separado.

### DA-03 - Provider da store

Proposta: provider local no componente da feature.

### DA-04 - HttpClient

Proposta: usar HttpClient nos novos endpoints, sem migrar fetch.

### DA-05 - URL

Proposta: backendBatchRemessa como candidato injetável não confirmado.

### DA-06 - Contratos

Proposta: payload DTO/validador/modelo interno separados.

### DA-07 - Controle Matriz

Diretriz confirmada: aba oculta sem ACC_MATRIZ.

### DA-08 - Visibilidade tecnica

Diretriz confirmada: ocultação; detalhes SIDSC dependem da API efetiva da biblioteca.

### DA-09 - Concorrencia

Proposta: switchMap + takeUntilDestroyed + identidade de download.

### DA-10 - Download

Proposta: service recebe; gateway valida/filename; browser utilitario dispara/revoke.

### DA-11 - Mock

Diretriz confirmada: interceptor dev, HttpTestingController e mock store/dependencias.

### DA-12 - Data

Diretriz confirmada: data independente, sem consulta automática.

### DA-13 - Nova consulta

Diretriz confirmada: limpar antes de iniciar.

### DA-14 - Filename

Diretriz confirmada: header, DTO, erro.

### DA-15 - Ciclo de vida

Diretriz confirmada: estado durante instância; reinício após destruição.

### DA-16 - Incrementos

Diretriz confirmada: ordem INC-01 a INC-06 e integração legado por último.

### DA-17 - Proveniencia

Diretriz confirmada: verifica no INC-06.

## 23. Questões remanescentes

Não existem questões novas materialmente substitutas das decisões confirmadas.

Dependências externas remanescentes:

- API efetiva da DscTabGroup para ocultação condicional.
- URL publicada.
- autenticação HUB.
- serialização/nulabilidade.
- CORS/Content-Disposition.
- suporte CNAB-150.
- proveniência Git do prototipo.

Essas questões são dependências ou validações futuras, não decisões funcionais já aprovadas.

## 24. Criterios de conclusao da A3 v0.2

- Documento persistido na versão v0.2.
- Estado AGUARDANDO APROVAÇÃO.
- DA-C01 a DA-C08 registrados.
- RA-01 a RA-10 registrados.
- DF-01 a DF-08 preservadas.
- D01 a D06 rastreáveis.
- Incrementos reordenados.
- Nenhuma decisão formalmente aprovada.
- Nenhum incremento autorizado.
- approvals.md não alterado.

## Gate A3

A3 v0.2 contém diretrizes confirmadas e decisões técnicas propostas. A aprovação formal da A3 e qualquer autorização A4 permanecem pendentes.
