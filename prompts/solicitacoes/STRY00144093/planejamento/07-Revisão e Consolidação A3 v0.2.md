# STRY00144093 — Revisão e Consolidação A3 v0.2

Autorizo exclusivamente a revisão e consolidação do planejamento arquitetural e técnico da HU STRY00144093 — Tela de consulta e Download de arquivo consolidado CNAB no HUB.

A revisão deverá partir da A3 v0.1 existente e produzir a versão A3 v0.2.

A1 v0.4 e A2 v0.2 permanecem formalmente aprovadas.

A estratégia Contract-First permanece vigente.

Esta autorização não representa aprovação formal da A3, autorização da A4 ou autorização de qualquer incremento de implementação.

## 1. Contexto e carregamento das skills

Atue como feature-architect, utilizando o SIACC Copilot Development Kit v1.1.1.

Utilize as skills:

- feature-design
- api-integration
- backend-contract-analysis
- figma-to-feature

Informe quais skills foram efetivamente invocadas.

Caso alguma skill não possa ser invocada, leia diretamente seu SKILL.md e registre a limitação.

Consulte as instructions e os documentos de contexto aplicáveis.

Leia integralmente os seguintes documentos em docs/work-items/STRY00144093/:

- START-v1.1.md
- user-story.md
- consolidado-dependencia.md
- requirements-analysis-v0.4.md
- approvals.md
- scope-contract-first.md
- technical-investigation.md
- feature-technical-design.md
- backend-contract.md
- backend-investigation.md
- backend-divergences.md
- mock-scenarios.md
- integration-test-plan.md
- figma-reference.png

Preserve o conteúdo válido da A3 v0.1.

Não reinicie o planejamento do zero.

Não reabra decisões funcionais aprovadas na A1.

## 2. Pré-condições obrigatórias

Confirme:

- A1 v0.4 aprovada.
- A2 v0.2 aprovada.
- A3 v0.1 aguardando aprovação.
- Contract-First vigente.
- DF-01 a DF-08 preservadas.
- D01 a D06 rastreáveis.
- CD-01 a CD-03 vigentes.
- A4, A5 e A6 pendentes.
- Nenhum incremento autorizado.

Caso encontre contradição material, informe a inconsistência antes de prosseguir.

Não altere approvals.md.

## 3. Decisões confirmadas pelo responsável

As oito decisões abaixo foram explicitamente confirmadas para orientar a revisão A3 v0.2.

Registre-as em uma seção própria, utilizando os identificadores DA-C01 a DA-C08.

Diferencie estas decisões confirmadas da aprovação formal do planejamento completo.

### DA-C01 — Visibilidade da aba Consolidados

Ocultar a aba Consolidados para usuários sem ACC_MATRIZ.

Não apresentar tabela, card, filtros ou ações consolidadas para usuários não autorizados.

Não considerar ACC_ADMIN ou ACC_GESTOR equivalentes a ACC_MATRIZ.

Preservar o comportamento de autorização da aba Remessas.

### DA-C02 — Estratégia de simulação

Utilizar:

- Interceptor HTTP exclusivo de desenvolvimento para execução visual simulada.
- HttpTestingController para testes unitários do serviço HTTP.
- Mocks de gateway/query para testes da store.
- Mocks de dependências para testes de componentes.

A execução visual simulada deverá exercitar a cadeia real:

Componente → Store → Query/Gateway → Serviço HttpClient → Interceptor de desenvolvimento → Resposta HTTP simulada.

Não substituir o gateway real durante a execução visual normal em modo simulado.

Não introduzir fallback automático.

Caso exista impedimento técnico comprovado para isolamento do interceptor, registre o bloqueador e apresente alternativas para aprovação. Não substitua silenciosamente esta decisão.

### DA-C03 — Independência da data

A data de consulta dos Consolidados deverá ser independente da data utilizada pela aba Remessas.

Inicializar com o dia atual.

Alterar a data não deverá iniciar consulta automaticamente.

Alterações de data em uma aba não deverão modificar a outra.

### DA-C04 — Nova consulta

Ao iniciar uma nova consulta:

- Cancelar ou invalidar a operação anterior.
- Limpar a lista anterior.
- Limpar a seleção.
- Ocultar o card.
- Limpar o erro anterior.
- Ativar o estado de carregamento.

Não manter dados obsoletos como resultado da nova consulta.

### DA-C05 — Fallback do nome do arquivo

Priorizar o nome válido recebido em Content-Disposition.

Quando o header estiver ausente, inacessível ou inválido, utilizar nomeArquivo do DTO, desde que válido.

Caso ambas as fontes sejam inválidas ou indisponíveis, interromper o download e apresentar feedback de erro.

Não gerar nome genérico.

Não inventar extensão ou nome CNAB.

### DA-C06 — Ciclo de vida da aba

Preservar o estado da feature enquanto sua instância existir.

Caso a instância seja destruída:

- Cancelar operações.
- Invalidar resultados tardios.
- Liberar recursos.
- Reiniciar o estado na próxima instanciação.

Não criar store global ou persistência em sessionStorage/localStorage para preservar estado após destruição.

### DA-C07 — Ordem dos incrementos

A integração definitiva com RelatorioRemessaComponent deverá ocorrer somente após a feature isolada possuir consulta, apresentação e download funcional e testado.

A substituição do protótipo ficará no último incremento.

### DA-C08 — Proveniência do protótipo

Verificar a origem e o estado Git do protótipo antes do incremento que realizará sua substituição.

A verificação não constitui pré-condição para implementar contratos, serviços, stores ou componentes isolados.

Não descartar alterações locais.

## 4. RA-01 — Fundamentação técnica e leitura integral da A2

O relatório da A3 v0.1 demonstra leitura apenas das linhas iniciais e finais de technical-investigation.md.

Corrija essa limitação.

Leia integralmente technical-investigation.md, incluindo o conteúdo intermediário e as correções consolidadas.

Revise as decisões da A3 à luz das evidências já identificadas.

Para as decisões arquiteturais relevantes, registre:

- Caminho do arquivo de referência.
- Linhas ou intervalo aproximado, quando disponível.
- Comportamento observado.
- Relação com a decisão proposta.
- Limitação da evidência.

Priorize referências relacionadas a:

- app-routing.module.ts.
- app.module.ts.
- main.single-spa.ts.
- RelatorioRemessaComponent.
- DscTabGroup.
- debito-manual-pendente.
- autorizacoes-agendamentos.
- lote-agendamentos.
- Serviços HTTP existentes.
- UrlService.
- Helpers de autorização.
- Environments.
- Configuração Angular e Jest.

Diferencie a rota interna remessa do endereço efetivo composto pelo host Single SPA.

Não afirme que o endereço público é necessariamente /remessa.

Não repita integralmente a investigação da A2 dentro da A3.

## 5. RA-02 — Estratégia definitiva de mocks

Substitua a recomendação de mock source/gateway para execução visual pela estratégia confirmada em DA-C02.

### 5.1. Arquitetura de simulação

Planeje o interceptor utilizando recursos compatíveis com Angular 16 e a estrutura NgModules existente.

Defina:

- Classe ou função responsável pela interceptação.
- Localização do interceptor.
- Localização das fixtures.
- Mecanismo de ativação explícita.
- Mecanismo de desativação.
- Configuração de providers.
- Configuração de build aplicável.
- Comportamento em desenvolvimento sem simulação.
- Comportamento em produção.
- Forma de identificar visualmente o modo simulado.

Não introduza um token de abstração para substituir o gateway real em execução visual se essa abstração não possuir outra responsabilidade necessária.

A configuração de URL base poderá continuar injetável.

### 5.2. Isolamento produtivo

Investigue, em modo somente leitura:

- angular.json.
- Configurações de build.
- File replacements existentes.
- environment.ts.
- environment.prod.ts.
- Registro de providers em AppModule.
- Configuração de bootstrap Single SPA.

Defina concretamente como garantir que o interceptor de simulação não seja registrado em produção.

Avalie, conforme a estrutura efetivamente encontrada:

- Providers específicos por configuração.
- File replacement de configuração de providers.
- Configuração explícita de desenvolvimento.
- Separação entre implementação real e infraestrutura de simulação.

Não dependa exclusivamente de um comentário ou convenção textual.

Não presuma que verificar environment.production seja suficiente para excluir código de mocks do bundle.

Diferencie:

- Ausência de registro do interceptor em produção.
- Ausência de ativação da simulação em produção.
- Exclusão física das fixtures e do interceptor do bundle produtivo.

Avalie a viabilidade de cada garantia.

Caso a solução exija alteração futura de angular.json, environments ou AppModule, registre os arquivos exatos, justificativas e incrementos responsáveis.

Não altere esses arquivos nesta etapa.

### 5.3. Escopo da interceptação

O interceptor deverá reconhecer exclusivamente:

GET /consulta/consolidado/{data}

GET /consulta/consolidado/{id}/download

Considere:

- Método HTTP.
- URL base configurada.
- Path exato.
- Parâmetros de path.
- Formato da data.
- Identificador.
- Tipo de resposta esperado.

Não interceptar endpoints de Remessas.

Não interceptar outros endpoints do backend.

Não interceptar requisições de outros microfrontends.

Requisições fora do escopo deverão seguir normalmente para o próximo handler.

Não utilizar correspondência genérica de substring que possa interceptar endpoints indevidos.

### 5.4. Fixtures

Retire retorno-consolidado-mocks.ts da pasta domain na estrutura proposta.

Planeje uma localização explicitamente destinada à simulação de desenvolvimento e outra para fixtures exclusivamente unitárias, quando necessário.

Não permita dependências do domínio ou da apresentação em relação às fixtures.

Utilize dados sintéticos, sem informações bancárias ou pessoais reais.

Preserve os cenários documentados em mock-scenarios.md.

Diferencie:

- Cenários compatíveis com o contrato estático atual.
- Cenários hipotéticos de compatibilidade futura.
- Cenários de robustez frontend.

Sucesso simulado de CNAB-150 não demonstra suporte efetivo do backend.

### 5.5. Respostas simuladas

Planeje respostas HTTP representativas de:

- Lista JSON.
- Lista vazia.
- Campos nulos.
- Payload inesperado.
- HTTP 400.
- HTTP 403.
- HTTP 404.
- HTTP 500.
- Erro de rede.
- Latência controlada.
- Consultas concorrentes.
- Download Blob.
- Content-Disposition presente.
- Content-Disposition ausente.
- Content-Disposition inválido.
- Download com falha.

Não simular autenticação Matriz em produção.

Não alterar o mecanismo real de autenticação.

Não afirmar que um interceptor valida CORS, comunicação de rede, autenticação real ou serialização efetiva do backend.

### 5.6. Testes da simulação

Planeje testes para demonstrar:

- Ativação explícita.
- Desativação explícita.
- Interceptação exclusiva dos dois endpoints.
- Passagem normal de requisições não relacionadas.
- Ausência de interferência em Remessas.
- Ausência de fallback após falhas reais.
- Isolamento produtivo.
- Utilização da cadeia real de integração da feature.

## 6. RA-03 — Contratos TypeScript e validação defensiva

Revise os contratos apresentados na A3 v0.1.

Diferencie claramente:

1. Contrato Java identificado no backend.
2. Representação JSON provisoriamente esperada.
3. Payload recebido como dado não confiável.
4. Validação e normalização.
5. Modelo interno utilizado pela aplicação.
6. Modelo de apresentação, quando necessário.

### 6.1. Contrato conhecido

Preserve os campos do ConsolidadoConsultaDTO:

- id: Long.
- nomeArquivo: String.
- tipoArquivo: String.
- situacao: String.
- dataHoraProcessamento: LocalDateTime.
- dataHoraSituacao: LocalTime.
- convenio: Long.
- sequencial: Integer.

Não introduza campos inexistentes.

Não invente campo Tipo de Remessa.

### 6.2. Tipos provisórios

Revise a permissividade dos tipos da A3 v0.1.

Para sequencial:

- Utilizar number como representação esperada de Integer.
- Admitir nulabilidade defensiva conforme evidência ou hipótese registrada.
- Não aceitar string como formato normal sem evidência.
- Validar valores inteiros.

Para id e convenio:

- Considerar a precisão dos valores Java Long.
- Validar Number.isSafeInteger para valores numéricos.
- Não converter números inseguros em strings para supostamente recuperar precisão.
- Não arredondar identificadores.
- Não aceitar identificadores fracionários.
- Não presumir que a API serialize Long como string.

Caso a representação textual seja considerada uma compatibilidade defensiva, documente:

- Formato textual aceito.
- Justificativa.
- Limites.
- Validação.
- Normalização.
- Testes.
- Pendência de confirmação em A6.

Defina como tratar registros com identificadores inválidos.

Não permitir download com identificador inseguro ou inválido.

### 6.3. Validação de payload

Não considerar o parâmetro genérico de HttpClient como validação de runtime.

Planeje a validação da resposta recebida antes de utilizá-la como modelo interno.

Avalie:

- Resposta não-array.
- Corpo ausente.
- Lista vazia válida.
- Elementos inválidos.
- Campos ausentes.
- Campos nulos.
- Tipos inesperados.
- Identificadores duplicados.
- Identificadores inseguros.

Não tratar qualquer payload inválido como lista vazia bem-sucedida.

Defina uma política explícita para rejeição da resposta ou tratamento de registros inválidos, evitando perda silenciosa de dados.

Não utilizar any.

### 6.4. Datas e horas

Preserve:

- Data da consulta em yyyy-MM-dd.
- Dia selecionado em calendário local.
- Ausência de conversão UTC que altere a data.
- LocalDateTime provisoriamente representado conforme hipótese documentada.
- LocalTime exibido somente como hora.
- Ausência de data da situação enquanto o backend não fornecê-la.
- Formatação pt-BR.

Não inventar timezone para LocalDateTime.

Não concatenar data da consulta ou processamento com LocalTime da situação.

Defina tratamento de formatos inválidos e valores nulos.

### 6.5. Resultados discriminados

Harmonize os tipos de resultado com a estratégia de concorrência e cancelamento.

A A3 v0.1 prevê testes de abort para consulta, mas não inclui esse resultado no contrato apresentado.

Defina se o cancelamento será:

- Resultado discriminado explícito; ou
- Encerramento por unsubscribe sem emissão de resultado.

Justifique a escolha.

Não representar cancelamento esperado como erro funcional.

Não manter contratos e testes contraditórios.

Defina um modelo de erro seguro e tipado para a aplicação.

Utilize unknown na fronteira de captura de erros, realizando normalização antes de disponibilizá-los à apresentação.

## 7. RA-04 — Responsabilidades do download

Revise o fluxo de download e os resultados discriminados.

Separe conceitualmente:

1. Recebimento da resposta HTTP.
2. Validação do Blob e dos headers.
3. Determinação do nome do arquivo.
4. Disparo do download pelo navegador.
5. Feedback ao usuário.

Não utilizar o resultado started para representar apenas o recebimento do Blob.

### 7.1. Serviço HTTP

Responsável por:

- Solicitar o endpoint por id.
- Receber HttpResponse de Blob.
- Preservar headers relevantes.
- Propagar erros de transporte.
- Permitir cancelamento conforme a tecnologia escolhida.

Não criar object URL no serviço HTTP.

### 7.2. Query/Gateway

Responsável por:

- Interpretar a resposta.
- Validar o resultado.
- Determinar filename seguro.
- Normalizar erros.
- Disponibilizar resultado tipado para a aplicação.

Não afirmar que o navegador iniciou o download antes de o utilitário responsável ser acionado.

### 7.3. Disparo pelo navegador

Avalie a reutilização de UrlService e dos mecanismos existentes.

Defina:

- Criação de object URL.
- Criação e acionamento do elemento de download.
- Remoção do elemento, quando necessário.
- Momento seguro de revogação.
- Tratamento de falhas.
- Liberação de recursos.

Não alterar UrlService compartilhado sem demonstrar necessidade.

Caso a reutilização direta não seja segura, proponha um utilitário local à feature, evitando regressão nos downloads legados.

### 7.4. Filename

Aplique DA-C05.

Ordem:

1. Content-Disposition válido.
2. nomeArquivo válido do DTO.
3. Erro de download.

Avalie filename e filename*.

Defina:

- Precedência quando ambos estiverem presentes.
- Decodificação segura.
- Tratamento de valores malformados.
- Caracteres de controle.
- Separadores de diretório.
- Aspas.
- Nomes vazios.
- Nomes inválidos.
- Limites de tamanho, quando necessários.

Diferencie normalização permitida de substituição arbitrária de nome.

Não inventar extensão.

Não gerar nome genérico.

Não presumir exposição de Content-Disposition por CORS.

### 7.5. Validação da resposta

Planeje tratamento de:

- Blob ausente.
- Blob vazio.
- Resposta inesperada.
- Resposta de erro recebida como Blob.
- Conteúdo JSON ou HTML inesperado, quando identificável.
- Falhas de rede.
- HTTP 400, 403, 404 e 500.

Não validar conteúdo CNAB por meio de regras inventadas no frontend.

Não transformar a validação defensiva em implementação de um parser CNAB.

### 7.6. Estado e feedback

A store deverá coordenar o fluxo.

Defina:

- Estado de download por id.
- Prevenção de duplicidade para o mesmo id.
- Comportamento para downloads de ids diferentes.
- Cancelamento.
- Tratamento de destruição.
- Tratamento de perda de autorização.
- Feedback de erro.
- Feedback de disparo bem-sucedido.

Não afirmar que o arquivo foi salvo pelo usuário.

Preserve DF-07 e reutilize o padrão de feedback identificado no projeto.

Prepare os dois formatos pelo mesmo endpoint, sem bloqueio artificial para CNAB-150.

## 8. RA-05 — Controle de acesso e perda de autorização

Aplique DA-C01.

A aba Consolidados deverá permanecer oculta para usuários sem ACC_MATRIZ.

Defina como integrar essa condição ao DscTabGroup existente sem afetar Remessas.

Investigue, quando necessário:

- API efetivamente utilizada pelo DscTabGroup.
- Renderização condicional de abas.
- Índice ou referência da aba selecionada.
- Comportamento quando uma aba deixa de existir.

Não inventar propriedades da biblioteca SIDSC.

### 8.1. Verificação segura

Avalie a reutilização de:

- PERMISSAO_ACC_MATRIZ.
- verificarUsuarioMatrizConsolidado().
- Helper compartilhado de permissões.

Não utilizar o fallback permissivo de verificarUsuario().

Não alterar permissões legadas.

Tratar como não autorizado:

- Token ausente.
- JSON inválido.
- Roles ausentes.
- Roles inválidas.
- Usuário sem ACC_MATRIZ.

Não criar mecanismos paralelos de armazenamento de tokens.

Defina uma única responsabilidade central para a verificação de acesso da feature.

### 8.2. Verificação operacional

Além da ocultação visual, verificar autorização antes de:

- Consulta.
- Seleção de dados, quando aplicável.
- Download.
- Aplicação de resultados assíncronos.

A autorização efetiva permanece no backend.

### 8.3. Perda de autorização

Defina a transição de estado para perda de ACC_MATRIZ.

Deverá contemplar:

- Cancelar ou invalidar consultas.
- Cancelar ou invalidar downloads pendentes.
- Limpar lista.
- Limpar seleção.
- Ocultar card.
- Limpar dados associados ao usuário anterior.
- Impedir novas operações.
- Ignorar respostas tardias.
- Ocultar a aba quando a mudança for detectada.

Não afirmar que existe mecanismo reativo de mudança de usuário sem evidência.

Identifique os momentos reais em que a autorização pode ser reavaliada.

Considere inicialização, remontagem Single SPA, ações da feature e HTTP 403.

Se não existir evento de mudança de contexto confirmado, registre essa limitação e proponha verificações defensivas compatíveis com a arquitetura.

Não introduzir polling ou listeners globais sem necessidade comprovada.

## 9. RA-06 — Gestão de estado e concorrência

Revise a Signal Store conforme DA-C03, DA-C04 e DA-C06.

### 9.1. Escopo

Preserve provider local à feature.

Não utilizar providedIn root para o estado dos consolidados.

Não compartilhar estado com Remessas.

Não persistir o estado em armazenamento do navegador.

### 9.2. Estado mínimo

Defina os signals privados necessários para representar:

- Data selecionada.
- Data efetivamente consultada.
- Estado da consulta.
- Lista.
- Identidade do registro selecionado.
- Erro normalizado.
- Downloads em andamento.
- Autorização, quando necessário.

Exponha signals somente leitura.

Utilize computed para:

- Registro selecionado.
- Visibilidade do card.
- Loading.
- Estado vazio.
- Possibilidade de consultar.
- Possibilidade de realizar download.
- Dados derivados de apresentação.

Evite manter simultaneamente uma identidade selecionada e uma cópia mutável do objeto selecionado.

### 9.3. Transições obrigatórias

Revise a tabela de transições.

Inicialização:

- Data atual.
- Nenhuma consulta automática.
- Lista vazia.
- Nenhuma seleção.
- Card oculto.

Alteração de data:

- Atualizar apenas a data selecionada.
- Não consultar automaticamente.
- Se resultados anteriores permanecerem visíveis antes da próxima consulta, identificar claramente a data efetivamente consultada.
- Não apresentar esses resultados como pertencentes à nova data selecionada.

Início de consulta:

- Cancelar ou invalidar consulta anterior.
- Limpar lista.
- Limpar seleção.
- Ocultar card.
- Limpar erro anterior.
- Ativar loading.

Sucesso:

- Atualizar lista e data consultada.
- Encerrar loading.
- Manter card oculto até seleção.

Consulta vazia:

- Exibir tabela em estado vazio.
- Card oculto.
- Encerrar loading.

Erro:

- Encerrar loading.
- Apresentar mensagem segura.
- Não restaurar lista obsoleta.

Seleção:

- Aceitar somente registro da lista vigente.
- Derivar card do registro selecionado.

Download:

- Não alterar seleção.
- Não alterar a lista.
- Controlar estado específico da operação.

Perda de autorização:

- Aplicar RA-05.

Destruição:

- Cancelar ou invalidar operações.
- Liberar recursos.
- Impedir atualizações tardias.

### 9.4. Concorrência

Escolha uma estratégia concreta e coerente com HttpClient e RxJS.

Avalie prioritariamente:

- switchMap para consultas sucessivas.
- takeUntilDestroyed com DestroyRef para ciclo de vida.
- Identidade de operação quando necessária para proteger finalizações e efeitos assíncronos.
- Controle independente de downloads por id.

Não combinar switchMap, AbortController e tokens manuais sem justificar a responsabilidade de cada mecanismo.

Defina como impedir:

- Sucesso obsoleto.
- Erro obsoleto.
- Finalização obsoleta.
- Loading incorreto.
- Seleção obsoleta.
- Download disparado após perda de autorização.
- Atualização após destruição.

Apresente pseudocódigo somente quando necessário para esclarecer a estratégia.

### 9.5. Ciclo de vida das abas

Aplique DA-C06.

Investigue o comportamento do DscTabGroup dentro das evidências acessíveis.

Não presumir que alternar abas destrói ou preserva a instância.

Defina o comportamento independentemente dessa incerteza:

- Instância preservada: estado preservado.
- Instância destruída: estado reiniciado na próxima criação.

Planeje testes de ambos os cenários.

Não criar cache global para contornar o ciclo de vida da biblioteca.

## 10. RA-07 — Reordenação e detalhamento dos incrementos

Substitua a sequência da A3 v0.1 pela seguinte ordem confirmada.

### INC-01 — Contratos e integração HTTP

Escopo:

- DTOs.
- Modelos necessários.
- Validação de payload.
- Resultados tipados.
- Configuração de URL base.
- Serviço HttpClient.
- Consulta por data.
- Recebimento de Blob e headers.
- Testes HTTP e de contratos.

Não incluir integração visual com o legado.

Não substituir o protótipo.

Não exigir verificação de proveniência do protótipo.

### INC-02 — Camada de aplicação

Escopo:

- Query/Gateway.
- Mapeamento.
- Normalização de erros.
- Signal Store.
- Autorização operacional.
- Estado.
- Seleção.
- Concorrência.
- Cancelamento.
- Coordenação de operações.
- Testes.

Não expor a feature na aba existente.

### INC-03 — Simulação Contract-First

Escopo:

- Interceptor HTTP de desenvolvimento.
- Fixtures.
- Configuração explícita.
- Cenários simulados.
- Isolamento produtivo.
- Testes do interceptor e da configuração.

Caso sejam necessárias alterações mínimas em arquivos compartilhados para registrar a infraestrutura de simulação, delimite-as explicitamente.

Essas alterações não deverão substituir o protótipo nem expor a feature incompleta.

### INC-04 — Apresentação da feature

Escopo:

- Componente OnPush.
- Seletor de data.
- Consulta.
- Tabela.
- Card.
- Estados visuais.
- Formatação.
- Seleção.
- Testes de componentes.

Não integrar definitivamente ao componente legado.

### INC-05 — Download e refinamentos

Escopo:

- Determinação segura de filename.
- Fallback aprovado.
- Disparo pelo navegador.
- Object URLs.
- Feedback.
- Integração da ação de download na tabela.
- Duplicidade.
- Acessibilidade.
- Tratamento de falhas.
- Testes complementares.

A feature deverá estar funcional e testável isoladamente ao final deste incremento.

Não afirmar que download real foi validado.

### INC-06 — Integração com o legado

Escopo:

- Confirmação da proveniência do protótipo.
- Verificação de alterações locais.
- Substituição autorizada do protótipo.
- Incorporação da feature à aba Consolidados.
- Visibilidade da aba por ACC_MATRIZ.
- Registro definitivo dos componentes necessários.
- Preservação de Remessas.
- Testes de integração e regressão.

Não introduzir alterações desnecessárias na rota, no tabgroup ou no fluxo legado.

### 10.1. Detalhamento obrigatório

Para cada incremento, apresente:

- Identificador.
- Objetivo.
- Escopo.
- Pré-condições.
- Dependências de incrementos anteriores.
- Dependências externas.
- Decisões arquiteturais aplicadas.
- Requisitos e DF atendidos.
- Arquivos exatos a criar.
- Arquivos exatos a modificar.
- Arquivos reutilizados sem alteração.
- Arquivos que devem permanecer intactos.
- Responsabilidade de cada arquivo.
- Principais classes, interfaces e funções previstas.
- Escopo de injeção.
- Specs correspondentes.
- Testes previstos.
- Comandos de validação.
- Meta de cobertura por arquivo.
- Riscos.
- Critérios objetivos de conclusão.
- Evidências esperadas.
- Estratégia segura de reversão.
- Itens explicitamente fora do escopo.

Não utilizar apenas expressões genéricas como respectivos specs ou application/* quando os arquivos já puderem ser identificados.

Atualize a árvore completa de arquivos da feature.

Inclua arquivos de configuração, providers, autorização, simulação e download que forem efetivamente necessários.

Não criar camadas artificiais.

Não duplicar responsabilidades entre incrementos.

### 10.2. Dependências e validação incremental

Garanta que cada incremento possa ser validado de forma coerente com seu estágio.

Considere que componentes ainda não integrados à aplicação podem exigir validação específica por TestBed e compilação TypeScript.

Não adicionar rota temporária, shell de demonstração ou integração prematura ao legado sem aprovação.

Diferencie:

- Testes isolados.
- Compilação dos arquivos.
- Build da aplicação.
- Execução visual integrada.
- Validação real do backend.

Não afirmar que um build valida arquivos que não participam efetivamente da compilação correspondente.

Planeje os registros em NgModules necessários no momento adequado, sem expor a funcionalidade incompleta.

Cada incremento dependerá de autorização explícita própria.

Nenhum incremento está autorizado por este prompt.

## 11. RA-08 — Proveniência e preservação do protótipo

Aplique DA-C08.

Retire a verificação da origem do protótipo das pré-condições do INC-01.

Inclua essa verificação como pré-condição obrigatória do INC-06.

Planeje a utilização futura de operações Git somente de leitura, quando houver ferramenta autorizada:

- git status --short
- git diff
- git diff --cached
- git ls-files
- git log, quando necessário

Limite a investigação aos arquivos relevantes.

Verifique:

- Se o protótipo está versionado.
- Se existem alterações locais.
- Se existem alterações staged.
- Se existem arquivos não rastreados relacionados.
- Quais elementos pertencem exclusivamente ao protótipo.
- Quais elementos são compartilhados com Remessas.

Não executar comandos Git nesta etapa caso o agente não possua ferramentas autorizadas.

Não solicitar ampliação de permissões apenas para concluir esta revisão.

Não utilizar reset, checkout, restore, clean ou qualquer mecanismo destrutivo.

Se a proveniência continuar desconhecida no momento do INC-06, interromper somente a substituição afetada e solicitar orientação.

Não bloquear os incrementos isolados anteriores.

## 12. RA-09 — Rastreabilidade e divergências

Revise integralmente a matriz de rastreabilidade.

### 12.1. Critérios de aceite

Recupere CA01 e CA02 com a redação original registrada na HU e na A1 aprovada.

Não reescreva CA01 como simples preparação frontend para download.

Diferencie:

- Critério original de aceite.
- Escopo frontend possível.
- Tratamento aprovado.
- Evidência simulada.
- Limitação backend.
- Evidência real necessária.
- Condição para aceitação integral.

A preparação frontend dos dois formatos não equivale ao atendimento integral de CA01.

### 12.2. Identificadores

Confira os identificadores REQ-XX, DEC-XX e demais identificadores da A1.

Preserve seus significados originais.

Não criar novos requisitos para preencher a matriz.

Caso a A3 v0.1 tenha atribuído identificadores incorretos, corrija-os com referência à fonte aprovada.

### 12.3. Decisões funcionais

Inclua rastreabilidade individual de:

- DF-01.
- DF-02.
- DF-03.
- DF-04.
- DF-05.
- DF-06.
- DF-07.
- DF-08.

Relacione cada decisão a:

- Responsabilidade técnica.
- Arquivo ou componente.
- Incremento.
- Teste previsto.
- Evidência A5.
- Evidência A6, quando aplicável.

### 12.4. Divergências

Preserve D01 a D06.

D01:

- LocalTime não fornece data da situação.
- Exibir somente a hora recebida.
- Não fabricar data.

D02:

- Limitação identificada na reconstrução/download CNAB-150.
- Não reduzir a limitação a simples ausência de teste real.
- Não bloquear artificialmente o formato no frontend.

D03:

- Limitação identificada na geração CNAB-150.
- Não declarar suporte efetivo sem correção e validação.

D04:

- Tipo de Remessa sem correspondência comprovada no DTO.
- Informação indisponível.
- Não derivar de tipoArquivo.

D05:

- Divergência ou incerteza relativa às datas de movimento e geração.
- Não calcular ou corrigir regra de negócio no frontend.
- Não associar artificialmente esta divergência à limpeza de seleção da DF-06.

D06:

- Situação efetiva do backend versus apresentação do protótipo.
- Exibir o valor retornado conforme DF-08.
- Registrar tratamento frontend definido.
- Não registrar a divergência como formalmente encerrada.

Para cada divergência, diferencie:

- Evidência estática.
- Impacto.
- Tratamento frontend.
- Dependência externa.
- Teste.
- Condição de encerramento.
- Estado atual.

Não alterar backend-divergences.md nesta revisão.

### 12.5. Matriz consolidada

A matriz deverá relacionar:

- Requisito ou decisão.
- Fonte.
- Critério de aceite.
- Contrato backend.
- Responsabilidade técnica.
- Arquivo.
- Incremento.
- Teste.
- Divergência associada.
- Evidência esperada em A5.
- Evidência esperada em A6.
- Limitação remanescente.

## 13. RA-10 — Configuração HTTP e autenticação

Preserve HttpClient como tecnologia recomendada para os novos endpoints.

Não migrar serviços legados de fetch.

### 13.1. URL base

Considere environment.backendBatchRemessa como candidato prioritário.

Diferencie:

- Identidade do projeto backend.
- Propriedade de configuração frontend.
- URL efetiva de cada ambiente.
- Prefixos e contexto de deployment.
- Disponibilidade real dos endpoints.

Não afirmar que a URL está confirmada para os novos endpoints.

Planeje configuração injetável e substituível.

Defina:

- Origem do valor padrão.
- Validação da configuração.
- Composição segura do path.
- Tratamento de barra final.
- Tratamento de configuração ausente.
- Tratamento de placeholder não substituído.
- Configuração utilizada em testes.
- Configuração utilizada em simulação.
- Configuração utilizada em execução real.

Não inventar URL de backend.

Não exigir endpoint publicado para executar testes unitários.

Harmonize a configuração de simulação com a validação da URL base, evitando que uma configuração inválida seja silenciosamente interpretada como ativação do mock.

### 13.2. Autenticação

Revise as evidências existentes sobre:

- Autenticação do HUB.
- Host Single SPA.
- Fetch utilizado pela aba Remessas.
- HttpClientModule.
- Interceptors existentes, se houver.
- Cookies e credenciais, somente quando comprovados.
- Propagação de contexto.

Não presumir que HttpClient reproduzirá automaticamente o comportamento de autenticação do fetch legado.

Não inventar:

- Authorization header.
- Bearer token.
- withCredentials.
- Cookies.
- Interceptor de autenticação.
- Novo armazenamento de tokens.

Defina a abordagem provisória para o serviço HTTP enquanto o mecanismo efetivo não estiver confirmado.

Caso a implementação possa ser realizada sem definir credenciais adicionais, registre essa hipótese explicitamente.

Diferencie:

- Contrato HTTP implementável.
- Autenticação real ainda não validada.
- Dependência externa.
- Condição necessária para validação A6.

### 13.3. Endpoints

Preserve exclusivamente:

GET /consulta/consolidado/{data}

GET /consulta/consolidado/{id}/download

Não adicionar:

- Endpoint de detalhe.
- Query parameters não documentados.
- Paginação fictícia.
- Endpoint de autenticação.
- Endpoint de geração CNAB.

### 13.4. Erros

Planeje tratamento de:

- HTTP 400.
- HTTP 403.
- HTTP 404.
- HTTP 500.
- Erro de rede.
- Erro recebido como Blob.
- Resposta incompatível com o contrato.

Não exibir stack, causa interna ou dados sensíveis.

Não ativar mocks após erros reais.

## 14. Atualização das decisões arquiteturais

Preserve os identificadores DA-01 a DA-16.

Atualize seu conteúdo para refletir:

- DA-C01 a DA-C08.
- RA-01 a RA-10.
- Evidências complementares.
- Correções de inconsistências.
- Arquitetura consolidada.

Para cada DA, registre:

- Contexto.
- Alternativas.
- Decisão recomendada.
- Justificativa.
- Evidência.
- Consequências.
- Riscos.
- Dependências.
- Incremento relacionado.
- Decisão confirmada pelo responsável, quando aplicável.
- Estado.

Utilize estados que diferenciem:

- Diretriz confirmada pelo responsável.
- Proposta técnica aguardando aprovação.
- Dependência externa.
- Limitação técnica.

Não registrar a A3 ou o conjunto completo de decisões arquiteturais como formalmente aprovados.

As oito decisões confirmadas não autorizam implementação.

## 15. Arquitetura e estrutura consolidadas

Preserve a arquitetura principal recomendada:

- Feature dedicada retorno-consolidado.
- Componente OnPush.
- Store local com Signals.
- Query/Gateway tipado.
- Serviço HTTP isolado.
- Card de detalhes.
- Integração com DscTabGroup existente.
- Preservação da aba Remessas.

Atualize a árvore de diretórios conforme as correções.

Mantenha:

- application para coordenação e estado.
- domain para modelos, contratos e regras pertinentes.
- presentation para componentes de apresentação necessários.
- Infraestrutura HTTP conforme padrão efetivamente adotado no repositório.
- Infraestrutura de simulação separada do domínio.
- Specs e fixtures adequadamente localizados.

Justifique a localização do serviço HTTP em src/app/services/ ou dentro da feature, considerando os padrões existentes e a responsabilidade concreta.

Não introduzir diretórios vazios.

Não criar abstrações sem necessidade demonstrada.

Atualize os diagramas de componentes, dependências e fluxo de dados.

Represente a simulação por interceptor HTTP, não por substituição do gateway real.

## 16. Estratégia de testes e qualidade

Atualize o plano de testes considerando todas as correções.

Preserve cobertura mínima de 80% por arquivo de código alterado, conforme exigência de qualidade do projeto.

Diferencie essa exigência dos thresholds globais do Jest.

Defina quais métricas e relatórios disponíveis serão utilizados para demonstrar cobertura individual, sem presumir equivalência automática entre Jest e SonarQube.

Não reduzir thresholds.

Não excluir arquivos para alcançar a meta.

Não alterar configurações de cobertura.

### 16.1. Testes adicionais obrigatórios

Inclua testes previstos para:

- Payload não-array.
- Payload inválido.
- Identificador inseguro.
- Identificador duplicado.
- Sequencial inválido.
- Data inválida.
- Hora sem data.
- Lista limpa ao iniciar consulta.
- Seleção derivada da identidade.
- Respostas obsoletas.
- Erros obsoletos.
- Finalizações obsoletas.
- Perda de autorização.
- Cancelamento após destruição.
- Preservação de estado enquanto a instância existir.
- Reinicialização após destruição.
- Filename válido no header.
- Filename ausente no header.
- Filename inválido no header.
- Fallback válido do DTO.
- Ambas as fontes de filename inválidas.
- Blob vazio.
- Falha no disparo do download.
- Revogação de object URL.
- Download duplicado.
- Interceptação restrita.
- Ausência de fallback.
- Isolamento produtivo.
- Regressão de Remessas.

### 16.2. Comandos

Preserve os comandos confirmados na A2, verificando sua correspondência com os scripts efetivos.

Diferencie comandos declarados no package.json de comandos derivados ou invocados diretamente pela CLI.

Planeje Jest e build separadamente.

Não utilizar npm run build como única evidência de validação, considerando a ausência de target Angular test identificada anteriormente.

Não executar testes, builds ou cobertura nesta revisão.

## 17. Atualização da A5

Atualize o planejamento da validação técnica frontend.

Inclua:

- Arquitetura consolidada.
- DA-C01 a DA-C08.
- DF-01 a DF-08.
- Testes por arquivo.
- Cobertura individual.
- Build Angular.
- Build Single SPA.
- Contratos HTTP simulados.
- Isolamento do interceptor.
- Ausência de fallback.
- Controle Matriz.
- Perda de autorização.
- Concorrência.
- Download seguro.
- Regressão de Remessas.
- Preservação do trabalho preexistente.
- Rastreabilidade.

A5 não deverá declarar integração real validada.

A5 não deverá declarar CA01 integralmente atendido enquanto persistirem as limitações CNAB-150.

## 18. Atualização da A6

Preserve o checklist de integração real.

Acrescente verificações relacionadas a:

- Propagação real de autenticação pelo HUB.
- Configuração efetiva de HttpClient.
- URL base.
- Serialização.
- Nulabilidade.
- Precisão de Long.
- Content-Disposition.
- CORS.
- Filename.
- Desativação do interceptor.
- Ausência de respostas simuladas.
- Download real CNAB-750.
- Download real CNAB-150.
- Reavaliação de D01 a D06.
- Reavaliação de CA01 e CA02.

A6 dependerá de:

- A5 aprovada.
- Backend disponibilizado.
- Ambiente autorizado.
- Aprovação explícita própria.

Não realizar chamadas HTTP reais nesta etapa.

## 19. Riscos, bloqueadores e dependências

Atualize a matriz de riscos.

Inclua os riscos relacionados a:

- Isolamento insuficiente do interceptor.
- Registro indevido em produção.
- Interceptação de endpoints não relacionados.
- Autenticação não confirmada.
- Payload incompatível.
- Precisão de Long.
- Perda de autorização.
- Ciclo de vida do DscTabGroup.
- Download com nome inválido.
- Vazamento de object URLs.
- Proveniência do protótipo.
- Regressão de Remessas.

Diferencie:

- Bloqueador efetivo de implementação.
- Bloqueador de incremento específico.
- Dependência externa.
- Risco técnico.
- Pendência de validação real.
- Impedimento à aceitação integral.

Não classificar a indisponibilidade do backend como bloqueador geral da implementação Contract-First.

Não classificar a proveniência do protótipo como bloqueador dos incrementos INC-01 a INC-05.

Caso o isolamento do interceptor não possa ser garantido, identifique especificamente o impacto sobre INC-03 e apresente alternativas para decisão.

## 20. Histórico da revisão

Inclua uma seção de histórico da A3 v0.2.

Registre:

- Versão anterior v0.1.
- Motivação da revisão.
- Oito decisões confirmadas.
- Correções RA-01 a RA-10.
- Alterações arquiteturais resultantes.
- Reordenação dos incrementos.
- Limitações remanescentes.

Produza uma matriz de resolução contendo, para cada RA:

- Identificador.
- Problema original.
- Evidência consultada.
- Correção aplicada.
- Seção atualizada.
- Decisão relacionada.
- Impacto na implementação.
- Estado.
- Limitação remanescente, quando houver.

Não marcar uma correção como concluída se ela apenas foi transferida para uma etapa futura sem justificativa.

## 21. Questões remanescentes

Não repetir perguntas respondidas nas decisões DA-C01 a DA-C08.

Não reabrir decisões da A1.

Apresente somente questões novas que:

- Sejam materialmente relevantes.
- Não possam ser resolvidas com as evidências existentes.
- Exijam decisão do responsável antes da aprovação arquitetural.

Diferencie questões de decisão das dependências externas que somente poderão ser verificadas em A6.

Caso não existam novas questões materiais, declare isso explicitamente.

Não inventar perguntas para preencher a seção.

## 22. Entregável autorizado

Autorizo exclusivamente a atualização de:

docs/work-items/STRY00144093/feature-technical-design.md

Identifique o documento como:

A3 — Planejamento Arquitetural e Técnico — v0.2

Estado: AGUARDANDO APROVAÇÃO

Preserve as seções válidas da v0.1, corrigindo e complementando o conteúdo necessário.

O documento atualizado deverá ser autossuficiente para orientar a implementação incremental futura, sem depender de interpretações informais desta conversa.

Não criar documentos adicionais.

Não alterar documentos aprovados.

## 23. Verificação de persistência

Após atualizar o documento:

- Releia integralmente feature-technical-design.md.
- Confirme a versão v0.2.
- Confirme o estado AGUARDANDO APROVAÇÃO.
- Confirme DA-C01 a DA-C08.
- Confirme RA-01 a RA-10.
- Confirme DF-01 a DF-08.
- Confirme D01 a D06.
- Confirme a preservação dos requisitos originais.
- Confirme a nova ordem dos incrementos.
- Confirme o detalhamento de cada incremento.
- Confirme a ausência de decisões arquiteturais formalmente aprovadas.
- Confirme que nenhum incremento foi autorizado.
- Confirme que approvals.md permanece inalterado.

Informe o caminho efetivo do documento atualizado.

Não utilizar apenas git status ou git diff como comprovação da persistência documental.

Caso não possua ferramenta de edição, informe a limitação e apresente o conteúdo integral proposto.

Não utilizar SQL ou mecanismos alternativos de armazenamento.

## 24. Relatório final esperado

Apresente:

1. Skills efetivamente utilizadas.
2. Pré-condições confirmadas.
3. Confirmação da leitura integral da A2.
4. Resumo da arquitetura consolidada.
5. Registro das oito decisões confirmadas.
6. Matriz de resolução RA-01 a RA-10.
7. Estratégia definitiva de simulação.
8. Mecanismo proposto de isolamento produtivo.
9. Contratos TypeScript revisados.
10. Estratégia de autorização.
11. Estratégia de estado e concorrência.
12. Responsabilidades do download.
13. Estrutura final proposta de arquivos.
14. Sequência revisada dos incrementos.
15. Riscos e bloqueadores efetivos.
16. Dependências externas.
17. Questões materiais remanescentes.
18. Confirmação de persistência e releitura.
19. Limitações das ferramentas utilizadas.
20. Recomendação fundamentada sobre a aprovação da A3 v0.2.

Não apresentar apenas uma confirmação genérica.

Caso alguma correção não tenha sido concluída, informe exatamente o motivo e o impacto.

## 25. Restrições obrigatórias

- Não alterar código-fonte.
- Não criar componentes, stores, serviços ou testes.
- Não alterar configurações.
- Não alterar environments.
- Não alterar angular.json.
- Não alterar package.json.
- Não alterar o protótipo.
- Não alterar approvals.md.
- Não alterar documentos aprovados da A1 ou A2.
- Não alterar backend-contract.md.
- Não alterar backend-divergences.md.
- Não alterar instructions, agents ou skills.
- Não instalar dependências.
- Não executar testes, builds ou cobertura.
- Não realizar chamadas HTTP reais.
- Não inventar URLs ou contratos.
- Não expor credenciais.
- Não fazer commit ou push.
- Não descartar alterações locais.
- Não ampliar permissões do agente.
- Não aprovar automaticamente a A3.
- Não autorizar incrementos.
- Não iniciar A4.

Ao concluir, aguarde minha revisão e aprovação explícita da A3 v0.2.

Nenhuma implementação está autorizada por este prompt.