# A3 - Planejamento Arquitetural e Tecnico - v0.1

**HU:** STRY00144093 - Tela de consulta e Download de arquivo consolidado CNAB no HUB
**Estado:** AGUARDANDO APROVAÇÃO
**Versão:** v0.1
**Estratégia:** Contract-First
**Gate:** A3 - Planejamento; não autoriza implementação nem incrementos A4

## Histórico

Este plano preserva integralmente A1 v0.4 e A2 v0.2 aprovadas. As correções CD-01 a CD-03 vigentes continuam aplicáveis. Nenhum documento aprovado foi alterado nesta etapa.

## 1. Identificação e pré-condições

Pre-condições confirmadas:

- A1 v0.4 aprovada em 15/12/2026.
- A2 v0.2 aprovada em 15/12/2026.
- Contract-First vigente.
- DF-01 a DF-08 preservadas.
- D01 a D06 rastreáveis.
- A3 ainda não aprovada antes desta entrega.
- A4, A5 e A6 pendentes.
- Nenhum endpoint consolidado foi chamado nesta etapa.
- Nenhum build, teste ou cobertura foi executado.

Fatos confirmados:

- A rota efetiva é `/remessa`, registrada por `app-routing.module.ts`.
- O componente efetivo é `RelatorioRemessaComponent`, em `src/app/pages/relatorioremessa/`.
- O DscTabGroup já contém abas Remessas e Consolidados.
- A aba Remessas possui implementação funcional em `fetch`, `MatTableDataSource`, concorrência própria e downloads existentes.
- O conteúdo Consolidados é protótipo local sintético.
- `HttpClientModule` está registrado em `AppModule`, mas não há `HttpInterceptor` confirmado.
- Não há autenticação central confirmada para novos endpoints.
- `backendBatchRemessa` existe em `environment.ts`, mas a correspondência dos novos endpoints não foi validada em runtime.
- O protótipo consolidado não possui spec dedicada confirmada.

## 2. Resumo executivo

Recomenda-se incorporar uma feature dedicada `src/app/features/retorno-consolidado/` dentro da aba Consolidados já existente, preservando `RelatorioRemessaComponent`, sua rota e o DscTabGroup.

A feature deverá conter:

- componente de apresentação OnPush;
- store local com Signals;
- gateway/query tipado;
- serviço HTTP isolado;
- contratos DTO/modelo/resultados;
- helpers puros;
- mocks explícitos separados da implementação produtiva.

A integração HTTP real deverá usar `HttpClient` como alternativa preferencial, por compatibilidade com Angular 16, RxJS, testes e observação de headers. Não migrar os serviços de Remessas legados de `fetch`. Se a autenticação existente não puder ser confirmada, o incremento HTTP deverá usar a mesma propagação configurada pelo host/HUB e não criar headers de bearer fictícios.

A URL não será definida neste documento. `environment.backendBatchRemessa` deverá ser considerada candidata, mas não declarada como base confirmada dos consolidados até validação externa. O plano recomenda uma configuração injetável e substituível.

Não executar consulta automaticamente na entrada da página.

## 3. Requisitos e decisões preservadas

Requisitos aprovados:

- CA01 - preparar download CNAB-750 e CNAB-150 pelo mesmo endpoint por `id`, sem afirmar suporte efetivo ao 150.
- CA02 - exibir Nome, Tipo, Situação, Data e Hora do processamento no card.
- REQ-01 - tabela antes do card com Tipo de Remessa, Arquivo, Convênio, Sequencial e Data/hora situação.
- REQ-02 - título do card `Retorno Consolidado`.
- REQ-03 - uso exclusivo de `ACC_MATRIZ` para a funcionalidade consolidada.
- DEC-01 - funcionalidade dentro da tela existente com abas Remessas e Consolidados.
- DEC-02 - data inicial hoje, consulta somente por ação do usuário.
- DEC-03 - datas e horas provenientes da API.
- DEC-04 - card oculto até seleção.
- DEC-05 - download pela coluna Arquivo.
- DEC-06 - arquitetura orientada a features.
- DEC-07 - Figma como referência visual.

DF preservadas:

- DF-01: HTTP real, mocks isolados e sem fallback silencioso.
- DF-02: apresentar somente a hora recebida em `dataHoraSituacao`.
- DF-03: preparar 750 e 150 sem bloqueio artificial.
- DF-04: Tipo de Remessa como informação indisponível.
- DF-05: vazio preserva tabela e oculta card.
- DF-06: nova consulta limpa seleção/card.
- DF-07: reutilizar feedback de download.
- DF-08: exibir situação efetivamente recebida.

## 4. Avaliação de alternativas

### Alternativa A - evoluir o componente legado diretamente

Aderência:

- Alta para as alterações visuais imediatas.
- Menor quantidade inicial de integrações.

Desvantagens:

- O componente já concentra Remessas, itens, detalhes, permissões, download e protótipo.
- Alto acoplamento entre estado consolidado e estado legado.
- Maior dificuldade para concorrência e testes da feature.
- Maior risco de regressão na aba Remessas.

Não recomendada como arquitetura principal.

### Alternativa B - feature dedicada dentro da aba existente

Aderência:

- Alta aos padrões das features modernas.
- Provider local permite ciclo de vida coerente com a aba.
- Permite mocks substituíveis sem reescrever apresentação.
- Não exige rota ou tabgroup novo.

Complexidade:

- Moderada.
- Integração exige declarar componentes na feature/página e ajustar o AppModule.

Risco:

- Médio, controlado por testes de caracterização da aba Remessas e separação de estados.

Recomendação: alternativa principal.

### Alternativa C - shell independente com subfeatures

Aderência:

- Justificada somente se houver coordenação entre múltiplas subfunções independentes.

Risco:

- Complexidade desnecessária para consulta, seleção e download.

Não recomendada.

## 5. Arquitetura recomendada

```mermaid
flowchart LR
  P[RelatorioRemessaComponent]
  T[DscTabGroup]
  C[RetornoConsolidadoComponent]
  S[RetornoConsolidadoStore]
  G[RetornoConsolidadoGateway]
  A[RetornoConsolidadoApiService]
  M[Mock/HttpTesting]
  H[Backend publicado]

  P --> T
  T --> C
  C --> S
  S --> G
  G --> A
  A -. mock development/test .-> M
  A -. real contract .-> H
```

Fluxo:

```text
Template/usuario
  -> componente da feature
  -> store
  -> gateway/query
  -> serviço HTTP
  -> DTO backend
  -> mapper
  -> modelo de domínio/apresentação
  -> signals
  -> template
```

Diagrama de responsabilidade:

- Componente: data, botão, seleção, download, loading, vazio, erro e acesso visual.
- Store: estado, transições, concorrência, cancelamento e seleção.
- Gateway/query: contrato explícito, normalização mínima e conversão em resultado discriminado.
- Serviço HTTP: URL, métodos, headers tecnicamente existentes, resposta JSON/Blob e status.
- Helpers: datas, hora, filename, precisão, nulabilidade e tipo indisponível.
- Mocks: fontes sintéticas explícitas; não registradas em produção.

## 6. Estrutura de diretórios e arquivos

Árvore proposta:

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
    retorno-consolidado-mocks.ts
  presentation/
    card-retorno-consolidado/
      card-retorno-consolidado.component.ts
      card-retorno-consolidado.component.html
      card-retorno-consolidado.component.scss
      card-retorno-consolidado.component.spec.ts
src/app/services/
  retorno-consolidado/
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

Classificação:

### Arquivos novos

- `retorno-consolidado.component.*`: host da aba.
- `presentation/card-retorno-consolidado.*`: renderização do registro selecionado.
- `application/store/*`: estado local.
- `application/query/*`: gateway/query.
- `domain/*`: contratos, mapeamento, helpers e fixtures.
- `services/retorno-consolidado/*`: integração HTTP.

### Arquivos existentes a modificar

- `relatorioremessa.component.html`: substitui `conteudoConsolidados` pelo componente dedicado, preserva aba Remessas.
- `relatorioremessa.component.ts`: remove ou desativa protótipo e integra referência/permissão mínima necessária.
- `relatorioremessa.component.scss`: remove estilos exclusivamente sintéticos ou preserva até substituição aprovada.
- `relatorioremessa.component.spec.ts`: caracterização da integração e regressão.
- `app.module.ts`: declara o componente de feature; já importa SIDSC necessário.

### Arquivos existentes reutilizar sem alteração

- `UrlService`: query params e mecanismo base de object URL, sujeito à melhoria planejada no incremento de download.
- `PERMISSAO_ACC_MATRIZ`: constante compartilhada.
- `verificarUsuario(permissao)`: helper seguro para role com guard externo.
- `DscTabGroupComponent`, `DscTabComponent`, `DscDatepickerComponent`, `DscInputComponent`, `DscButtonComponent`, `MatTableModule`.
- `DscSnackbarService` e `FeedbackGenericoComponent` como padrões de feedback.

### Arquivos que devem permanecer intactos

- `app-routing.module.ts` nesta etapa.
- Componentes e serviços legados de Remessas.
- `environment.ts` e `environment.prod.ts`.
- `backend-contract.md` e demais documentos aprovados da A1/A2.
- `approvals.md`.
- Código de auto-refresh e consultas encadeadas da aba Remessas.

Evitar decomposição excessiva. O card é o único componente de apresentação interno necessário inicialmente.

## 7. Integração com a página legada

A substituição controlada deverá ocorrer dentro de `conteudoConsolidados`, sem criar nova rota ou novo tabgroup.

Pontos exatos:

1. `relatorioremessa.component.html`
   - o template `<ng-template #conteudoConsolidados>` passa a instanciar `app-retorno-consolidado`.
   - o DscTabGroup permanece intacto.
   - a aba Remessas continua ligada a `conteudoRemessas`.
2. `relatorioremessa.component.ts`
   - remover somente os membros exclusivos do protótipo após o incremento autorizado.
   - preservar `dataFiltro` e o fluxo legado caso exista decisão de compartilhamento.
   - não compartilhar `remessaSelected`, `dataSourceRemessa` ou consultas encadeadas com consolidados.
3. `relatorioremessa.component.scss`
   - preservar estilos Remessas.
   - remover estilos exclusivos somente no incremento de substituição autorizado.
4. `app.module.ts`
   - declarar o componente dedicado e, se necessário, o card.
5. `relatorioremessa.component.spec.ts`
   - testar integração, aba Remessas e não interferência.

Itens exclusivos do protótipo a substituir:

- `ResumoConsolidadoRemessa`.
- `RetornoConsolidado`.
- `consolidadoDiarioMock`.
- `filtroConvenioConsolidado`.
- `listaConsolidadosFiltrada`.
- `filtrarConsolidadoPorConvenio()`.
- `baixarConsolidadoMock()`.
- `conteudoConsolidados`.
- card estático.
- links sintéticos.

Preservar:

- DscTabGroup.
- aba Remessas.
- `dataFiltro`, enquanto não houver decisão aprovada para separá-la.
- `convenio`, usado pela aba Remessas.
- `showMessageDialog()` usado pelo legado.
- `verificarUsuario()` usado pelo legado.
- auto-refresh e consultas encendadas da Remessa.

Recomendação de data:

- Inicializar uma data independente da data da Remessa dentro da feature.
- Compartilhar o calendário visual só seria desejável se aprovado como requisito; não está aprovado.
- Alterar a data da Remessa não deve alterar automaticamente os consolidados.
- Alterar a data dos Consolidados não deve limpar ou recarregar Remessas.
- Justificativa: o backend consolidado consulta outro contrato e o estado deve ser isolado.

Proveniência do protótipo:

- Não foi possível confirmar por ferramenta Git nesta etapa, pois nenhuma ferramenta Git foi exposta ao assistente.
- Origem do protótipo permanece limitada.
- Antes de substituí-lo em implementação, o responsável deverá confirmar se o protótipo está versionado ou é alteração local.
- Nenhum descarte automático é autorizado.

## 8. Planejamento da apresentação

Wireframe textual:

```text
[ Título: Relatório de Remessas ]
[ Aba: Remessas | Aba: Consolidados ]

Consolidados do dia selecionado
[ DscDatepicker data ]
[ DscButton Consultar ]

[ Loading / Erro / Estado vazio ]

Tabela
Tipo Remessa | Arquivo | Convênio | Sequencial | Data/Hora Situação

Retorno Consolidado
[ Nome | Tipo | Situação | Data do processamento | Hora do processamento ]
```

Componentes:

- `DscDatepickerComponent`: data inicial hoje.
- `DscButtonComponent`: consultar.
- `DscProgressSpinnerComponent` ou `DscProgressBarComponent`: loading, somente se API da biblioteca confirmada no incremento.
- `DscAlertComponent`: erro.
- `MatTableModule`: tabela existente.
- `DscSnackbarService`: feedback breve de download.
- `NgbModal/FeedbackGenericoComponent`: erro detalhado quando necessário.
- Card HTML local: identidade visual já existente, sem componente novo proprietário não localizado.

Figma:

- O elemento central confirmado visualmente é composição de abas, filtro/data, tabela e card.
- Propriedades extras do export não geram requisito funcional.

### 8.1. Tabela

| Coluna | Origem | Formatação |
|---|---|---|
| Tipo de Remessa | Informação indisponível aprovada, não derivar de `tipoArquivo` | Exibir indicador padrão SIACC |
| Arquivo | `nomeArquivo` | Link clicável |
| Convênio | `convenio` | Valor efetivo; nulo como indisponível |
| Sequencial | `sequencial` | Valor efetivo; nulo como indisponível |
| Data/Hora Situação | `dataHoraSituacao` | Se string LocalTime, somente hora recebida |

Comportamento:

- Linha selecionável por clique/teclado.
- Separar evento de seleção do evento de download.
- Download não altera a seleção.
- Linha selecionada recebe estado visual.
- Não adicionar paginação/ordenação/filtro de convênio como requisito obrigatório.
- `nomeArquivo` nulo ou vazio não deve renderizar link ativo.
- Uma linha vazia ou inválida não pode selecionar card fictício.

Acessibilidade:

- Linhas como elementos de tabela semânticos.
- Arquivo como link com nome compreensível.
- Seleção de linha com foco/teclado segundo o padrão Angular Material ou rolagem existente.
- Estados vazios e erros associados por texto.

### 8.2. Card

Campos:

- Nome: `nomeArquivo`.
- Tipo: `tipoArquivo`.
- Situação: `situacao`.
- Data do processamento: componente de `dataHoraProcessamento`.
- Hora do processamento: componente de `dataHoraProcessamento`.

O card é derivado do registro selecionado na store. Não existe consulta de detalhe.

Não tornar `nome` um link de download.

A ação de download continua exclusiva da coluna Arquivo.

## 9. Controle de acesso

Recomendação: ocultar prioritariamente a aba Consolidados para usuários sem `ACC_MATRIZ`.

Alternativas:

1. Ocultar aba.
   - Maior proteção visual.
   - Menor chance de operação indevida.
   - Pode impedir acesso ao conteúdo para não-Matriz.
2. Exibir aba com tabela bloqueada.
   - Mais complexo e com semântica a aprovar.
   - Não elimina risco backend.
   - Não recomendado sem decisão A3.

Decisão candidata:

- Ocultar aba ou bloqueá-la antes de qualquer consulta, conforme decisão final da A3.
- Usar verificação segura por `ACC_MATRIZ`.
- Não iniciar consulta sem Matriz.
- Não permitir download sem Matriz.
- Não apresentar dados de consolidado sem Matriz.
- Tratar token ausente, JSON inválido e roles ausentes como não-Matriz.
- Reutilizar `PERMISSAO_ACC_MATRIZ`.
- Preferir extrair uma função segura compartilhada que retorne `false` em qualquer entrada inválida.
- Não reutilizar `verificarUsuario()` da tela legado.
- Não considerar `ACC_GESTOR` ou `ACC_ADMIN`.
- Backend continua sendo a autorização efetiva.
- 403 é apresentado como acesso negado sem stack/causa.

Verificação:

- Uma única função central deve ser chamada pelo componente/store.
- A store não inicia consulta/download sem o estado autorizado.
- Componentes não devem duplicar a extração do token.
- Em mudança de contexto no ciclo Single SPA, reavaliar a autorização na inicialização da feature.

## 10. Contratos TypeScript

Contrato provisório de transporte:

```typescript
export interface ConsolidadoConsultaDto {
  readonly id: number | string;
  readonly nomeArquivo: string | null;
  readonly tipoArquivo: string | null;
  readonly situacao: string | null;
  readonly dataHoraProcessamento: string | null;
  readonly dataHoraSituacao: string | null;
  readonly convenio: number | string | null;
  readonly sequencial: number | string | null;
}
```

Provisório necessário por ausência de serialização efetiva:

- `id: number | string` não afirma que a API usa número ou string.
- Não converter um `number` já recebido em string para restaurar precisão.
- Definir `idSafe: string` somente por preservação textual, se a API fornecer string ou texto seguro.
- Um `number` seguro poderá ser usado sem tratamento especial apenas após validação.

Modelo de domínio:

```typescript
export interface Consolidado {
  readonly id: string;
  readonly nomeArquivo: string | null;
  readonly tipoArquivo: string | null;
  readonly situacao: string | null;
  readonly dataHoraProcessamento: string | null;
  readonly dataHoraSituacao: string | null;
  readonly convenio: number | string | null;
  readonly sequencial: number | string | null;
}
```

Resultados de consulta:

```typescript
export type ConsultaConsolidadoResult =
  | { readonly type: 'success'; readonly data: readonly Consolidado[] }
  | { readonly type: 'empty'; readonly data: readonly [] }
  | { readonly type: 'error'; readonly error: unknown };
```

Resultados de download:

```typescript
export type DownloadConsolidadoResult =
  | { readonly type: 'started'; readonly blob: Blob; readonly filename: string }
  | { readonly type: 'error'; readonly error: unknown }
  | { readonly type: 'abort'; readonly error: unknown };
```

O resultado `started` representa início do disparo pelo navegador, não confirmação de salvamento.

Erros:

- Não usar `any`.
- Gateway recebe `unknown`.
- Erros HTTP são convertidos em modelo técnico/fucional sem stack/causa.
- 400: filtro/dado inválido.
- 403: acesso Matriz negado.
- 404: registro inexistente.
- 500/rede: erro funcional genérico seguro.
- Blob de erro não exibido como stack.

Datas:

- `LocalDateTime` permanece string provisória até A6.
- `LocalTime` é exibida como hora recebida, sem composição de data.
- `LocalDate` da consulta usa `yyyy-MM-dd` construído em timezone local sem ISO UTC.
- Formatação de exibição pt-BR ocorre em helper, sem modificar payload.

Nulabilidade:

- Campos podem ser nulos até evidência real.
- Tipo de Remessa sempre apresenta indicação indisponível.
- Convenio/sequencial nulos são indisponíveis.
- Situação vazia/nula não cria equivalente disponível; renderiza indisponível ou vazio aprovado pelo padrão SIACC.

## 11. Integração HTTP

Tecnologia recomendada: `HttpClient`.

Justificativa:

- Integração nativa Angular.
- Observação completa da resposta.
- `responseType: 'blob'`.
- Cancelamento via RxJS.
- `HttpTestingController`.
- Compatibilidade com providers e mocks de desenvolvimento.

Limitações:

- Não foi confirmado interceptor de autenticação.
- Não foram confirmados bearer, credenciais ou propagação cross-origin.
- Não migrar Remessas existentes.

Consulta:

```text
GET {baseUrl}/consulta/consolidado/{yyyy-MM-dd}
Accept: application/json
```

Sem query parameters adicionais.

Download:

```text
GET {baseUrl}/consulta/consolidado/{id}/download
observe: 'response'
responseType: 'blob'
```

Sem gerar CNAB no frontend.

Status:

- 200 consulta/lista.
- JSON vazio ou lista vazia: estado vazio.
- 400: data inválida.
- 403: Matriz negado.
- 404: download inexistente.
- 500/rede: erro seguro.

Cancelamento:

- O serviço pode retornar Observable.
- A store deve assumir AbortController ou RxJS `takeUntil/destroyRef/switchMap`, sem combinar mecanismos redundantes.
- Recomendação: uma query principal por RxJS `switchMap` ou identidade de operação; AbortController somente no serviço que o aceite.

### 11.1. URL base

`environment.backendBatchRemessa` é candidato prioritário baseado em:

- uso atual em consulta Remessas;
- projeto backend batch-remessa documentado;
- host DES disponível no environment;
- placeholder PROD.

Incertezas:

- não confirma os novos endpoints;
- não confirma prefixo;
- não confirma deployment publicado.

Plano:

- manter a propriedade como candidato injetável;
- não adicionar URL fixa alternativa;
- impedir consulta/download se a configuração efetiva estiver vazia ou placeholder;
- não ativar mock como fallback de URL ou HTTP.
- a configuração real poderá ser trocada em configuração autorizada futura sem alterar store/componentes.

### 11.2. Configuração de fonte HTTP e mock

Proposta candidata:

- `RetornoConsolidadoApiService` como fonte real.
- token de abstração `RETORNO_CONSOLIDADO_SOURCE`.
- implementação real: `HttpClient`.
- implementação mock: fixture/adapter.
- mocks registrados apenas em `development`/provider de teste específico.

Não depender apenas de string de ambiente. Deverá existir guard explícito do build/provider.

Um interceptor exclusivo de desenvolvimento poderá ser avaliado em A4, mas não será usado para Remessas.

## 12. Planejamento do download

Fluxo:

1. Usuário clica no nome da coluna Arquivo.
2. Componente impede propagações e solicita download.
3. Store verifica Matriz e duplicidade.
4. Store valida id de forma defensiva.
5. Gateway chama endpoint com id.
6. Serviço observa `HttpResponse<Blob>`.
7. Header é testado com CORS defensivamente.
8. Nome é extraído de `Content-Disposition`, incluindo `filename*` se verificável.
9. Fallback aprovado poderá usar `nomeArquivo` do registro.
10. Fallback final somente em padrão aprovado da A3/A4.
11. Blob é validado.
12. Object URL é criada.
13. Link é criado e acionado.
14. URL é revogada após uso.
15. Store notifica sucesso ou falha.

Nome seguro:

- sanitizar separadores de diretório;
- remover aspas;
- limitar comprimento, se necessário;
- não aceitar header vazio;
- não assumir que CORS expõe header.

Fallback:

- candidato principal: `nomeArquivo` do registro.
- exigir decisão final de filename fallback em A3/A4.
- não gerar nome fictício como CNAB válido.

Erros Blob:

- tentar ler apenas como texto quando necessário;
- mapear para mensagem segura;
- não registrar blob ou conteúdo bancário;
- não exibir stack/causa.

Duplicidade:

- bloquear novo download para o mesmo id enquanto o anterior estiver em voo.
- permitir downloads diferentes por identidade independente, sem estado global confuso.

Troca de aba/destruição:

- cancelamento da operação ou invalidação por ciclo da store.
- revogar object URL já criada em finalização segura.
- não emitir update de estado após destruição.

## 13. Gestão de estado

Store local `RetornoConsolidadoStore`, provider no componente:

```typescript
@Injectable({ providedIn: null })
export class RetornoConsolidadoStore
```

Signals privados:

- `_dataSelecionada`
- `_dataConsultada`
- `_estadoConsulta`
- `_consolidados`
- `_consolidadoSelecionado`
- `_mensagemErro`
- `_downloadEmAndamento`
- `_matrizAutorizado`

Readonly:

- `dataSelecionada`
- `dataConsultada`
- `estadoConsulta`
- `consolidados`
- `consolidadoSelecionado`
- `consolidadoFormatado`
- `mensagemErro`
- `downloadEmAndamento`
- `matrizAutorizado`
- `podeConsultar`
- `exibirCard`

Computed:

- card derivado do selecionado.
- vazio derivado da lista vazia e consulta concluída.
- loading derivado do estado.
- arquivo selecionado derivado da identidade.

Tabela de transições:

| Evento | Estado após ação |
|---|---|
| Inicialização | data selecionada hoje; data consultada null; lista vazia; card oculto |
| Alterar data | data selecionada atualiza; resultados anteriores permanecem; data consultada não muda |
| Início consulta | limpa seleção/card; cancela consulta anterior; lista anterior pode permanecer ou ficar inerte; loading ativo |
| Sucesso não vazio | data consultada atualiza; lista atualizada; card oculto |
| Sucesso vazio | lista vazia; card oculto; estado vazio |
| Falha | loading encerrado; erro seguro; lista anterior não deve ser apresentada como resultado atual |
| Seleção | registro selecionado atualiza; card visível |
| Nova consulta | seleção removida antes da resposta |
| Download iniciado | id em andamento; loading específico |
| Download concluído | loading encerrado; feedback de início |
| Download falho | loading encerrado; feedback seguro |
| Sem autorização | nenhuma consulta/download; aba/data conforme decisão visual |
| Destruição | cancelar operação; invalidar estado; liberar URLs |

A alteração isolada da data não executa consulta.

## 14. Concorrência e ciclo de vida

Recomendação principal:

- RxJS `switchMap` para consulta principal.
- identidade de operação para download e seleção.
- `takeUntilDestroyed(DestroyRef)`.
- `AbortController` opcional somente no serviço legado que o suporte.

Mecanismos necessários:

- cancelar consulta anterior ao iniciar nova consulta;
- manter `consultaId` monotônico;
- ignorar sucesso/erro/finalização de operação obsoleta;
- limpar seleção antes da nova consulta;
- invalidar seleção com identidade da data/lista;
- limpar loading no encerramento da operação correspondente;
- cancelar/desinscrever ao destruir;
- revogar object URLs;
- impedir atualizações após destruição.

Não combinar RxJS `switchMap`, AbortController e token manual para a mesma operação sem justificativa.

DscTabGroup:

- o ciclo de vida efetivo não está confirmado como preservação do componente.
- Planejar a feature como estatal em si e reconstruir estado seguro quando a aba retornar.
- Não assumir cache automático.
- Não compartilhar estado da Remessa.
- O comportamento de retorno à aba será definido/validado no incremento que integra apresentação.

## 15. Estratégia Contract-First e mocks

Combinação recomendada, ainda proposicional:

- `HttpClient` real no serviço HTTP.
- Mocks substituem o gateway/source em execução visual/testes.
- `HttpTestingController` testa o serviço real isoladamente.
- Mocks de gateway testam store/componentes.

Mocks unitários:

- implementações injetadas no gateway/store.
- sem efeito em execução normal.
- JSON/erro tipado.

Mocks visuais:

- provider explícito de desenvolvimento.
- fixtures sintéticas.
- sem interceptor de endpoints legados.
- identificação clara do modo simulado.

Interceptor HTTP exclusivo:

- somente se o plano final utilizar HttpClient.
- intercepta somente os dois endpoints consolidados.
- não intercepta Remessas.
- não registra em production.
- não usa autenticação real simulada como autorização efetiva.

HttpTestingController:

- somente Jest/TestBed.
- não mecanismo normal da aplicação.

Backend externo:

- não necessário nesta etapa.
- só pode ser considerado em incremento com ambiente aprovado.

Inibição de produção:

- providers mock somente em configuração de development/test.
- código produtivo não contém fallback silencioso.
- falha real não ativa mock.
- ambiente/prod não registra interceptor mock.

Scenarios:

- 750, 150, ambos.
- vazio.
- nulos.
- 400, 403, 404, 500 e rede.
- concorrência.
- listagem obsoleta.
- seleção/card.
- download Blob.
- filename ausente.
- sem Matriz.

Arquivos de fixture devem ser sintéticos e não conter dados bancários reais.

## 16. Tratamento das divergências backend

| ID | Evidência | Impacto técnico/funcional | Tratamento frontend | Teste | Dependência/encerramento |
|---|---|---|---|---|---|
| D01 | LocalTime para situação | Não possui data da situação | Exibir somente hora recebida | helper/nulabilidade | Backend pode fornecer data correspondente em A6 |
| D02 | Reconstrução limitada a 750 | 150 não demonstrado | Preparar endpoint único; não bloquear formato | fixture 750/150; falha simulada | A6 valida geração/download real |
| D03 | Gerador demonstra 750 | Suporte efetivo 150 incerto | Não declarar sucesso real | mock distinto de CA01 | Backend e ambiente |
| D04 | tipoArquivo não corresponde à HU | Tipo Remessa não derivável | Informação indisponível | componente | Contrato/campo backend |
| D05 | Datas movimento/geração coincidem em testes | Sem garantia da regra negocial | Não calcular datas | sem normalização indevida | Backend/HU dependente |
| D06 | backend RETORNADO; protótipo DISPONIVEL | Equivalência visual incorreta | Exibir valor efetivo | store/component | encerrada no frontend pela DF-08 |

Nenhuma divergência backend será corrigida no Angular.

## 17. Estratégia de testes

Cobertura mínima por arquivo alterado: 80%, conforme qualidade Sonar.

Thresholds globais Jest permanecem independentes.

### 17.1. Contratos/helpers

- datas yyyy-MM-dd;
- LocalTime;
- LocalDateTime;
- nulos;
- id inválido;
- número inseguro;
- tipo Remessa indisponível;
- filename seguro;
- verificação Matriz.

### 17.2. Serviço HTTP

- GET consulta;
- URL relativa/base configurada;
- data codificada;
- lista vazia;
- DTO;
- download por id;
- Blob;
- observe response;
- headers;
- 400/403/404/500;
- rede;
- erro Blob;
- cancelamento.

### 17.3. Query/gateway

- success/empty/error/abort;
- mapper;
- preservação dos dados;
- resposta inesperada;
- erro desconhecido.

### 17.4. Store

- inicialização;
- loading;
- sucesso;
- vazio;
- erro;
- seleção;
- limpeza;
- card derivado;
- respostas fora de ordem;
- cancelamento;
- finally obsoleto;
- download;
- destruição.

### 17.5. Componentes

- data inicial;
- consulta;
- colunas;
- seleção;
- card;
- vazio;
- loading;
- erro;
- download;
- perfil;
- keyboard;
- indisponível.

### 17.6. Regressão legado

- rota;
- abas;
- aba Remessas;
- consultas existentes;
- seleção encadeada;
- auto-refresh;
- download Remessa;
- permissões legado.

### 17.7. Simulação

- ativação/desativação;
- endpoints autorizados;
- isolamento de Remessas;
- ausência em production;
- 750/150 diferenciação;
- Blob sintético;
- 403/404.

## 18. Qualidade e cobertura

Comandos futuros, sem execução nesta etapa:

- `npm test -- --runTestsByPath <spec>`
- `npm test`
- `npm run test:coverage`
- `npm run ng -- build`
- `npm run build:single-spa:siacc-pixautomatico-frontend`

`npm run build` não será usado isoladamente como validação final porque executa `ng build && ng test` e o target Angular `test` não foi localizado.

Validação:

- build Angular separado;
- Jest separado;
- cobertura por arquivo diretamente coletada;
- LCOV/relatório Sonar como evidência auxiliar;
- thresholds globais não substituem 80% por arquivo.

## 19. Planejamento incremental da A4

Cada incremento requer aprovação explícita própria.

### INC-01 - Contratos e integração HTTP

Objetivo:

- tipos provisórios;
- serviço HttpClient;
- consulta/download;
- resultados tipados;
- testes HTTP.

Pré-condições:

- decisão da fonte/base URL;
- confirmação da origem do protótipo para não substituí-lo.

Arquivos novos:

- `domain/retorno-consolidado-dto.model.ts`
- `domain/retorno-consolidado.model.ts`
- `domain/retorno-consolidado.contracts.ts`
- `services/retorno-consolidado/retorno-consolidado.service.ts`
- respectivos specs.

Critério:

- método, path, data, blob, headers, status e cancelamento testados.

### INC-02 - Gateway, store e concorrência

Objetivo:

- query/gateway;
- store;
- resultados discriminados;
- seleção;
- cancelamento.

Arquivos:

- `application/query/*`
- `application/store/*`
- helpers.

Critério:

- todas as transições testadas.

### INC-03 - Simulação Contract-First

Objetivo:

- fixtures;
- source mock;
- provider/interceptor aprovado;
- isolamento production;
- cenários.

Pré-condições:

- mecanismo mock aprovado pela A3.

Critério:

- simulação explícita, endpoints isolados e backend real substituível.

### INC-04 - Apresentação

Objetivo:

- componente;
- template;
- card;
- estados visuais;
- testes.

Critério:

- tabela, card, vazio, loading, erro e seleção.

### INC-05 - Integração com RelatorioRemessaComponent

Objetivo:

- substituir o protótipo;
- ocultar/exibir aba conforme decisão aprovada;
- registrar componente;
- preservar aba Remessas.

Critério:

- teste de integração e regressão.

### INC-06 - Download e refinamentos

Objetivo:

- filename;
- object URL;
- feedback;
- duplicidade;
- acessibilidade;
- destruição.

Critério:

- download sintético seguro e sem vazamento de recursos.

Não autorizar automaticamente nenhuma etapa subsequente.

## 20. Planejamento da A5

A5 deverá validar:

- requisitos e DF;
- testes por arquivo;
- build Angular;
- build production Single SPA;
- cobertura individual;
- integração HTTP simulada;
- controle Matriz;
- regressão da aba Remessas;
- isolamento dos mocks;
- download sintético;
- rastreabilidade;
- ausência de divergências encerradas artificialmente.

A5 não valida backend real nem CA01 integral.

## 21. Planejamento da A6

Checklist real após ambiente autorizado:

- branch/commit backend;
- URL real;
- endpoints publicados;
- autenticação;
- ACC_MATRIZ;
- 403;
- LocalDate;
- LocalDateTime;
- LocalTime;
- nulabilidade;
- Long;
- lista vazia;
- CORS;
- Content-Disposition;
- filename;
- CNAB-750;
- CNAB-150;
- Tipo de Remessa;
- datas movimento/geração;
- situação;
- desativação mocks;
- D01 a D06;
- CA01/CA02.

A6 exige A5 aprovada e autorização própria.

## 22. Matriz de rastreabilidade

| ID | Fonte | Decisão/Contrato | Componente | Incremento | Evidência A5 | Evidência A6 |
|---|---|---|---|---|---|---|
| CA01 | HU | DF-03 | service/store/componente | INC-01/04/06 | mocks 750/150 | download real 750/150 |
| CA02 | HU | DF-08 | card/store | INC-04 | renderização mockada | serialização real |
| REQ-01 | HU | DF-02/04/05 | tabela/store | INC-04 | spec de tabelas | dados reais |
| REQ-02 | HU | título aprovado | card | INC-04 | renderização | N/A |
| REQ-03 | HU | ACC_MATRIZ | feature/store | INC-05 | role positiva/negativa | 403/perfil real |
| DEC-01 | A1 | tela existente | integração legacy | INC-05 | regressão abas | N/A |
| DEC-02 | A1 | data hoje sem consulta automática | feature/store | INC-04 | data inicial sem request | N/A |
| DEC-03 | A1 | data/hora da fonte | helpers/card | INC-04 | fixture | serialização real |
| DEC-04 | A1 | card após seleção | store/card | INC-02/04 | spec seleção | N/A |
| DEC-05 | A1 | download por id | service/store | INC-01/06 | Blob mock | download real |
| DEC-06 | A1 | arquitetura feature | toda feature | todos | build/spec | N/A |
| DEC-07 | A1 | Figma referência | componente | INC-04 | revisão visual | N/A |
| D01 | backend | DF-02 | helper/card | INC-01/04 | hora somente | data real |
| D02 | backend | DF-03 | service | INC-01/03 | mocks 150 | suporte real |
| D03 | backend | DF-03 | service/download | INC-01/06 | fixture | geração real |
| D04 | backend | DF-04 | tabela/card | INC-04 | indisponível | correspondência real |
| D05 | backend | DF-06/DEC-03 | consulta/helpers | INC-01/02 | fixtures | data real |
| D06 | backend/Figma | DF-08 | card | INC-04 | RETORNADO | valor real |

## 23. Decisões arquiteturais propostas

Todas as decisões abaixo possuem estado `PROPOSTA - AGUARDANDO APROVAÇÃO`.

### DA-01 - Composição da feature

- Contexto: evolução da página legada.
- Problema: preservar Remessas e integrar consolidados.
- Alternativas: componente direto, subfeature, shell.
- Decisão recomendada: feature dedicada embutida no DscTabGroup.
- Consequências: isolamento maior e uma integração no AppModule.
- Riscos: regressão da página.

### DA-02 - Estrutura

- Contexto: feature pequena/média.
- Problema: evitar subdiretórios artificiais.
- Recomendação: application/query, application/store, domain, presentation somente card.

### DA-03 - Provider da store

- Contexto: ciclo de vida da aba.
- Recomendação: provider local no componente da feature.

### DA-04 - Tecnologia HTTP

- Contexto: HttpClient/fetch.
- Recomendação: HttpClient para os novos endpoints.

### DA-05 - URL

- Contexto: base não confirmada.
- Recomendação: configuração injetável; candidato backendBatchRemessa sem afirmação publicada.

### DA-06 - Contrato provisório

- Recomendação: DTO sem `any`, id dual provisório, datas string, nulos explícitos.

### DA-07 - Controle Matriz

- Recomendação: ocultar/bloquear aba de forma segura e exigir ACC_MATRIZ em toda ação.

### DA-08 - Visibilidade da aba

- Recomendação: A3 decide entre ocultação ou aba visível bloqueada.
- Estado: questão material.

### DA-09 - Estado

- Recomendação: store local com Signals e resultados tipados.

### DA-10 - Concorrência

- Recomendação: switchMap para consulta + identidade para download/seleção.

### DA-11 - Mocks

- Recomendação: mock gateway/source para visual/testes e HttpClientTesting/HttpTestingController para contrato HTTP.

### DA-12 - Download

- Recomendação: observe response, blob, filename seguro, object URL e revogação.

### DA-13 - Fallback filename

- Recomendação: nomeArquivo do registro somente após decisão final aprovada em A3/A4.

### DA-14 - Feedback

- Recomendação: loading/snackbar/modal conforme operação.

### DA-15 - Ciclo de vida da aba

- Recomendação: não cachear dados silenciosamente; definir retorno à aba por store local.

### DA-16 - Incrementos

- Recomendação: seis incrementos independentes, cada um com autorização própria.

## 24. Riscos e dependências

| ID | Risco/dependência | Probabilidade | Impacto | Evidência | Mitigação | Encerramento |
|---|---|---|---|---|---|---|
| R01 | URL/conteúdo publicado dos consolidados não confirmado | Alta | Médio/alto | A2 | configuração injetável sem destino fictício | evidência A6 |
| R02 | serialização/nulabilidade desconhecida | Alta | Alto | backend-contract | DTO defensivo/fixtures | A6 |
| R03 | precisão Long | Média | Alto | contrato Java | validar string segura, não restaurar number | A6 |
| R04 | CORS/Content-Disposition | Alta | Médio/alto | docs | fallback aprovado | A6 |
| R05 | CNAB-150 não suportado | Confirmada limitação | Alto para CA01 | D02/D03 | não declarar suporte | ambiente backend |
| R06 | Tipo Remessa ausente | Confirmada | Médio | D04 | informação indisponível | backend |
| R07 | protótipo local pode ter origem Git não conhecida | Alta | Médio | A2 | confirmar antes de substituir | evidência Git/responsável |
| R08 | fallback permissivo de role legado | Confirmado | Alto | código | não reutilizar | testes |
| R09 | respostas obsoletas | Média | Alto | legado possui padrões | identidade/switchMap | testes |
| R10 | download duplicado | Média | Médio | padrão geral | estado por id | testes |
| R11 | regressão Remessas | Média | Alto | componente legada | testes de caracterização | A5 |
| R12 | mock ativado em produção | Média | Alto | proposta | provider/build guard | A5 |

Bloqueadores efetivos de implementação:

- Nenhum bloqueador estrutural foi identificado para a feature.
- URL efetiva é bloqueadora somente para chamadas HTTP reais; não bloqueia store, UI ou mocks.
- Conteúdo CNAB-150 não é bloqueador do frontend/implementação; é impedimento à aceitação integral.

## 25. Questões para aprovação

### Q1 - Visibilidade da aba

Contexto:

- protocolo exige Matriz.
- protótipo mantém aba visível.

Alternativas:

- ocultar aba sem Matriz;
- exibir aba bloqueada sem dados/ações.

Recomendação:

- ocultar aba sem Matriz.

Impacto:

- altera apresentação para não-Matriz e simplifica acesso.

### Q2 - Mecanismo mock

Contexto:

- HttpClient preferencial.

Alternativas:

- interceptor dev;
- mock source;
- combinação proposta.

Recomendação:

- combinação: mock source para visual/testes e HttpTestingController para serviço.
- interceptor somente se aprovada ativação/isolamento em A4.

Impacto:

- não escolher agora afetaria o incremento do mock.

### Q3 - Proveniência do protótipo

Contexto:

- Git não foi disponível nesta sessão.

Alternativas:

- responsável fornece estado/diff;
- substituir apenas após caracterização local.

Recomendação:

- confirmar antes de substituir.

Impacto:

- protege alterações locais; não bloqueia testes da feature isolada.

Todas as demais definições podem ser fechadas no planejamento sem questionamento material.

## 26. Critérios de conclusão da A3

A3 estará concluída quando:

- arquitetura estiver documentada;
- arquivo estiver persistido;
- requisitos DF/D estejam rastreados;
- incremento e dependências estiverem definidos;
- nenhum arquivo de código tiver sido criado;
- nenhuma decisão estiver registrada como aprovada;
- limitações externas estiverem explícitas;
- A4 não tiver sido iniciada.

## Gate A3

Este documento contém propostas para aprovação. Nenhuma DA foi aprovada nesta etapa.
