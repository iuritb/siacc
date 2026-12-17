# STRY00144093 - Correções funcionais e conclusão da integração real — 

## 1. Objetivo

Corrigir os problemas identificados durante a execução funcional da feature Retorno Consolidado no host SIACC do ambiente DES e prosseguir com sua integração real.

Esta atividade complementa as atividades 34, 34.1 e 35.

A implementação existente deve ser aproveitada. Não reiniciar a feature, não repetir os incrementos concluídos e não realizar refatorações sem relação direta com os problemas identificados.

Execute a investigação, as correções e as validações de maneira consolidada, sem interrupções para aprovações intermediárias rotineiras.

## 2. Contexto observado

A aplicação foi executada por meio de `npm run serve`, com compilação bem-sucedida e integração ao host SIACC.

Durante o teste funcional foram identificados os seguintes problemas:

- Usuário autenticado, identificado pelo responsável funcional como possuidor do perfil Matriz, recebe acesso negado.
- A aba Consolidados permanece visível mesmo quando a funcionalidade apresenta acesso não autorizado.
- Os controles de simulação HTTP aparecem na interface funcional.
- A consulta não ocorre automaticamente ao acessar a aba.
- O conteúdo não ocupa toda a largura útil disponível.
- A integração autenticada com o backend permanece inconclusiva.

A aba Remessas existente apresenta registros normalmente.

## 3. Evidência da requisição real

Método: GET.

URL:

`https://siacc-pixautomatico-batch-remessa-des.apps.nprd.caixa/consulta/consolidado/2026-12-16`

Resultado: HTTP 403 Forbidden.

A origem do host DES foi aceita pelo servidor por meio de `Access-Control-Allow-Origin`.

Nos headers capturados não consta o header `Authorization`.

Corpo da resposta:

```json
{
  "type": "https://pix.bcb.gov.br/api/v2/error/AcessoNegado",
  "title": "Acesso Negado",
  "status": 403,
  "detail": "Requisição de participante autenticado que viola alguma regra de autorização",
  "violacoes": []
}
```

Não assumir que o usuário não possui o perfil necessário.

Não assumir que a ausência do header Authorization constitui, isoladamente, a causa definitiva do problema.

Investigar o mecanismo efetivamente utilizado pelo host e pelas funcionalidades existentes.

## 4. Contrato confirmado do backend

Resource: `RemessaResource.java`.

Path da classe: `/consulta`.

A classe utiliza `@Authenticated` e declara os esquemas de segurança SSO e LOGIN.

### Consulta

- Método: GET.
- Path: `/consulta/consolidado/{data}`.
- Data: `yyyy-MM-dd`.
- Retorno: lista de `ConsolidadoConsultaDTO`.
- Content-Type: `application/json`.
- Perfil obrigatório: `ACC_MATRIZ`.

### Download

- Método: GET.
- Path: `/consulta/consolidado/{id}/download`.
- Identificador: Long.
- Retorno: conteúdo binário.
- Content-Type: `application/octet-stream`.
- Content-Disposition: attachment com filename.
- Perfil obrigatório: `ACC_MATRIZ`.

A autorização de ambos os endpoints utiliza:

```java
private boolean usuarioMatriz() {
    ResponsavelDTO responsavel = tokenClient.usuario();
    return responsavel != null
        && responsavel.getPerfis() != null
        && responsavel.getPerfis().contains(ACC_MATRIZ);
}
```

O backend retorna 403 quando essa condição não é satisfeita.

A resposta 403 observada em execução possui estrutura diferente da entidade textual explicitamente retornada pelo resource. Investigar eventual atuação de filtros, mapeadores de exceção, gateway ou camada de segurança.

Não presumir qual camada produziu a resposta sem evidências.

Os resources `GeradorRemessaResource.java`, `LoteResource.java` e `LoteCobrResource.java` constituem referências complementares de integração e segurança.

Não utilizar endpoints de geração, alteração, exclusão ou reinicialização para validar esta feature.

## 5. CF-01 — Corrigir autenticação e autorização

Investigar inicialmente:

- Inicialização Single-SPA e propriedades recebidas do host.
- Contexto de autenticação disponibilizado ao microfrontend.
- Serviços HTTP existentes.
- Interceptors e mecanismos de transporte utilizados pelo projeto.
- Configurações de ambiente.
- Origem efetiva das permissões.
- Momento em que as permissões ficam disponíveis.
- Diferenças entre as requisições funcionais de Remessas e as requisições de Consolidados.
- Diferenças entre o mecanismo de autorização do componente pai e o mecanismo utilizado pelo Store.

Utilizar a implementação funcional existente como referência.

Reutilizar o mecanismo oficial de autenticação e propagação de credenciais adotado pelo projeto.

Não criar um mecanismo paralelo de autenticação.

Não adicionar headers de autenticação indiscriminadamente.

Não modificar a configuração global de segurança sem necessidade comprovada e autorização correspondente.

Não inserir tokens fixos, fabricar permissões, alterar sessionStorage artificialmente ou simular a identidade do usuário.

Não permitir acesso por `ACC_ADMIN`, `ACC_GESTOR` ou `ACC_AGENCIA` quando `ACC_MATRIZ` estiver ausente.

Não registrar tokens, cookies, credenciais ou informações bancárias sensíveis.

Se a causa estiver em uma configuração externa ou no backend publicado, documentar o bloqueador com evidências e não contornar a segurança.

## 6. CF-02 — Visibilidade da aba Consolidados

A aba Consolidados deverá aparecer exclusivamente quando o contexto autenticado confirmar o perfil `ACC_MATRIZ`.

Utilizar uma fonte coerente de autorização entre o componente pai e a feature.

Comportamentos obrigatórios:

- Usuário Matriz autorizado: aba disponível.
- Usuário sem perfil Matriz: aba inexistente na interface.
- Contexto de autorização ainda indisponível: não exibir a aba prematuramente.
- Perda de autorização: limpar os dados, cancelar operações pendentes e retornar à aba Remessas quando necessário.
- Resposta 403: invalidar o acesso efetivo à feature conforme as regras de segurança previamente aprovadas.
- Não reabilitar automaticamente o acesso negado utilizando o mesmo contexto de autenticação rejeitado.

Utilizar o mecanismo de feedback existente quando uma operação anteriormente autorizada receber 403.

Não manter uma aba funcional permanentemente visível apenas para apresentar a mensagem de acesso não autorizado.

Preservar integralmente o funcionamento de Remessas para os demais perfis.

## 7. CF-03 — Remover controles de simulação da interface

Remover da interface funcional de Consolidados:

- Card de simulação HTTP.
- Checkbox de ativação da simulação.
- Seletor de cenários simulados.
- Controles auxiliares de desenvolvimento.

Esses elementos não devem aparecer no fluxo normal, inclusive quando o microfrontend estiver sendo executado localmente e integrado ao host DES.

A integração real deve ser o comportamento padrão.

Preservar a infraestrutura de testes automatizados e, quando tecnicamente pertinente, a simulação controlada por mecanismo exclusivo de desenvolvimento.

Qualquer ativação de simulação deverá continuar explícita, isolada e identificável, sem possibilidade de confusão com dados reais.

Não permitir fallback automático para mocks.

Preservar a garantia de ausência da infraestrutura de simulação no artefato produtivo.

## 8. CF-04 — Consulta automática

Ao acessar a aba Consolidados, realizar automaticamente a consulta correspondente à data selecionada para a funcionalidade.

A data inicial deverá corresponder ao dia atual.

Adotar o comportamento de consulta e atualização existente na aba Remessas como referência de experiência de utilização.

Manter a independência do estado da data de Consolidados em relação a Remessas, conforme a decisão arquitetural aprovada.

Evitar duplicação de controles de data e atualização quando for possível reutilizar a composição visual existente sem acoplar indevidamente os estados.

A alteração da data deverá disparar a consulta correspondente.

Disponibilizar atualização manual seguindo o padrão visual da aplicação.

Garantir:

- Consulta somente após confirmação da autorização.
- Ausência de requisições duplicadas.
- Cancelamento de operações obsoletas.
- Proteção contra respostas fora de ordem.
- Limpeza de resultados e seleção ao iniciar nova consulta.
- Estados adequados de carregamento, vazio e erro.
- Ausência de seleção automática de registros.

A consulta automática passa a constituir requisito funcional explícito nesta atividade.

## 9. CF-05 — Layout e aproveitamento da largura

Investigar a composição HTML e os estilos do componente pai e da feature.

Identificar containers, grids, colunas Bootstrap, regras de flexbox, max-width e demais restrições responsáveis pelo aproveitamento inadequado da largura.

A feature deverá ocupar toda a largura útil disponibilizada pelo container de conteúdo do host SIACC.

Não utilizar largura de viewport que invada o menu lateral ou outros elementos do host.

Utilizar os padrões visuais SIDSC, Angular Material e Bootstrap já presentes no projeto.

Ajustar:

- Container principal.
- Tabela de consolidados.
- Distribuição das colunas.
- Alinhamento dos controles.
- Card Retorno Consolidado.
- Comportamento responsivo.
- Rolagem horizontal quando efetivamente necessária.

Evitar estilos globais que afetem outras funcionalidades.

Não alterar o layout legado de Remessas além do estritamente necessário para a integração.

## 10. Preservação dos requisitos da HU

Preservar a tabela de consolidados contendo:

- Tipo de Remessa.
- Arquivo com ação de download.
- Convênio.
- Sequencial.
- Data/Hora situação.

Preservar o card Retorno Consolidado com:

- Nome.
- Tipo.
- Situação.
- Data do processamento.
- Hora do processamento.

O card Retorno Consolidado somente deverá aparecer após seleção explícita de um registro válido.

Não confundir esse card funcional com o card de simulação que deverá ser removido.

Não fabricar informações ausentes no contrato.

Preservar as decisões relativas às divergências D-01 a D-06 até que existam evidências suficientes para resolvê-las.

## 11. CF-06 — Integração real

Após as correções, prosseguir com a validação da integração real no ambiente DES.

Utilizar exclusivamente o fluxo oficial de autenticação.

Validar, quando houver sessão autenticada e registros disponíveis:

- Consulta inicial automática.
- Consulta por alteração de data.
- Resposta HTTP 200 com registros.
- Resposta HTTP 200 com lista vazia.
- Estrutura efetiva do DTO.
- Serialização de datas e horários.
- Nulabilidades.
- Seleção de registro.
- Exibição do card Retorno Consolidado.
- Download binário.
- Content-Type.
- Disponibilidade de Content-Disposition.
- Nome do arquivo.
- Revogação de object URL.
- Tratamento de falhas.
- CNAB-750 e CNAB-150, conforme disponibilidade real.
- Ausência de simulação nas requisições reais.

Não fabricar registros para demonstrar integração.

Não executar operações de geração ou alteração de dados para obter arquivos de teste.

Caso seja necessária intervenção manual do responsável funcional, concluir previamente todas as correções e validações automatizadas possíveis.

Fornecer instruções objetivas para o teste manual restante.

Não declarar integração concluída com base exclusivamente em testes simulados, preflight CORS ou respostas HTTP 403.

## 12. Testes obrigatórios

Criar ou atualizar testes que reproduzam os problemas identificados.

Cobrir especialmente:

- Autorização Matriz.
- Ausência do perfil Matriz.
- Contexto de autenticação indisponível.
- Consistência de autorização entre componente pai e feature.
- Resposta 403 e ocultação da aba.
- Inicialização automática da consulta.
- Alteração de data.
- Atualização manual.
- Concorrência e cancelamento.
- Ausência de controles de simulação na interface normal.
- Preservação do card funcional.
- Download autenticado conforme o mecanismo existente.
- Regressão da aba Remessas.

Validar o layout também por inspeção visual, quando possível. Testes unitários isolados não constituem evidência suficiente de aproveitamento da largura.

Manter cobertura mínima de 80% em cada métrica aplicável de cada arquivo executável criado ou alterado.

Não reduzir critérios de qualidade existentes.

## 13. Validação técnica final

Executar:

- Compilação TypeScript sem emissão.
- Compilação TypeScript com listagem efetiva dos arquivos.
- Testes direcionados.
- Cobertura individual dos arquivos executáveis afetados.
- Regressão integral Jest.
- Build Angular.
- Build produtivo Single-SPA.
- Verificação do isolamento produtivo da simulação.
- Validação sintática do XML de testes.
- Verificação de ausência de caracteres NUL.
- Registro dos resultados LCOV e XML.

Utilizar como referência anterior os resultados da implementação consolidada: 162 suites e 3004 testes aprovados.

Justificar as diferenças observadas após as correções.

Preservar alterações preexistentes e registrar o escopo efetivamente modificado.

## 14. Documentação e rastreabilidade

Atualizar os documentos existentes da STRY00144093 com:

- Problemas identificados durante a execução funcional.
- Correções CF-01 a CF-06.
- Requisito de consulta automática.
- Contrato confirmado pelos resources do backend.
- Causa comprovada do problema de autorização ou hipótese ainda pendente.
- Resultados das validações.
- Pendências externas.
- Estado atualizado da integração real.

Preservar o histórico de decisões e aprovações.

Não registrar aprovação formal em nome do responsável funcional.

## 15. Restrições

- Preservar Angular 16 e a arquitetura aprovada.
- Não introduzir novas dependências.
- Não realizar refatorações globais.
- Não flexibilizar autenticação ou autorização.
- Não alterar o backend nesta atividade.
- Não alterar endpoints sem evidência contratual.
- Não enfraquecer testes ou critérios de cobertura.
- Não executar commit, push ou publicação.
- Não executar operações destrutivas.
- Não declarar homologação funcional.
- Não encerrar formalmente A4 ou A6.
- Não iniciar A5.

## 16. Relatório final consolidado

Entregar um único relatório contendo:

1. Diagnóstico da causa do HTTP 403.
2. Evidências utilizadas no diagnóstico.
3. Mecanismo de autenticação identificado.
4. Correções realizadas para CF-01 a CF-06.
5. Arquivos criados, modificados ou removidos.
6. Comportamento final da autorização.
7. Comportamento final da consulta automática.
8. Ajustes de layout.
9. Isolamento da simulação.
10. Resultados dos testes.
11. Cobertura individual.
12. Resultados das compilações e builds.
13. Regressão de Remessas.
14. Resultados efetivamente observados na integração real.
15. Divergências contratuais remanescentes.
16. Instruções para eventual validação manual.
17. Bloqueadores e limitações.
18. Parecer técnico final.

Classificar o resultado em uma das seguintes situações:

- CORREÇÕES CONCLUÍDAS — INTEGRAÇÃO REAL VALIDADA.
- CORREÇÕES CONCLUÍDAS — VALIDAÇÃO REAL PENDENTE.
- CORREÇÕES PARCIAIS — BLOQUEADOR MATERIAL IDENTIFICADO.

Após a execução, aguardar a avaliação do responsável funcional e a revisão técnica independente.

Não atribuir aprovação formal à própria implementação.