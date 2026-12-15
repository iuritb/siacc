# STRY00144093 — Revisão complementar da A2 v0.1

Após avaliação da resposta e do documento technical-investigation.md, considero a investigação técnica satisfatória, condicionada aos ajustes complementares descritos abaixo.

Autorizo exclusivamente a revisão documental da A2 e as investigações adicionais necessárias para esclarecer esses pontos.

Utilize o SIACC Copilot Development Kit v1.1.1 e as skills:

- feature-investigation
- backend-contract-analysis
- api-integration

Preserve as evidências e conclusões válidas da investigação anterior.

Não repita integralmente a investigação já realizada.

## RT-01 — Revisão da classificação dos bloqueadores

Revise a seção de classificação de bloqueadores, restrições e dependências externas.

A estratégia Contract-First foi formalmente aprovada para permitir o desenvolvimento frontend mesmo sem disponibilidade do backend real.

Diferencie:

- Bloqueadores efetivos de planejamento.
- Bloqueadores efetivos de implementação.
- Dependências externas de configuração.
- Pendências de validação da integração real.
- Impedimentos à aceitação integral da HU.

Reavalie especificamente:

- URL base não confirmada.
- Serialização de LocalDateTime e LocalTime.
- Nulabilidade.
- Precisão dos identificadores Long.
- CORS.
- Exposição de Content-Disposition.
- Suporte real ao CNAB-150.
- Correspondência semântica de Tipo de Remessa.

Não classifique automaticamente uma pendência de validação real como impedimento ao desenvolvimento.

Identifique quais partes podem ser desenvolvidas com contratos provisórios explícitos, configuração injetável e mocks isolados.

Não declare que todas as limitações estão resolvidas.

## RT-02 — Investigação complementar da URL base

Cruze as evidências existentes sobre:

- environment.backendBatchRemessa.
- Endpoint atual GET /consulta/remessa/{data}.
- Projeto backend SIACC-pixautomatico-batch-remessa.
- RemessaResource.java, conforme investigação backend documentada.
- GET /consulta/consolidado/{data}.
- GET /consulta/consolidado/{id}/download.

Investigue os arquivos de configuração, serviços, environments e placeholders de publicação disponíveis no repositório frontend.

Verifique se existem evidências adicionais de que backendBatchRemessa corresponde ao mesmo serviço responsável pelos endpoints de consolidados.

Classifique separadamente:

1. Correspondência entre o projeto backend e o serviço utilizado pelo frontend.
2. Correspondência da propriedade de configuração.
3. URL efetiva em cada ambiente.
4. Disponibilidade dos novos endpoints em ambiente publicado.

Caso não seja possível confirmar alguma dessas informações, registre a evidência disponível e o grau de incerteza.

Não invente URLs.

Não realize chamadas HTTP.

Não reproduza credenciais ou informações sensíveis.

## RT-03 — Controle de acesso da funcionalidade completa

Revise a investigação do perfil Matriz.

A autorização backend exige ACC_MATRIZ nos endpoints de consulta e download.

Portanto, considere o controle de acesso de toda a funcionalidade de consolidados, não apenas do card Retorno Consolidado.

Investigue:

- Visibilidade atual da aba Consolidados.
- Visibilidade da tabela e dos filtros.
- Possibilidade de iniciar consultas sem ACC_MATRIZ.
- Possibilidade de acionar downloads sem ACC_MATRIZ.
- Comportamento do helper compartilhado diante de token ausente, inválido ou sem roles.
- Possibilidade de reutilizar verificarUsuarioMatrizConsolidado() ou helper equivalente.
- Tratamento de HTTP 403.

Não reutilize o fallback permissivo de verificarUsuario().

Não considere ACC_ADMIN ou ACC_GESTOR equivalentes a ACC_MATRIZ.

Preserve o comportamento legado da aba Remessas.

Reserve a decisão definitiva de visibilidade da aba e composição do controle de acesso para A3.

## RT-04 — Validação dos comandos de testes

Releia package.json, angular.json, jest.config.ts e demais configurações pertinentes.

Confirme a existência e o conteúdo dos scripts citados no relatório:

- npm test
- npm test -- --runTestsByPath
- npm run test:coverage
- npm run ng -- build
- npm run build:single-spa:siacc-pixautomatico-frontend

Diferencie:

- Scripts efetivamente declarados.
- Comandos derivados de scripts existentes.
- Comandos possíveis via Angular CLI.
- Comandos não disponíveis.
- Comandos cuja execução ainda não foi validada.

Verifique se npm run build depende de um target Angular de testes inexistente.

Corrija eventuais inconsistências no relatório.

Registre que a cobertura mínima de 80% por arquivo de código alterado é uma exigência de qualidade do projeto, e não um critério funcional da HU.

Não execute testes, builds ou cobertura.

## RT-05 — Complementação das alternativas de mocks

Revise a seção de alternativas de simulação.

Diferencie explicitamente:

- Mocks para testes unitários.
- Mocks para execução visual durante o desenvolvimento.
- Mocks que substituem o gateway.
- Mocks que interceptam a camada HTTP.
- Backend simulado externo.

Avalie adicionalmente a viabilidade de um interceptor HTTP exclusivo de desenvolvimento, caso a integração utilize HttpClient.

Considere que um interceptor Angular não intercepta chamadas realizadas diretamente por fetch.

Para cada alternativa, registre:

- Possibilidade de executar visualmente a feature.
- Capacidade de exercitar o serviço HTTP real do frontend.
- Simulação de JSON, Blob, headers e erros.
- Necessidade de dependências adicionais.
- Isolamento de produção.
- Impacto na autenticação.
- Facilidade de substituição pelo backend real.

Não apresente HttpTestingController como mecanismo de simulação para execução normal da aplicação.

Diferencie testes de contrato simulado de validação real de rede, CORS e autenticação.

Preserve a proibição de fallback silencioso para mocks.

Não escolha a estratégia definitiva nesta etapa.

## RT-06 — Investigação do protótipo existente

Investigue complementarmente o protótipo de consolidados encontrado em RelatorioRemessaComponent.

Identifique:

- Interfaces locais.
- Variáveis de estado.
- Dados sintéticos.
- Métodos exclusivos do protótipo.
- Trechos do template exclusivos de consolidados.
- Métodos e estados compartilhados com Remessas.
- Filtros existentes.
- Comportamento atual de seleção.
- Comportamento atual de download.
- Testes específicos do protótipo.
- Elementos que não correspondem aos requisitos aprovados.

Caso existam ferramentas de leitura do Git disponíveis e autorizadas, verifique se o protótipo está versionado ou se faz parte de alterações locais.

Utilize apenas operações de leitura.

Caso não seja possível determinar sua origem, registre a limitação e considere o código existente como trabalho a preservar até autorização explícita de substituição.

Identifique os pontos que poderão ser substituídos durante A4 e aqueles que precisam permanecer intactos.

Não remova nem modifique o protótipo.

## Orientação preliminar para A3

Registre como alternativa arquitetural candidata, ainda não aprovada:

- Preservar RelatorioRemessaComponent.
- Preservar o DscTabGroup existente.
- Preservar a aba Remessas.
- Incorporar um componente dedicado à nova feature na aba Consolidados.
- Avaliar store com provider local.
- Avaliar query/gateway com resultados tipados.
- Manter integração HTTP independente dos mocks.
- Evitar nova rota, novo tabgroup ou shell adicional sem justificativa.

Não transforme essa orientação em planejamento definitivo.

## Atualização documental

Autorizo exclusivamente a atualização de:

docs/work-items/STRY00144093/technical-investigation.md

Atualize a versão para:

A2 — Investigação Técnica Integrada — v0.2.

Mantenha o estado AGUARDANDO APROVAÇÃO.

Preserve as seções válidas da investigação anterior.

Acrescente um histórico de revisão contendo RT-01 a RT-06.

Para cada ponto revisado, registre:

- Evidência adicional encontrada.
- Correção realizada.
- Conclusão.
- Limitação remanescente.
- Impacto nas próximas etapas.

Diferencie fatos confirmados, inferências e hipóteses.

Após editar, releia integralmente o documento e confirme sua persistência.

## Relatório final esperado

Apresente:

1. Resultado de RT-01 a RT-06.
2. Evidências adicionais encontradas.
3. Correções documentais realizadas.
4. Situação de backendBatchRemessa.
5. Situação do controle de acesso.
6. Comandos de testes efetivamente confirmados.
7. Origem e dependências do protótipo.
8. Bloqueadores efetivos, caso existam.
9. Dependências externas remanescentes.
10. Questões reservadas para A3.
11. Confirmação da persistência de technical-investigation.md v0.2.
12. Recomendação sobre aprovação da A2.

## Restrições

- Não altere código-fonte.
- Não altere configurações.
- Não altere o protótipo existente.
- Não altere approvals.md.
- Não altere documentos aprovados da A1.
- Não altere instructions, agents ou skills.
- Não instale dependências.
- Não execute testes ou builds.
- Não realize chamadas HTTP reais.
- Não faça commit ou push.
- Não descarte alterações locais.
- Não aprove A2 automaticamente.
- Não inicie A3.
- Não implemente a funcionalidade.

Ao finalizar, aguarde minha aprovação explícita da A2 v0.2.