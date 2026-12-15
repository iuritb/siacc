# STRY00144093 — A3: Planejamento Arquitetural e Técnico — v0.1

Autorizo explicitamente o início da etapa A3 — Planejamento Arquitetural e Técnico da HU STRY00144093 — Tela de consulta e Download de arquivo consolidado CNAB no HUB.

A1 v0.4 e A2 v0.2 estão formalmente aprovadas.

A estratégia Contract-First permanece aprovada e vigente.

Esta autorização contempla exclusivamente planejamento, investigação complementar pontual e produção da documentação técnica da A3.

Não representa autorização de implementação.

## 1. Carregamento do contexto

Utilize o SIACC Copilot Development Kit v1.1.1.

Atue como feature-architect.

Carregue as instructions aplicáveis e utilize as skills:

- feature-design
- api-integration
- backend-contract-analysis
- figma-to-feature

Informe quais skills foram efetivamente invocadas.

Caso alguma skill não possa ser invocada, leia diretamente seu SKILL.md e registre essa limitação.

Leia os documentos de contexto e templates pertinentes, especialmente:

- .github/copilot-instructions.md
- docs/context/architecture.md
- docs/context/development-workflow.md
- docs/context/feature-development-workflow.md
- docs/context/backend-integration.md
- docs/templates/feature-technical-design.md
- docs/templates/acceptance-checklist.md
- docs/templates/api-contract.md

Leia integralmente os documentos da HU em docs/work-items/STRY00144093/:

- START-v1.1.md
- user-story.md
- consolidado-dependencia.md
- requirements-analysis-v0.4.md
- approvals.md
- scope-contract-first.md
- technical-investigation.md
- backend-contract.md
- backend-investigation.md
- backend-divergences.md
- mock-scenarios.md
- integration-test-plan.md
- figma-reference.png

Consulte os documentos históricos da A1 quando necessário, sem substituir as decisões aprovadas na versão vigente.

## 2. Verificação das pré-condições

Antes de iniciar o planejamento, confirme:

- A1 v0.4 APROVADA.
- A2 v0.2 APROVADA.
- Contract-First como estratégia vigente.
- DF-01 a DF-08 preservadas.
- D01 a D06 rastreáveis.
- A3 ainda não aprovada.
- A4, A5 e A6 pendentes.

Considere o registro consolidado ao final de technical-investigation.md, incluindo CD-01 a CD-03, como orientação vigente da investigação.

Caso encontre contradição material que impeça o planejamento, apresente a inconsistência antes de prosseguir.

Não reabra decisões funcionais já aprovadas.

## 3. Objetivo do planejamento

Produzir um plano arquitetural e técnico suficientemente detalhado para que a implementação possa ser executada em incrementos independentes, revisáveis e testáveis.

A funcionalidade deverá nascer integrada ao contrato HTTP conhecido, mesmo que o backend ainda não esteja disponível para execução.

A arquitetura deverá permitir substituir a simulação pelo backend real mediante configuração autorizada, sem reescrever componentes, stores ou regras de apresentação.

O planejamento deve preservar:

- Angular 16.
- TypeScript estrito.
- RxJS 7.8.
- SIDSC Components.
- Angular Material existente.
- NgModules.
- Single SPA.
- Jest.
- Arquitetura orientada a features.
- Padrões consolidados do repositório.

Não introduza novas dependências, frameworks ou migrações arquiteturais.

## 4. Requisitos e decisões obrigatórias

Preserve integralmente os requisitos aprovados na A1 v0.4.

Considere especialmente:

- A funcionalidade ficará junto ao Relatório de Remessas existente.
- Utilizar as abas Remessas e Consolidados.
- Data inicial correspondente ao dia atual.
- Consulta referente à data selecionada.
- Não presumir consulta automática inicial.
- Tabela de consolidados do dia consultado.
- Download na coluna Arquivo.
- Card denominado Retorno Consolidado.
- Card exibido somente após seleção de um consolidado.
- Card alimentado pelo registro selecionado.
- Controle de acesso Matriz.
- Arquitetura orientada a features.

Preserve as decisões DF-01 a DF-08:

DF-01 — Contract-First, com implementação HTTP e simulação explícita isolada.

DF-02 — Exibir somente a hora de situação recebida enquanto o backend não fornecer a data correspondente.

DF-03 — Preparar CNAB-750 e CNAB-150 sem bloqueio artificial por formato e sem afirmar suporte real ao CNAB-150.

DF-04 — Manter a coluna Tipo de Remessa com indicador de informação indisponível.

DF-05 — Consulta vazia deve apresentar estado vazio na tabela e card oculto.

DF-06 — Limpar a seleção ao iniciar uma nova consulta.

DF-07 — Reutilizar o padrão existente de feedback de download, conforme investigação técnica.

DF-08 — Apresentar a situação efetivamente retornada pela API, sem equivalências artificiais.

Não transformar elementos adicionais do Figma em requisitos automaticamente.

## 5. Avaliação arquitetural

Avalie prioritariamente a seguinte arquitetura candidata:

- Preservar RelatorioRemessaComponent.
- Preservar a rota remessa.
- Preservar o DscTabGroup existente.
- Preservar integralmente a aba Remessas.
- Incorporar uma feature dedicada à aba Consolidados.
- Utilizar componentes OnPush.
- Utilizar Signal Store com escopo local à feature, quando tecnicamente adequado.
- Utilizar query/gateway com resultados tipados.
- Isolar o serviço HTTP da apresentação.
- Separar os mecanismos de simulação da implementação produtiva.

Avalie o nome candidato:

src/app/features/retorno-consolidado/

Considere a organização:

- application/
- domain/
- presentation/

Crie outras subdivisões apenas quando houver responsabilidade concreta que as justifique.

Não proponha diretórios vazios ou camadas artificiais.

Compare a arquitetura candidata com as alternativas identificadas na A2.

Para cada alternativa, avalie:

- Aderência ao projeto.
- Acoplamento.
- Complexidade.
- Testabilidade.
- Risco de regressão.
- Gestão do ciclo de vida.
- Integração com Single SPA.
- Custo de manutenção.
- Facilidade de integração com o backend real.

Apresente uma recomendação fundamentada.

Caso recomende uma alternativa diferente da candidata, explique objetivamente o motivo.

## 6. Estrutura de diretórios e arquivos

Apresente a árvore completa de arquivos proposta para a feature.

Para cada arquivo, informe:

- Caminho.
- Responsabilidade.
- Principais classes, interfaces ou funções.
- Dependências diretas.
- Escopo de injeção, quando aplicável.
- Arquivo de testes correspondente.
- Incremento previsto para sua criação.

Diferencie:

- Arquivos novos.
- Arquivos existentes a modificar.
- Arquivos existentes a reutilizar sem alteração.
- Arquivos que deverão permanecer intactos.

Não crie os arquivos de código nesta etapa.

Evite decomposição excessiva.

A quantidade de componentes, stores, gateways e serviços deve ser proporcional à complexidade efetiva da funcionalidade.

## 7. Integração com a página legada

Defina como a feature será incorporada a:

src/app/pages/relatorioremessa/

Considere os arquivos:

- relatorioremessa.component.ts
- relatorioremessa.component.html
- relatorioremessa.component.scss
- relatorioremessa.component.spec.ts
- app.module.ts

Identifique os pontos exatos de integração previstos.

Planeje a substituição controlada do protótipo existente, incluindo:

- ResumoConsolidadoRemessa.
- RetornoConsolidado.
- consolidadoDiarioMock.
- filtroConvenioConsolidado.
- listaConsolidadosFiltrada.
- filtrarConsolidadoPorConvenio().
- baixarConsolidadoMock().
- conteudoConsolidados.
- Card estático.
- Links de download sintéticos.

Diferencie elementos exclusivos do protótipo e elementos compartilhados com Remessas.

Avalie especialmente:

- dataFiltro.
- convenio.
- DscTabGroup.
- showMessageDialog().
- Verificação de perfil Matriz.
- Auto-refresh.
- Seleções e consultas encadeadas de Remessas.

Não presuma que a nova feature deva compartilhar o estado da aba Remessas.

Justifique se a data deve ser independente ou compartilhada e quais seriam os impactos de cada alternativa.

Não altere o comportamento legado para acomodar a nova feature sem justificativa e aprovação.

Não proponha nova rota, novo tabgroup ou shell adicional sem necessidade comprovada.

### 7.1. Proveniência do protótipo

Caso ferramentas Git de leitura estejam disponíveis, verifique:

- Estado atual do workspace.
- Existência de alterações locais.
- Se o protótipo está versionado.
- Diferenças relevantes entre o código atual e HEAD.

Não descarte alterações locais.

Caso não seja possível determinar a origem do protótipo, registre a limitação.

Inclua como pré-condição obrigatória do incremento que substituirá o protótipo a confirmação de sua origem e a preservação do trabalho existente.

## 8. Planejamento da apresentação

Defina a composição visual da aba Consolidados.

Considere:

- Área de consulta.
- Seletor de data.
- Botão de consulta.
- Tabela de consolidados.
- Coluna Arquivo com ação de download.
- Card Retorno Consolidado.
- Indicadores de carregamento.
- Estado vazio.
- Estado de erro.
- Feedback de download.
- Indicadores de informação indisponível.

Utilize os componentes SIDSC e Angular Material identificados na A2.

Para cada elemento visual, informe:

- Componente recomendado.
- Referência de utilização no repositório.
- Dados recebidos.
- Eventos emitidos.
- Estado associado.
- Comportamento esperado.
- Critério de teste.

Preserve a identidade visual da aplicação e utilize o Figma como referência, não como fonte de novos requisitos.

Apresente um wireframe textual ou diagrama da composição visual.

Não produza HTML ou CSS definitivo nesta etapa.

### 8.1. Tabela de consolidados

Planeje as colunas aprovadas:

- Tipo de Remessa.
- Arquivo.
- Convênio.
- Sequencial.
- Data/hora situação.

Defina:

- Origem de cada informação.
- Formatação.
- Tratamento de valores nulos.
- Indicador de informação indisponível.
- Comportamento de seleção.
- Destaque da linha selecionada.
- Ação de download.
- Acessibilidade por teclado.
- Separação entre clique de seleção e clique de download.

Não invente o campo Tipo de Remessa.

Não derive Tipo de Remessa de tipoArquivo.

Não adicione paginação, ordenação ou filtros adicionais como requisitos obrigatórios sem evidência.

Caso considere algum desses recursos tecnicamente desejável, apresente como proposta separada.

### 8.2. Card Retorno Consolidado

Planeje os campos:

- Nome.
- Tipo.
- Situação.
- Data do processamento.
- Hora do processamento.

O card deve utilizar exclusivamente os dados do registro selecionado.

Não crie endpoint de detalhe.

Não mantenha card estático com dois arquivos fictícios.

Não transforme o nome do arquivo no card em ação obrigatória de download.

A ação de download permanece na coluna Arquivo da tabela.

## 9. Controle de acesso

Planeje o controle de acesso da funcionalidade completa.

Considere a role:

ACC_MATRIZ

Avalie a reutilização segura de:

- verificarUsuarioMatrizConsolidado().
- Helper compartilhado de permissões.
- Constante ACC_MATRIZ existente.

Não utilize o fallback permissivo de verificarUsuario().

Não considere ACC_ADMIN ou ACC_GESTOR equivalentes a ACC_MATRIZ.

Avalie prioritariamente a ocultação da aba Consolidados para usuários sem ACC_MATRIZ.

Compare essa abordagem com a possibilidade de exibir a aba sem acesso às operações ou aos dados.

Apresente uma recomendação e seus impactos.

Independentemente da alternativa visual escolhida:

- Não iniciar consultas sem autorização Matriz.
- Não permitir download sem autorização Matriz.
- Não apresentar dados consolidados a usuários não autorizados.
- Tratar token ausente, inválido ou sem roles de forma segura.
- Tratar HTTP 403.
- Não registrar tokens ou dados sensíveis em logs.
- Preservar a autorização efetiva do backend.

Defina onde a verificação deverá ocorrer e como evitar duplicação desnecessária.

Avalie o comportamento em mudança de contexto de usuário e ciclo de vida Single SPA.

A decisão visual definitiva será submetida à aprovação da A3.

## 10. Contratos TypeScript

Planeje os contratos TypeScript a partir do DTO backend documentado:

ConsolidadoConsultaDTO:

- id: Long
- nomeArquivo: String
- tipoArquivo: String
- situacao: String
- dataHoraProcessamento: LocalDateTime
- dataHoraSituacao: LocalTime
- convenio: Long
- sequencial: Integer

Diferencie:

- DTO de transporte.
- Modelo de domínio, quando necessário.
- Modelo de apresentação, quando necessário.
- Resultados discriminados de consulta.
- Resultados discriminados de download.
- Erros técnicos e funcionais.

Apresente as assinaturas e tipos propostos como parte do documento de planejamento.

Não implemente arquivos TypeScript.

Considere:

- Serialização real ainda não observada.
- Nulabilidade conhecida e desconhecida.
- Limite de precisão de JavaScript para Long.
- Tratamento de identificadores inválidos ou inseguros.
- Ausência de evidência de serialização textual dos identificadores.
- Formatação pt-BR.
- Separação entre valores recebidos e valores exibidos.
- Compatibilidade futura com correções backend.

Caso proponha um contrato provisório, identifique claramente:

- Hipótese adotada.
- Evidência disponível.
- Risco.
- Comportamento defensivo.
- Testes necessários.
- Ajuste previsto após A6.

Não invente campos.

Não invente formatos de serialização como fatos confirmados.

Não utilize any para contornar incertezas de contrato.

Não converta identificadores numéricos já imprecisos em strings alegando recuperação de precisão.

## 11. Integração HTTP

Planeje a implementação dos endpoints conhecidos:

GET /consulta/consolidado/{data}

GET /consulta/consolidado/{id}/download

### 11.1. Consulta

Considere:

- Data no formato yyyy-MM-dd.
- Lista JSON.
- Resposta vazia.
- Ausência de paginação documentada.
- Ausência de endpoint de detalhes.
- HTTP 400, 403 e falhas inesperadas.
- Cancelamento.
- Respostas obsoletas.
- Validação defensiva do contrato.

Não adicione query parameters não documentados.

Não utilize UTC de maneira que altere inadvertidamente o dia selecionado.

### 11.2. URL base

Avalie prioritariamente:

environment.backendBatchRemessa

Considere a evidência da A2 sobre:

- Serviço utilizado pela tela existente.
- Nome do projeto backend.
- Host de desenvolvimento.
- Placeholder __SIACC_BATCH_REMESSA_URL__.

A correspondência é provável, mas não foi validada em runtime para os novos endpoints.

Planeje uma configuração substituível ou injetável, evitando duplicação desnecessária.

Não invente URL.

Não altere environments nesta etapa.

Não declare os endpoints publicados.

### 11.3. Escolha da tecnologia HTTP

Compare HttpClient e fetch.

Avalie:

- Compatibilidade com o projeto.
- Integração com autenticação existente.
- Propagação de credenciais pelo HUB.
- Single SPA.
- Cancelamento.
- RxJS.
- Download Blob.
- Leitura de headers.
- Tratamento de erros.
- Testabilidade.
- Simulação durante o desenvolvimento.

Considere HttpClient como alternativa preferencial, desde que não comprometa a autenticação e os padrões efetivos do projeto.

Não presuma que exista interceptor de autenticação.

Não invente headers, bearer tokens ou configurações de credenciais.

Investigue pontualmente o mecanismo de autenticação existente quando necessário.

Se não for possível confirmá-lo, registre a dependência externa e proponha uma abordagem provisória explícita.

Não migre serviços legados de fetch para HttpClient.

## 12. Planejamento do download

Planeje o fluxo completo:

1. Usuário aciona a coluna Arquivo.
2. Verificação de autorização.
3. Validação do identificador.
4. Solicitação HTTP.
5. Recebimento de Blob e headers.
6. Determinação segura do nome do arquivo.
7. Criação de object URL.
8. Disparo do download pelo navegador.
9. Liberação dos recursos.
10. Feedback apropriado.

Avalie a reutilização de:

- UrlService.
- RelatorioService.
- ExportacaoArquivoRelatorioRepasseService.
- Padrões de feedback existentes.
- DscSnackbarService.
- FeedbackGenericoComponent.

Defina:

- responseType blob.
- Necessidade de observar a resposta HTTP completa.
- Extração segura de Content-Disposition.
- Tratamento de filename e filename*, quando aplicável.
- Tratamento de nome inválido.
- Fallback quando o header estiver indisponível.
- Revogação de object URL.
- Tratamento de resposta vazia ou inesperada.
- Tratamento de erro recebido como Blob.
- Feedback de carregamento.
- Prevenção de downloads duplicados involuntários.
- Comportamento em troca de aba ou destruição da feature.

Avalie nomeArquivo do DTO como candidato a fallback de filename, sem considerar essa decisão previamente aprovada.

Não declare que CORS expõe Content-Disposition.

Não apresente o disparo do download como comprovação de que o arquivo foi salvo pelo usuário.

Não gere conteúdo CNAB artificial para simular um download real bem-sucedido.

Nos testes e mocks, utilize conteúdo sintético claramente identificado como fixture, sem dados bancários ou pessoais reais.

Prepare ambos os formatos pelo mesmo endpoint de download por id.

Não introduza bloqueio artificial para CNAB-150.

Preserve D02 e D03 como limitações reais do backend.

## 13. Gestão de estado

Planeje a store da feature utilizando Signals, conforme os padrões consolidados do repositório.

Avalie provider local à feature.

Defina:

- Estado privado.
- Signals públicos somente leitura.
- Computed signals.
- Operações públicas.
- Dependências.
- Ciclo de vida.
- Inicialização.
- Destruição.
- Cancelamento.
- Tratamento de erros.

Considere os seguintes estados conceituais:

- Data selecionada.
- Data efetivamente consultada.
- Estado inicial.
- Consulta em andamento.
- Lista carregada.
- Lista vazia.
- Erro de consulta.
- Registro selecionado.
- Visibilidade do card.
- Estado de download.
- Controle de autorização.

Não crie propriedades redundantes quando um computed puder derivar a informação.

Não mantenha cópias divergentes do registro selecionado sem justificativa.

Defina a relação entre seleção e identidade do registro.

Apresente uma tabela de transições de estado para:

- Inicialização.
- Alteração de data.
- Início de consulta.
- Consulta bem-sucedida.
- Consulta vazia.
- Falha de consulta.
- Seleção de linha.
- Nova consulta.
- Download iniciado.
- Download concluído.
- Download com falha.
- Perda de autorização.
- Destruição da feature.

Preserve DF-05 e DF-06.

Não transforme a alteração isolada da data em consulta automática sem aprovação.

Caso os resultados anteriores permaneçam visíveis após mudança de data, planeje como identificar claramente a data efetivamente consultada.

## 14. Concorrência e ciclo de vida

Defina como impedir:

- Respostas antigas sobrescrevendo resultados atuais.
- Erros antigos sobrescrevendo estados atuais.
- Finalização antiga alterando loading de consulta mais recente.
- Seleção pertencente a uma lista anterior.
- Card exibindo dados obsoletos.
- Requisições duplicadas involuntárias.
- Atualização de estado após destruição.
- Vazamento de subscriptions.
- Vazamento de object URLs.

Considere os padrões encontrados em:

- debito-manual-pendente.
- autorizacoes-agendamentos.
- lote-agendamentos.

Escolha mecanismos compatíveis com a tecnologia HTTP recomendada.

Avalie RxJS, unsubscribe, switchMap, identidade de operação ou AbortController conforme aplicável.

Não combine mecanismos redundantes sem necessidade.

Investigue o ciclo de vida efetivo do DscTabGroup, especialmente se a troca de aba destrói ou mantém os componentes.

Defina o comportamento esperado ao sair e retornar à aba Consolidados.

Caso o comportamento não esteja definido funcionalmente, apresente uma proposta para aprovação.

## 15. Estratégia Contract-First e mocks

A implementação deverá nascer com a camada HTTP correspondente aos contratos reais conhecidos.

Avalie prioritariamente a combinação:

- Interceptor HTTP exclusivo de desenvolvimento para execução visual.
- HttpTestingController para testes do serviço HTTP.
- Mocks de dependências para testes de stores, gateways e componentes.

Essa combinação é uma proposta, não uma decisão previamente aprovada.

Compare com as demais alternativas da A2.

Defina:

- Mecanismo de ativação.
- Mecanismo de desativação.
- Configuração explícita.
- Escopo dos endpoints interceptados.
- Compatibilidade com a autenticação existente.
- Isolamento dos mocks.
- Localização das fixtures.
- Comportamento de produção.
- Forma de impedir ativação indevida em produção.
- Forma de alternar para backend real.
- Identificação clara do modo simulado.

Avalie os mecanismos de build e providers existentes para impedir registro produtivo dos mocks.

Não dependa exclusivamente de uma convenção textual para garantir isolamento.

Não utilize fallback silencioso após falha HTTP.

Não intercepte endpoints legados de Remessas.

Não simule autorização Matriz em produção.

Não altere o mecanismo real de autenticação para acomodar os mocks.

Não utilize HttpTestingController como mecanismo de execução normal da aplicação.

Planeje os cenários documentados em mock-scenarios.md, incluindo:

- Lista com ambos os formatos.
- Somente CNAB-750.
- Somente CNAB-150.
- Múltiplos convênios.
- Lista vazia.
- Carregamento.
- Campos nulos.
- Erros HTTP.
- Usuário sem Matriz.
- Download simulado bem-sucedido.
- Download simulado com falha.
- Consultas concorrentes.

Diferencie explicitamente:

- Comportamentos sustentados pelo contrato estático atual.
- Cenários hipotéticos de compatibilidade futura.
- Testes de robustez frontend.

Sucesso simulado de CNAB-150 não representa suporte efetivo do backend.

## 16. Tratamento das divergências backend

Preserve os identificadores D01 a D06.

Para cada divergência, apresente:

- Descrição.
- Evidência.
- Impacto funcional.
- Impacto técnico.
- Decisão aprovada da A1.
- Tratamento previsto no frontend.
- Teste correspondente.
- Dependência externa.
- Condição para encerramento.

Considere obrigatoriamente:

D01 — LocalTime não fornece a data da situação.

D02 — Limitação de reconstrução/download CNAB-150.

D03 — Limitação de geração CNAB-150.

D04 — Ausência de correspondência semântica comprovada para Tipo de Remessa.

D05 — Divergência ou incerteza sobre datas de movimento e geração em relação à regra de negócio.

D06 — Situação retornada pelo backend versus situação visual do protótipo.

Não resolva divergências backend artificialmente no Angular.

Não encerre divergências apenas porque existe um tratamento visual aprovado.

Não reduza limitações identificadas no código backend a simples pendências genéricas de runtime.

Não considere a A3 como validação do backend.

## 17. Estratégia de testes

Elabore um plano de testes por arquivo e responsabilidade.

Considere:

### 17.1. Contratos e helpers

- Formatação de data.
- Formatação de hora.
- Campos nulos.
- Identificadores inválidos.
- Precisão numérica.
- Extração de filename.
- Tratamento de informação indisponível.
- Verificação de perfil Matriz.

### 17.2. Serviço HTTP

- Método GET.
- URL base.
- Formatação do path.
- Consulta por data.
- Lista retornada.
- Lista vazia.
- Download por id.
- Resposta Blob.
- Headers.
- HTTP 400.
- HTTP 403.
- HTTP 404.
- HTTP 500.
- Erros de rede.
- Erros recebidos como Blob.
- Cancelamento, quando aplicável.

### 17.3. Query e gateway

- Resultados discriminados.
- Sucesso.
- Erro.
- Cancelamento.
- Respostas inesperadas.
- Conversão de DTO.
- Preservação dos dados efetivamente retornados.

### 17.4. Store

- Estado inicial.
- Loading.
- Consulta bem-sucedida.
- Consulta vazia.
- Erro.
- Seleção.
- Limpeza de seleção.
- Card derivado.
- Respostas fora de ordem.
- Cancelamento.
- Finalização de operação obsoleta.
- Download.
- Destruição.

### 17.5. Componentes

- Renderização da consulta.
- Data inicial.
- Acionamento da consulta.
- Colunas da tabela.
- Seleção de linha.
- Card oculto inicialmente.
- Card após seleção.
- Estado vazio.
- Estado de erro.
- Loading.
- Ação de download.
- Feedback.
- Controle de acesso.
- Informação indisponível.
- Formatação dos campos.

### 17.6. Regressão da página legada

- Preservação da rota.
- Preservação do DscTabGroup.
- Preservação da aba Remessas.
- Consultas existentes.
- Seleções encadeadas.
- Auto-refresh.
- Downloads existentes.
- Comportamento de permissões legado.
- Isolamento entre Remessas e Consolidados.

### 17.7. Simulação

- Ativação explícita.
- Interceptação restrita aos endpoints autorizados.
- Ausência de fallback automático.
- Ausência de interferência em Remessas.
- Bloqueio ou ausência de registro em produção.
- Cenários CNAB-750 e CNAB-150 claramente diferenciados.

## 18. Qualidade e cobertura

Planeje cobertura mínima de 80% por arquivo de código alterado, conforme exigência de qualidade do projeto/SonarQube.

Diferencie essa exigência dos thresholds globais do Jest.

Não considere cobertura global suficiente para demonstrar cobertura individual.

Defina como verificar os arquivos novos e modificados utilizando os relatórios existentes.

Considere os comandos confirmados na A2:

- npm test
- npm test -- --runTestsByPath <spec>
- npm run test:coverage
- npm run ng -- build
- npm run build:single-spa:siacc-pixautomatico-frontend

Considere que npm run build executa ng build && ng test, mas angular.json não possui target test identificado.

Planeje build e Jest separadamente.

Não altere package.json, angular.json ou configurações de cobertura para contornar falhas.

Não reduza thresholds.

Não exclua arquivos da cobertura para alcançar a meta.

Não execute testes, builds ou cobertura nesta etapa.

## 19. Planejamento incremental da A4

Divida a implementação em incrementos pequenos, coerentes, revisáveis e testáveis.

Avalie a seguinte sequência candidata:

### INC-01 — Contratos e integração HTTP

- DTOs.
- Modelos necessários.
- Resultados tipados.
- Configuração HTTP.
- Consulta.
- Download.
- Testes da camada HTTP.

### INC-02 — Query, gateway e estado

- Query/gateway.
- Signal Store.
- Seleção.
- Concorrência.
- Estados.
- Testes.

### INC-03 — Simulação Contract-First

- Estratégia de simulação aprovada.
- Fixtures.
- Configuração explícita.
- Cenários.
- Isolamento produtivo.
- Testes.

### INC-04 — Apresentação da feature

- Consulta.
- Tabela.
- Card.
- Estados visuais.
- Formatação.
- Testes dos componentes.

### INC-05 — Integração com a página legada

- Controle de acesso.
- Incorporação à aba Consolidados.
- Registro no módulo necessário.
- Substituição autorizada do protótipo.
- Preservação de Remessas.
- Testes de regressão.

### INC-06 — Download e refinamentos finais

- Integração visual do download.
- Feedback.
- Segurança de filename.
- Liberação de recursos.
- Acessibilidade.
- Testes complementares.

Essa sequência é apenas candidata.

Ajuste a quantidade e a ordem dos incrementos conforme as dependências reais.

Evite duplicar implementação de download ou controle de acesso em incrementos diferentes sem justificativa.

Garanta que a feature não seja exposta de forma incompleta ou sem proteção de acesso.

Para cada incremento, apresente:

- Identificador.
- Objetivo.
- Escopo.
- Pré-condições.
- Dependências.
- Arquivos a criar.
- Arquivos a modificar.
- Arquivos que devem permanecer intactos.
- Decisões arquiteturais aplicadas.
- Requisitos atendidos.
- Testes previstos.
- Comandos de validação.
- Meta de cobertura.
- Riscos.
- Critérios objetivos de conclusão.
- Evidências esperadas.
- Estratégia segura de reversão, sem descartar trabalho preexistente.
- Itens explicitamente fora do escopo.

Cada incremento deverá possuir autorização explícita própria antes da implementação.

A conclusão de um incremento não autoriza automaticamente o próximo.

Não inicie INC-01 nesta etapa.

## 20. Planejamento da A5

Defina os critérios de validação técnica frontend após a implementação dos incrementos.

Considere:

- Conformidade arquitetural.
- Conformidade com os requisitos.
- Conformidade com DF-01 a DF-08.
- Testes unitários.
- Testes de integração HTTP simulada.
- Build Angular.
- Build Single SPA.
- Cobertura individual.
- Regressão da aba Remessas.
- Controle de acesso.
- Isolamento de mocks.
- Segurança de download.
- Revisão de alterações.
- Rastreabilidade de divergências.

A5 poderá validar a implementação frontend contra o contrato conhecido e os cenários simulados.

A5 não deverá declarar integração real validada.

A5 não deverá declarar CA01 integralmente atendido enquanto as limitações CNAB-150 permanecerem abertas.

## 21. Planejamento da A6

Defina o checklist de validação real após disponibilização do backend.

Inclua:

- Confirmação da versão/branch/commit backend disponibilizada, quando acessível.
- Confirmação de URL base.
- Publicação dos endpoints.
- Autenticação real.
- Perfil ACC_MATRIZ.
- Respostas 403 para perfis não autorizados.
- Serialização de LocalDateTime.
- Serialização de LocalTime.
- Nulabilidade.
- Representação e precisão dos identificadores.
- Consulta por data.
- Lista vazia.
- Respostas de erro.
- CORS.
- Exposição de Content-Disposition.
- Filename.
- Download real CNAB-750.
- Download real CNAB-150.
- Correspondência de Tipo de Remessa.
- Regra de datas de movimento e geração.
- Situação efetivamente retornada.
- Desativação completa dos mocks.
- Reavaliação de D01 a D06.
- Reavaliação de CA01 e CA02.

Diferencie validação técnica real de homologação ou aceitação de negócio.

A6 dependerá de A5 aprovada, ambiente autorizado e aprovação explícita própria.

Não execute chamadas HTTP reais nesta etapa.

## 22. Matriz de rastreabilidade

Produza uma matriz que relacione:

- Identificador do requisito.
- Critério de aceite.
- Decisão funcional.
- Contrato backend.
- Componente responsável.
- Store/gateway/serviço responsável.
- Incremento.
- Teste previsto.
- Divergência associada.
- Evidência esperada em A5.
- Evidência esperada em A6.
- Limitação remanescente.

Preserve os identificadores existentes na A1.

Não invente novos requisitos para preencher a matriz.

Diferencie claramente:

- Requisito aprovado.
- Contrato estático identificado.
- Decisão arquitetural proposta.
- Implementação futura.
- Validação simulada futura.
- Validação real futura.

## 23. Registro de decisões arquiteturais

Crie uma seção de decisões arquiteturais propostas dentro do documento da A3.

Utilize identificadores DA-01, DA-02 e assim sucessivamente.

Para cada decisão, registre:

- Contexto.
- Problema.
- Alternativas consideradas.
- Decisão recomendada.
- Justificativa.
- Consequências.
- Riscos.
- Dependências.
- Evidências.
- Estado: PROPOSTA — AGUARDANDO APROVAÇÃO.

Inclua decisões relacionadas a:

- Composição da feature.
- Estrutura de diretórios.
- Escopo dos providers.
- Tecnologia HTTP.
- URL base.
- Contratos provisórios.
- Controle de acesso.
- Visibilidade da aba.
- Gestão de estado.
- Concorrência.
- Estratégia de mocks.
- Download.
- Fallback de filename.
- Feedback.
- Ciclo de vida das abas.
- Estratégia incremental.

Não registre essas decisões como aprovadas.

## 24. Riscos e dependências

Produza uma matriz de riscos contendo:

- Identificador.
- Descrição.
- Probabilidade qualitativa.
- Impacto.
- Evidência.
- Mitigação proposta.
- Incremento relacionado.
- Condição de encerramento.

Diferencie:

- Bloqueadores efetivos de implementação.
- Dependências externas.
- Riscos de regressão.
- Incertezas de contrato.
- Pendências de validação real.
- Impedimentos à aceitação integral da HU.

Não classifique automaticamente a indisponibilidade do backend como bloqueador do desenvolvimento Contract-First.

Caso encontre um bloqueador novo e efetivo, explique exatamente qual atividade ele impede.

## 25. Questões para aprovação

Ao finalizar o planejamento, apresente somente as questões que realmente exigem decisão do responsável.

Para cada questão:

- Descreva o contexto.
- Apresente alternativas.
- Informe sua recomendação.
- Justifique.
- Explique o impacto de cada escolha.

Não repita perguntas já respondidas na A1.

Não solicite aprovação de decisões que não possuem impacto material.

Diferencie decisões arquiteturais de dependências externas que não podem ser resolvidas nesta etapa.

## 26. Entregável documental

Autorizo exclusivamente a criação ou atualização de:

docs/work-items/STRY00144093/feature-technical-design.md

Utilize o template de planejamento técnico existente no Development Kit.

Identifique o documento como:

A3 — Planejamento Arquitetural e Técnico — v0.1

Estado: AGUARDANDO APROVAÇÃO

O documento deverá conter, no mínimo:

1. Identificação e pré-condições.
2. Resumo executivo.
3. Requisitos e decisões preservadas.
4. Avaliação de alternativas.
5. Arquitetura recomendada.
6. Diagramas de componentes e dependências.
7. Estrutura de diretórios e arquivos.
8. Integração com a página legada.
9. Composição visual.
10. Controle de acesso.
11. Contratos TypeScript.
12. Integração HTTP.
13. Download.
14. Gestão de estado.
15. Concorrência e ciclo de vida.
16. Estratégia de mocks.
17. Divergências backend.
18. Estratégia de testes e cobertura.
19. Planejamento incremental.
20. Planejamento da A5.
21. Planejamento da A6.
22. Matriz de rastreabilidade.
23. Decisões arquiteturais propostas.
24. Riscos e dependências.
25. Questões para aprovação.
26. Critérios de conclusão da A3.

Inclua diagramas Mermaid ou textuais quando contribuírem para a compreensão.

Inclua assinaturas e pseudocódigo apenas quando necessários para esclarecer o planejamento.

Não implemente código-fonte.

## 27. Verificação de persistência

Após criar ou atualizar feature-technical-design.md:

- Releia integralmente o documento.
- Confirme a versão v0.1.
- Confirme o estado AGUARDANDO APROVAÇÃO.
- Confirme a preservação dos requisitos.
- Confirme a preservação de DF-01 a DF-08.
- Confirme a rastreabilidade de D01 a D06.
- Confirme que nenhuma decisão arquitetural foi registrada como aprovada.
- Confirme que os incrementos ainda não foram autorizados.
- Confirme que approvals.md permanece inalterado.
- Informe o caminho efetivo do documento.

Caso não possua ferramenta de edição disponível, apresente o conteúdo integral proposto e informe que a persistência não ocorreu.

Não utilize SQL ou mecanismos alternativos de armazenamento.

Não utilize apenas git diff ou git status como comprovação da persistência documental, considerando que os documentos podem estar ignorados pelo Git.

## 28. Relatório final esperado

Ao concluir, apresente:

1. Skills efetivamente utilizadas.
2. Pré-condições confirmadas.
3. Resumo da arquitetura recomendada.
4. Principais alternativas descartadas e justificativas.
5. Estrutura proposta da feature.
6. Estratégia HTTP recomendada.
7. Estratégia de mocks recomendada.
8. Estratégia de controle de acesso.
9. Estratégia de estado e concorrência.
10. Estratégia de download.
11. Incrementos propostos.
12. Riscos relevantes.
13. Bloqueadores efetivos, caso existam.
14. Dependências externas.
15. Decisões arquiteturais que exigem aprovação.
16. Confirmação da persistência do documento.
17. Limitações das ferramentas utilizadas.
18. Recomendação sobre aprovação da A3.

Não apresente uma confirmação genérica.

O documento produzido deverá ser suficientemente detalhado para revisão independente e futura implementação incremental.

## 29. Restrições obrigatórias

- Não altere código-fonte.
- Não crie componentes, stores, serviços ou testes.
- Não altere configurações.
- Não altere environments.
- Não altere o protótipo existente.
- Não altere approvals.md.
- Não altere documentos aprovados da A1 ou A2.
- Não altere backend-contract.md.
- Não altere instructions, agents ou skills.
- Não instale dependências.
- Não execute testes, builds ou cobertura.
- Não realize chamadas HTTP reais.
- Não invente contratos backend.
- Não invente URLs.
- Não exponha credenciais.
- Não faça commit ou push.
- Não descarte alterações locais.
- Não aprove A3 automaticamente.
- Não autorize incrementos.
- Não inicie A4.
- Não implemente a funcionalidade.

Ao finalizar, aguarde minha aprovação explícita da A3 e autorização específica do primeiro incremento.