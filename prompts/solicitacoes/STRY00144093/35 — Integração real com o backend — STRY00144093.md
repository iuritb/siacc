# STRY00144093 — Integração real com o backend — 

## 1. Autorização e objetivo

Por decisão expressa do responsável, antecipar a etapa A6 — Integração real com o backend — em relação à revisão técnica independente consolidada e à aceitação técnica A5.

O objetivo é estabelecer e validar a comunicação efetiva entre a funcionalidade Retorno Consolidado e o backend publicado do Pix Automático.

A implementação dos incrementos INC-01 a INC-06 foi concluída, permanecendo pendente de aprovação formal.

A antecipação de A6 não elimina as validações anteriores previstas nem representa aprovação automática da implementação.

## 2. Referências obrigatórias

Consultar as instruções do repositório, as skills aplicáveis e os documentos da HU em `docs/work-items/STRY00144093/`, especialmente:

- approvals.md;
- consolidated-implementation-report.md;
- backend-contract.md;
- backend-divergences.md;
- plano de testes de integração;
- arquitetura A3 v0.3;
- requisitos A1 v0.4;
- decisões DF-01 a DF-08;
- decisões DA-C01 a DA-C08;
- ressalvas RP-01 a RP-08;
- divergências D01 a D06.

Registrar a antecipação de A6 no histórico de decisões, sem aprovar formalmente A4 ou A5.

## 3. Verificação inicial

Identificar:

- branch e HEAD;
- estado Git;
- arquivos modificados e não rastreados;
- configuração atual dos environments;
- configuração HTTP da funcionalidade;
- serviço HTTP;
- Query e Store;
- interceptor de simulação;
- integração com o componente Relatório de Remessas.

Preservar as alterações preexistentes.

Utilizar como referência os resultados finais da implementação:

- 162 suites aprovadas;
- 3004 testes aprovados;
- compilação TypeScript aprovada;
- build Angular aprovado;
- build Single-SPA aprovado.

Não repetir toda a revisão independente antes de iniciar a integração real.

## 4. Desativação da simulação

Confirmar que:

`retornoConsolidadoSimulationEnabled: false`

está configurado no environment utilizado para integração.

Verificar que nenhuma requisição real da funcionalidade será interceptada por fixtures ou respostas simuladas.

Confirmar que cabeçalhos exclusivos da simulação não são enviados ao backend real.

Não remover a infraestrutura de simulação.

Não implementar fallback automático para mocks em caso de falha real.

## 5. Identificação do ambiente real

Investigar a configuração existente de:

`environment.backendBatchRemessa`

Confirmar qual ambiente está efetivamente disponível e autorizado para testes de integração.

Priorizar o ambiente de desenvolvimento já configurado, desde que corresponda ao backend publicado e esteja autorizado para essa finalidade.

Não utilizar produção para testes.

Não inventar URLs, credenciais, tokens ou parâmetros.

Não modificar URLs de outros backends.

Caso a versão necessária do backend não esteja publicada, a URL não esteja disponível ou o ambiente não esteja acessível, registrar o bloqueador e solicitar exclusivamente a informação ou ação necessária para prosseguir.

## 6. Validação da consulta real

Validar o endpoint:

`GET /consulta/consolidado/{data}`

Verificar:

- composição da URL;
- formato yyyy-MM-dd;
- autenticação existente;
- autorização ACC_MATRIZ;
- status HTTP;
- Content-Type;
- estrutura efetiva do JSON;
- nomes dos campos;
- tipos dos campos;
- nulabilidade;
- serialização de datas e horários;
- identificadores numéricos;
- formatos CNAB retornados;
- comportamento de resultado vazio;
- tratamento de falhas.

Comparar a resposta efetivamente recebida com o contrato documentado.

Não modificar o contrato frontend apenas com base em hipóteses.

Não fabricar registros para demonstrar sucesso da integração.

## 7. Validação da interface com dados reais

Executar a funcionalidade no contexto suportado pelo projeto e pelo host Single-SPA.

Validar:

- acesso ao Relatório de Remessas;
- exibição da aba Consolidados;
- consulta por data;
- apresentação dos registros reais;
- seleção explícita de registro;
- preenchimento do card Retorno Consolidado;
- estados de carregamento;
- resultado vazio;
- tratamento de erros;
- preservação da aba Remessas.

Verificar os cinco campos da tabela e os cinco campos do card definidos na HU.

Preservar as decisões aprovadas sobre informações indisponíveis.

Não inventar Tipo de Remessa ou data da situação.

Não converter RETORNADO em DISPONÍVEL sem decisão expressa.

## 8. Validação do download real

Validar o endpoint:

`GET /consulta/consolidado/{id}/download`

Utilizar identificadores obtidos por consultas reais autorizadas.

Verificar:

- status HTTP;
- Content-Type;
- Content-Disposition;
- exposição do header pelo CORS;
- recebimento do Blob;
- determinação do nome do arquivo;
- disparo do download;
- integridade básica do conteúdo recebido;
- tratamento de respostas JSON ou HTML indevidas;
- comportamento diante de erros.

Confirmar separadamente CNAB-750 e CNAB-150, quando houver registros reais disponíveis.

Não fabricar conteúdo CNAB.

Não considerar CNAB-150 validado quando somente CNAB-750 estiver disponível.

Não executar operações de geração, alteração ou exclusão de registros no backend.

Utilizar exclusivamente as operações de consulta e download previstas no contrato.

## 9. Autenticação, autorização e CORS

Validar a comunicação utilizando o mecanismo de autenticação existente e autorizado.

Verificar o comportamento do frontend diante das respostas reais de autorização.

Confirmar a integração com o contexto do host.

Não alterar globalmente o sistema de autenticação.

Não desabilitar controles de segurança do navegador.

Não contornar CORS.

Não inserir credenciais diretamente no código.

Não registrar tokens, credenciais ou dados sensíveis nos relatórios.

Caso seja necessária uma ação manual do responsável em sessão autenticada, fornecer instruções objetivas e aguardar a execução.

## 10. Divergências contratuais

Comparar o comportamento observado com as divergências D01 a D06:

- D01: ausência da data da situação;
- D02: reconstrução do CNAB-150;
- D03: geração do CNAB-150;
- D04: ausência de Tipo de Remessa;
- D05: data de movimento e geração;
- D06: RETORNADO versus DISPONÍVEL.

Classificar cada divergência como:

- confirmada em integração real;
- não observada nas condições testadas;
- pendente de dados ou ambiente;
- resolvida mediante evidência efetiva.

Não declarar uma divergência resolvida apenas porque o frontend apresenta uma solução de contingência.

## 11. Ajustes de integração

Realizar exclusivamente ajustes pontuais no frontend que sejam necessários para adequação ao comportamento real comprovado e que preservem os requisitos aprovados.

Priorizar:

- configuração da URL;
- composição das requisições;
- interpretação da serialização;
- tratamento de respostas;
- compatibilidade de headers;
- integração do download.

Preservar a arquitetura, a infraestrutura de simulação, os testes e os comportamentos existentes.

Não modificar o backend.

Não alterar decisões de negócio.

Não ampliar permissões.

Não enfraquecer validações para aceitar respostas incompatíveis.

Caso seja necessária alteração material de contrato, arquitetura ou requisito, registrar a divergência e solicitar decisão antes de implementar essa alteração.

## 12. Validação após ajustes

Para cada ajuste realizado:

- identificar a evidência real que motivou a alteração;
- registrar os arquivos modificados;
- complementar os testes automatizados;
- executar os testes direcionados;
- confirmar compilação;
- verificar o mínimo de 80% por arquivo executável alterado e métrica aplicável;
- repetir o cenário real correspondente.

Caso existam alterações no código, executar ao final:

`npx --no-install tsc --noEmit -p tsconfig.spec.json`

`npm test`

`npm run ng -- build`

`npm run build:single-spa:siacc-pixautomatico-frontend`

Preservar os artefatos de execução.

A revisão técnica independente consolidada será realizada posteriormente.

## 13. Evidências da integração real

Registrar cada cenário executado contendo:

- identificador;
- ambiente;
- data da execução;
- endpoint;
- método HTTP;
- resultado esperado;
- resultado observado;
- status HTTP;
- evidência sanitizada;
- conclusão;
- limitações.

Distinguir claramente:

- comportamento inspecionado no código;
- comportamento comprovado por teste automatizado;
- comportamento simulado;
- comportamento efetivamente observado no backend real.

Não apresentar resultados simulados como integração real.

Não incluir informações bancárias sensíveis, credenciais ou tokens nas evidências.

## 14. Entrega

Criar:

`docs/work-items/STRY00144093/real-backend-integration-report.md`

O relatório deverá conter:

1. Resumo executivo.
2. Autorização para antecipação de A6.
3. Estado inicial da implementação.
4. Ambiente utilizado.
5. Configuração HTTP.
6. Confirmação da desativação da simulação.
7. Resultados da consulta real.
8. Resultados da interface com dados reais.
9. Resultados do download real.
10. Autenticação, autorização e CORS.
11. Avaliação das divergências D01 a D06.
12. Ajustes realizados.
13. Arquivos alterados.
14. Testes e builds executados.
15. Evidências sanitizadas.
16. Cenários não executados e respectivas razões.
17. Pendências externas.
18. Parecer conclusivo.

Utilizar exclusivamente um dos pareceres:

- INTEGRAÇÃO REAL VALIDADA.
- INTEGRAÇÃO REAL PARCIALMENTE VALIDADA.
- INTEGRAÇÃO REAL NÃO VALIDADA — CORREÇÕES NECESSÁRIAS.
- INTEGRAÇÃO REAL BLOQUEADA — DEPENDÊNCIA EXTERNA.

Não declarar validação integral quando existirem cenários obrigatórios ainda não comprovados.

## 15. Restrições finais

Não realizar commit ou push.

Não instalar dependências.

Não executar operações destrutivas.

Não modificar o backend.

Não aprovar autonomamente A4, A5 ou A6.

Não iniciar a revisão técnica independente consolidada nesta atividade.

Concluir a integração real até o limite permitido pela disponibilidade efetiva do ambiente e dos dados.

Após a entrega, aguardar a avaliação do responsável.