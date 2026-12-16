# STRY00144093 — Implementação completa da funcionalidade Retorno Consolidado

## 1. Objetivo

Implementar integralmente a funcionalidade frontend de consulta e download de arquivos consolidados CNAB do Pix Automático, correspondente à HU STRY00144093.

Concluir os incrementos INC-02, INC-03, INC-04, INC-05 e INC-06, respeitando a arquitetura, os requisitos, os contratos e as decisões técnicas anteriormente aprovadas.

A entrega deverá resultar em uma funcionalidade utilizável, integrada ao Relatório de Remessas, com testes automatizados e simulação HTTP controlada para desenvolvimento.

Não limitar a entrega à elaboração de planos, exemplos, esqueletos de código ou componentes parcialmente implementados.

## 2. Modelo consolidado de execução

A execução dos incrementos restantes depende de autorização expressa consolidada do responsável.

Verificar essa autorização antes de iniciar alterações.

Uma vez autorizada:

- Executar INC-02 a INC-06 sequencialmente.
- Elaborar internamente o planejamento técnico necessário para cada incremento.
- Não interromper a execução exclusivamente para solicitar aprovações intermediárias de rotina.
- Executar verificações técnicas ao concluir cada incremento.
- Corrigir problemas introduzidos pela própria implementação dentro do escopo autorizado.
- Prosseguir automaticamente quando os critérios técnicos intermediários estiverem atendidos.
- Interromper diante de bloqueador material, divergência contratual que exija decisão de negócio, alteração não autorizada ou impossibilidade de preservar os critérios técnicos.

A autorização consolidada não permite aprovação autônoma da implementação, homologação de negócio ou integração real com o backend.

## 3. Referências obrigatórias

Consultar integralmente as instruções do repositório, os agentes, as skills aplicáveis e a documentação da HU em `docs/work-items/STRY00144093/`.

Identificar e consultar especialmente:

- Análise de requisitos A1 v0.4.
- Investigação técnica A2 v0.2.
- Arquitetura e planejamento A3 v0.3.
- `approvals.md`.
- `feature-technical-design.md`.
- `inc-01-implementation-plan.md`.
- `inc-01-sanitation-plan.md`.
- `inc-01-residual-sanitation-plan.md`.
- `backend-contract.md`.
- `backend-divergences.md`.
- Cenários de simulação.
- Plano de testes de integração.
- Decisões DF-01 a DF-08.
- Decisões DA-C01 a DA-C08.
- Ressalvas RP-01 a RP-08.
- Divergências D01 a D06.
- Resultados da atividade 33.

Não substituir requisitos aprovados por interpretações próprias.

Em caso de conflito documental, identificar a decisão expressa mais recente e sua abrangência. Não presumir autorização ausente.

## 4. Gate inicial — verificação do INC-01

Antes de implementar os incrementos restantes:

1. Identificar branch, HEAD, estado Git e alterações preexistentes.
2. Verificar a integridade dos dez arquivos do INC-01.
3. Confirmar a preservação do HTML legado corrigido pela MC-01.
4. Conferir as referências pós-SR-B.
5. Inspecionar os contratos, helpers, configuração e serviço HTTP existentes.
6. Verificar os resultados finais do SR-01.
7. Confirmar a existência das evidências direcionadas e integrais.
8. Confirmar a compilação e a execução das três specs do INC-01.

Referências finais dos arquivos alterados no SR-B:

| Arquivo | Bytes | SHA-256 |
|---|---:|---|
| retorno-consolidado-http.config.ts | 2497 | 435622B0A9579DA9B2852D27117AA174CBDFEEFBE0789DF147CFF789A245E9D5 |
| retorno-consolidado-http.config.spec.ts | 5222 | A809ADD89119F0FFFD7E7D72C80BBE6B52805FD153BB552A519DAA59F5B36701 |

Os demais arquivos deverão corresponder às referências históricas pós-SR-A.

A referência correta do modelo de domínio é:

`A3C725ECF4B3842BC8DD4FFB70DB7FB6E6DA5F0C5B3B039264E802341DBF0E49`

Não utilizar a transcrição incorreta de 69 caracteres apresentada no relatório da atividade 33.

Não substituir hashes esperados por hashes observados.

Resultados de referência da atividade 33:

- 182 testes direcionados aprovados.
- 157 suites e 2944 testes aprovados na regressão integral.
- Cobertura individual mínima atendida.
- Compilação TypeScript aprovada.
- Ambos os builds aprovados.
- XML reportado válido e sem U+0000.

Complementar as ressalvas RFN-01 a RFN-04 mediante conferência das evidências e consolidação documental.

Não repetir integralmente o saneamento sem necessidade técnica demonstrada.

Se a autorização consolidada do responsável permitir prosseguimento condicionado à verificação técnica inicial, prosseguir somente após atendimento desse controle.

Não registrar aprovação formal do INC-01 que não tenha sido concedida.

## 5. Requisitos arquiteturais permanentes

Respeitar:

- Angular 16.
- TypeScript e templates em modo strict.
- Angular Signals para gerenciamento de estado.
- RxJS e HttpClient para comunicação HTTP.
- ChangeDetectionStrategy.OnPush.
- Injeção de dependências compatível com o projeto.
- Organização em domain, application e presentation conforme arquitetura aprovada.
- Componentes, serviços e padrões existentes.
- SIDSC, Angular Material e demais bibliotecas já utilizadas.
- Formatação pt-BR e padrão de datas do projeto.
- Arquitetura Single-SPA.
- Contexto e rotas dinâmicas existentes.

Não introduzir:

- NgRx.
- Dependências adicionais.
- Sintaxe exclusiva de Angular 17 ou posterior.
- Nova arquitetura global.
- Refatoração generalizada.
- Alterações desnecessárias em serviços compartilhados.
- Duplicação de contratos ou regras de negócio.

Reutilizar o INC-01 implementado.

## 6. INC-02 — Camada de aplicação

Implementar a Query, Gateway quando previsto, Store e demais elementos da camada de aplicação definidos na arquitetura aprovada.

### 6.1. Consulta

Consumir o serviço HTTP do INC-01.

Validar e normalizar a resposta desconhecida mediante os helpers existentes.

Representar explicitamente:

- carregamento;
- resultado válido;
- resultado vazio;
- erro técnico;
- erro contratual;
- ausência de autorização;
- seleção atual.

Não utilizar respostas parcialmente inválidas como resultados válidos.

Não inventar valores para campos ausentes.

### 6.2. Gerenciamento de estado

Utilizar Signals privados, exposição somente leitura e computed quando apropriado.

Preservar:

- data inicial correspondente ao dia atual;
- data de consulta independente da aba Remessas;
- limpeza da seleção ao iniciar nova consulta;
- limpeza dos dados anteriores conforme decisões aprovadas;
- ausência de seleção automática indevida;
- card oculto sem seleção válida;
- preservação do estado durante a existência do componente;
- reinicialização quando destruído, conforme arquitetura aprovada.

### 6.3. Concorrência

Impedir que respostas antigas sobrescrevam resultados de consultas mais recentes.

Garantir cancelamento e descarte seguro de resultados obsoletos.

Impedir que finalizações antigas alterem o estado de carregamento de operações atuais.

Testar explicitamente consultas consecutivas e respostas fora de ordem.

### 6.4. Permissões

Aplicar exclusivamente a regra ACC_MATRIZ aprovada para a funcionalidade Consolidados.

Utilizar os mecanismos existentes de identificação de permissões, preservando as funcionalidades legadas.

Tratar ausência, corrupção ou inconsistência dos dados de sessão de maneira segura.

Tratar HTTP 403 conforme RP-04:

- invalidar o acesso à funcionalidade;
- limpar os dados protegidos;
- impedir reativação indevida pelo mesmo contexto de autenticação;
- preservar a invalidação durante o ciclo de vida definido para o componente pai.

Não alterar globalmente o sistema de autenticação.

### 6.5. Testes

Cobrir Query, Store, permissões, concorrência, erros, estados vazios e cancelamentos.

Concluir as verificações intermediárias antes de iniciar INC-03.

## 7. INC-03 — Simulação HTTP controlada

Implementar o mecanismo de simulação aprovado para desenvolvimento e testes.

A simulação deverá interceptar exclusivamente os endpoints previstos da funcionalidade.

Preservar o serviço HTTP real e o fluxo Contract-First.

Implementar os cenários documentados, incluindo:

- ambos os formatos CNAB;
- somente CNAB-750;
- somente CNAB-150;
- múltiplos convênios;
- resultado vazio;
- carregamento;
- campos nulos;
- falha de consulta;
- ausência de autorização;
- download bem-sucedido;
- falha de download;
- consultas consecutivas.

Distinguir cenários comprovados pelo backend daqueles destinados à validação de comportamentos futuros, especialmente CNAB-150.

A simulação deverá:

- permanecer desativada por padrão;
- possuir ativação explícita de desenvolvimento;
- apresentar identificação visual quando ativa;
- respeitar a configuração aprovada;
- não funcionar como fallback silencioso;
- não substituir erros reais por respostas simuladas;
- não interceptar chamadas externas ao escopo;
- não introduzir dados simulados em produção.

Demonstrar que as configurações de produção não incluem providers ativos de simulação nem referências diretas ou indiretas às fixtures, conforme RP-05.

Não considerar exclusivamente o sucesso do build como prova desse isolamento.

Não criar rotas temporárias ou telas de demonstração desnecessárias.

## 8. INC-04 — Interface gráfica completa

Implementar a apresentação da funcionalidade Retorno Consolidado conforme requisitos aprovados e padrões visuais existentes.

### 8.1. Aba Consolidados

Preparar a apresentação para integração à aba Consolidados do Relatório de Remessas.

Utilizar os componentes SIDSC e Angular Material adequados, respeitando os padrões existentes.

A integração definitiva com o componente legado ocorrerá no INC-06.

### 8.2. Consulta por data

Disponibilizar a consulta por data conforme A1 e A3.

Utilizar data inicial correspondente ao dia atual.

Não compartilhar indevidamente o estado do filtro de data da aba Remessas.

Não introduzir filtros, campos ou regras de pesquisa não aprovados.

### 8.3. Tabela de resultados

Apresentar os campos previstos na HU:

- Tipo de Remessa.
- Arquivo, com ação de download.
- Convênio.
- Sequencial.
- Data/hora da situação.

Aplicar DF-02 e DF-04:

- não fabricar o Tipo de Remessa;
- não inferir esse tipo a partir do formato CNAB;
- utilizar a indicação de indisponibilidade aprovada;
- não fabricar a data da situação;
- apresentar somente a informação temporal efetivamente recebida.

Preservar os valores originais recebidos quando não houver transformação expressamente aprovada.

### 8.4. Card Retorno Consolidado

Exibir o card somente após seleção explícita de um registro válido.

Apresentar:

- Nome.
- Tipo.
- Situação.
- Data do processamento.
- Hora do processamento.

Utilizar os dados recebidos do backend.

Não substituir RETORNADO por DISPONÍVEL sem decisão aprovada.

Não criar endpoint de detalhes inexistente.

Utilizar o registro selecionado da consulta.

### 8.5. Estados visuais

Implementar adequadamente:

- carregamento;
- resultado vazio;
- resultado com dados;
- erro de consulta;
- ausência de autorização;
- campos indisponíveis;
- seleção e ausência de seleção;
- feedback de operações.

Preservar acessibilidade, navegação por teclado, identificação de ações e padrões visuais do projeto.

### 8.6. Testes

Cobrir renderização, interação, seleção, mudança de data, estados, permissões e comunicação com a camada de aplicação.

## 9. INC-05 — Download de arquivos

Implementar o fluxo completo de download a partir da coluna Arquivo.

Utilizar exclusivamente o endpoint contratado:

`GET /consulta/consolidado/{id}/download`

Consumir a resposta como Blob e preservar os headers recebidos.

Separar:

- recebimento do arquivo;
- validação da resposta;
- determinação do nome;
- disparo do download no navegador;
- feedback da operação.

### 9.1. Nome do arquivo

Aplicar a precedência aprovada:

1. `filename*` válido do Content-Disposition.
2. `filename` válido do Content-Disposition.
3. Nome válido recebido no DTO.

Não inventar nome genérico nem extensão local.

Se nenhum nome válido estiver disponível, produzir erro tratado.

### 9.2. Validação da resposta

Rejeitar respostas identificáveis como JSON ou HTML indevidamente retornadas como arquivo, inclusive em respostas HTTP 200.

Não converter mensagens de erro em arquivos para download.

Tratar falhas HTTP e respostas incompatíveis com o contrato.

Não fabricar conteúdo CNAB.

Não introduzir bloqueio artificial ao CNAB-150.

Não implementar regra de disponibilidade baseada em situação não prevista no contrato.

### 9.3. Disparo no navegador

Utilizar mecanismos compatíveis com os padrões existentes.

Garantir liberação de object URLs e limpeza de recursos, inclusive em caminhos de erro.

Não declarar que o arquivo foi efetivamente salvo no dispositivo.

O feedback deverá representar corretamente que o download foi iniciado.

Controlar o estado da operação por identificador do registro, sem alterar indevidamente a seleção da tabela.

### 9.4. Testes

Cobrir:

- recebimento válido;
- headers disponíveis e ausentes;
- precedência de nomes;
- nomes inválidos;
- fallback permitido;
- respostas JSON e HTML;
- falhas HTTP;
- falhas no disparo;
- liberação de recursos;
- operações consecutivas;
- ambos os formatos CNAB.

## 10. INC-06 — Integração definitiva

Integrar a funcionalidade completa ao Relatório de Remessas.

### 10.1. Substituição do protótipo

Identificar os elementos existentes do protótipo Consolidados.

Substituir exclusivamente a implementação provisória relacionada à funcionalidade.

Remover dados estáticos e comportamentos simulados antigos que forem efetivamente substituídos pela nova implementação.

Não remover elementos compartilhados ou necessários à aba Remessas.

Não preservar código morto do protótipo sem justificativa.

### 10.2. Integração com abas

Preservar a aba Remessas e todos os seus comportamentos.

Disponibilizar a aba Consolidados exclusivamente aos usuários autorizados pela regra ACC_MATRIZ.

Preservar:

- consulta de remessas;
- filtros legados;
- seleção de remessas;
- paginação;
- detalhes;
- ocorrências;
- situações;
- restauração de estado;
- atualização automática;
- contexto de navegação Single-SPA.

### 10.3. Integração Angular

Registrar componentes, providers e demais elementos necessários conforme a arquitetura existente.

Alterar AppModule, template legado e componente pai somente nos pontos indispensáveis à integração autorizada.

Não criar rotas independentes para a funcionalidade quando não previstas.

Não alterar o bootstrap Single-SPA ou a estratégia de rotas dinâmicas.

Preservar a correção estrutural realizada pela MC-01.

### 10.4. Regressão

Complementar os testes legados estritamente necessários para comprovar a integração.

Não enfraquecer testes existentes.

Comprovar que a nova funcionalidade não introduz regressões na aba Remessas.

## 11. Contrato backend obrigatório

Preservar os endpoints:

- `GET /consulta/consolidado/{data}`
- `GET /consulta/consolidado/{id}/download`

Preservar os tipos, campos, nulabilidade, validações e decisões documentadas no INC-01.

A origem da URL permanece a configuração existente baseada em `environment.backendBatchRemessa`, sujeita à confirmação futura do ambiente publicado.

Não criar endpoints adicionais.

Não inventar parâmetros de paginação ou filtros.

Não adicionar campos inexistentes ao DTO.

Não realizar integração HTTP real nesta atividade.

## 12. Divergências e pendências externas

Preservar o registro das divergências D01 a D06.

Não declarar resolvidos pelo frontend:

- ausência da data da situação;
- limitações da reconstrução do CNAB-150;
- limitações da geração do CNAB-150;
- ausência de Tipo de Remessa;
- divergência entre data de movimento e geração;
- divergência entre RETORNADO e DISPONÍVEL.

Preservar as pendências de confirmação da URL publicada, serialização efetiva, autenticação, CORS, exposição de Content-Disposition e comportamento real do backend.

Distinguir comportamento implementado, comportamento simulado e comportamento efetivamente comprovado em integração real.

## 13. Controle intermediário de cada incremento

Ao concluir cada incremento:

1. Verificar o escopo alterado.
2. Revisar o código produzido.
3. Executar os testes direcionados correspondentes.
4. Confirmar compilação.
5. Verificar os critérios técnicos aplicáveis.
6. Registrar resultados e decisões técnicas.
7. Corrigir falhas introduzidas dentro do escopo autorizado.
8. Prosseguir ao próximo incremento somente após superar bloqueadores materiais.

Não produzir um novo documento extenso de planejamento para cada incremento.

Manter registro consolidado e rastreável das atividades.

## 14. Validação final consolidada

Após concluir INC-02 a INC-06, executar todas as verificações finais.

### 14.1. Compilação

Executar:

`npx --no-install tsc --noEmit -p tsconfig.spec.json`

`npx --no-install tsc --noEmit --listFiles -p tsconfig.spec.json`

Demonstrar que todos os arquivos relevantes são efetivamente alcançados pelas validações apropriadas.

### 14.2. Testes direcionados

Identificar e executar todas as specs da nova funcionalidade e as specs legadas afetadas.

Preservar as specs do INC-01.

### 14.3. Cobertura

Demonstrar pelo menos 80% em cada métrica aplicável de cada arquivo executável criado ou alterado.

Apresentar individualmente:

- statements;
- branches;
- functions;
- lines.

Utilizar o relatório textual do Jest para statements e os registros correspondentes do LCOV para as demais métricas.

Não utilizar cobertura global como substituto da cobertura individual.

Não excluir código executável artificialmente.

### 14.4. Regressão integral

Executar:

`npm test`

Registrar quantidade de suites, testes, cobertura global, falhas, avisos e código de saída.

Reconciliar as diferenças em relação à baseline de 157 suites e 2944 testes.

### 14.5. Builds

Executar:

`npm run ng -- build`

`npm run build:single-spa:siacc-pixautomatico-frontend`

Confirmar sucesso dos dois builds.

Verificar a ausência de regressões NG5002 e problemas introduzidos pela implementação.

### 14.6. Isolamento da simulação

Demonstrar a ausência da simulação nas configurações de produção, conforme arquitetura aprovada.

Apresentar evidência estrutural da configuração, dos providers e das dependências relevantes.

### 14.7. Evidências

Preservar separadamente os resultados direcionados e integrais.

Validar LCOV e XML.

Registrar tamanhos, hashes SHA-256 completos e identificação das execuções.

Não editar manualmente artefatos gerados.

Não declarar Quality Gate SonarQube aprovado sem execução efetivamente comprovada.

## 15. Rastreabilidade e critérios de aceitação

Apresentar matriz consolidada relacionando:

- requisitos da HU;
- CA01 e CA02;
- decisões DF;
- decisões arquiteturais;
- ressalvas RP;
- divergências D01 a D06;
- componentes implementados;
- testes correspondentes;
- evidências;
- limitações.

Não declarar CA01 integralmente comprovado em ambiente real quando o comportamento de ambos os formatos estiver demonstrado apenas por simulação.

Não declarar homologação de negócio.

## 16. Controle de alterações

Registrar estado Git inicial e final.

Identificar arquivos criados, modificados e removidos.

Justificar cada alteração relevante.

Preservar alterações preexistentes não relacionadas à HU.

Não utilizar exclusivamente git diff para comprovar a integridade de arquivos não rastreados ou ignorados.

Atualizar os registros documentais necessários da HU, preservando o histórico e distinguindo estados históricos de estados vigentes.

Não alterar as instruções globais, agentes ou skills para flexibilizar os critérios desta atividade.

## 17. Restrições

Não executar:

- instalação ou atualização de dependências;
- alterações globais não autorizadas;
- alterações em configurações Jest ou Sonar para reduzir exigências;
- refatorações externas à HU;
- integração HTTP real;
- commit ou push;
- operações destrutivas;
- homologação de negócio;
- aprovação autônoma de incrementos;
- encerramento formal de A4;
- execução de A5 ou A6.

## 18. Entrega obrigatória

Produzir um relatório consolidado contendo:

1. Resumo executivo.
2. Autorização aplicada.
3. Resultado da verificação inicial do INC-01.
4. Tratamento de RFN-01 a RFN-04.
5. Implementação INC-02.
6. Implementação INC-03.
7. Implementação INC-04.
8. Implementação INC-05.
9. Implementação INC-06.
10. Decisões técnicas adotadas.
11. Arquivos criados, alterados e removidos.
12. Testes por incremento.
13. Cobertura individual.
14. Regressão integral.
15. Compilação.
16. Builds.
17. Isolamento da simulação.
18. Matriz de requisitos e critérios de aceitação.
19. Evidências de integridade.
20. Pendências externas.
21. Limitações e riscos.
22. Orientações para execução local da funcionalidade.
23. Parecer técnico final.

Disponibilizar os arquivos implementados, as evidências de execução e os registros documentais atualizados.

Utilizar exclusivamente um dos pareceres:

- FUNCIONALIDADE COMPLETA IMPLEMENTADA — APTA À REVISÃO TÉCNICA INDEPENDENTE.
- FUNCIONALIDADE IMPLEMENTADA COM PENDÊNCIAS — NÃO APTA À REVISÃO CONCLUSIVA.
- IMPLEMENTAÇÃO BLOQUEADA.

Não interromper a atividade após concluir somente um incremento, salvo bloqueador material.

O objetivo desta autorização consolidada é concluir a implementação frontend integral da STRY00144093.

Após a entrega, aguardar revisão técnica independente e decisão expressa do responsável.

## 19. Autorização expressa do responsável — 16/12/2026

Aceito as ressalvas documentais RFN-01 a RFN-04 da atividade 33. Autorizo a mudança para o modelo consolidado de implementação da STRY00144093 e a execução sequencial completa dos incrementos INC-02 a INC-06, condicionada à verificação técnica inicial satisfatória do INC-01 e à preservação dos critérios aprovados.

Autorizo o prosseguimento sem aprovações intermediárias individuais, desde que não existam bloqueadores materiais.

A aprovação formal da implementação completa permanece condicionada à revisão técnica independente final e à minha decisão expressa.

A5 e A6 permanecem pendentes.

Registrar esta autorização em `docs/work-items/STRY00144093/approvals.md`, preservando o histórico das decisões anteriores.

Esta autorização substitui exclusivamente a exigência de aprovações intermediárias individuais dos incrementos INC-02 a INC-06. Todas as demais restrições técnicas, contratuais, arquiteturais e de qualidade permanecem vigentes.

Iniciar a execução pelo gate de verificação técnica do INC-01 e, quando satisfatório, prosseguir com a implementação completa conforme este prompt.