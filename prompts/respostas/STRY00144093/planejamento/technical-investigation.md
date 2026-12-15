# A2 — Investigação Técnica Integrada — v0.1

**HU:** STRY00144093 — Tela de consulta e Download de arquivo consolidado CNAB no HUB  
**Estado:** AGUARDANDO APROVAÇÃO  
**Estratégia vigente:** Contract-First  
**Versão da investigação:** v0.1

## 1. Identificação da HU e versão da investigação

Esta investigação foi limitada ao diagnóstico técnico autorizado pela etapa A2 da HU STRY00144093. Não foram alterados código-fonte, configurações, documentos aprovados da A1, contratos, mocks, dependências ou infraestrutura.

Não foram executados build, testes, comandos de cobertura, chamadas HTTP reais ou validações em ambiente do backend.

## 2. Pré-condições verificadas

Todas as pré-condições encontradas são consistentes:

- A1 v0.4 está formalmente aprovada.
- Contract-First é a estratégia vigente.
- DF-01 a DF-08 estão registradas e preservadas nesta investigação.
- D01 a D06 estão registradas no documento de divergências.
- A2 está autorizado apenas para investigação; A3 a A6 continuam pendentes.

Registro efetivo reproduzido de `docs/work-items/STRY00144093/approvals.md`:

| Gate | Versão | Status | Evidência |
|---|---|---|---|
| A1 | v0.4 | APROVADA em 15/12/2026 | Aprovação explícita do responsável pela análise consolidada. Estratégia Contract-First aprovada e vigente. Decisões DF-01 a DF-08 confirmadas. Ressalvas D01 a D06 e pendências externas preservadas. Não representa aprovação de A2 a A6, validação real ou aceitação integral da HU. |
| A2 | — | Pendente | Aguardando autorização explícita para iniciar a etapa. |
| A3 | — | Pendente | — |
| A4 por incremento | — | Pendente | — |
| A5 | — | Pendente | — |
| A6 | — | PENDENTE | Exige A5 aprovada e autorização explícita própria. |

## 3. Resumo executivo

1. A rota efetivamente utilizada para o Relatório de Remessas é `/remessa`, mapeada no `AppRoutingModule` para `RelatorioRemessaComponent`.
2. A implementação real da tela está em `src/app/pages/relatorioremessa/`; existe também `src/app/pages/relatorios-remessa/`, mas ela representa outro componente de resultado de relatório e não é a implementação da rota `/remessa`.
3. A tela já contém SIDSC Tab Group com abas Remessas e Consolidados e um protótipo local de consolidados. Esse protótipo é somente visual/mockado e não é integração HTTP, não possui DTO real, seleção de consolidado nem download binário.
4. O componente legado usa `fetch`, `MatTableDataSource`, `AbortController`, controles manuais de concorrência e múltiplas consultas encadeadas. Ele já possui mecanismos relevantes de invalidação de respostas obsoletas.
5. A matriz é encontrada em `window.sessionStorage.tokenParsed.realm_access.roles`. Existe uma verificação específica de `ACC_MATRIZ` para o card; ela diferencia somente essa role. Porém, outra função usada em controles gerais aceita também `ACC_GESTOR` e possui fallback permissivo em caso de token ausente ou inválido.
6. Não foi localizada configuração HTTP confirmada para os endpoints dos consolidados. O frontend possui URLs base de ambiente por domínio, mas não há evidência de que `backendBatchRemessa` seja o backend responsável pelo novo contrato.
7. Não há interceptors HTTP no código localizado. O projeto combina `HttpClient` com `fetch` conforme o serviço.
8. O download de remessas já usa Blob e `URL.createObjectURL`; falta integrar `Content-Disposition`, filename seguro, tratamento de erro Blob e revogação consistente em partes do fluxo.
9. Os padrões consolidados das features modernas são Signals, stores, gateways/query services, resultados tipados e `AbortController`. O débito possui providers locais; autorizações é root; lote usa shell e providers locais das subfeatures.
10. Os riscos principais são URL base externa não confirmada, serialização/nulabilidade não observada, CORS e `Content-Disposition` não validados, suporte real ao CNAB-150 não demonstrado e possível regressão do componente legado ao inserir consolidados.

## 4. Arquitetura frontend atual

### 4.1. Versões e configuração

- Angular/Core 16.2, Angular CLI 16.2.14 declarado, TypeScript 5.1.3 declarado.
- RxJS 7.8.
- Jest 29.7 e `jest-preset-angular` 14.5.
- SIDSC Components 16.1 declarado.
- Angular Material 16.2.14.
- ng-bootstrap 15.1.2.
- single-spa-angular 9.1.2.
- Webpack customizado com custom-webpack 16.0.1.
- Target ES2022 e TypeScript estrito em `tsconfig.json`.

Evidências:
- `package.json`
- `angular.json`
- `tsconfig.json`
- `tsconfig.app.json`
- `tsconfig.spec.json`
- `jest.config.ts`
- `setup-jest.ts`
- `sonar.properties`

### 4.2. Bootstrap e módulos

O entry point configurado é `src/main.single-spa.ts`. Ele:
- Obtém `host` das props do Single SPA.
- Dispara `@caixa/application` somente para aplicativo do tipo `APP`.
- Armazena `environment.host`.
- Publica props em `singleSpaPropsSubject`.
- Inicializa `AppModule`.
- Exporta `bootstrap`, `mount` e `unmount`.

`AppModule` é um módulo tradicional que declara página legado e features, centralizando grande parte das componentes. `SharedModule` existe, mas não é importado pelo `AppModule` observado. Os componentes SIDSC são importados diretamente pelo `AppModule`, incluindo Tab Group, Table, Datepicker, Alert, Progress Spinner, Snackbar, Button e Input.

`src/main.ts` existe como bootstrap alternativo, mas `angular.json` aponta para `main.single-spa.ts`.

### 4.3. Rotas

`AppRoutingModule` usa `BASE_ROUTES` e um provider dinâmico `ROUTES`. As rotas são prefixadas pelo `host.basehref`, remapeadas por `host.caminho` e podem ser selecionadas por parâmetro `route`.

A rota confirmada da tela é:

- Caminho base: `remessa`
- Componente: `RelatorioRemessaComponent`
- `pathMatch: 'full'`
- Data de breadcrumbs: `parametrosTarifa` (valor existente, não específico da tela).

### 4.4. Compatibilidade e organização

- Organização efetiva: páginas legadas em `pages/`, features modernas em `features/`, integrações em `services/`, recursos compartilhados em `shared/` e adaptadores isolados em `adapters/`.
- Nenhuma indicação de migração para standalone ou mudança de bootstrap.
- NgModules, Angular 16 e templates `*ngIf/*ngFor` são os padrões efetivos.
- A arquitetura por features é consolidada apenas em parte do repositório; não é universal.
- A nomenclatura predominante é portuguesa para domínio da aplicação e inglesa para APIs/framework.

## 5. Investigação da tela Relatório de Remessas

### 5.1. Implementação efetiva

A implementação efetiva da rota é `src/app/pages/relatorioremessa/`:

- Componente principal: `RelatorioRemessaComponent`
- Template: `relatorioremessa.component.html`
- Estilos: `relatorioremessa.component.scss`
- Testes: `relatorioremessa.component.spec.ts`

`src/app/pages/relatorios-remessa/` não é usado pela rota `/remessa`. Ele é um componente distinto, `RelatoriosRemessaComponent`, com serviços `GerenciadorRelatorioRemessaService` e `RelatorioService`. Por isso, não deve ser tratado automaticamente como a implementação principal da tela, apesar de o nome sugerir proximidade.

### 5.2. Fluxo atual

1. `ngOnInit()` inicializa preferências, restaura auto-refresh/edit mode de `sessionStorage` e inicia `loadData()`.
2. `loadData()` chama `loadRemessa()`.
3. `loadRemessa()` formata a data para `yyyy-MM-dd`, monta endpoint `/consulta/remessa/{data}` com convênio opcional e usa `fetch`.
4. Headers efetivamente enviados são `Content-Type: text/plain` e `Accept: */*`.
5. A resposta é transformada em linhas de `MatTableDataSource`.
6. Para lista vazia, limpa seleções e fontes secundárias.
7. Quando há resultado, seleciona automaticamente a primeira remessa e inicia itens, detalhes, ocorrências e situações.
8. Mudança de data limpa seleção, limpa fontes secundárias e cria nova consulta.
9. A seleção de remessa dispara consultas subsequentes encadeadas.

A implementação possui versões de consulta e seleção para impedir respostas antigas de sobrescrever estado atual. `iniciarConsulta()` evita consultas pendentes duplicadas por chave, usa `AbortController` e timeout de 50 segundos. Os testes cobrem respostas fora de ordem, cancelamento em data nova e contexto de convênio.

### 5.3. Serviços e modelos

- A tela usa `environment.backendBatchRemessa`.
- Os dados de remessa são tipados apenas implicitamente como `any` em grande parte do componente.
- Há interfaces locais mínimas para `ResumoConsolidadoRemessa` e `RetornoConsolidado`.
- O protótipo consolidado está embutido no componente como `consolidadoDiarioMock`.
- Não existe gateway, DTO de consolidados ou query store dedicado na tela atual.

### 5.4. Estado atual e acessos

- Estado remessa, item, detalhe, ocorrências e situações usa propriedades/`MatTableDataSource`, não Signals.
- Existe seleção remessa/item.
- Mudança de data limpa o estado e consulta novamente.
- `verificarUsuario()` aceita `ACC_MATRIZ` ou `ACC_GESTOR`, mas em exceção retorna `true`, um fallback permissivo.
- `verificarUsuarioMatrizConsolidado()` exige exclusivamente `ACC_MATRIZ`, com fallback seguro `false`.

### 5.5. Protótipo de consolidados

O template já possui Tab Group, com aba `Remessas` e aba `Consolidados`. O template consolidado contém:
- Lista local sintética.
- Filtro por convênio local.
- Links de download que chamam método mockado.
- Card condicionado por `verificarUsuarioMatrizConsolidado()`.

O protótipo usa situação `DISPONIVEL`, contrária à decisão DF-08, mas não é contrato efetivo. O card usa dados sintéticos locais. O código não representa implementação contract-first.

### 5.6. Alternativas de integração das abas

Alternativa A — evoluir o componente atual:
- Vantagens: menor alteração inicial, preserva aba Remessas e estado atual.
- Riscos: componente já é grande, mistura responsabilidades e pode dificultar concorrência/estado da nova aba.

Alternativa B — compor subcomponente/feature dentro da página:
- Vantagens: isola consulta, seleção, card e download dos consolidados; facilita testes.
- Riscos: exige extração limitada e possíveis alterações no template/roteamento existentes.

Alternativa C — feature independente embutida na página por shell:
- Vantagens: melhor aderência à organização por features e ao padrão Signal Store.
- Riscos: maior impacto estrutural e potencial duplicação de abas/state shell.

O `DscTabGroup` já está efetivamente em uso; não há evidência que exija migração. A arquitetura definitiva fica reservada para A3.

## 6. Componentes visuais reutilizáveis

| Nome | Origem | Arquivo de referência | Uso confirmado | Reutilização |
|---|---|---|---|---|
| `DscTabGroupComponent` / `DscTabComponent` | SIDSC | `src/app/pages/relatorioremessa/relatorioremessa.component.html:19-25` | Abas Remessas/Consolidados | Alta |
| `DscDatepickerComponent` | SIDSC | `app.module.ts`; template da tela | Seleção da data | Alta |
| `DscCheckboxComponent` | SIDSC | template da tela | Interação/automático | Reutilização direta somente quando aplicável |
| `DscButtonComponent` | SIDSC | `app.module.ts`; templates | Atualização, voltar, ações | Alta |
| `DscInputComponent` | SIDSC | template da tela | Convênio/filtro | Alta |
| `MatTableModule` / `mat-table` | Angular Material | tela principal e página de relatório | Tabelas e seleção visual | Alta |
| `MatPaginatorModule` | Angular Material | `RelatoriosRemessaComponent` | Paginação | Verificar necessidade da consulta consolidada |
| `DscProgressSpinnerComponent` / `DscProgressBarComponent` | SIDSC | `AppModule`, `SharedModule` | Carregamento | Verificar API efetivamente usada antes da implementação |
| `DscAlertComponent` | SIDSC | modelos e módulos | Erros/avisos | Reutilizável, mas confirmar template |
| `DscSnackbarService` | SIDSC | `pages/relatorios-remessa`; features modernas | Feedback breve | Alta |
| `NgbModal` + `FeedbackGenericoComponent` | ng-bootstrap/shared | tela e serviços | Erros, confirmação e aguardando | Reutilizável |
| Card HTML | Padrão local | template da tela | Bloco visual de retorno | Reutilizar visual existente apenas após decisão técnica |
| Link `<a>` com object URL | Padrão local | serviços e componentes | Download | Reutilizar `UrlService`/padrão consolidado de exports |

Comparação com Figma:
- A referência confirma abas, filtros, tabela e card Retorno Consolidado.
- Não foi identificado recurso visual exigido além dos elementos da A1.
- Elementos adicionais da imagem não devem ser tratados como requisito funcional.

## 7. Padrões das features de referência

### 7.1. débito-manual-pendente

Confirmados:
- Signal Store injetável com provider local.
- `DebitoManualPendenteGateway` com `DebitoManualPendenteGatewayResult<T>`.
- Separação store/query/domain/presentation.
- `AbortController` e invalidação por identidade do controller.
- Estados loading, erro, lista vazia derivável e paginação.
- Componentes com `OnPush`.
- Specs para store, gateway, helpers e componentes.

O gateway distingue sucesso/erro/abort e comentarios preservam semântica de coleção completa ou parcial.

### 7.2. autorizacoes-agendamentos

Confirmados:
- Store root com Signals.
- Query service por destinos de consulta.
- DTOs e resultados discriminados por `type/domain`.
- Mapper específico de erros.
- `AbortController` interno e cancelamento em troca de destino/destroy.
- Testes de store, query, componente e mapper.

É um padrão consolidado, mas não deve ser copiado integralmente se o caso de consolidado não exigir os mesmos destinos.

### 7.3. lote-agendamentos

Confirmados:
- Shell com coordenação.
- Store principal root.
- Stores/query services locais fornecidos pelo shell.
- Subfeatures para tabela, detalhe de lote e detalhe de agendamento.
- Componentes `OnPush`.
- Contratos de domínio separados.
- Testes unitários por store/query/subfeature.

É uma referência potencial para composição de abas apenas se houver complexidade suficiente.

### 7.4. Classificação dos padrões

- Consolidado: Signals, asReadonly/computed, gateway/query, providers locais conforme ciclo de vida, AbortController e testes junto ao código.
- Específico: semântica parcial/completa do débito e destinos múltiplos de autorizações.
- Potencialmente reutilizável: store de consulta, erro tipado, query/gateway, download centralizado e shell.
- Não copiar automaticamente: providers globais, estrutura DDD rígida, fallback permissivo de permissões e uso indiscriminado de `any`.

## 8. Infraestrutura HTTP

### 8.1. Environments

`environment.ts` define URLs de desenvolvimento e `environment.prod.ts` usa placeholders substituíveis. A URL comprovadamente usada pela tela atual é `environment.backendBatchRemessa`.

URLs existentes incluem backend batch remessa, backend relatórios, convênio, pagamento e outros. Não há evidência de que o backend responsável por `/consulta/consolidado` tenha uma propriedade dedicada.

Não foi localizada URL base aplicável aos consolidados. Isso é uma dependência externa e não permite determinar hostname, porta ou prefixo.

### 8.2. HttpClient, fetch e interceptors

- `HttpClientModule` está registrado.
- Algumas features usam serviços HttpClient/fetch conforme implementação existente.
- A tela efetiva usa `fetch`.
- Não foi localizado `HTTP_INTERCEPTORS` ou classe `HttpInterceptor`.
- Não foi localizado bearer token/header Authorization construído pelo frontend centralmente.

### 8.3. Endpoints estáticos

Confirmados apenas documentalmente:

- `GET /consulta/consolidado/{data}`
- `GET /consulta/consolidado/{id}/download`

Não foi comprovado que estejam publicados no serviço `backendBatchRemessa`, em outro backend ou em uma URL base conhecida.

## 9. Contratos e modelos

Campos conhecidos de `ConsolidadoConsultaDTO`:

- `id`
- `nomeArquivo`
- `tipoArquivo`
- `situacao`
- `dataHoraProcessamento`
- `dataHoraSituacao`
- `convenio`
- `sequencial`

Cuidados confirmados:

- `id` Java `Long` pode exceder inteiro seguro em JavaScript; para não aplicar perda de precisão, o contrato TS precisa ser confirmado. Enquanto não houver evidência de serialização textual, não inventar uma conversão.
- `convenio` Java `Long` e `sequencial` Java `Integer` exigem nulabilidade a validar.
- `situacao`, `dataHoraSituacao` e possivelmente outros campos podem ser nulos.
- `LocalDateTime` e `LocalTime` não têm serialização efetivamente observada nesta etapa.
- O frontend não deve presumir ISO, objeto Jackson ou string já formatada.
- A apresentação deve separar fonte recebida e formatação pt-BR.
- `dataHoraSituacao` será tratado como hora somente se o backend realmente entregar `LocalTime`, conforme DF-02.
- Não existe endpoint separado de detalhe; o card deverá usar o registro selecionado.
- Não usar `tipoArquivo` como Tipo de Remessa.
- Não completar artificialmente data de situação.

O protótipo atual define tipos fictícios locais `'CNAB 750' | 'CNAB 150'` e situação `'DISPONIVEL'`; eles não representam contrato validado e não devem ser considerados evidência da HU.

## 10. Controle de acesso Matriz

Origem confirmada:
- `window.sessionStorage.getItem('tokenParsed')`
- `realm_access.roles`
- papel `ACC_MATRIZ`

Padrão compartilhado existente:
- `src/app/shared/utils/documento/documento.utils.ts:verificarUsuario(permissao)`
- `src/app/services/autorizacao-agendamento/autorizacao-agendamento.service.ts:convenioLoteObrigatorio`
- `src/app/pages/convenio/convenio.component.ts:verificarAlcada`

Comportamento localizado na tela:
- `verificarUsuarioMatrizConsolidado()` exige `ACC_MATRIZ` e não aceita `ACC_ADMIN` nem `ACC_GESTOR`.
- `verificarUsuario()` aceita `ACC_MATRIZ`/`ACC_GESTOR` e possui fallback `true` em exceção. Esse comportamento não é compatível com o card consolidado e não deve ser reutilizado para Matriz.

O backend deve continuar sendo a autorização efetiva. O frontend apenas controla visibilidade. A ausência de role não substitui validação HTTP; respostas 403 devem ser tratadas como erro/feedback.

## 11. Mecanismos de download

Padrões encontrados:

- `UrlService.montarEClicarNoLinkDownload()` cria object URL, cria link, dispara click e revoga.
- `RelatorioService.downloadArquivo()` usa fetch, verifica resposta, cria Blob, object URL e link.
- `ExportacaoArquivoRelatorioRepasseService` usa fetch, verifica 204/status, lê Blob e tenta obter `Content-Disposition`.
- `RelatorioRepasseComponent` usa o blob/nome extraído e revoga object URL.
- A tela Relatório de Remessas transforma não-200 em JSON e Blob em object URL, mas não revoga todos os links nem extrai filename.

O padrão mais próximo para consolidados é o de exportação de relatórios:
- Ler blob.
- Ler `Content-Disposition`.
- Extrair filename com fallback aprovado.
- Criar object URL.
- Usar link.
- Revogar object URL.
- Tratar 403/404/400 e erro Blob sem mostrar stack ou causa.

Content-Disposition via CORS ainda não foi validado.

## 12. Alternativas de simulação

Alternativa A — mock no gateway/query service:
- Compatível com arquitetura de features.
- Permite substituir pelo serviço HTTP sem afetar UI/store.
- Facilidade alta de ativação explícita em ambiente de desenvolvimento/testes.
- Risco médio se não houver configuração central forte.
- Pode simular erros e Blobs.
- Não exige novas dependências.

Alternativa B — mock do `HttpClient`:
- Compatível apenas se a integração futura usar `HttpClient`.
- `HttpTestingController` já não é usado no projeto localizado.
- Facilita testes HTTP unitários e substituição no TestBed.
- Não substitui fallback em runtime nem download de conteúdo binário sem configuração adicional.
- Não exige novas dependências.

Alternativa C — mock direto de `fetch`:
- Compatível com a implementação atual da tela.
- Pode simular JSON, status, Blob e headers.
- É teste específico do serviço; não valida automaticamente `HttpClient`.
- Risco de mocks espalhados.
- Não exige novas dependências.

Alternativa D — backend mock/MockServer:
- Simularia rede e headers/CORS mais realisticamente.
- Exigiria configuração externa/dependência não autorizada nesta etapa.
- Risco maior de ativação em produção e necessidade de remoção.

Nenhuma estratégia está escolhida definitivamente. Cenários de mock devem distinguir 750 confirmado e 150 hipotético. Nenhum mock pode ser fallback após HTTP real.

## 13. Gestão de estado e concorrência

Padrões encontrados:

- Estados inicial/vazio/loading/erro são implementados como Signals em features modernas.
- Na tela legado, estados são propriedades e `MatTableDataSource`.
- O componente atual mantém identidade de consulta/seleção e cancela abortadores.
- `alterarDataFiltro()` limpa seleção e listas secundárias antes da nova consulta.
- Consultas obsoletas são protegidas por versões e tokens de consulta.
- `DebitoManualPendenteStore` cancela controlador anterior e verifica identidade antes de atualizar estado.
- `AutorizacoesAgendamentosStore` cancela consulta em troca de destino e destrói controlador em `destruir()`.
- O lote usa providers locais por shell/subfeatures.

Riscos:
- O componente legado usa variáveis `any`, dificultando regressão tipada.
- Consultas posteriores podem repopular seleção/estado se não houver cancelamento por cada operação.
- O card não deve manter dados da seleção anterior após nova consulta.
- Alteração só da data não limpa resultados anteriores, mas ao executar nova consulta a seleção deve ser limpa conforme DF-06.

DF-05 e DF-06 estão diretamente relacionados à necessidade de estado explícito de vazio, seleção limpa e invalidação de respostas antigas.

## 14. Infraestrutura de testes

- Jest 29 com `jest-preset-angular`.
- `setupZoneTestEnv()` em `setup-jest.ts`.
- Thresholds globais: branches 50%, functions 70%, lines 40%, statements 40%.
- Cobertura mínima por arquivo exigida pela HU: 80%, não comprovada apenas pelos thresholds globais.
- Sonar importa `reports/sonarqubeTestReport.xml` e `coverage/lcov.info`.
- Especificações estão junto às unidades.
- TestBed é usado para componentes/DI.
- Stores/query/gateways possuem specs diretos.
- Há factories em `src/test-helpers/`.

Testes existentes relevantes:
- `pages/relatorioremessa/relatorioremessa.component.spec.ts`
- `pages/relatorios-remessa/relatorios-remessa.component.spec.ts`
- `services/relatorio/relatorio.service.spec.ts`
- `services/url/url.service.spec.ts`
- Features `debito-manual-pendente`, `autorizacoes-agendamentos` e `lote-agendamentos` têm suítes específicas.

Comandos confirmados:
- `npm test -- --runTestsByPath <spec>`
- `npm test`
- `npm run test:coverage`
- `npm run ng -- build`
- `npm run build:single-spa:siacc-pixautomatico-frontend`

Nenhum teste/build foi executado nesta etapa.

## 15. Mapeamento de arquivos e impactos

| Caminho existente | Responsabilidade atual | Relação com HU | Evidência | Reutilização | Necessidade futura provável | Risco de regressão | Teste relacionado |
|---|---|---|---|---|---|---|---|
| `src/app/app-routing.module.ts` | Rotas dinâmicas do host | Contém `/remessa` | `BASE_ROUTES`, componente efetivo | Preservar padrão | Possível ajuste somente se rota adicional for aprovada | Alto em roteamento | Specs indiretos do módulo |
| `src/app/app.module.ts` | Declarações e imports centralizados | Declara página | RelatorioRemessaComponent, SIDSC Tab Group | Reutilizar imports existentes | Registrar subcomponente/feature se aprovada | Alto em template/dependency | Jest não localizado diretamente |
| `src/main.single-spa.ts` | Bootstrap Single SPA | Continuidade da tela | Lifecycles e props host | Não alterar | Nenhuma provável | Alto | Nenhum específico confirmado |
| `src/app/pages/relatorioremessa/` | Tela efetiva de Remessas | Principal | `RelatorioRemessaComponent` | Abas, tabelas, downloads | Evolução ou extração | Alto | `relatorioremessa.component.spec.ts` |
| `src/app/pages/relatorios-remessa/` | Página alternativa de relatório | Não é rota principal | Serviço/gerenciador e MatTable | Padrões de filtro/resultado | Avaliar reutilização | Médio | `relatorios-remessa.component.spec.ts` |
| `src/app/services/gerenciador-relatorio-remessa/` | BehaviorSubjects do relatório alternativo | Contexto do relatório de remessa | Dados de tabela/header/query | Possível padrão, não contrato consolidado | Não presumir reutilização | Médio | Spec do serviço |
| `src/app/services/relatorio/relatorio.service.ts` | Fetch/download/exportação | Remessas e relatórios | Blob, download, endpoints | Alto para download | Ajustar/adicionar consolidados | Alto | `relatorio.service.spec.ts` |
| `src/app/services/url/url.service.ts` | Query params/object URL | Download compartilhado | Blob/link/revoke | Alto | Preferir reutilização segura | Médio | `url.service.spec.ts` |
| `src/app/services/exportacao-arquivo-relatorio-repasse/` | Exportação com filename/header | Padrão de download | Lê `Content-Disposition` | Alto | Reutilizar extração | Médio | Spec do service |
| `src/app/pages/relatoriorepasse/relatoriorepasse.component.ts` | UI de exportação | Padrão de feedback/loading | Object URL/Snackbar | Médio/alto | Reutilizar padrão de feedback | Médio | Spec da página |
| `src/app/shared/utils/documento/documento.utils.ts` | Verifica permissão por role | Matriz | `ACC_MATRIZ` | Alto | Usar helper seguro | Médio | Spec do util |
| `src/app/shared/constants/permissao.constants.ts` | Constante `ACC_MATRIZ` | Matriz | Constante reutilizável | Alto | Reutilizar | Baixo | Não localizado específico |
| `src/app/features/debito-manual-pendente/` | Feature com store/gateway/concorrência | Referência arquitetural | Signals, AbortController | Alto | Padrões de store/gateway | Médio | Specs completos |
| `src/app/features/autorizacoes-agendamentos/` | Feature com resultados discriminados | Referência arquitetural | Query/store/error mapper | Alto | Padrões de contrato/erro | Médio | Specs completos |
| `src/app/features/lote-agendamentos/` | Shell/subfeatures | Referência arquitetural | Providers locais, OnPush | Médio/alto | Só se composição exigir | Médio | Specs completos |
| `src/environments/environment.ts` | URLs de desenvolvimento | Base HTTP | backendBatchRemessa | Condicional | Configuração específica pode ser necessária | Alto | Nenhum específico |
| `src/environments/environment.prod.ts` | Placeholders de produção | Base HTTP | Placeholders | Condicional | Não inventar URL | Alto | Nenhum específico |
| `src/app/shared/shared.module.ts` | Componentes compartilhados | Tabs, tabelas, UI | Importa/exporta SIDSC | Alto | Não presumir importado pelo root | Médio | Testes indiretos |

Arquivos cuja criação poderá ser avaliada em A3 não foram criados nesta etapa.

## 16. Divergências e dependências externas

### 16.1. Relação D01-D06

- D01: `dataHoraSituacao` como LocalTime preserva DF-02. É contornável no frontend, mas a apresentação integral não pode ser corrigida sem backend.
- D02/D03: CNAB-150 não demonstrado; DF-03 permite preparar 750/150, mas não declara suporte real.
- D04: Tipo de Remessa não pode ser derivado de `tipoArquivo`; DF-04 exige indicação de informação indisponível.
- D05: data de movimento/processamento depende de validação futura; não resolver no Angular.
- D06: usar o valor efetivo `RETORNADO`, não equivalência visual `DISPONÍVEL`.

### 16.2. Classificação

Bloqueadores de desenvolvimento:
- URL base dos consolidados não confirmada para implementação que efetivamente apontará ao serviço correto.
- Serialização/nulabilidade das datas não validada.
- CORS/header de `Content-Disposition` não validado.

Restrições contornáveis:
- D01/D04 podem ser representadas segundo DF-02/DF-04.
- D06 já é decisão funcional fechada.
- D02/D03 permitem preparação técnica sem declarar aceite.

Dependências externas:
- Backend publicado e ambiente autorizado.
- Definição da geração efetiva CNAB-150.
- Correspondência semântica Tipo de Remessa.
- Confirmação da URL base e serialização.

Riscos de regressão:
- Grande componente legado.
- Mudança de visibilidade por perfil.
- Respostas assíncronas obsoletas.
- Download com object URLs/nome do arquivo.
- Adição de abas sem preservar Remessas.

Decisões reservadas para A3:
- Arquitetura final da página/feature.
- Seleção de gateway/store/provider.
- Estratégia definitiva de mock.
- Representação tipada de datas/nulabilidade após evidência.

Pendências reservadas para A6:
- Integração real, autenticação, status, headers, blob, serialização e conteúdo real.

## 17. Riscos de regressão

1. Alterar o componente legado pode interromper consulta de Remessas, seleção encadeada, auto-refresh ou downloads existentes.
2. Adotar fallback permissivo de role pode expor visualmente conteúdo além de Matriz.
3. Resposta tardia de remessas pode substituir dados consolidados ou limpar seleção se tokens não forem isolados.
4. A inclusão de mock no componente atual pode parecer integração real se não estiver explicitamente separada.
5. Uso incorreto de `tipoArquivo` pode criar falsa correspondência de Tipo de Remessa.
6. Completar `dataHoraSituacao` com data atual, selecionada ou processamento viola DF-02.
7. Revogação prematura ou ausência de revogação de object URL pode afetar download/recursos.
8. Extração de filename sem validar CORS pode deixar filename indisponível.
9. Estado vazio ou erro pode substituir resultados anteriores indevidamente.

## 18. Evidências técnicas

As principais referências verificadas são:

- `src/app/app-routing.module.ts:65-113` — route `/remessa` e construção dinâmica.
- `src/app/app.module.ts:~200-290` — declarações/imports SIDSC.
- `src/main.single-spa.ts:1-36` — bootstrap e host.
- `src/app/pages/relatorioremessa/relatorioremessa.component.ts:84-125` — protótipo consolidado local.
- `src/app/pages/relatorioremessa/relatorioremessa.component.ts:189-197` — mudança de data/limpeza.
- `src/app/pages/relatorioremessa/relatorioremessa.component.ts:260-358` — consulta Remessas, concorrência e timeout.
- `src/app/pages/relatorioremessa/relatorioremessa.component.ts:917-986` — downloads existentes.
- `src/app/pages/relatorioremessa/relatorioremessa.component.ts:1116-1144` — permissões Matriz.
- `src/app/pages/relatorioremessa/relatorioremessa.component.html:19-116` — abas e protótipo consolidados.
- `src/app/services/relatorio/relatorio.service.ts:365-390` — Blob/object URL.
- `src/app/services/exportacao-arquivo-relatorio-repasse/exportacao-arquivo-relatorio-repasse.service.ts:29-54` — status, Blob e filename.
- `src/app/services/url/url.service.ts:51-62` — helper de object URL.
- `src/app/shared/utils/documento/documento.utils.ts:15-23` — helper de roles.
- `src/app/features/debito-manual-pendente/application/store/debito-manual-pendente.store.ts:1-145` — Signals, loading, erro e AbortController.
- `src/app/features/autorizacoes-agendamentos/application/store/autorizacoes-agendamentos.store.ts:1-145` — estado e cancelamento.
- `src/app/features/lote-agendamentos/lote-agendamentos-shell.component.ts:1-48` — shell e providers locais.
- `src/environments/environment.ts:1-34` — URLs existentes.
- `src/environments/environment.prod.ts:1-16` — placeholders de produção.
- `docs/work-items/STRY00144093/backend-contract.md` — contrato estático.
- `docs/work-items/STRY00144093/backend-divergences.md` — divergências D01-D06.

Classificação das evidências:
- Confirmada no código: rotas, componentes, role, downloads, concorrência, mocks locais.
- Confirmada na documentação: estratégia, DF, contrato estático e divergências.
- Inferência técnica: URL aplicável aos consolidados, serialização, CORS e necessidade de mapeamento.
- Não localizada: interceptor, endpoint base dos consolidados, implementação HTTP consolidada.
- Dependente de validação futura: backend real, CNAB-150, headers CORS e serialização.

## 19. Questões pendentes

Nenhuma decisão funcional resolvida na A1 precisa ser reapresentada.

Questões técnicas externas ou arquiteturais que ainda exigem decisão/validação:

1. Qual URL base/serviço público hospedará os dois endpoints consolidados?
2. Como `LocalDateTime` e `LocalTime` serão serializados no JSON real?
3. Quais campos são efetivamente anuláveis?
4. `id` será recebido como número ou string para evitar risco de precisão de `Long`?
5. `Content-Disposition` será exposto por CORS?
6. Qual fallback aprovado deve ser usado se o filename estiver ausente?
7. Como serão representados 403/404/400/500 na UI existente?
8. Qual nível de decomposição da tela é aprovado em A3 sem ampliar o escopo?
9. Qual mecanismo explícito de mock será escolhido em A3/A4, sem fallback de produção?

## 20. Recomendações para A3

1. Preservar `RelatorioRemessaComponent` e o fluxo atual da aba Remessas.
2. Substituir o protótipo local por uma integração explícita somente em incremento autorizado.
3. Não usar o nome `tipoArquivo` para Tipo de Remessa.
4. Representar `dataHoraSituacao` como somente hora recebida até haver evidência do backend.
5. Preparar CNAB-750 e CNAB-150 no mesmo endpoint por `id`, sem declarar suporte real ao 150.
6. Usar `ACC_MATRIZ` exclusivamente para o card consolidado e manter a autorização backend.
7. Preferir separação por feature/subfeature apenas na medida necessária.
8. Projetar store/query/gateway com estado inicial, loading, vazio, erro, seleção, cancelamento e downloads.
9. Reutilizar `UrlService`/padrão de exportação para Blob, filename e object URL.
10. Planejar mock isolado por gateway/provider ou fonte HTTP explícita, impossível de ativar em produção.
11. Preparar testes de concorrência, 400/403/404/500, lista vazia, nulos, 750/150 sintéticos e download Blob.
12. Não alterar URL, backend ou contrato nesta etapa; URL base deve ser definida por evidência/configuração aprovada.

## Gate A2

Esta investigação está concluída como diagnóstico técnico. Ela não aprova a própria A2, não inicia A3 e não implementa qualquer alteração.
