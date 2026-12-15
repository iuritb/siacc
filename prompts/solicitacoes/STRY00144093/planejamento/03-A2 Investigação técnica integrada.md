# STRY00144093 — A2: Investigação técnica integrada

Autorizo explicitamente o início da etapa A2 — Investigação Técnica Integrada da HU STRY00144093, considerando a análise A1 v0.4 aprovada em 15/12/2026.

Utilize o SIACC Copilot Development Kit v1.1.1.

A estratégia vigente desta HU é Contract-First.

Utilize as skills:

- feature-investigation
- backend-contract-analysis
- api-integration

Confirme o carregamento efetivo das skills. Caso alguma não possa ser invocada, leia diretamente seu arquivo SKILL.md e informe a limitação.

## 1. Verificação das pré-condições

Leia as instructions aplicáveis, os documentos de contexto do projeto e os seguintes arquivos em docs/work-items/STRY00144093/:

- START-v1.1.md
- approvals.md
- user-story.md
- consolidado-dependencia.md
- requirements-analysis-v0.4.md
- scope-contract-first.md
- backend-contract.md
- backend-investigation.md
- backend-divergences.md
- mock-scenarios.md
- integration-test-plan.md
- figma-reference.png

Confirme:

- A1 v0.4 formalmente aprovada.
- Contract-First como estratégia vigente.
- Decisões DF-01 a DF-08 preservadas.
- Divergências do backend documentadas.
- A2 a A6 ainda pendentes de aprovação.

Reproduza no relatório o registro efetivo da aprovação A1 v0.4 encontrado em approvals.md.

Caso exista inconsistência nas pré-condições, interrompa a investigação e informe o problema.

## 2. Investigação da arquitetura frontend

Inspecione a estrutura real do projeto, considerando:

- package.json
- angular.json
- tsconfig.json
- Configurações TypeScript complementares.
- Configurações Jest.
- Configurações SonarQube.
- src/main.single-spa.ts
- src/app/app.module.ts
- src/app/app-routing.module.ts
- src/app/features/
- src/app/pages/
- src/app/services/
- src/app/shared/
- src/app/adapters/

Identifique os padrões efetivamente utilizados, sem presumir que toda a documentação arquitetural corresponde integralmente ao código atual.

Registre:

- Versões relevantes.
- Organização dos módulos.
- Registro de componentes.
- Injeção de dependências.
- Integração single-spa.
- Configuração de rotas.
- Restrições de compatibilidade.
- Padrões de nomenclatura e organização.

Não proponha migrações arquiteturais ou atualizações de dependências.

## 3. Investigação da tela Relatório de Remessas

Localize a implementação efetivamente utilizada pela rota de Relatório de Remessas.

Investigue, quando existentes:

- src/app/pages/relatorioremessa/
- src/app/pages/relatorios-remessa/
- src/app/services/gerenciador-relatorio-remessa/

Esses caminhos são referências iniciais e deverão ser confirmados no código.

Identifique:

- Rota de acesso.
- Componente principal.
- Componentes filhos.
- Templates HTML.
- Estilos.
- Serviços utilizados.
- Modelos e interfaces.
- Fluxo de consulta existente.
- Controle de estado.
- Controle de acesso.
- Tratamento de erros.
- Testes existentes.
- Dependências com outras funcionalidades.

Descreva o fluxo atual desde a entrada na rota até a apresentação dos resultados.

Investigue os pontos de extensão possíveis para incluir as abas Remessas e Consolidados.

Apresente alternativas de integração, vantagens, riscos e impactos, sem definir ainda a arquitetura definitiva.

A funcionalidade existente de Remessas deverá ser preservada.

## 4. Investigação dos componentes visuais

Identifique os componentes disponíveis e efetivamente utilizados no projeto para:

- Abas ou tabgroup.
- Cards.
- Seleção de datas.
- Botões.
- Tabelas.
- Seleção de linhas.
- Links de download.
- Indicadores de carregamento.
- Estados vazios.
- Mensagens de erro.
- Notificações.
- Informações indisponíveis.

Priorize componentes SIDSC e padrões já utilizados pelo SIACC.

Para cada componente relevante, registre:

- Nome.
- Módulo ou origem.
- Arquivo de referência.
- Exemplo existente de utilização.
- Propriedades e eventos relevantes, quando verificáveis.
- Possibilidade de reutilização.
- Restrições identificadas.

Compare os recursos existentes com a referência visual do Figma.

Não transforme elementos adicionais do Figma em requisitos funcionais.

## 5. Investigação das features de referência

Analise as features existentes:

- debito-manual-pendente
- autorizacoes-agendamentos
- lote-agendamentos

Identifique, quando presentes:

- Organização application/domain/presentation.
- Signal Stores.
- Queries.
- Gateways.
- Serviços HTTP.
- Modelos de domínio.
- DTOs.
- Adaptadores.
- Resultados tipados.
- Tratamento de erros.
- Escopo dos providers.
- Componentes OnPush.
- Testes unitários.
- Estratégias de concorrência.
- Cancelamento de operações assíncronas.

Para cada padrão identificado, apresente evidências no código.

Diferencie:

- Padrões consolidados.
- Soluções específicas de uma feature.
- Inconsistências existentes.
- Padrões potencialmente reutilizáveis.
- Soluções que não devem ser copiadas automaticamente.

Não imponha camadas desnecessárias, novos frameworks ou abstrações sem justificativa.

## 6. Investigação da infraestrutura HTTP

Investigue como o frontend atualmente se comunica com os serviços backend.

Identifique:

- Configuração de environments.
- Configuração de URLs base.
- Serviços HTTP existentes.
- Uso de HttpClient.
- Interceptors.
- Autenticação.
- Headers.
- Tokens.
- Tratamento de erros.
- Configurações fornecidas pelo host single-spa.
- Eventuais proxies de desenvolvimento.
- Padrões de construção de endpoints.

Verifique se existe configuração comprovadamente aplicável ao backend responsável pelos consolidados.

Considere os endpoints identificados estaticamente:

- GET /consulta/consolidado/{data}
- GET /consulta/consolidado/{id}/download

A consulta utiliza data no formato yyyy-MM-dd.

O download retorna conteúdo binário.

Não invente URL base, porta, prefixo, hostname ou configuração de ambiente.

Caso não exista evidência suficiente para determinar a URL base, registre a dependência externa e identifique o ponto de configuração que poderá ser utilizado futuramente.

Não realize chamadas HTTP reais nesta etapa.

## 7. Investigação dos contratos e modelos

Utilize backend-contract.md como referência do contrato estático identificado.

Considere os campos conhecidos de ConsolidadoConsultaDTO:

- id
- nomeArquivo
- tipoArquivo
- situacao
- dataHoraProcessamento
- dataHoraSituacao
- convenio
- sequencial

Investigue os padrões existentes no frontend para:

- Representação de DTOs.
- Nulabilidade.
- Conversão de modelos de transporte.
- Datas e horários.
- Formatação pt-BR.
- Identificadores numéricos.
- Resultados de consulta.
- Tratamento de campos indisponíveis.

Identifique os cuidados necessários para representar LocalDateTime e LocalTime no frontend.

Não presuma a serialização efetiva desses tipos sem evidência.

Não crie atributos fictícios para Tipo de Remessa.

Não complete artificialmente a data de dataHoraSituacao.

Não invente endpoint de detalhamento.

Considere que o card poderá utilizar os dados do registro selecionado, conforme os requisitos aprovados e o contrato identificado.

## 8. Investigação do controle de acesso Matriz

Localize como o frontend identifica e utiliza o perfil Matriz.

Investigue:

- Origem dos dados do usuário autenticado.
- Representação dos perfis.
- Verificação de ACC_MATRIZ.
- Guards, quando existentes.
- Controle de visibilidade.
- Restrições de funcionalidades.
- Comportamento da tela Relatório de Remessas.
- Tratamento de respostas HTTP 403.

Identifique a diferença entre controle de acesso visual no frontend e autorização efetiva no backend.

Não considere ACC_ADMIN ou outros perfis automaticamente equivalentes a ACC_MATRIZ.

Não altere regras de autenticação ou autorização.

## 9. Investigação dos mecanismos de download

Localize implementações existentes de download de arquivos no SIACC.

Investigue:

- Uso de HttpClient com responseType blob.
- Acesso aos headers da resposta.
- Content-Disposition.
- Extração do nome do arquivo.
- Criação e revogação de object URLs.
- Utilização de links ou mecanismos equivalentes.
- Tratamento de erros retornados como Blob.
- Indicadores de carregamento.
- Notificações.
- Prevenção de downloads duplicados.
- Testes existentes.

Identifique os mecanismos potencialmente reutilizáveis para o download dos consolidados.

Considere que:

- O download deverá ser acionado pela coluna Arquivo.
- O identificador utilizado será o id do consolidado.
- O mesmo endpoint deverá atender ambos os formatos.
- O suporte real ao CNAB-150 permanece pendente.
- A exposição de Content-Disposition via CORS ainda não foi validada.

Não invente regras de disponibilidade ou restrições baseadas no formato do arquivo.

## 10. Investigação da estratégia de mocks

Identifique os mecanismos de simulação já existentes no projeto.

Investigue:

- Mocks de serviços.
- Fixtures.
- Factories.
- HttpTestingController.
- Interceptors de teste.
- Configurações específicas de desenvolvimento.
- Injeção de implementações alternativas.
- Helpers de testes.
- Eventuais mecanismos de mock HTTP já disponíveis.

Apresente alternativas compatíveis com a arquitetura atual para permitir o desenvolvimento sem acesso ao backend publicado.

Para cada alternativa, descreva:

- Compatibilidade com o projeto.
- Impacto na integração HTTP.
- Facilidade de substituição pelo backend real.
- Isolamento dos mocks.
- Risco de ativação em produção.
- Capacidade de simular erros.
- Capacidade de testar downloads binários.
- Necessidade de novas dependências.

Não instale dependências.

Não escolha definitivamente uma estratégia nesta etapa.

Diferencie cenários fiéis ao backend atual de cenários hipotéticos que representam futuras correções, especialmente para CNAB-150.

Não permita fallback silencioso para mocks.

## 11. Investigação da gestão de estado e concorrência

Identifique como as features existentes tratam:

- Estado inicial.
- Data selecionada.
- Consulta em andamento.
- Lista de resultados.
- Lista vazia.
- Erros.
- Seleção de registros.
- Limpeza de seleção.
- Downloads em andamento.
- Consultas consecutivas.
- Respostas assíncronas obsoletas.
- Destruição de componentes.

Relacione os padrões encontrados às decisões DF-05 e DF-06.

Identifique possíveis riscos de condições de corrida, atualização indevida de estado e apresentação de detalhes de consultas anteriores.

Não implemente stores ou mecanismos de cancelamento nesta etapa.

## 12. Investigação dos testes

Analise a infraestrutura de testes existente.

Identifique:

- Configuração Jest.
- jest-preset-angular.
- TestBed.
- Helpers e factories.
- Testes de componentes.
- Testes de stores.
- Testes de queries e gateways.
- Testes HTTP.
- Testes de serviços.
- Testes de download.
- Relatórios de cobertura.
- Integração com SonarQube.

Identifique referências concretas de testes reutilizáveis.

Considere a exigência de cobertura mínima de 80% por arquivo de código alterado, distinguindo essa exigência dos thresholds globais configurados no Jest.

Identifique os comandos existentes para build, testes e cobertura.

Não execute testes ou builds nesta etapa.

## 13. Análise das divergências e dependências externas

Relacione as divergências D01 a D06 com os pontos investigados no frontend.

Preserve as decisões DF-01 a DF-08.

Classifique os problemas encontrados em:

- Bloqueadores de desenvolvimento.
- Restrições contornáveis dentro do escopo aprovado.
- Dependências externas.
- Riscos de regressão.
- Decisões arquiteturais reservadas para A3.
- Pendências de validação real reservadas para A6.

Não trate uma solução temporária de apresentação como correção definitiva do contrato backend.

Não declare o CA01 integralmente atendido.

## 14. Mapeamento de arquivos e impactos

Apresente uma tabela contendo:

- Caminho do arquivo existente.
- Responsabilidade atual.
- Relação com a HU.
- Evidência encontrada.
- Possibilidade de reutilização.
- Possível necessidade de alteração futura.
- Risco de regressão.
- Testes existentes relacionados.

Diferencie arquivos existentes de arquivos cuja criação poderá ser avaliada em A3.

Não crie antecipadamente a estrutura da nova feature.

## 15. Evidências da investigação

Fundamente as conclusões com referências verificáveis.

Sempre que possível, informe:

- Caminho do arquivo.
- Classe, método, componente ou símbolo.
- Intervalo de linhas relevante.
- Comportamento observado.

Classifique as informações como:

- Confirmada no código.
- Confirmada na documentação.
- Inferência técnica.
- Não localizada.
- Dependente de validação futura.

Não apresente suposições como fatos.

Não reproduza credenciais, tokens ou dados sensíveis encontrados durante a investigação.

## 16. Entrega documental

Utilize como referência o template:

docs/templates/technical-investigation.md

Autorizo exclusivamente a criação ou atualização de:

docs/work-items/STRY00144093/technical-investigation.md

O documento deverá conter:

1. Identificação da HU e versão da investigação.
2. Pré-condições verificadas.
3. Resumo executivo.
4. Arquitetura frontend atual.
5. Investigação da tela Relatório de Remessas.
6. Componentes visuais reutilizáveis.
7. Padrões das features de referência.
8. Infraestrutura HTTP.
9. Contratos e modelos.
10. Controle de acesso Matriz.
11. Mecanismos de download.
12. Alternativas de simulação.
13. Gestão de estado e concorrência.
14. Infraestrutura de testes.
15. Mapeamento de arquivos.
16. Divergências e dependências externas.
17. Riscos de regressão.
18. Evidências técnicas.
19. Questões pendentes.
20. Recomendações para A3.

Identifique o documento como:

A2 — Investigação Técnica Integrada — v0.1.

Estado: AGUARDANDO APROVAÇÃO.

Após gravar o documento, releia integralmente seu conteúdo e confirme a persistência.

Caso a edição não seja possível, apresente o relatório completo no chat e informe a limitação.

## 17. Relatório final no chat

Apresente:

- Resumo das principais descobertas.
- Arquivos mais relevantes.
- Componentes reutilizáveis.
- Padrões arquiteturais identificados.
- Situação da configuração HTTP.
- Controle de acesso Matriz.
- Alternativas de integração da nova aba.
- Alternativas de mocks.
- Riscos e bloqueadores.
- Questões que exigem minha decisão.
- Confirmação da persistência documental.
- Recomendação sobre a possibilidade de aprovação da A2.

Não repita questões já resolvidas na A1 v0.4.

## 18. Restrições

- Não altere código-fonte.
- Não altere configurações do projeto.
- Não altere instructions, agents ou skills.
- Não altere approvals.md.
- Não altere documentos aprovados da A1.
- Não instale dependências.
- Não execute testes ou builds.
- Não realize chamadas HTTP reais.
- Não execute o backend.
- Não utilize SQL ou armazenamento alternativo.
- Não faça commit ou push.
- Não implemente a funcionalidade.
- Não aprove A2 automaticamente.
- Não inicie A3.
- Não produza o planejamento arquitetural definitivo.

Preserve alterações locais preexistentes.

Ao finalizar, aguarde minha avaliação e aprovação explícita da A2.