# STRY00144093 — Correção Final do Planejamento A3 v0.3

A revisão da A3 v0.2 identificou pendências documentais e técnicas que impedem sua aprovação formal.

Autorizo exclusivamente a correção pontual dessas pendências, produzindo a A3 v0.3.

Não reescreva integralmente o documento.

Não reinicie o planejamento.

Preserve todas as seções válidas da v0.2 e realize edições localizadas.

## 1. Contexto obrigatório

Atue como feature-architect.

Utilize as skills:

- feature-design
- api-integration
- backend-contract-analysis

Confirme:

- A1 v0.4 aprovada.
- A2 v0.2 aprovada.
- A3 v0.2 aguardando aprovação.
- Contract-First vigente.
- DA-C01 a DA-C08 confirmadas.
- DF-01 a DF-08 preservadas.
- D01 a D06 abertas ou com tratamento frontend definido.
- A4, A5 e A6 pendentes.
- Nenhum incremento autorizado.

Consulte os documentos aprovados, a A3 v0.2 e o histórico da A3 v0.1 disponível nesta conversa.

Não reabra decisões funcionais.

## 2. CF-01 — Corrigir a rastreabilidade das revisões

A matriz RA-01 a RA-10 da v0.2 contém identificadores associados a assuntos incorretos.

Preserve exatamente os significados originais:

- RA-01: fundamentação técnica e leitura integral da A2.
- RA-02: estratégia de mocks.
- RA-03: contratos TypeScript e validação.
- RA-04: responsabilidades do download.
- RA-05: controle de acesso e perda de autorização.
- RA-06: gestão de estado e concorrência.
- RA-07: detalhamento dos incrementos.
- RA-08: proveniência do protótipo.
- RA-09: rastreabilidade de requisitos e divergências.
- RA-10: configuração HTTP e autenticação.

Corrija a matriz, incluindo referências corretas às seções do documento.

Não classifique uma correção como concluída se ainda depender de uma decisão arquitetural não tomada.

## 3. CF-02 — Restaurar os identificadores arquiteturais

A v0.2 alterou indevidamente o significado de decisões DA existentes.

Restaure os identificadores originais da v0.1:

- DA-01: feature dedicada.
- DA-02: estrutura.
- DA-03: provider local.
- DA-04: HttpClient.
- DA-05: URL injetável.
- DA-06: contratos provisórios.
- DA-07: controle Matriz.
- DA-08: visibilidade da aba.
- DA-09: Signal Store.
- DA-10: concorrência.
- DA-11: mocks.
- DA-12: download.
- DA-13: fallback filename.
- DA-14: feedback.
- DA-15: ciclo de vida.
- DA-16: incrementos.

Confira os títulos e significados com a v0.1 disponível.

Preserve DA-C01 a DA-C08 como diretrizes confirmadas.

Relacione as diretrizes confirmadas às decisões arquiteturais correspondentes.

Não substitua o significado de uma DA por uma DA-C.

A proveniência do protótipo poderá permanecer como decisão complementar DA-17, desde que explicitamente identificada como adicionada na revisão.

Não aprovar formalmente nenhuma decisão técnica ainda pendente.

## 4. CF-03 — Definir concretamente o isolamento do interceptor

A seção 9.2 da v0.2 apresenta alternativas, mas não estabelece o mecanismo concreto.

Leia as configurações efetivas:

- angular.json integralmente.
- environment.ts.
- environment.prod.ts.
- app.module.ts.
- main.single-spa.ts.
- scripts de build do package.json.

Avalie prioritariamente a utilização de configuração de providers substituída por fileReplacements.

Apresente uma solução técnica única recomendada, incluindo:

- Arquivos exatos a criar.
- Arquivos exatos a modificar.
- Provider de desenvolvimento.
- Configuração de produção sem registro do interceptor.
- Mecanismo de ativação explícita.
- Mecanismo de desativação.
- Valor padrão seguro.
- Configurações de build afetadas.
- Comportamento no build Single SPA.
- Forma de identificação visual do modo simulado.
- Testes de isolamento.
- Evidência futura de ausência de registro em produção.
- Evidência futura de exclusão física do bundle, quando viável.

Não utilizar apenas environment.production como garantia de exclusão física.

Não introduzir importação produtiva direta de fixtures.

Não interceptar requisições fora dos dois endpoints e da URL base configurada.

Não ativar mocks por falha real ou configuração inválida.

Caso fileReplacements não seja tecnicamente adequado, demonstre o motivo e apresente outra solução concreta.

Se nenhuma solução segura puder ser definida, registre bloqueador específico do INC-03.

Não transferir a escolha do mecanismo para o agente implementador sem justificativa.

Não alterar configurações nesta etapa.

## 5. CF-04 — Fechar a política de validação e os contratos

Adote como proposta técnica para aprovação:

- Payload recebido como unknown.
- DTO esperado conforme contrato estático.
- id numérico inteiro seguro.
- convenio numérico inteiro seguro ou nulo.
- sequencial numérico inteiro ou nulo.
- Não aceitar representação textual de Long ou Integer sem evidência.
- Não arredondar valores.
- Não converter número inseguro em string.
- Não inventar dados ausentes.

Remova a união number | string do DTO esperado para id enquanto não houver evidência da representação textual.

Defina separadamente a validação de:

- Campos estruturais obrigatórios.
- Campos de apresentação que admitem nulabilidade.
- Campos ausentes.
- Tipos incompatíveis.
- IDs inválidos.
- IDs duplicados.
- Datas e horas inválidas.

Política recomendada:

- Array vazio válido: sucesso vazio.
- Resposta não-array: erro de contrato.
- Registro estruturalmente inválido: rejeição da resposta integral.
- ID inválido ou duplicado: rejeição da resposta integral.
- Campo de apresentação legitimamente nulo: informação indisponível.
- Não omitir registros silenciosamente.
- Não tratar erro de contrato como consulta vazia.

Diferencie nulabilidade comprovada de tolerância defensiva provisória.

Preserve o tratamento de D01, D04 e D06.

Defina os contratos TypeScript finais propostos para:

- DTO.
- Modelo interno.
- Resultado da consulta.
- Erro normalizado.
- Arquivo recebido.
- Resultado do recebimento.
- Resultado do disparo do download.

Caso alguma decisão contrarie evidência do contrato aprovado, registre a evidência e proponha correção fundamentada.

## 6. CF-05 — Harmonizar cancelamento e resultados discriminados

A v0.2 propõe switchMap e unsubscribe, mas mantém resultados abort sem produtor concreto definido.

Adote como proposta principal:

- Observable para a cadeia HTTP.
- switchMap para substituição de consultas.
- Cancelamento esperado por unsubscribe.
- takeUntilDestroyed para ciclo de vida.
- Identidade de operação quando necessária para proteger loading e finalização.

Não emitir erro funcional para cancelamento esperado.

Remova variantes abort sem responsabilidade concreta.

Caso exista necessidade comprovada de resultado explícito de cancelamento, identifique:

- Produtor.
- Consumidor.
- Situação em que é emitido.
- Diferença em relação ao unsubscribe.
- Testes correspondentes.

Defina a ordem de atualização da identidade da operação, limpeza do estado e finalização.

Demonstre como uma finalização anterior não encerra o loading da consulta atual.

Não combinar mecanismos redundantes de concorrência.

## 7. CF-06 — Completar o fluxo de download

Separe os contratos de:

1. Recebimento HTTP.
2. Arquivo validado e filename.
3. Disparo pelo navegador.
4. Feedback.

O gateway não deverá retornar download-dispatched se não possuir responsabilidade de acionamento do navegador.

Defina:

- Precedência entre filename* válido e filename válido.
- Decodificação segura.
- Tratamento de header malformado.
- Validação de nomeArquivo do DTO.
- Rejeição de nomes vazios ou inseguros.
- Ausência de nome genérico.
- Ausência de extensão inventada.
- Tratamento de Blob vazio.
- Tratamento de resposta JSON/HTML inesperada quando identificável.
- Normalização de erro recebido como Blob.
- Criação e revogação segura de object URL.
- Limpeza em caso de exceção.
- Feedback de disparo, sem afirmar salvamento.

Avalie UrlService com base no código efetivo.

Defina se será reutilizado ou se será necessário utilitário local.

Informe o arquivo exato previsto.

Defina o comportamento de eventos da tabela:

- Clique na linha seleciona o consolidado.
- Clique no download não altera a seleção.
- Clique no download não abre automaticamente o card.
- A ação deverá permanecer acessível por teclado.

Defina a política de downloads concorrentes.

Recomendação:

- Impedir duplicidade para o mesmo id.
- Permitir operações independentes para ids diferentes.
- Controlar estado por id.
- Cancelar ou invalidar operações pendentes quando houver perda de autorização ou destruição.

Não bloquear CNAB-150 artificialmente.

## 8. CF-07 — Completar autorização e comunicação com o componente pai

Preserve DA-C01.

Defina a responsabilidade exata pela verificação segura de ACC_MATRIZ.

Identifique o arquivo ou serviço responsável.

Não utilizar o fallback permissivo legado.

Defina como a store comunicará ao componente pai a perda de autorização ou rejeição de acesso pelo backend.

Considere:

- Consulta retornando 403.
- Download retornando 403.
- Token local ainda contendo ACC_MATRIZ.
- Token ausente ou inválido.
- Remontagem Single SPA.
- Operações assíncronas em andamento.

Ao detectar rejeição de acesso:

- Invalidar operações.
- Limpar lista.
- Limpar seleção.
- Ocultar card.
- Impedir novas operações.
- Ignorar respostas tardias.
- Reavaliar a visibilidade da aba.
- Não alterar permissões de Remessas.

Defina como evitar que uma leitura posterior do mesmo token local reabilite imediatamente uma feature cujo acesso foi rejeitado pelo servidor.

Não inventar mecanismo de atualização de token.

Não criar polling ou listener global sem evidência de necessidade.

Se não houver evento de alteração de usuário confirmado, registre essa limitação.

## 9. CF-08 — Completar o planejamento dos incrementos

Preserve a ordem:

- INC-01: contratos e integração HTTP.
- INC-02: camada de aplicação.
- INC-03: simulação Contract-First.
- INC-04: apresentação.
- INC-05: download e refinamentos.
- INC-06: integração com o legado.

Não alterar a sequência confirmada.

Substitua as descrições genéricas de arquivos por caminhos exatos.

Para cada incremento, utilize obrigatoriamente a seguinte estrutura:

### Objetivo

Resultado concreto esperado.

### Pré-condições

Aprovações, dependências e evidências necessárias.

### Arquivos a criar

Caminho completo relativo à raiz do repositório.

Responsabilidade de cada arquivo.

### Arquivos a modificar

Caminho completo.

Alteração prevista e justificativa.

### Arquivos reutilizados sem alteração

Caminho e responsabilidade.

### Arquivos protegidos

Arquivos que não deverão ser modificados naquele incremento.

### Contratos e responsabilidades

Classes, interfaces, funções e escopos de injeção previstos.

### Testes

Specs exatas.

Cenários específicos por arquivo.

### Comandos

Comandos executáveis, baseados nos scripts efetivos do projeto.

### Cobertura

Meta mínima de 80% por arquivo de código alterado.

Forma de obtenção da evidência individual.

### Critérios de conclusão

Condições objetivas e verificáveis.

### Evidências

Resultados que deverão ser apresentados pelo agente implementador.

### Riscos

Riscos específicos do incremento.

### Reversão segura

Como limitar ou reverter somente alterações introduzidas naquele incremento, mediante autorização, preservando trabalho preexistente.

Não recomendar comandos Git destrutivos.

### Fora do escopo

Responsabilidades reservadas aos demais incrementos.

Não utilizar expressões genéricas como:

- arquivos necessários;
- respectivos specs;
- possíveis arquivos;
- service/query/store/component;
- application/*.

Quando um caminho depender de decisão ainda não resolvida, identifique a decisão e resolva-a antes de concluir o planejamento.

Atualize a árvore consolidada de arquivos para refletir exatamente os incrementos.

### Validação isolada

Defina como INC-01 a INC-05 serão validados antes da integração ao legado.

Diferencie:

- Teste unitário.
- TestBed.
- Compilação TypeScript.
- Build Angular.
- Build Single SPA.
- Execução visual integrada.

Não afirmar que um build valida arquivos que não participam da compilação.

Não criar rota temporária ou shell de demonstração sem autorização.

### Comandos conhecidos

Confira os comandos já identificados na A2:

- npm test -- --runTestsByPath <spec>
- npm test
- npm run test:coverage
- npm run ng -- build
- npm run build:single-spa:siacc-pixautomatico-frontend

Diferencie comandos declarados e derivados.

Não executar nenhum comando nesta revisão.

## 10. CF-09 — Completar a matriz de requisitos

Leia novamente requirements-analysis-v0.4.md e user-story.md.

Recupere CA01 e CA02 com sua redação original.

Não substituir critérios de aceite por interpretações de implementação.

Confira REQ e DEC com a fonte aprovada.

Não alterar significados.

Inclua na matriz:

- Identificador original.
- Requisito ou decisão.
- Fonte.
- Critério de aceite relacionado.
- Tratamento frontend.
- Contrato backend.
- Arquivo exato.
- Incremento.
- Spec ou teste previsto.
- Divergência relacionada.
- Evidência A5.
- Evidência A6.
- Limitação remanescente.

Preserve todas as DF-01 a DF-08.

Para D01 a D06, registre individualmente:

- Evidência estática.
- Impacto.
- Tratamento frontend.
- Dependência externa.
- Condição de encerramento.
- Estado.

Não encerrar divergências apenas por tratamento visual.

Não declarar CA01 integralmente atendido por mocks.

## 11. CF-10 — Verificação final de consistência

Revise somente as seções afetadas e as referências cruzadas necessárias.

Confirme:

- RA-01 a RA-10 com significados originais.
- DA-01 a DA-16 com significados preservados.
- DA-C01 a DA-C08 preservadas.
- Contratos sem alternativas contraditórias.
- Estratégia de cancelamento coerente.
- Isolamento concreto do interceptor ou bloqueador explícito.
- Arquivos e responsabilidades definidos.
- Incrementos detalhados.
- Critérios de aceite originais.
- Rastreabilidade completa.
- Autenticação real pendente de A6.
- Proveniência do protótipo reservada ao INC-06.
- Nenhuma autorização de implementação.

Não marcar pendências como resolvidas apenas porque foram transferidas para A4.

## 12. Entregável

Atualize exclusivamente:

docs/work-items/STRY00144093/feature-technical-design.md

Identificação:

A3 — Planejamento Arquitetural e Técnico — v0.3

Estado: AGUARDANDO APROVAÇÃO

Adicione histórico da revisão v0.3.

Registre CF-01 a CF-10 em uma matriz contendo:

- Correção.
- Evidência.
- Seção modificada.
- Resultado.
- Estado.
- Limitação remanescente.

Preserve o histórico v0.1 e v0.2.

Releia integralmente o documento após a última edição.

## 13. Relatório final

Apresente:

1. Skills utilizadas.
2. Seções efetivamente modificadas.
3. Matriz CF-01 a CF-10.
4. Mecanismo concreto de isolamento do interceptor.
5. Contratos finais propostos.
6. Estratégia de cancelamento.
7. Fluxo de autorização.
8. Fluxo de download.
9. Resumo dos seis incrementos detalhados.
10. Pendências materiais.
11. Confirmação de persistência.
12. Recomendação fundamentada sobre aprovação da A3 v0.3.

Não apresente apenas uma confirmação genérica.

Caso exista impedimento técnico ou ausência de evidência, informe explicitamente.

## 14. Restrições

- Não alterar código-fonte.
- Não alterar configurações.
- Não alterar protótipo.
- Não alterar approvals.md.
- Não alterar documentos aprovados.
- Não alterar instructions, agents ou skills.
- Não criar documentos adicionais.
- Não instalar dependências.
- Não executar testes, builds ou cobertura.
- Não realizar chamadas HTTP.
- Não fazer commit ou push.
- Não descartar alterações locais.
- Não aprovar a A3.
- Não iniciar A4.
- Não autorizar incrementos.

Ao concluir, aguarde minha aprovação explícita.

Esta autorização é exclusivamente documental.