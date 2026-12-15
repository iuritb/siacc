# STRY00144093 — A4 — Preparação do INC-01 v0.1

## 1. Autorização e objetivo

Autorizo exclusivamente a preparação técnica e documental do INC-01 — Contratos e integração HTTP da HU STRY00144093.

A A3 v0.3 está formalmente APROVADA COM RESSALVAS.

A estratégia Contract-First permanece aprovada e vigente.

Esta autorização não permite implementação, criação de código-fonte, alteração de configurações ou execução de testes e builds.

O objetivo é consolidar um plano executável para o INC-01, fechar suas pré-condições e corrigir as inconsistências documentais restantes da A3.

Ao concluir, aguarde minha aprovação explícita do plano e autorização de implementação.

## 2. Agente e skills

Atue como feature-architect.

Utilize as skills:

- feature-design
- backend-contract-analysis
- api-integration

Respeite as instructions globais e específicas do SIACC Development Kit v1.1.1.

Não altere agents, instructions ou skills.

## 3. Documentos obrigatórios

Leia os documentos vigentes:

- docs/work-items/STRY00144093/approvals.md
- docs/work-items/STRY00144093/user-story.md
- docs/work-items/STRY00144093/requirements-analysis-v0.4.md
- docs/work-items/STRY00144093/technical-investigation.md
- docs/work-items/STRY00144093/feature-technical-design.md
- docs/work-items/STRY00144093/scope-contract-first.md
- docs/work-items/STRY00144093/backend-contract.md
- docs/work-items/STRY00144093/backend-investigation.md
- docs/work-items/STRY00144093/backend-divergences.md
- docs/work-items/STRY00144093/mock-scenarios.md
- docs/work-items/STRY00144093/integration-test-plan.md

Confirme:

- A1 v0.4 aprovada.
- A2 v0.2 aprovada.
- A3 v0.3 aprovada com ressalvas.
- A4 sem incrementos autorizados.
- A5 pendente.
- A6 pendente de A5 e autorização própria.
- Contract-First vigente.
- DF-01 a DF-08 preservadas.
- DA-C01 a DA-C08 preservadas.
- DA-01 a DA-17 com seus significados originais.
- D01 a D06 preservadas.
- RP-01 a RP-08 registradas.

Caso exista divergência material entre os documentos, apresente-a antes de propor uma solução.

Não altere decisões funcionais ou arquiteturais aprovadas.

## 4. Investigação complementar restrita ao INC-01

Inspecione diretamente o workspace frontend, exclusivamente para fundamentar as decisões deste incremento.

Verifique:

- package.json.
- angular.json.
- tsconfig.json.
- tsconfig.app.json.
- tsconfig.spec.json.
- Configuração Jest efetivamente utilizada.
- Configuração de cobertura.
- Configuração Sonar.
- src/app/app.module.ts.
- src/environments/environment.ts.
- src/environments/environment.prod.ts.
- Serviços HTTP existentes.
- Exemplos existentes de InjectionToken.
- Exemplos de providers com factory.
- Exemplos de HttpTestingController.
- Helpers existentes de datas.
- Helpers existentes de tratamento seguro de erros.
- Padrões de DTO, modelos e contratos nas features de referência.

Utilize preferencialmente:

- debito-manual-pendente.
- autorizacoes-agendamentos.
- lote-agendamentos.
- Serviços existentes relacionados a relatórios e remessas.

Não reinicie a investigação A2.

Não execute comandos nesta atividade.

Não invente evidências.

Se um arquivo ou mecanismo não estiver disponível, registre a limitação.

## 5. RP-02 — Política definitiva de validação e nulabilidade

Consolide a política de validação dos dados recebidos do backend.

O contrato Java conhecido contém:

- id: Long.
- nomeArquivo: String.
- tipoArquivo: String.
- situacao: String.
- dataHoraProcessamento: LocalDateTime.
- dataHoraSituacao: LocalTime.
- convenio: Long.
- sequencial: Integer.

A representação JSON efetiva ainda não foi validada por HTTP real.

Não confunda:

1. Contrato Java.
2. Representação JSON provisória.
3. Payload desconhecido recebido por HTTP.
4. DTO validado.
5. Modelo interno.
6. Formatação de apresentação.

### 5.1. Matriz obrigatória por campo

Para cada um dos oito campos, apresente:

- Nome.
- Tipo Java.
- Tipo TypeScript provisório.
- Tipo no modelo interno.
- Presença obrigatória ou opcional.
- Aceitação de null.
- Aceitação de string vazia.
- Formato aceito.
- Limites numéricos aplicáveis.
- Comportamento diante de campo ausente.
- Comportamento diante de null.
- Comportamento diante de tipo incorreto.
- Comportamento diante de formato inválido.
- Evidência estática.
- Hipótese defensiva adotada.
- Dependência de confirmação em A6.
- Casos de teste correspondentes.

A matriz deverá contemplar individualmente:

- id
- nomeArquivo
- tipoArquivo
- situacao
- dataHoraProcessamento
- dataHoraSituacao
- convenio
- sequencial

Não utilizar expressões abertas como:

- Conforme evidência futura.
- Conforme necessidade.
- Indisponível ou erro.
- Validar quando necessário.

Para cada situação, proponha um comportamento determinístico.

Quando a evidência não permitir concluir a nulabilidade real, identifique explicitamente a política provisória proposta para aprovação.

### 5.2. Identificadores e valores numéricos

Preserve a decisão de não aceitar automaticamente identificadores textuais.

Defina:

- Number.isSafeInteger para valores Long representados como number.
- Validação de id.
- Validação de convenio.
- Validação de sequencial.
- Limites de Integer quando aplicáveis.
- Tratamento de números negativos.
- Tratamento de zero.
- Tratamento de valores fracionários.
- Tratamento de NaN e Infinity.
- Tratamento de identificadores duplicados.

Não invente restrições de negócio sem evidência.

Caso proponha restrições defensivas adicionais, justifique-as separadamente.

Não arredonde valores.

Não converta números inseguros em strings.

Não tente recuperar precisão já perdida durante a desserialização JSON.

### 5.3. Nome do arquivo

Resolva explicitamente a inconsistência atual:

- DTO permite nomeArquivo: string | null.
- ModeloConsolidado exige nomeArquivo: string.

Defina se null, ausência, string vazia ou nome inseguro:

- Invalidam a resposta integral.
- São preservados como informação indisponível.
- Impedem somente o fallback de download.
- Exigem outra solução fundamentada.

Considere que a DA-C05 permite utilizar Content-Disposition válido antes do fallback para nomeArquivo.

Não confunda validação estrutural do registro com validação de segurança do nome usado pelo navegador.

Não introduza nome genérico, extensão fictícia ou valor fabricado.

A política de segurança completa do filename permanece vinculada à RP-07 e ao INC-05.

Se a resolução exigir alteração material de contrato arquitetural aprovado, apresente a proposta como decisão pendente de autorização, sem aplicá-la silenciosamente.

### 5.4. Tipos e situações

Não mapear tipoArquivo para Tipo de Remessa.

Não mapear RETORNADO para DISPONÍVEL.

Não criar enums fechados com valores não comprovados.

Não bloquear CNAB-150 artificialmente.

Definir o comportamento diante de strings desconhecidas, vazias, nulas ou ausentes.

Preservar valores efetivamente recebidos quando válidos.

### 5.5. Datas e horários

Defina separadamente:

- Data utilizada na consulta.
- dataHoraProcessamento.
- dataHoraSituacao.

Para a data da consulta:

- Utilizar calendário local.
- Formato yyyy-MM-dd.
- Não utilizar conversão UTC que altere o dia selecionado.
- Definir validação de datas inexistentes.
- Considerar anos bissextos.
- Considerar o padrão MomentDateAdapter existente, sem acoplar desnecessariamente a camada HTTP à UI.

Para LocalDateTime e LocalTime:

- Definir formatos provisórios aceitos.
- Considerar segundos e frações quando fundamentados.
- Não presumir timezone.
- Não aplicar deslocamento de fuso horário.
- Não concatenar data de consulta com hora de situação.
- Não inventar data ausente.
- Não utilizar Date.parse como única validação de formatos locais.

Distinguir validação estrutural de formatação visual.

A formatação de apresentação permanece reservada aos incrementos apropriados.

### 5.6. Validação integral do payload

Preserve a política aprovada:

- Array vazio válido representa sucesso vazio.
- Resposta não-array representa erro de contrato.
- Corpo ausente não representa sucesso vazio automaticamente.
- Registro estruturalmente inválido invalida a resposta integral.
- ID inválido, inseguro ou duplicado invalida a resposta integral.
- Não omitir registros inválidos silenciosamente.
- Não fabricar valores ausentes.
- Não converter erro em lista vazia.

Defina o tratamento de propriedades adicionais desconhecidas sem alterar o contrato aprovado.

Proponha a responsabilidade exata de cada helper de validação.

### 5.7. Contratos finais propostos

Apresente as assinaturas TypeScript planejadas de:

- ConsolidadoConsultaDto.
- ModeloConsolidado.
- ConsultaConsolidadoResult.
- ErroConsolidadoSeguro.
- ArquivoConsolidadoRecebido.
- RecebimentoConsolidadoResult.
- DisparoDownloadConsolidadoResult.

Distinguir contratos necessários ao INC-01 de contratos reservados aos incrementos seguintes.

Não implementar contratos futuros sem consumidor ou responsabilidade concreta.

Preserve:

- ModeloConsolidado como nomenclatura interna.
- Separação entre recebimento e disparo.
- Ausência de resultado abort sem produtor.
- Ausência de Blob no resultado de disparo.

Assinaturas conceituais podem ser registradas no documento de planejamento, mas não em arquivos de código-fonte.

## 6. RP-03 — Configuração HTTP definitiva

Defina concretamente a configuração HTTP do INC-01.

### 6.1. URL base

O candidato aprovado é:

environment.backendBatchRemessa

Não afirmar que a URL publicada dos novos endpoints está confirmada.

Verifique:

- Como essa propriedade é utilizada atualmente.
- Como os environments são substituídos.
- Como o Single SPA é compilado.
- Como placeholders produtivos são tratados no projeto.
- Se existe padrão de InjectionToken reutilizável.

Proponha:

- Caminho exato do arquivo de configuração.
- Nome exato do InjectionToken.
- Tipo do valor injetado.
- Origem do valor padrão.
- Provider.
- Escopo do provider.
- Forma de substituição em testes.
- Momento de validação da URL.

Priorize uma solução compatível com Angular 16 e com o padrão existente.

Avalie a possibilidade de InjectionToken com factory, evitando alteração do AppModule quando tecnicamente adequado.

Não adote essa alternativa sem fundamentação.

### 6.2. Validação da configuração

Defina comportamento determinístico para:

- URL válida.
- URL vazia.
- URL composta apenas por espaços.
- URL com barra final.
- URL sem barra final.
- Placeholder produtivo não substituído.
- URL malformada.
- Prefixo ou contexto existente na URL base.

Não introduzir URL fictícia em produção.

Não modificar environments desnecessariamente.

Não inventar prefixos, portas ou contextos.

Não presumir que placeholders existentes já tenham sido substituídos no ambiente publicado.

A validação não deve impedir o bootstrap de funcionalidades legadas por uma configuração ainda indisponível exclusivamente desta feature.

Defina quando e como a falha será apresentada de maneira segura.

### 6.3. Composição dos endpoints

Utilizar exclusivamente:

GET /consulta/consolidado/{data}

GET /consulta/consolidado/{id}/download

Defina:

- Composição da URL.
- Validação dos parâmetros.
- Preservação do contexto da URL base.
- Tratamento de barras.
- Codificação dos segmentos quando aplicável.
- Ausência de query params não previstos.
- Ausência de endpoint de detalhes.
- Ausência de endpoint de geração.

Não criar endpoints adicionais.

### 6.4. Serviço HTTP

Defina as assinaturas públicas exatas de RetornoConsolidadoService.

O serviço deverá utilizar HttpClient.

Para consulta:

- Receber data validada.
- Executar GET.
- Tratar a resposta na fronteira como unknown.
- Não considerar o tipo genérico do HttpClient uma validação de runtime.

Para download:

- Receber identificador válido.
- Executar GET.
- Utilizar responseType: 'blob'.
- Utilizar observe: 'response'.
- Preservar acesso aos headers.
- Retornar HttpResponse<Blob> ou contrato equivalente fundamentado.

Defina onde serão validados os argumentos antes da emissão HTTP.

Defina onde será realizada a validação do payload da consulta.

Preserve a responsabilidade de orquestração da Query/Gateway no INC-02.

Não criar Query/Gateway neste incremento.

Se o INC-01 disponibilizar helpers de validação sem consumo produtivo imediato, explicite essa condição e a futura integração no INC-02.

Não antecipar lógica de apresentação ou gerenciamento de estado no serviço HTTP.

### 6.5. Autenticação e erros

Não inventar:

- Authorization header.
- Bearer token.
- withCredentials.
- Cookies.
- Interceptor de autenticação.
- Mecanismo de renovação de token.

Preservar os mecanismos existentes quando comprovados.

Definir a responsabilidade do serviço diante de:

- HTTP 400.
- HTTP 403.
- HTTP 404.
- HTTP 500.
- Erro de rede.
- Erro de configuração.
- Erro de argumento.
- Erro de contrato.

Distinguir erros propagados pelo transporte de erros normalizados pela futura Query.

Não duplicar normalização entre service, helpers e Query.

Não expor stack, causa interna, tokens ou dados sensíveis.

A autorização operacional ACC_MATRIZ permanece no INC-02 e INC-06.

O tratamento do 403 pelo transporte deverá permitir a futura invalidação de autorização pela Store.

### 6.6. Cancelamento

Preservar Observable e cancelamento por unsubscribe.

Não converter desnecessariamente para Promise.

Não introduzir AbortController.

Não criar resultado funcional abort.

Não implementar switchMap ou gerenciamento de concorrência da Store dentro do serviço HTTP.

Definir como HttpTestingController comprovará cancelamento de requisição.

## 7. RP-06 — Escopo executável do INC-01

Consolidar a lista definitiva de arquivos.

A estrutura inicial aprovada prevê:

- src/app/features/retorno-consolidado/domain/retorno-consolidado-dto.model.ts
- src/app/features/retorno-consolidado/domain/retorno-consolidado.model.ts
- src/app/features/retorno-consolidado/domain/retorno-consolidado.contracts.ts
- src/app/features/retorno-consolidado/domain/retorno-consolidado-error.model.ts
- src/app/features/retorno-consolidado/domain/retorno-consolidado.helpers.ts
- src/app/features/retorno-consolidado/domain/retorno-consolidado.helpers.spec.ts
- src/app/services/retorno-consolidado/retorno-consolidado.service.ts
- src/app/services/retorno-consolidado/retorno-consolidado.service.spec.ts

Acrescente ao planejamento os arquivos estritamente necessários à RP-03 e aos respectivos testes.

Não criar arquivos no workspace nesta atividade.

### 7.1. Matriz de arquivos

Para cada arquivo planejado, apresente:

- Caminho completo.
- Operação: criar, modificar ou reutilizar.
- Responsabilidade.
- Exports públicos.
- Dependências.
- Arquivos consumidores.
- Spec correspondente.
- Critério de conclusão.
- Incremento responsável.

Distinguir arquivos de tipos puros de arquivos com comportamento executável.

Não criar diretórios vazios.

Não criar abstrações sem responsabilidade concreta.

Não criar arquivos reservados ao INC-02 a INC-06.

### 7.2. Dependências e fronteiras

Apresente a direção das dependências entre:

- DTO.
- Modelo interno.
- Contratos.
- Erros.
- Helpers.
- Configuração HTTP.
- Serviço HTTP.

Identifique possíveis dependências circulares.

Evite acoplamento de domínio a componentes, Store, SIDSC ou infraestrutura desnecessária.

Não introduzir bibliotecas adicionais.

### 7.3. Ordem interna de implementação

Proponha uma sequência executável dentro do INC-01.

A sequência deverá respeitar as dependências entre contratos, validação, configuração HTTP, serviço e testes.

Não confundir subtarefas internas com novos incrementos.

Não iniciar sua execução.

### 7.4. Arquivos protegidos

Preservar:

- RelatorioRemessaComponent.
- Protótipo existente.
- Aba Remessas.
- Aba Consolidados existente.
- app-routing.module.ts.
- main.single-spa.ts.
- angular.json.
- environment.ts.
- environment.prod.ts.
- AppModule, salvo necessidade fundamentada submetida à autorização.
- Serviços legados.
- Configuração Jest.
- Configuração Sonar.
- package.json.
- Lockfiles.
- Documentos aprovados da A1 e A2.
- approvals.md.
- Instructions, agents e skills.

Caso a solução proposta exija modificar algum arquivo protegido, não inclua a alteração automaticamente.

Apresente justificativa, alternativas, impacto e necessidade de aprovação adicional.

### 7.5. Preservação de alterações locais

Antes da futura implementação:

- Verificar a existência dos caminhos planejados.
- Verificar alterações locais relevantes por meios disponíveis.
- Não sobrescrever arquivos existentes sem análise.
- Não descartar alterações locais.
- Não executar operações destrutivas.

Nesta atividade, não execute Git ou comandos de terminal.

A verificação específica de proveniência do protótipo permanece reservada ao INC-06.

## 8. Plano de testes do INC-01

Defina uma matriz de testes com:

- Identificador do teste.
- Arquivo spec.
- Unidade testada.
- Cenário.
- Entrada.
- Resultado esperado.
- Regra ou contrato coberto.
- Evidência esperada.

### 8.1. Testes de validação

Cobrir:

- Payload válido.
- Array vazio.
- Payload não-array.
- Corpo ausente.
- Elemento inválido.
- Campo ausente.
- Campo nulo.
- Tipo incorreto.
- String vazia.
- ID inválido.
- ID duplicado.
- ID inseguro.
- Valores numéricos fracionários.
- Limites numéricos.
- Datas inexistentes.
- Ano bissexto.
- Horários inválidos.
- Preservação de hora sem data.
- Campos adicionais.
- Rejeição integral de resposta inválida.

Adaptar cada caso à política determinística definida na RP-02.

Não criar testes contraditórios com a política proposta.

### 8.2. Testes de configuração

Cobrir:

- Injeção da URL base.
- Substituição do provider em testes.
- URL com e sem barra final.
- Preservação de contexto.
- URL vazia.
- Placeholder não substituído.
- URL inválida.
- Composição correta dos dois endpoints.
- Falha segura sem emissão de requisição inválida.

### 8.3. Testes HTTP

Utilizar HttpTestingController conforme o padrão Angular 16 existente.

Cobrir:

- Método GET.
- URL exata de consulta.
- URL exata de download.
- Data correta.
- ID correto.
- Resposta JSON.
- Resposta vazia.
- Resposta inesperada.
- HTTP 400.
- HTTP 403.
- HTTP 404.
- HTTP 500.
- Erro de rede.
- Recebimento de Blob.
- Preservação de Content-Disposition.
- Ausência de headers opcionais.
- Cancelamento por unsubscribe.
- Ausência de requisições pendentes.
- Ausência de chamadas a endpoints não previstos.

Não atribuir ao serviço validações cuja responsabilidade tenha sido reservada aos helpers ou à Query.

Não implementar interceptor de simulação nesta etapa.

Fixtures unitárias devem ser sintéticas, sem dados reais sensíveis.

Não utilizar conteúdo CNAB fictício como evidência de validade de arquivo bancário.

## 9. Comandos e cobertura

Inspecione os scripts reais do package.json e a configuração Jest.

A investigação A2 identificou como candidatos:

- npm test
- npm run test:coverage
- npm test -- --runTestsByPath
- npm run ng -- build
- npm run build:single-spa:siacc-pixautomatico-frontend

Confirme a aplicabilidade desses comandos ao workspace atual.

Apresente os comandos exatos que serão executados após autorização do INC-01.

Todos os caminhos devem estar completos.

Não utilizar placeholders como:

- <spec>
- <arquivo>
- <specs relacionadas>

Defina:

- Execução direcionada das specs.
- Execução conjunta das specs do incremento.
- Coleta de cobertura.
- Inclusão explícita dos arquivos executáveis relevantes na coleta, quando necessária.
- Verificação individual de cobertura.
- Localização dos relatórios.
- Verificação de compilação TypeScript.
- Eventual execução da suíte de regressão.

Considere o bail, os thresholds globais e as opções de cobertura existentes.

Não alterar a configuração Jest para facilitar aprovação.

Não reduzir thresholds.

Não excluir código executável da cobertura para atingir o percentual.

A cobertura mínima de 80% por arquivo de código executável alterado permanece como exigência de qualidade do projeto.

Explique a métrica utilizada e sua relação com o SonarQube.

Arquivos contendo exclusivamente tipos e interfaces devem ser identificados separadamente quando não possuírem linhas executáveis mensuráveis.

Não declarar cobertura de 100% para arquivos sem comportamento executável.

Não confundir cobertura global com cobertura individual.

### 9.1. Compilação de feature isolada

O INC-01 ainda não estará integrado ao AppModule ou à UI.

Portanto:

- Não afirmar que o build Angular necessariamente compila todos os arquivos novos.
- Verificar quais arquivos são alcançados pelos tsconfigs existentes.
- Definir uma estratégia de verificação TypeScript que inclua efetivamente os arquivos do incremento.
- Fundamentar o comando na configuração real do projeto.
- Distinguir compilação Jest, verificação TypeScript e build Angular.
- Não criar rota temporária.
- Não criar shell de demonstração.
- Não alterar tsconfigs sem autorização.

Se não houver comando existente suficiente, apresente a limitação e proponha uma solução para aprovação.

Não execute nenhum comando nesta preparação.

## 10. Critérios de conclusão do INC-01

Defina critérios objetivos para a futura implementação.

O incremento somente poderá ser recomendado para aprovação quando houver evidências de:

- Escopo de arquivos respeitado.
- Contratos consistentes.
- Política de nulabilidade implementada conforme aprovação.
- Validação defensiva determinística.
- IDs seguros.
- Configuração HTTP injetável.
- Composição correta dos endpoints.
- Consulta JSON.
- Recebimento binário com acesso aos headers.
- Cancelamento HTTP.
- Erros tratados na camada responsável.
- Specs aprovadas.
- Cobertura individual exigida.
- Compilação efetiva dos arquivos.
- Ausência de dependências novas.
- Ausência de alterações no legado.
- Ausência de chamadas HTTP reais durante testes unitários.
- Ausência de simulação produtiva.
- Dependências externas preservadas.

Distinguir:

- Implementação concluída.
- Testes locais aprovados.
- Revisão técnica aprovada.
- Aprovação explícita do incremento.
- Validação real do backend.

Nenhuma dessas condições deve ser declarada satisfeita nesta preparação.

## 11. Reversão segura

Defina o procedimento planejado de reversão do INC-01.

Identifique:

- Arquivos novos.
- Arquivos eventualmente modificados.
- Dependências introduzidas.
- Alterações que pertencem exclusivamente ao incremento.
- Condições para reversão.
- Necessidade de autorização.

Não executar reversão.

Não utilizar git reset, git clean, checkout destrutivo ou descarte indiscriminado.

Preservar alterações anteriores do desenvolvedor.

## 12. RP-08 — Correções documentais restantes

Corrigir exclusivamente as inconsistências residuais do documento feature-technical-design.md.

Não criar A3 v0.4.

Preservar a A3 v0.3 aprovada com ressalvas e sua data de aprovação.

### 12.1. Seções 1 e 24

Corrigir as afirmações de que approvals.md não foi alterado.

O arquivo foi atualizado durante a aprovação formal da A3 v0.3.

Distinguir claramente:

- Histórico das revisões anteriores.
- Registro formal da aprovação.
- Estado vigente.

Não alterar approvals.md nesta atividade.

### 12.2. Seção 7 — Árvore de arquivos

Atualizar a árvore consolidada com os arquivos já previstos e aprovados:

- retorno-consolidado-http.providers.ts
- retorno-consolidado-http.providers.prod.ts
- retorno-consolidado-simulation.config.ts
- retorno-consolidado-download.util.ts
- retorno-consolidado-download.util.spec.ts

Preservar seus caminhos e incrementos correspondentes.

Harmonizar os nomes dos providers utilizados na seção 9 e no INC-03.

Não confundir providers.ts com providers.dev.ts.

Incluir referência aos novos arquivos de configuração HTTP propostos no plano do INC-01, deixando explícito que seus caminhos e implementação aguardam aprovação.

Não apresentar propostas desta preparação como decisões já aprovadas.

### 12.3. Seção 16 — Rastreabilidade

Recuperar literalmente CA01 e CA02 da fonte oficial registrada nos documentos da HU.

Não resumir, reescrever ou complementar os critérios.

Caso a fonte literal não esteja disponível, informar a limitação e manter RP-08 parcialmente pendente.

Substituir caminhos abreviados por caminhos completos dos arquivos efetivamente previstos.

Não utilizar nomes genéricos como:

- store
- componente
- helpers
- service
- feature completa

Quando houver vários arquivos, enumerar seus caminhos completos.

Preservar os significados de:

- CA01 e CA02.
- REQ-01 a REQ-03.
- DEC-01 a DEC-07.
- DF-01 a DF-08.
- D01 a D06.

Não declarar CA01 integralmente atendido.

Não declarar suporte real a CNAB-150.

### 12.4. Seção 22 — Decisões arquiteturais

Harmonizar os estados das decisões DA-01 a DA-17 com a aprovação formal da A3.

Distinguir:

- Decisão arquitetural aprovada.
- Diretriz confirmada.
- Decisão aprovada com pré-condição técnica.
- Dependência externa.
- Detalhe de implementação pendente.

Não manter como genericamente aguardando aprovação decisões que foram formalmente aprovadas.

Não marcar como resolvidas as pré-condições ainda pendentes.

Preservar os identificadores e significados originais.

### 12.5. Consistência adicional

Verificar:

- Referências cruzadas.
- Versões desatualizadas.
- Histórico de aprovação.
- Estados contraditórios.
- Referências ao INC-03 e INC-06 no AppModule.
- Prioridade de filename* válido, filename válido e fallback DTO válido.
- Separação entre registro de providers no INC-03 e exposição da feature no INC-06.

Quando uma inconsistência envolver uma decisão técnica futura, não antecipar sua implementação.

Registrar a regra vigente e a pré-condição correspondente.

### 12.6. Estado da RP-08

Apresentar evidências de cada correção realizada.

Somente marcar RP-08 como corrigida documentalmente quando todas as correções obrigatórias estiverem efetivamente presentes.

Não repetir a classificação de conclusão sem comprovação.

## 13. Dependências externas preservadas

Manter explicitamente abertas:

- URL publicada.
- Autenticação real pelo HUB.
- Serialização JSON.
- Nulabilidade real.
- Precisão de Long.
- CORS.
- Content-Disposition.
- Formato real dos erros HTTP.
- Suporte real ao CNAB-150.
- D01 a D06.
- Proveniência do protótipo até INC-06.

O backend indisponível não impede a preparação e a implementação isolada Contract-First.

Entretanto, não permite comprovar integração real.

Não criar mocks como fallback para indisponibilidade.

Não antecipar a A6.

## 14. Entregáveis documentais autorizados

Autorizo exclusivamente:

### Criar

docs/work-items/STRY00144093/inc-01-implementation-plan.md

O documento deverá conter:

- HU.
- Incremento.
- Versão v0.1.
- Estado: AGUARDANDO APROVAÇÃO.
- Referência à A3 v0.3 aprovada.
- Objetivo.
- Escopo.
- Fora do escopo.
- Evidências consultadas.
- Matriz RP-02.
- Configuração RP-03.
- Matriz de arquivos RP-06.
- Contratos conceituais.
- Dependências.
- Ordem interna de implementação.
- Matriz de testes.
- Comandos exatos.
- Estratégia de cobertura.
- Estratégia de compilação.
- Critérios de conclusão.
- Riscos.
- Reversão segura.
- Decisões pendentes.
- Dependências externas.
- Gate de autorização.

### Modificar

docs/work-items/STRY00144093/feature-technical-design.md

Somente para:

- Correções documentais da RP-08.
- Harmonização dos estados aprovados.
- Referência ao plano executável do INC-01.
- Registro de que RP-02, RP-03 e RP-06 possuem propostas consolidadas aguardando aprovação.

Não alterar a versão aprovada da A3.

Não marcar as pré-condições do INC-01 como definitivamente aprovadas antes da minha autorização.

Não modificar outros documentos.

## 15. Verificação de persistência

Após a edição documental, releia diretamente os dois arquivos.

Confirme:

- Plano INC-01 v0.1 criado.
- Estado AGUARDANDO APROVAÇÃO.
- RP-02 detalhada.
- RP-03 detalhada.
- RP-06 detalhada.
- RP-08 corrigida ou com pendências explicitamente identificadas.
- A3 v0.3 preservada.
- Nenhum incremento autorizado.
- Nenhum código criado.
- Nenhuma configuração alterada.

Apresente trechos literais que comprovem a persistência.

Não utilizar somente o relatório de edição como evidência.

## 16. Relatório final obrigatório

Apresente o relatório na seguinte ordem:

1. Resumo executivo.
2. Skills utilizadas.
3. Documentos e arquivos consultados.
4. Evidências técnicas com caminhos e linhas.
5. Matriz definitiva proposta da RP-02.
6. Solução proposta para RP-03.
7. Matriz de arquivos do INC-01.
8. Ordem interna de implementação.
9. Matriz de testes.
10. Comandos exatos.
11. Estratégia de cobertura e compilação.
12. Correções efetivamente realizadas na RP-08.
13. Matriz de estado RP-01 a RP-08.
14. Decisões que ainda exigem minha aprovação.
15. Riscos e dependências externas.
16. Documentos criados ou modificados.
17. Evidências de releitura.
18. Parecer sobre prontidão para implementação.

Utilize uma das conclusões:

- PRONTO PARA SUBMISSÃO À APROVAÇÃO DO INC-01.
- PRONTO COM DECISÕES PENDENTES DE APROVAÇÃO.
- NÃO PRONTO — BLOQUEADORES IDENTIFICADOS.

Justifique a conclusão.

Nenhuma conclusão representa autorização de implementação.

## 17. Restrições finais

- Não implementar código-fonte.
- Não criar DTOs, models, helpers, services ou specs no workspace.
- Não criar interceptor.
- Não criar Store.
- Não criar Query/Gateway.
- Não criar componentes.
- Não alterar o protótipo.
- Não alterar o legado.
- Não alterar AppModule.
- Não alterar environments.
- Não alterar angular.json.
- Não alterar package.json ou lockfiles.
- Não instalar dependências.
- Não alterar configurações Jest ou Sonar.
- Não executar comandos.
- Não executar testes.
- Não executar builds.
- Não executar cobertura.
- Não realizar chamadas HTTP.
- Não utilizar SQL ou armazenamento alternativo.
- Não fazer commit ou push.
- Não descartar alterações locais.
- Não modificar approvals.md.
- Não alterar documentos aprovados da A1 e A2.
- Não criar A3 v0.4.
- Não alterar o Development Kit.
- Não autorizar INC-01.
- Não iniciar INC-02 a INC-06.
- Não aprovar A4, A5 ou A6.

Conclua exclusivamente a preparação documental.

Aguarde minha autorização explícita antes de qualquer implementação.