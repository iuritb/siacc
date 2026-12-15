# A3 - Planejamento Arquitetural e Tecnico - v0.3

**HU:** STRY00144093 - Tela de consulta e Download de arquivo consolidado CNAB no HUB
**Estado:** APROVADA COM RESSALVAS
**Versão:** v0.3
**Estratégia:** Contract-First
**Gate:** A3 - Planejamento; não autoriza implementação nem incrementos A4

## 1. Identificacao e pre-condicoes

Pre-condicoes confirmadas:

- A1 v0.4 aprovada em 15/12/2026.
- A2 v0.2 aprovada em 15/12/2026.
- A3 v0.2 foi consolidada para revisão e a A3 v0.3 está aprovada com ressalvas.
- Contract-First vigente.
- DF-01 a DF-08 preservadas.
- D01 a D06 rastreaveis.
- CD-01 a CD-03 vigentes.
- A4, A5 e A6 pendentes.
- Nenhum incremento autorizado.
- Nenhuma chamada HTTP, teste, build ou cobertura foi executado nesta revisao.
- approvals.md foi atualizado no registro formal da aprovação da A3 v0.3; este plano A4 não o altera.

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

### Historico v0.3

Versao anterior: A3 v0.2.

Motivacao:

- Corrigir RA-01 a RA-10 para seus significados originais.
- Restaurar DA-01 a DA-16.
- Definir isolamento fisico do interceptor.
- Fechar contratos, cancelamento, download e autorizacao.
- Detalhar os incrementos com arquivos, testes e reversao segura.
- Corrigir a rastreabilidade de CA01, CA02, REQ, DEC, DF e D.

### Matriz de resolucao RA-01 a RA-10

| RA | Significado original | Evidencia consultada | Correcao aplicada | Secoes atualizadas | Estado | Limitacao remanescente |
|---|---|---|---|---|---|---|
| RA-01 | Fundamentacao tecnica e leitura integral da A2 | technical-investigation.md completo, app-routing.module.ts, app.module.ts, main.single-spa.ts e features | Evidencias intermediarias adicionadas; rota interna separada do endereço composto pelo host | 6, 22 | CONCLUIDO | ciclo efetivo do DscTabGroup depende da API e ambiente |
| RA-02 | Estrategia de mocks | mock-scenarios.md, angular.json, environment.ts/environment.prod.ts e AppModule | Interceptor HTTP de desenvolvimento, HttpTestingController e mocks apenas de store/dependencias | 9, 15, 16, 21 | CONCLUIDO na proposta; isolamento fisico sujeito ao INC-03 | sem evidência futura de bundle enquanto não houver build A5 |
| RA-03 | Contratos TypeScript e validacao | backend-contract.md, backend-divergences.md e requirements-analysis-v0.4.md | DTO sem union textual; validacao de array, campos, ids, sequencial e datas | 10 | CONCLUIDO na proposta | serialização real depende de A6 |
| RA-04 | Responsabilidades do download | UrlService, RelatorioService e ExportacaoArquivoRelatorioRepasseService | Separacao de HTTP, validacao/nome, disparo e feedback | 13 | CONCLUIDO na proposta | CORS/Content-Disposition dependem de A6 |
| RA-05 | Controle de acesso e perda de autorizacao | technical-investigation.md, codigo de permissoes e backend 403 | Aba oculta sem ACC_MATRIZ e verificacao antes de consulta/download/resposta | 11, 14 | CONCLUIDO na proposta | API de tabs e propagacao reativa do usuario precisam confirmação |
| RA-06 | Gestao de estado e concorrencia | store/debito, autorizações e lote | Data independente, limpeza integral, switchMap, unsubscribe e takeUntilDestroyed | 14 | CONCLUIDO na proposta | mecanismo efetivo de preservacao/destruição do tab depende do componente SIDSC |
| RA-07 | Detalhamento dos incrementos | v0.1 e DA-C07 | INC-01 a INC-06 detalhados com arquivos, testes, cobertura e reversao | 15 | CONCLUIDO | aprovacao de incrementos permanece pendente |
| RA-08 | Proveniencia do prototipo | estados locais conhecidos da A2 | Verificacao Git somente leitura e somente no INC-06 | 7, 15, 21 | CONCLUIDO no planejamento | ferramenta/estado Git não disponível nesta revisão |
| RA-09 | Rastreabilidade de requisitos e divergencias | requirements-analysis-v0.4.md, user-story.md, backend-divergences.md | Matriz com CA, REQ, DEC, DF, D, arquivos, incrementos e evidencias | 16, 17, 22 | CONCLUIDO na proposta | CA01/CA02 real dependem de A6 |
| RA-10 | Configuracao HTTP e autenticacao | angular.json, package.json, environments, AppModule e main.single-spa | HttpClient, URL candidata injetavel e autenticacao do HUB pendente de A6 | 12 | CONCLUIDO no planejamento | URL publicada e autenticacao real não confirmadas |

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
  config/
    retorno-consolidado-http.config.ts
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
    retorno-consolidado-http.providers.ts
    retorno-consolidado-http.providers.prod.ts
    retorno-consolidado-simulation.config.ts
  retorno-consolidado-download.util.ts
  retorno-consolidado-download.util.spec.ts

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

Recomendação concreta: utilizar `fileReplacements` para substituir uma configuração única de providers entre desenvolvimento e produção.

Arquivos novos previstos:

- `src/app/features/retorno-consolidado/simulation/retorno-consolidado-http.providers.ts`: providers de desenvolvimento contendo `HTTP_INTERCEPTORS` para `RetornoConsolidadoHttpInterceptor`.
- `src/app/features/retorno-consolidado/simulation/retorno-consolidado-http.providers.prod.ts`: retorno de `[]`, sem importar interceptor ou fixtures.
- `src/app/features/retorno-consolidado/simulation/retorno-consolidado-simulation.config.ts`: configuração tipada da ativação visual, somente desenvolvimento.
- `src/app/features/retorno-consolidado/simulation/retorno-consolidado-http.interceptor.ts`.
- `src/app/features/retorno-consolidado/simulation/retorno-consolidado-fixtures.ts`.

Arquivos a modificar em INC-03/INC-06, conforme aprovação:

- `src/app/app.module.ts`: importa apenas `RETORNO_CONSOLIDADO_HTTP_PROVIDERS` da configuração substituível e adiciona a constante ao array `providers`.
- `angular.json`: em `build.configurations.production.fileReplacements`, substitui o providers de desenvolvimento pelo arquivo `.prod.ts`.

Configuração efetiva recomendada:

```text
AppModule
  -> RETORNO_CONSOLIDADO_HTTP_PROVIDERS
  -> providers.prod em production
  -> providers desenvolvimento em development
```

O provider de desenvolvimento pode ser registrado por build porque o AppModule não importa diretamente fixtures ou interceptor; os imports ficam encapsulados no arquivo substituível.

Desativação:

- produção usa provider vazio;
- desenvolvimento usa ativação explicitamente definida pela configuração substituível;
- valor padrão seguro é simulação desativada;
- apenas o ambiente autorizado altera o valor para ativo.

Não usar `environment.production` sozinho como garantia de exclusão física.

Comportamento no build Single SPA:

- o build de produção usa o replacement e não registra o interceptor;
- fixtures e interceptor não entram no grafo produtivo, desde que o provider fachada seja substituído antes da compilação;
- o build de desenvolvimento pode registrar o interceptor e identificar visualmente o modo simulado.

Evidências futuras:

- teste de providers: produção não contém HTTP_INTERCEPTORS consolidados;
- build produção: ausência de símbolos de interceptor/fixtures no artefato;
- build desenvolvimento: um único interceptor intercepta somente os dois endpoints;
- relatório de A5 comprova configuração, provider e ausência de fallback.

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
  readonly id: number;
  readonly nomeArquivo: string;
  readonly tipoArquivo: string | null;
  readonly situacao: string | null;
  readonly dataHoraProcessamento: string | null;
  readonly dataHoraSituacao: string | null;
  readonly convenio: number | null;
  readonly sequencial: number | null;
}
```

Não aceitar representação textual de id, convenio ou sequencial sem evidência de contrato. O DTO proposto não abre compatibilidade implícita para strings.

Regras:

- `Number.isSafeInteger` em id/convenio numéricos.
- id/convenio fracionários ou inseguro são inválidos.
- não converter number inseguro em string.
- não arredondar.
- sequencial number inteiro; nulabilidade conforme payload validado.
- uma compatibilidade textual futura exigirá evidência HTTP, definição de limites e novo incremento de contrato.

`nomeArquivo` segue como obrigatório no DTO e no modelo interno; null, ausência ou string vazia invalidam a resposta integral até evidência HTTP diferente. O plano do INC-01 registra esta política como pré-condição RP-02, não como confirmação de nulabilidade do backend.

Registros com identificador inválido:

- não lista vazia bem-sucedida;
- rejeitar a resposta integral;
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

Política definitiva proposta:

- Array vazio válido: sucesso vazio.
- Resposta não-array: erro de contrato.
- Corpo ausente quando não houver semântica de vazio: erro de contrato.
- Registro estruturalmente inválido: rejeitar a resposta integral.
- id inválido, inseguro ou duplicado: rejeitar a resposta integral.
- Campo de apresentação legitimamente nulo: preservar `null` e apresentar informação indisponível.
- Campos ausentes ou tipos incompatíveis em campos estruturais: rejeitar.
- Não omitir registros inválidos silenciosamente.
- Não converter erro de contrato em consulta vazia.

Diferenciação:

- Campos estruturais obrigatórios: `id`, `nomeArquivo` e os campos necessários à validação da tabela conforme evidência final.
- Campos legitimamente anuláveis: `situacao`, `dataHoraProcessamento`, `dataHoraSituacao`, `convenio`, `sequencial`, conforme nulabilidade confirmada ou hipótese provisória explicitamente registrada.
- Campos ausentes não devem ser fabricados.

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
  | { type: 'success'; data: readonly ModeloConsolidado[] }
  | { type: 'empty'; data: readonly [] }
  | { type: 'error'; error: ErroConsolidadoSeguro };
```

Cancelamento por unsubscribe não possui variante funcional. É encerramento silencioso da operação obsoleta.

Tipos finais propostos:

```typescript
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

export interface ErroConsolidadoSeguro {
  readonly kind: 'contract' | 'unauthorized' | 'not-found' | 'bad-request' | 'http' | 'network' | 'download';
  readonly message: string;
}

export interface ArquivoConsolidadoRecebido {
  readonly blob: Blob;
  readonly filename: string;
}

export type RecebimentoConsolidadoResult =
  | { type: 'received'; file: ArquivoConsolidadoRecebido }
  | { type: 'error'; error: ErroConsolidadoSeguro };

export type DisparoDownloadConsolidadoResult =
  | { type: 'dispatched' }
  | { type: 'error'; error: ErroConsolidadoSeguro };
```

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

Comunicação com o componente pai:

- a store expõe um signal somente leitura `perdeuAutorizacao`;
- o componente da feature emitirá `@Output() autorizacaoRejeitada = new EventEmitter<void>()`;
- o componente pai decide ocultar/remover a aba em resposta ao evento;
- o mesmo evento pode ser disparado por token inválido ou HTTP 403.

Token local reabilitado não limpa `perdeuAutorizacao` enquanto o componente não for reiniciado ou remontado.

Isso evita que uma leitura posterior do token reabilite imediatamente dados que o backend rejeitou.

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

1. filename* válido, com fallback para filename válido quando filename* não puder ser decodificado.
2. nomeArquivo válido.
3. erro.

Decodificação segura:

- filename* será processado somente por codificação/charset conhecido e forma válida.
- filename será usado como fallback quando filename* estiver ausente ou malformado.
- caracteres de controle, separadores de diretório, aspas, nomes vazios e tamanho excessivo serão rejeitados ou tratados pelo utilitário antes do disparo.
- não remover ou substituir caracteres arbitrariamente para produzir um nome válido.
- não inventar nome ou extensão.

CORS não será presumido.
O nomeArquivo do DTO será aceito somente como nome de arquivo válido e não como correção de conteúdo.

### 13.5. Blob e feedback

Validar Blob ausente, vazio ou resposta inesperada.

Quando identificável, resposta JSON/HTML recebida com status não 200 será normalizada como erro, não acionada como arquivo.

Não implementar parser CNAB.

Erros de rede/403/404/500 seguros.

Download iniciado não significa arquivo salvo.

Store coordena estado por id.

Política de concorrência:

- impedir download duplicado do mesmo id enquanto houver operação em andamento;
- permitir operações independentes para ids diferentes;
- limpar estado de downloads pendentes em perda de autorização ou destruição;
- não alterar seleção ou lista durante o download.

### 13.6. Eventos da tabela

- clique na linha seleciona o consolidado e deriva o card;
- clique no link/botao Arquivo dispara somente download;
- clique no download não altera seleção nem abre card;
- a ação Arquivo terá nome acessível e acionamento por teclado.

### 13.7. Utilitario previsto

Recomendação: não reutilizar diretamente UrlService enquanto o metodo existente não tratar link temporário com segurança e revogacao em todos os caminhos.

Arquivo local previsto:

- `src/app/features/retorno-consolidado/retorno-consolidado-download.util.ts`

O utilitário cria object URL, cria/aciona/remove link e revoga no momento seguro.

Em excecao antes do clique, revoga a URL criada.

Em excecao depois do clique, ainda revoga a URL sem declarar salvamento.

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
- identidade de operação para proteger loading e finalização;
- download independente por id.

Cancelamento esperado:

- unsubscribe/switchMap cancela a cadeia sem emitir resultado abort;
- takeUntilDestroyed cancela na destruição;
- AbortController não será usado pela feature de consolidados sem necessidade comprovada.
- nenhum cancelamento é apresentado como erro funcional.

Ordem recomendada:

1. incrementar a identidade da operação;
2. limpar o estado correspondente;
3. cancelar a subscription anterior;
4. iniciar a nova consulta;
5. ao concluir, aceitar atualização somente se a identidade continuar vigente;
6. encerrar loading somente pela operação atual.

Uma finalização anterior não pode encerrar o loading da operação atual.

Impede sucesso/erro/finalização obsoletos, loading incorreto, card obsoleto e update após destruição.

### 14.3. Ciclo de vida da aba

Não presumir preservação/destruição pelo DscTabGroup.

Com instância preservada: manter estado.

Com instância destruída: reiniciar.

Testes devem cobrir os dois cenários sem cache global.

## 15. Planejamento incremental da A4

Cada incremento exige autorização explícita própria.

O plano executável detalhado do INC-01 foi registrado em `docs/work-items/STRY00144093/inc-01-implementation-plan.md`; a implementação continua não autorizada.

### INC-01 — Contratos e integração HTTP

#### Objetivo
Disponibilizar camada HTTP tipada para consulta por data e recebimento binário por id, antes da UI.

#### Pré-condições
A3 v0.3 aprovada; contrato estático acessível; nenhum endpoint real precisa estar disponível para testes. Plano executável consolidado em `docs/work-items/STRY00144093/inc-01-implementation-plan.md`.

#### Arquivos a criar
- `src/app/features/retorno-consolidado/domain/retorno-consolidado-dto.model.ts`: DTO externo.
- `src/app/features/retorno-consolidado/domain/retorno-consolidado.model.ts`: modelo interno.
- `src/app/features/retorno-consolidado/domain/retorno-consolidado.contracts.ts`: resultados e erros.
- `src/app/features/retorno-consolidado/domain/retorno-consolidado-error.model.ts`: normalização segura.
- `src/app/features/retorno-consolidado/domain/retorno-consolidado.helpers.ts`: validação de payload, datas e ids.
- `src/app/features/retorno-consolidado/domain/retorno-consolidado.helpers.spec.ts`.
- `src/app/services/retorno-consolidado/retorno-consolidado.service.ts`.
- `src/app/services/retorno-consolidado/retorno-consolidado.service.spec.ts`.

#### Arquivos a modificar
Nenhum arquivo existente é necessário; caso a configuração HttpClient já global exista, reutiliza-la sem alteração.

#### Reutilizados sem alteração
`src/app/app.module.ts` HttpClientModule; `environment.backendBatchRemessa` como candidato não confirmada; `UrlService` não usado nesta etapa.

#### Protegidos
Páginas, protótipo, routing, angular.json, environments, AppModule providers globais e approvals.

#### Contratos e responsabilidades
Service `RetornoConsolidadoService` usa HttpClient, GET query, observe response para Blob e `unknown` na fronteira.

#### Testes
Método/URL relativa; data; 200 lista; vazio; payload não-array; payload inválido; ids seguros/inválidos/duplicados; 400/403/404/500; rede; Blob; headers; cancelamento.

#### Comandos
`npm test -- --runTestsByPath src/app/services/retorno-consolidado/retorno-consolidado.service.spec.ts`
`npm test -- --runTestsByPath src/app/features/retorno-consolidado/domain/retorno-consolidado.helpers.spec.ts`

#### Cobertura
80% por arquivo alterado; evidência LCOV por arquivo e relatório Sonar.

#### Critérios
Requisições unitarias coerentes; payload inválido rejeitado; id inseguro bloqueado; cancelamento; build TypeScript dos arquivos.

#### Evidências
Specs verdes, métodos/paths, respostas, cobertura individual.

#### Riscos
URL não confirmada, serialização real, precisão Long.

#### Reversão segura
Remover apenas os arquivos novos e undo local das dependencias diretas; não tocar no legado.

#### Fora do escopo
UI, interceptor, store, integraçao ao legado e download pelo navegador.

### INC-02 — Camada de aplicação

#### Objetivo
Orquestrar consulta, seleção, erros, concorrência e autorização antes da UI.

#### Pré-condições
INC-01 concluído e autorizado.

#### Arquivos a criar
- `src/app/features/retorno-consolidado/application/query/retorno-consolidado-query.service.ts`
- `src/app/features/retorno-consolidado/application/query/retorno-consolidado-query.service.spec.ts`
- `src/app/features/retorno-consolidado/application/store/retorno-consolidado.store.ts`
- `src/app/features/retorno-consolidado/application/store/retorno-consolidado.store.spec.ts`

#### Arquivos a modificar
Nenhum no incremento isolado.

#### Reutilizados sem alteração
Service HTTP do INC-01; helper de Matriz.

#### Protegidos
Página, AppModule, routing, protótipo e environments.

#### Contratos e responsabilidades
Query normaliza resultados; Store local provider null, Signals readonly, switchMap, takeUntilDestroyed e identidade.

#### Testes
Inicial, loading, sucesso, vazio, erro, seleção, nova consulta, obsoletos, finally obsoleto, perda de autorizacao e destruição.

#### Comandos
`npm test -- --runTestsByPath <query.spec.ts>`
`npm test -- --runTestsByPath <store.spec.ts>`

#### Cobertura
80% por cada arquivo.

#### Critérios
Sem estado obsoleto; card derivado; selecao limpa; loading da consulta atual.

#### Evidências
Specs de transicao, cobertura individual.

#### Riscos
Concorrência e ciclo de vida.

#### Reversão segura
Remover apenas a feature application criada.

#### Fora do escopo
Apresentação, interceptor, download físico e legado.

### INC-03 — Simulação Contract-First

#### Objetivo
Interceptar somente os endpoints consolidados em desenvolvimento, mantendo cadeia real.

#### Pré-condições
INC-01 concluído; solução de provider fileReplacement aprovada; URL base segura.

#### Arquivos a criar
- `src/app/features/retorno-consolidado/simulation/retorno-consolidado-http.interceptor.ts`
- `src/app/features/retorno-consolidado/simulation/retorno-consolidado-http.interceptor.spec.ts`
- `src/app/features/retorno-consolidado/simulation/retorno-consolidado-fixtures.ts`
- `src/app/features/retorno-consolidado/simulation/retorno-consolidado-fixtures.spec.ts`
- `src/app/features/retorno-consolidado/simulation/retorno-consolidado-http.providers.ts`
- `src/app/features/retorno-consolidado/simulation/retorno-consolidado-http.providers.prod.ts`
- `src/app/features/retorno-consolidado/simulation/retorno-consolidado-simulation.config.ts`

#### Arquivos a modificar
- `src/app/app.module.ts`: provider substituível somente no ponto aprovado.
- `angular.json`: fileReplacement providers.dev -> providers.prod na build production.

#### Reutilizados sem alteração
RetornoConsolidadoService, HttpClient, gateway/store.

#### Protegidos
Protótipo, Remessas, routing, approvals e environment.ts/environment.prod.ts, salvo decisão futura própria.

#### Contratos
HTTP_INTERCEPTORS; matching exato por URL/path; HttpResponse/HttpErrorResponse; configuração desativada por padrão.

#### Testes
Ativação/desativação, dois endpoints, pass-through, Remessas não interceptadas, ausência de fallback, produção vazia e cadeia HttpClient.

#### Comandos
`npm test -- --runTestsByPath src/app/features/retorno-consolidado/simulation/retorno-consolidado-http.interceptor.spec.ts`

#### Cobertura
80% por arquivo criado.

#### Critérios
Nenhum endpoint não relacionado é interceptado; provider production vazio; fixture não importada pelo providers.prod.

#### Evidências
Specs; diff restringido; relatório de build sobre símbolos ausentes no artefato.

#### Riscos
Registro indevido em produção ou interceptação ampla.

#### Reversão segura
Remover providers do AppModule e fileReplacement somente no diff deste incremento.

#### Fora do escopo
UI, substituição do protótipo e backend real.

### INC-04 — Apresentação

#### Objetivo
Entregar feature isolada com data, tabela, seleção e card.

#### Pré-condições
INC-01 e INC-02 concluídos.

#### Arquivos a criar
- `src/app/features/retorno-consolidado/retorno-consolidado.component.ts`
- `src/app/features/retorno-consolidado/retorno-consolidado.component.html`
- `src/app/features/retorno-consolidado/retorno-consolidado.component.scss`
- `src/app/features/retorno-consolidado/retorno-consolidado.component.spec.ts`
- `src/app/features/retorno-consolidado/presentation/card-retorno-consolidado/card-retorno-consolidado.component.ts`
- `src/app/features/retorno-consolidado/presentation/card-retorno-consolidado/card-retorno-consolidado.component.html`
- `src/app/features/retorno-consolidado/presentation/card-retorno-consolidado/card-retorno-consolidado.component.scss`
- `src/app/features/retorno-consolidado/presentation/card-retorno-consolidado/card-retorno-consolidado.component.spec.ts`

#### Arquivos a modificar
Nenhum legado nesta etapa.

#### Reutilizados sem alteração
SIDSC, MatTable, DscSnackbar/Feedback e helpers.

#### Protegidos
RelatorioRemessaComponent e AppModule até INC-06.

#### Contratos
Inputs/Outputs tipados Angular 16, OnPush, evento de seleção e rejeição de autorização.

#### Testes
Data inicial, consulta manual, tabela, vazio, loading, erro, seleção, card oculto/visível e teclado.

#### Comandos
`npm test -- --runTestsByPath <component.spec.ts>`

#### Cobertura
80% por componente.

#### Critérios
Componente isolado compila e renderiza sem depender da aba legado.

#### Evidências
Specs e TestBed.

#### Riscos
Ciclo DscTab e API SIDSC.

#### Reversão segura
Remover apenas os arquivos da feature isolada.

#### Fora do escopo
Integração da aba e substituição do protótipo.

### INC-05 — Download e refinamentos

#### Objetivo
Completar download seguro e testável em feature isolada.

#### Pré-condições
INC-01, INC-02 e INC-04.

#### Arquivos a criar
- `src/app/features/retorno-consolidado/retorno-consolidado-download.util.ts`
- `src/app/features/retorno-consolidado/retorno-consolidado-download.util.spec.ts`

#### Arquivos a modificar
- Service/query/store/componente da feature já criados, somente pontos de filename, estado por id e feedback.

#### Reutilizados sem alteração
UrlService será reutilizado apenas se revisão efetiva confirmar segurança; caso contrário, utilitário local.

#### Protegidos
Legado, protótipo e routing.

#### Contratos
HttpResponse<Blob>, filename validado, object URL, DisparoDownload tipado.

#### Testes
filename*/filename/nomeArquivo, header inválido, ambas fontes inválidas, Blob vazio, JSON/HTML inesperado, erro Blob, object URL, revogação, duplicidade e perda de autorização.

#### Comandos
`npm test -- --runTestsByPath <specs relacionadas>`

#### Cobertura
80% por arquivo alterado.

#### Critérios
Feature isolada completa, sem download real afirmado.

#### Evidências
Specs e cobertura.

#### Riscos
CORS, filename e revogação.

#### Reversão segura
Remover utilitário e desfazer somente integrações locais da feature.

#### Fora do escopo
Validação real do backend e integração ao legado.

### INC-06 — Integração com o legado

#### Objetivo
Incorporar a feature validada à aba existente sem alterar a aba Remessas.

#### Pré-condições
INC-01 a INC-05 aprovados; proveniência Git confirmada.

#### Arquivos a criar
Nenhum novo além dos já previstos; AppModule será alterado conforme necessidade efetiva.

#### Arquivos a modificar
- `src/app/pages/relatorioremessa/relatorioremessa.component.ts`
- `src/app/pages/relatorioremessa/relatorioremessa.component.html`
- `src/app/pages/relatorioremessa/relatorioremessa.component.scss`
- `src/app/pages/relatorioremessa/relatorioremessa.component.spec.ts`
- `src/app/app.module.ts`

#### Reutilizados sem alteração
BASE_ROUTES, app-routing.module.ts, serviços Remessas e estado legados.

#### Protegidos
AppRoutingModule, Remessas, environment e documentos.

#### Contratos
DscTabGroup, componente dedicado, autorização pai/feature e evento de rejeição.

#### Testes
Integração TestBed, aba Remessas, ocultação Matriz, substituição protótipo, regressão downloads e concorrência.

#### Comandos
`npm test -- --runTestsByPath src/app/pages/relatorioremessa/relatorioremessa.component.spec.ts`
`npm run ng -- build`
`npm run build:single-spa:siacc-pixautomatico-frontend`

#### Cobertura
80% por arquivos alterados.

#### Critérios
Git confirmado, protótipo substituído somente aprovado, Remessas intactas e Consolidados funcional.

#### Evidências
Diff, specs, build, cobertura.

#### Riscos
Alterações locais não confirmadas e API do DscTab.

#### Reversão segura
Reverter somente os cinco arquivos deste incremento, preservando a feature isolada já criada.

#### Fora do escopo
Validação real backend e A5/A6.

## 16. Matriz de rastreabilidade consolidada

| ID | Fonte/critério original | Decisão/contrato | Arquivo exato | Incremento | Teste A5 | Evidência A6 / limitação |
|---|---|---|---|---|---|---|
| CA01 | Dado que existam arquivos de retorno consolidado processados, o usuário Matriz deverá ter disponíveis downloads CNAB-750 e CNAB-150 | DF-03; download por id | `src/app/services/retorno-consolidado/retorno-consolidado.service.ts`, store e tabela da feature | INC-01/04/05 | mocks 750/150 e falhas; não aceita suporte real | download real de ambos; CA01 integral pendente até validação 150 |
| CA02 | Dado que exista um arquivo disponível, o card deverá exibir Nome, Tipo, Situação, Data do processamento e Hora do processamento | DF-08 | `src/app/features/retorno-consolidado/presentation/card-retorno-consolidado/card-retorno-consolidado.component.*` e store | INC-04 | renderização mockada e nulos | serialização real; CA02 não integral sem backend |
| REQ-01 | Tabela antes do card com Tipo de Remessa, Arquivo, Convênio, Sequencial e Data/hora situação | DF-02/04/05 | componentes e store da feature | INC-04 | specs de colunas/vazio | dados reais e serialização |
| REQ-02 | Título aprovado `Retorno Consolidado` | decisão A1 | `src/app/features/retorno-consolidado/presentation/card-retorno-consolidado/card-retorno-consolidado.component.html` | INC-04 | renderização | visual A5 |
| REQ-03 | Usuário Matriz pode consultar e baixar consolidados | DF-01; ACC_MATRIZ | store, componente da feature e helper pai | INC-02/06 | role positiva/negativa e 403 | perfil e backend reais |
| DEC-01 | Funcionalidade na tela existente com abas Remessas/Consolidados | A1 | `src/app/pages/relatorioremessa/relatorioremessa.component.*` e `src/app/app.module.ts` | INC-06 | regressão das abas | N/A |
| DEC-02 | Data inicial hoje; consulta pela data selecionada sem consulta automática | DF-06 | `src/app/features/retorno-consolidado/application/store/retorno-consolidado.store.ts` e componente | INC-02/04 | data inicial sem request | validação A6 não necessária |
| DEC-03 | Datas/horas vêm da fonte | DF-02; datas DTO | helpers, card e store da feature | INC-01/04 | fixture | serialização real |
| DEC-04 | Card oculto até seleção | DF-05/06 | store e card da feature | INC-02/04 | specs seleção/vazio | N/A |
| DEC-05 | Download na coluna Arquivo | DF-03/07 | service, store, utilitário e tabela da feature | INC-01/05 | Blob mock e filename | download real |
| DEC-06 | Arquitetura orientada a features | DF-01 | `src/app/features/retorno-consolidado/` | todos | build/spec | N/A |
| DEC-07 | Figma é referência visual, não fonte de requisitos adicionais | A1 | componentes da feature | INC-04 | revisão visual | N/A |
| DF-01 | HTTP real e mocks isolados | Contract-First | service/interceptor/config | INC-01/03 | HttpTestingController e interceptor | desativação em A6 |
| DF-02 | Só hora da situação enquanto backend não entregar data | D01 | helpers e card | INC-01/04 | hora/nulo | serialização real |
| DF-03 | Preparar 750 e 150 sem suporte efetivo declarado | D02/D03 | service/download | INC-01/05 | mocks dois formatos | suporte real CNAB-150 |
| DF-04 | Tipo Remessa como indisponível | D04 | tabela/card | INC-04 | indicação indisponível | correspondência real |
| DF-05 | Lista vazia preserva tabela/card oculto | consulta | store/componente | INC-02/04 | vazio | dados reais |
| DF-06 | Nova consulta limpa seleção/card | concorrência | store | INC-02 | obsoleto/out of order | N/A |
| DF-07 | Feedback de download; início não significa salvamento | download | store/componente/utilitário | INC-05 | disparo/erro | navegador real |
| DF-08 | Exibir situação efetiva | D06 | card/store | INC-04 | RETORNADO | valor real |

## 17. Divergencias D01 a D06

| D | Evidência estática | Impacto | Tratamento frontend | Dependência externa | Teste | Condição de encerramento | Estado |
|---|---|---|---|---|---|---|---|
| D01 | LocalTime não fornece data | hora isolada sem data | mostrar somente hora recebida | serialização/contrato real | helper/nulo | backend fornecer confirmação | ABERTA |
| D02 | reconstrução limitada a 750 | CNAB-150 não demonstrado | preparar formato sem bloquear; teste mock | correção backend/A6 | dois formatos mockados | download real 150 | ABERTA |
| D03 | gerador demonstra 750 | geração 150 incerta | não declarar suporte efetivo | backend/A6 | fixture 150 distinta | geração real 150 | ABERTA |
| D04 | tipoArquivo não corresponde a Tipo Remessa | campo sem correspondência | indicar indisponível | campo/contrato backend | componente | correspondência confirmada | ABERTA |
| D05 | datas movimento/geração incertas | risco de regra incorreta | não calcular nem associar artificialmente | backend/HU/A6 | consulta mockada | relação confirmada | ABERTA |
| D06 | backend RETORNADO, Figma DISPONÍVEL | equivalência visual inválida | exibir valor efetivo | serialização real | card/fixture | DF-08 definida; divergência visual não exigirá correção backend | TRATADA FRONTEND; NÃO ENCERRADA |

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

Todas têm estado PROPOSTA - AGUARDANDO APROVAÇÃO, exceto quando a linha indicar diretriz confirmada DA-C correspondente.

### DA-01 - Feature dedicada

- Contexto: evolução da aba Consolidados.
- Alternativas: evolução direta do legado, subfeature isolada, feature dedicada.
- Recomendação: feature dedicada embutida no DscTabGroup.
- Evidência: componente legado concentrado e risco de regressão.
- Consequência: integração moderada no INC-06.
- Estado: PROPOSTA.
- Diretriz relacionada: DA-C07.

### DA-02 - Estrutura

- Contexto: responsabilidades HTTP, estado, domínio e apresentação.
- Recomendação: application/query, application/store, domain, presentation e simulation.
- Sem diretórios vazios ou abstrações sem responsabilidade.
- Estado: PROPOSTA.

### DA-03 - Provider local

- Recomendação: store fornecida localmente pelo componente da feature.
- Não usar providedIn root.
- Estado: PROPOSTA.

### DA-04 - HttpClient

- Recomendação: HttpClient para os dois novos endpoints.
- Não migrar fetch legado.
- Estado: PROPOSTA.

### DA-05 - URL injetável

- Recomendação: environment.backendBatchRemessa como candidato injetável.
- URL real não confirmada.
- Estado: PROPOSTA, dependência externa.

### DA-06 - Contratos provisórios

- Recomendação: DTO, validador, modelo interno e resultados separados.
- id/convenio number inteiro seguro; sequencial number inteiro ou null.
- sem union textual.
- Estado: PROPOSTA.

### DA-07 - Controle Matriz

- Recomendação: ocultar aba e verificar consulta/download/respostas.
- Estado: diretriz confirmada pelo responsável via DA-C01.

### DA-08 - Visibilidade da aba

- Recomendação: ocultação condicional da aba sem ACC_MATRIZ.
- API efetiva do DscTabGroup depende de confirmação no INC-06.
- Estado: PROPOSTA técnica condicionada à diretriz DA-C01.

### DA-09 - Signal Store

- Recomendação: provider local, Signals readonly e computed.
- Estado: PROPOSTA.

### DA-10 - Concorrência

- Recomendação: switchMap, takeUntilDestroyed e identidade apenas quando necessária.
- Cancelamento esperado não gera erro.
- Estado: PROPOSTA.

### DA-11 - Mocks

- Recomendação: interceptor HTTP dev; HttpTestingController; mocks da store/dependências.
- Estado: diretriz confirmada via DA-C02.

### DA-12 - Download

- Recomendação: service recebe; gateway valida/filename; utilitário local dispara/revoke.
- Estado: PROPOSTA.

### DA-13 - Fallback filename

- Recomendação: filename* e filename, depois nomeArquivo, depois erro.
- Estado: diretriz confirmada via DA-C05.

### DA-14 - Feedback

- Recomendação: DscSnackbar/FeedbackGenerico conforme operação.
- Estado: PROPOSTA.

### DA-15 - Ciclo de vida

- Recomendação: preservar estado enquanto existir; reiniciar após destruição.
- Estado: diretriz confirmada via DA-C06.

### DA-16 - Incrementos

- Recomendação: INC-01 a INC-06 na ordem confirmada.
- Estado: diretriz confirmada via DA-C07.

### DA-17 - Proveniencia do prototipo

- Recomendação: verificação Git somente leitura no INC-06.
- Decisão complementar adicionada nesta revisão.
- Estado: diretriz confirmada via DA-C08.

## Matriz de correcoes CF-01 a CF-10

| Correção | Evidência | Seção modificada | Resultado | Estado | Limitação |
|---|---|---|---|---|---|
| CF-01 | v0.1/v0.2 e lista original RA | Matrizes RA e v0.3 | RA-01 a RA-10 recuperam significados originais | CONCLUIDO | dependências externas permanecem |
| CF-02 | v0.1 DA-01 a DA-16 | Decisões arquiteturais | significados originais restaurados; DA-C separados | CONCLUIDO | decisões pendentes continuam propostas |
| CF-03 | angular.json, environments, AppModule e package | Estratégia de mocks/provider | fileReplacement e provider.prod definidos | CONCLUIDO na proposta | exclusão física dependerá do build A5 |
| CF-04 | backend-contract.md | Contratos 10 | no unknown/number seguro, policy e tipos finais | CONCLUIDO na proposta | serialização real em A6 |
| CF-05 | HttpClient/RxJS e store | Concorrência 14 | unsubscribe/switchMap/takeUntil; variante cancelamento removida | CONCLUIDO | ciclo do tab externo |
| CF-06 | service/gateway/UrlService | Download 13 | responsabilidades e filename completos | CONCLUIDO | CORS/filename real em A6 |
| CF-07 | roles/403/componente pai | Controle 11 | evento pai, bloqueio e limpeza | CONCLUIDO | evento reativo externo não confirmado |
| CF-08 | sequência confirmada | Incrementos 15 | seis incrementos detalhados | CONCLUIDO | nenhuma autorização concedida |
| CF-09 | HU, A1, requirements | Rastreabilidade 16/17 | CA/REQ/DEC/DF/D completos | CONCLUIDO | CA01 integral continua pendente |
| CF-10 | documento v0.2 e esta revisão | checklist final | consistência confirmada | CONCLUIDO | aprovação A3/A4/A6 pendentes |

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

## Ressalvas e pre-condicoes da aprovacao — RP-01 a RP-08

| ID | Descrição | Tratamento obrigatório | Incremento responsável | Evidência esperada | Estado |
|---|---|---|---|---|---|
| RP-01 | Consistência dos contratos | Usar `ModeloConsolidado` como modelo interno único; `ConsultaConsolidadoResult` referencia esse modelo; remover tipo redundante; preservar `RecebimentoConsolidadoResult` e `DisparoDownloadConsolidadoResult`; não incluir Blob no disparo; não criar abort sem produtor | INC-01/INC-05 | contratos revisados e testes de tipos/runtime | CORRIGIDO DOCUMENTALMENTE |
| RP-02 | Validação e nulabilidade por campo | Consolidar matriz final de presença, nulabilidade, tipo, formato e erro antes da implementação; separar evidência estática de hipótese defensiva; resolver nomeArquivo | INC-01 | matriz por id/nomeArquivo/tipoArquivo/situacao/dataHoraProcessamento/dataHoraSituacao/convenio/sequencial e specs | PRE-CONDIÇÃO PENDENTE |
| RP-03 | Configuração HTTP | Registrar caminho exato da configuração, InjectionToken ou equivalente, provider/escopo, origem da URL, composição de endpoints, URL vazia/placeholder e testes | INC-01 | configuração compilada e isolada em testes | PRE-CONDIÇÃO PENDENTE |
| RP-04 | Autorização Matriz | Definir helper/servico exato; 403 invalida e impede reabilitação pelo token local; pai preserva rejeição no ciclo de vida | INC-02/INC-06 | specs de role, 403 e ciclo pai/filho | PRE-CONDIÇÃO PENDENTE |
| RP-05 | Isolamento e ativação dos mocks | Confirmar fileReplacement/providers, cenários, indicador visual, default desativado e ausência de importação produtiva indireta | INC-03 | teste de providers, build de produção e inspeção do grafo | PRE-CONDIÇÃO PENDENTE |
| RP-06 | Escopo executável dos incrementos | Consolidar antes de cada incremento arquivos exatos, protected, specs, comandos, cobertura, evidências, critérios e reversão | todos os incrementos | plano por incremento e evidências executáveis | PRE-CONDIÇÃO PENDENTE |
| RP-07 | Download seguro | Rejeitar JSON/HTML inesperado; validar Blob/filename; fallback aprovado; utilitário local; revogação; feedback sem afirmar salvamento; controle por id | INC-05 | specs de headers, blobs, object URL e concorrência | PRE-CONDIÇÃO PENDENTE |
| RP-08 | Rastreabilidade documental | Atualizar árvore com providers/fixtures/utilitário; recuperar CA01/CA02 literalmente; preservar REQ/DEC/DF/D; não encerrar divergências | planejamento/INC-01 a INC-06 | matriz rastreável e evidências A5/A6 | CORRIGIDO DOCUMENTALMENTE |

Observação: RP-02, RP-03, RP-04, RP-05, RP-06 e RP-07 permanecem como pré-condições dos respectivos incrementos.

## Registro da aprovação A3 v0.3

A etapa A3 — Planejamento Arquitetural e Técnico — v0.3 da HU STRY00144093 foi aprovada explicitamente em 15/12/2026, com as ressalvas e pre-condicoes registradas nesta seção.

A aprovação consolida arquitetura e planejamento incremental, mas não autoriza implementação, não valida o backend real e não constitui aceite funcional da HU.

Ressalvas preservadas:

- URL efetiva não confirmada.
- Serialização/nulabilidade não confirmada.
- Precisão de Long não validada.
- CORS e Content-Disposition não validados.
- Suporte real ao CNAB-150 pendente.
- Mecanismo real de autenticação pendente.
- Proveniência Git do prototipo pendente até INC-06.
- D01 a D06 não encerradas apenas por tratamento frontend.

Diretrizes confirmadas:

- Arquitetura feature dedicada.
- Componentes OnPush e Store local.
- HttpClient/Query/Gateway.
- Mocks via interceptor dev, HttpTestingController e mocks de store/dependencias.
- ACC_MATRIZ e preservação da aba Remessas.
- integração ao legado somente no INC-06.
## 24. Criterios de conclusao da A3 v0.3

- Documento persistido na versão v0.3.
- Estado APROVADA COM RESSALVAS.
- CF-01 a CF-10 registrados.
- DA-C01 a DA-C08 registrados.
- RA-01 a RA-10 registrados.
- DF-01 a DF-08 preservadas.
- D01 a D06 rastreáveis.
- Incrementos detalhados na ordem confirmada.
- Interceptor com mecanismo concreto de isolamento.
- Contratos e cancelamento sem variantes contraditórias.
- Arquitetura aprovada com ressalvas; decisões pendentes continuam condicionadas às respectivas pré-condições.
- Nenhum incremento autorizado.
- approvals.md não foi alterado nesta preparação; a aprovação formal da A3 v0.3 foi registrada anteriormente.

## Gate A3

A3 v0.3 foi aprovada com ressalvas em 15/12/2026. A aprovação consolida arquitetura e planejamento, mas não autoriza implementação, nenhum incremento, A5 ou A6.
