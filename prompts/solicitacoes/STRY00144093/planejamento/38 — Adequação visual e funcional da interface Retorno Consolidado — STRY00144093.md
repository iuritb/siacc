# 38 — Adequação visual e funcional da interface Retorno Consolidado — STRY00144093

## 1. Contexto

A funcionalidade Retorno Consolidado foi submetida a testes reais no ambiente de desenvolvimento após a atividade 37.

Resultados informados pelo responsável:

- Aba Consolidados apresentada corretamente.
- Consulta real com HTTP 200.
- Header Authorization Bearer presente.
- Resposta JSON contendo registros reais.
- Download funcional para CNAB-750 e CNAB-150.

A integração real apresentou resultado funcional favorável. Entretanto, foram identificadas necessidades de adequação visual e de usabilidade.

Esta atividade deve implementar os ajustes de interface solicitados, preservando integralmente os comportamentos funcionais já validados.

A aprovação técnica definitiva e o encerramento formal das etapas permanecem pendentes.

## 2. Referências obrigatórias

Consulte:

- Instruções vigentes do projeto.
- Skills feature-investigation, feature-design, feature-implementation e acceptance-validation.
- Documentação da STRY00144093.
- Análises A1, A2 e A3.
- Histórico de aprovações.
- Contrato do backend e divergências registradas.
- Relatórios das atividades de implementação, revisão e integração anteriores.
- Código atual de RelatorioRemessaComponent.
- Código atual da feature Retorno Consolidado.
- Referências visuais do Figma disponíveis para a HU.
- Componentes SIDSC e Angular Material já utilizados no projeto.

O código atual do repositório é a referência técnica para a implementação.

Não restaure versões anteriores de arquivos nem substitua alterações existentes indiscriminadamente.

## 3. Verificação inicial

Antes de editar:

1. Identifique branch, HEAD e estado do Git.
2. Identifique alterações preexistentes.
3. Inspecione a implementação atual do componente pai e da feature Retorno Consolidado.
4. Identifique o formulário superior, seus eventos, controles, estados e integração com Remessas.
5. Identifique o ciclo de vida das abas.
6. Identifique os componentes de tabela, paginação, seleção e estilos utilizados em Remessas.
7. Identifique o fluxo atual de consulta, atualização, seleção e download de Consolidados.
8. Registre os arquivos que deverão ser modificados.
9. Preserve as evidências de testes e cobertura anteriores antes de gerar novas evidências.

Não realize alterações no transporte HTTP validado na atividade 37.

## 4. UI-01 — Formulário compartilhado

Deve existir apenas um formulário de consulta por data, localizado no canto superior direito da tela Relatório de Remessas.

Remover da aba Consolidados:

- Campo de data próprio.
- Botão Atualizar próprio.
- Contêineres e espaçamentos exclusivos desses controles.
- Estados redundantes associados ao formulário removido.

O formulário superior deve controlar ambas as abas.

Requisitos:

- A data selecionada deve possuir uma única fonte de verdade.
- A aba Consolidados deve utilizar a data do formulário superior.
- A alteração da data deve atualizar a consulta da aba ativa, preservando o comportamento de consulta existente.
- O botão superior de atualização deve consultar a aba ativa.
- Ao alternar entre abas, garantir que os registros apresentados correspondam à data compartilhada.
- Evitar consultas duplicadas ou concorrentes desnecessárias.
- Não consultar Consolidados quando o usuário não possuir autorização.
- Preservar a inicialização, restauração de estado e comportamento legado de Remessas.
- Preservar os comportamentos dos controles Interação e Automático em Remessas.
- Não atribuir aos controles Interação e Automático novos efeitos em Consolidados sem fundamento nos requisitos.
- Preservar cancelamento de consultas, proteção contra respostas obsoletas e tratamento de erros.

Esta decisão substitui a decisão arquitetural anterior de datas independentes.

Registrar a alteração sem apagar o histórico anterior.

## 5. UI-02 — Adequação visual da tabela

Adequar a tabela de Consolidados ao padrão visual proposto no Figma e aos componentes efetivamente utilizados na aba Remessas.

Manter a ordem das colunas:

1. Tipo de Remessa.
2. Arquivo.
3. Convênio.
4. Sequencial.
5. Data/Hora Situação.

A tabela deve:

- Utilizar os componentes e estilos existentes no projeto, preferencialmente o mesmo padrão de tabela utilizado em Remessas.
- Ocupar a largura útil do contêiner.
- Apresentar cabeçalho, espaçamento, alinhamento, tipografia e altura de linhas consistentes com Remessas.
- Possuir tratamento adequado para nomes de arquivos extensos.
- Evitar sobreposição, corte indevido ou compressão excessiva de colunas.
- Preservar o link de download na coluna Arquivo.
- Apresentar o título e a data da lista de consolidados de forma coerente com o Figma.
- Preservar os estados de carregamento, vazio, erro e acesso negado.

Utilizar a largura disponível de maneira responsiva, sem alterar globalmente os estilos do sistema.

Não implementar filtros adicionais apenas por estarem representados no Figma.

Não modificar o contrato do backend para preencher informações indisponíveis.

## 6. Tratamento visual dos dados

Os dados reais examinados apresentam:

- tipoArquivo com valores como CNAB-750.
- situacao com valor RETORNADO.
- dataHoraProcessamento contendo data, hora e frações de segundo.
- dataHoraSituacao contendo apenas hora e frações de segundo.
- convenio disponível.
- sequencial ausente em registros reais examinados.

Preservar as decisões de tratamento de campos indisponíveis anteriormente aprovadas.

Não:

- Confundir tipoArquivo com Tipo de Remessa.
- Extrair sequencial do nome do arquivo.
- Inventar data para dataHoraSituacao.
- Substituir RETORNADO por DISPONÍVEL.
- Alterar o DTO para simular informações não retornadas.

Adequar a apresentação temporal:

- Datas em DD/MM/YYYY.
- Horas em HH:mm:ss.
- Data/Hora Situação deve apresentar somente a hora quando a data não estiver disponível.
- Não exibir frações de segundo na interface.
- Preservar os valores originais no modelo.
- Não realizar conversão de fuso horário para valores locais sem offset.

## 7. UI-03 — Paginação

Implementar paginação local da tabela de Consolidados.

O endpoint atual retorna a lista de registros sem paginação de servidor.

Utilizar preferencialmente o componente de paginação já empregado em Remessas.

Requisitos:

- Tamanho inicial de página de 10 registros.
- Opções de 10, 25 e 50 registros por página, salvo padrão institucional existente que justifique outra configuração.
- Apresentar quantidade total de registros.
- Permitir navegação entre páginas.
- Utilizar textos e controles em português.
- Preservar a ordenação retornada pelo backend.
- Não disparar novas requisições HTTP ao navegar entre páginas.
- Retornar à primeira página ao realizar nova consulta.
- Tratar corretamente listas vazias, página final incompleta e mudança de tamanho de página.
- Garantir funcionamento com centenas de registros.

Não criar endpoint de paginação nem adicionar parâmetros não previstos ao endpoint existente.

## 8. UI-04 — Destaque da linha selecionada

Ao selecionar um registro:

- Destacar visualmente toda a linha.
- Utilizar preferencialmente o mesmo padrão visual de seleção empregado em Remessas.
- Manter apenas um registro selecionado.
- Identificar a seleção pelo ID do registro.
- Atualizar o card Retorno Consolidado com os dados do registro selecionado.
- Preservar a seleção ao navegar entre páginas enquanto o registro continuar pertencendo ao resultado atual.
- Restaurar o destaque quando retornar à página que contém o registro selecionado.
- Limpar a seleção ao iniciar uma nova consulta.
- Limpar dados protegidos em caso de perda de autorização.

A seleção deve ser acessível por teclado e possuir indicação semântica apropriada.

Não selecionar automaticamente o primeiro registro.

O link de download deve continuar funcional independentemente da seleção da linha.

## 9. UI-05 — Rolagem automática

Após a seleção explícita de um registro:

1. Atualizar o estado de seleção.
2. Renderizar ou atualizar o card Retorno Consolidado.
3. Rolar suavemente o contêiner de rolagem apropriado até o card.

A rolagem deve ocorrer somente após o card estar disponível no DOM.

Utilizar mecanismos compatíveis com Angular 16 e com o ciclo de vida atual do componente.

Considerar scrollIntoView ou mecanismo equivalente, desde que adequado ao contêiner efetivamente utilizado pelo host.

Requisitos:

- Funcionar na primeira seleção.
- Funcionar na seleção de outro registro.
- Não ocorrer durante carregamento ou consulta automática.
- Não ocorrer ao alterar página.
- Não ocorrer ao clicar exclusivamente no link de download.
- Não ocorrer quando o card estiver ausente.
- Não provocar erros após destruição do componente.
- Respeitar preferências de movimento reduzido quando aplicável.
- Evitar temporizadores arbitrários e manipulações globais desnecessárias do DOM.

## 10. Card Retorno Consolidado

Preservar os cinco campos previstos na HU:

- Nome.
- Tipo.
- Situação.
- Data do processamento.
- Hora do processamento.

O card deve:

- Permanecer oculto até a seleção explícita.
- Apresentar exclusivamente os dados do registro selecionado.
- Utilizar o padrão visual do sistema.
- Posicionar-se abaixo da tabela e de seu paginador.
- Ser atualizado corretamente quando outro registro for selecionado.
- Preservar o comportamento de download existente, quando aplicável.

Não criar chamadas adicionais de consulta de detalhes.

## 11. Restrições arquiteturais

Preservar:

- Angular 16.
- Arquitetura baseada em Signals.
- Separação entre apresentação, aplicação, domínio e transporte.
- Estratégia OnPush.
- Controle de autorização ACC_MATRIZ.
- Tratamento de HTTP 403.
- Proteção contra respostas obsoletas.
- Cancelamento de requisições.
- Integração Single-SPA.
- Transporte fetch validado no ambiente de desenvolvimento.
- Contrato dos endpoints reais.
- Download binário e validação de nomes de arquivos.

Não adicionar dependências.

Não modificar URLs, headers de autenticação, estratégia de credenciais ou mecanismos de autorização para realizar os ajustes de interface.

Não realizar refatorações abrangentes ou alterações globais de estilo.

Não reintroduzir mocks no fluxo real.

## 12. Testes automatizados obrigatórios

Implementar ou atualizar testes comportamentais para:

### Formulário compartilhado

- Existência de apenas um formulário de consulta por data.
- Consulta de Remessas pela data compartilhada.
- Consulta de Consolidados pela data compartilhada.
- Atualização da aba ativa.
- Alternância entre abas.
- Alteração de data.
- Ausência de consultas duplicadas.
- Preservação dos comportamentos legados.
- Ausência de consulta não autorizada.

### Tabela e paginação

- Renderização das cinco colunas.
- Campos indisponíveis.
- Formatação de datas e horas.
- Primeira página.
- Navegação entre páginas.
- Alteração do tamanho de página.
- Última página incompleta.
- Lista vazia.
- Reinicialização da paginação após consulta.
- Ausência de chamadas HTTP durante paginação.

### Seleção e rolagem

- Seleção pelo ID.
- Destaque da linha selecionada.
- Substituição da seleção.
- Persistência da seleção durante paginação.
- Limpeza da seleção após consulta.
- Card oculto sem seleção.
- Card atualizado após seleção.
- Rolagem após renderização do card.
- Ausência de rolagem indevida.
- Independência entre download e seleção.
- Seleção por teclado.
- Segurança após destruição do componente.

### Regressão

- Consulta real através do transporte fetch, utilizando mocks exclusivamente nos testes automatizados.
- Download CNAB-750.
- Download CNAB-150.
- Autorização e tratamento de 403.
- Cancelamento e concorrência.
- Fluxos existentes de Remessas.

Não excluir testes existentes sem demonstrar equivalência comportamental.

## 13. Validação técnica

Executar:

- Compilação TypeScript da aplicação.
- Compilação TypeScript dos testes.
- Testes direcionados dos arquivos alterados.
- Cobertura direcionada.
- Suíte integral de testes.
- Build Angular.
- Build de produção Single-SPA.

Preservar o critério de cobertura mínima de 80% por métrica aplicável dos arquivos executáveis alterados.

Não omitir a cobertura do componente pai.

Caso existam insuficiências históricas de cobertura, distingui-las das alterações desta atividade e registrar a situação objetivamente.

Não reduzir thresholds, excluir arquivos da cobertura ou modificar configurações de testes para obter aprovação artificial.

Preservar separadamente os resultados direcionados e integrais, incluindo LCOV e XML.

Verificar integridade dos relatórios gerados.

## 14. Documentação

Registrar os requisitos complementares UI-01 a UI-05 na documentação da STRY00144093.

Registrar que UI-01 substitui a decisão anterior de datas independentes.

Registrar os resultados informados dos testes reais da atividade 37, distinguindo-os dos testes automatizados executados nesta atividade.

Preservar as divergências do backend ainda existentes.

Não declarar encerramento formal de A4, A5 ou A6.

## 15. Relatório final

Criar:

docs/work-items/STRY00144093/ui-adjustments-report.md

Apresentar:

1. Contexto e objetivo.
2. Estado inicial do repositório.
3. Investigação técnica.
4. Arquivos modificados.
5. Implementação de UI-01.
6. Implementação de UI-02.
7. Implementação de UI-03.
8. Implementação de UI-04.
9. Implementação de UI-05.
10. Tratamento visual dos dados.
11. Preservação da integração real.
12. Preservação de Remessas.
13. Testes implementados.
14. Resultados dos testes direcionados.
15. Resultados da suíte integral.
16. Cobertura individual.
17. Resultados dos builds.
18. Integridade das evidências.
19. Matriz de rastreabilidade UI-01 a UI-05.
20. Pendências e ressalvas.
21. Roteiro de validação manual.
22. Parecer técnico conclusivo.

## 16. Critérios de conclusão

A atividade deve entregar os cinco ajustes completos, de forma integrada, sem interrupções intermediárias desnecessárias.

Interromper somente diante de bloqueador material, conflito de requisitos ou necessidade de alteração fora do escopo autorizado.

Classificar o resultado como:

- AJUSTES DE INTERFACE IMPLEMENTADOS — APTOS À VALIDAÇÃO FUNCIONAL.
- AJUSTES DE INTERFACE IMPLEMENTADOS COM PENDÊNCIAS.
- IMPLEMENTAÇÃO BLOQUEADA.

Não realizar commit, push, instalação de dependências ou alterações destrutivas.

Não iniciar a aprovação técnica definitiva.

Ao concluir, apresentar o relatório e aguardar a validação funcional do responsável.