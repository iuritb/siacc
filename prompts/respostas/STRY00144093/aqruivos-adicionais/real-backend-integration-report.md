# Relatório de integração real com o backend — STRY00144093

## 1. Resumo executivo

A etapa A6 foi antecipada por decisão expressa do responsável em 16/12/2026,
somente para investigação da integração real. A URL de desenvolvimento do
backend de remessas foi alcançada, mas o ambiente não disponibilizou uma sessão
autenticada e autorizada ao agente de execução.

Uma consulta HTTPS sem credenciais recebeu HTTP 403 com a resposta efetiva
`Acesso Negado`. O preflight CORS para origem `http://localhost:4200` recebeu
HTTP 200 e permitiu o método GET.

Não foram comprovados JSON real, nulabilidades, serialização efetiva,
Content-Disposition, Blob real, download real, perfil `ACC_MATRIZ` efetivo,
CNAB-750 real ou CNAB-150 real. O parecer é:

**INTEGRAÇÃO REAL BLOQUEADA — DEPENDÊNCIA EXTERNA.**

Após a execução funcional no host DES, foram realizadas correções consolidadas
CF-01 a CF-06. A ausência do header `Authorization` foi investigada, mas não
foi considerada prova isolada da causa do HTTP 403. O mecanismo efetivo
adotado foi preservado: o fluxo já usa o contexto de autenticação do host e
session storage do frontend. As chamadas consolidadas passaram a usar o mesmo
transporte `fetch` das chamadas funcionais, sem Bearer fixo, tokens inseridos
no código ou mecanismo paralelo. `withCredentials` não ficou ativo.

## 2. Autorização para antecipação de A6

O responsável decidiu antecipar A6 em relação à revisão técnica independente
consolidada e à aceitação técnica A5. O registro dessa antecipação foi adicionado
a `approvals.md`.

Esta atividade não aprovou A4, A5 ou A6.

## 3. Estado inicial da implementação

- Branch: `feat/prototipo-consolidado`.
- HEAD no início da atividade: `ec162c91fa61455dde9399aa63e2a50e37ef1409`.
- O estado Git estava limpo antes das alterações documentais.
- A implementação INC-01 a INC-06 permanece concluída na consolidação existente,
  aguardando revisão técnica independente.
- Os resultados finais registrados foram 162 suites aprovadas, 3004 testes
  aprovados, compilação TypeScript aprovada e builds Angular e Single-SPA
  aprovados.

## 4. Ambiente utilizado

Ambiente: desenvolvimento do backend de remessas.

- Configuração efetiva: `environment.backendBatchRemessa`.
- URL efetiva: `https://siacc-pixautomatico-batch-remessa-des.apps.nprd.caixa`.
- Ambiente de produção não utilizado.
- Nenhuma URL ou credencial foi inventada.

## 5. Configuração HTTP

O frontend compõe as URLs por meio de
`RetornoConsolidadoHttpConfig` e de `retorno-consolidado-http.config.ts`:

- Consulta: `/consulta/consolidado/{data}`.
- Download: `/consulta/consolidado/{id}/download`.
- Formato esperado da data: `yyyy-MM-dd`.
- Download solicitado com `observe: response` e `responseType: blob`.
- Não existe interceptor global encontrado que adicione Bearer ou outro token
às requisições desta funcionalidade.
- Não existe no repositório uma chave raw do access token acessível ao
microfrontend.

## 6. Confirmação da desativação da simulação

Confirmado no environment de desenvolvimento:

- `retornoConsolidadoSimulationEnabled: false`.
- Em produção, `retornoConsolidadoSimulationEnabled: false`.
- O provider do interceptor de simulação existe apenas fora de produção.
- Nenhuma requisição real recebeu os cabeçalhos exclusivos da simulação.
- A infraestrutura de simulação não foi removida.
- Não existe fallback automático da simulação para falhas HTTP reais.

## 7. Resultados da consulta real

### Cenário IR-01 — Acesso sem sessão autenticada

- Identificador: IR-01.
- Ambiente: desenvolvimento DES.
- Data da execução: 16/12/2026.
- Endpoint: `/consulta/consolidado/2026-12-16`.
- Método: GET.
- Resultado esperado: comportamento do backend quando não autenticado/autorizado.
- Resultado observado: HTTP 403 Forbidden.
- Content-Type observado: `application/json`.
- Evidência sanitizada: JSON com `type`, `title`, `status`, `detail` e
  `violacoes`; valores bancários e credenciais não presentes.
- Conclusão: o backend foi alcançado, mas não havia sessão autenticada
  autorizada na execução por linha de comando.
- Limitação: não comprova resposta HTTP 200 nem campos JSON de registros reais.

### Cenário IR-02 — Preflight CORS

- Identificador: IR-02.
- Ambiente: desenvolvimento DES.
- Data da execução: 16/12/2026.
- Endpoint: `/consulta/consolidado/2026-12-16`.
- Método: OPTIONS.
- Origem testada: `http://localhost:4200`.
- Resultado observado: HTTP 200, `access-control-allow-origin` igual à origem
  local e `access-control-allow-methods: GET`.
- Conclusão: o backend respondeu ao preflight básico para consulta local.
- Limitação: não confirma credenciais, `Access-Control-Allow-Headers`, download,
  acesso pelo contexto autenticado do host ou exposição efetiva de
  `Content-Disposition`.

## 8. Resultados da interface com dados reais

Não executada em sessão autenticada do host.

Comportamento estático confirmado no código:

- Aba Remessas preservada.
- Aba Consolidados condicionada a `ACC_MATRIZ`.
- Componente de Consolidados integrado ao Relatório de Remessas.
- Estados de carregamento, vazio, contrato inválido, erro técnico e não autorizado
  implementados.
- Seleção explícita e card condicionado à seleção válida implementados.
- Os campos de tabela e card permanecem conforme as decisões aprovadas.
- Tipo de Remessa continua apresentado como informação indisponível.
- Situação apresenta o valor efetivamente recebido, sem equivalência para
  `DISPONÍVEL`.

Isso é comportamento inspecionado no código, não validação efetiva em navegador
com dados reais.

## 9. Resultados do download real

Não executado.

Motivo: não havia identificador real obtido por consulta autenticada. Não foram
usados dados sintéticos, nem foram fabricados CNAB-750 ou CNAB-150.

CNAB-750 e CNAB-150 não validados.

## 10. Autenticação, autorização e CORS

- A interface valida `ACC_MATRIZ` em `tokenParsed.realm_access.roles`.
- Não foi encontrada integração nesta feature que adicione manualmente
  `Authorization: Bearer` às chamadas.
- A chamada externa sem sessão recebeu 403.
- O preflight CORS de GET para origem local foi permitido.
- Não foi possível validar o fluxo autenticado dentro do host, pois não havia
  sessão segura disponível ao ambiente de execução.
- Nenhum token, credencial ou cookie foi registrado.

### Diagnóstico consolidado do HTTP 403

As funcionalidades existentes de Remessas usam `fetch` com o contexto do host;
o frontend não registra um Authorization bearer global nesta feature. A ausência
capturada do header Authorization é um dado observável, mas não prova isolada da
causa do 403.

A investigação não encontrou evidência suficiente para atribuir o bloqueio a
token ausente, perfil incorreto, cookie SSO, configuração CORS, gateway ou
backend publicado.

A diferença concreta comprovada pelas capturas é a presença do Bearer na
consulta funcional de Remessas e sua ausência na chamada anterior de
Consolidados. O repositório não contém o access token raw nem intercepta as
chamadas Remessas no código disponível.

Foi adotado o mesmo transporte `fetch` usado por Remessas. `withCredentials`
foi removido, pois não adiciona Bearer por si só. Esta decisão não confirma
por si só o Bearer real de Consolidados no host; a execução autenticada
continua pendente.

## 11. Avaliação das divergências D01 a D06

- D01 — `dataHoraSituacao`/`LocalTime`: pendente de dados e ambiente; não resolvida.
- D02 — reconstrução CNAB-150: não observada em integração real; pendente.
- D03 — geração CNAB-150: não observada em integração real; pendente.
- D04 — Tipo de Remessa: solução de contingência permanece conforme DF-04;
  sem equivalência confirmada pelo backend.
- D05 — data de movimento e geração: não observada; pendente.
- D06 — `RETORNADO` versus `DISPONÍVEL`: implementação preserva o valor da API;
  ausência de dados reais impede evidência ponta a ponta.

Nenhuma divergência foi declarada resolvida.

## 12. Ajustes realizados

Foram realizadas correções diretamente relacionadas aos problemas funcionais:

- CF-01: consultas e downloads consolidados passaram a usar `fetch`, alinhado
  às chamadas funcionais existentes. `withCredentials` foi removido e não foi
  criado bearer fixo nem mecanismo paralelo de autenticação.
- CF-02: componente pai e Store passaram a reutilizar uma validação segura de
  `ACC_MATRIZ`. Contexto ausente, inválido ou sem Matriz não exibe ou inicia a
  funcionalidade. O pai volta à aba Remessas após 403.
- CF-03: card, checkbox e seletor de cenários foram removidos da interface.
- CF-04: componente consulta ao inicializar, alteração de data consulta
  novamente e botão Atualizar disponibiliza consulta manual.
- CF-05: container da feature e as tabelas/card passaram a ocupar largura útil
  local de 100%, preservando rolagem e responsividade.
- CF-06: a integração continua dependente de evidência real autenticada;
  não foram fabricados registros, downloads ou CNAB.
 - Transporte definitivo: `RetornoConsolidadoService` passou de `HttpClient`
   para `fetch`, alinhado às chamadas funcionais de Remessas.
 - `withCredentials: true` foi removido.
 - Cancelamento passou a usar `AbortController` propagado pela Store e Query.

## 13. Arquivos alterados

- `src/app/services/retorno-consolidado/retorno-consolidado.service.ts`.
- `src/app/features/retorno-consolidado/application/store/retorno-consolidado.store.ts`.
- `src/app/features/retorno-consolidado/presentation/retorno-consolidado.component.ts`.
- `src/app/features/retorno-consolidado/presentation/retorno-consolidado.component.html`.
- `src/app/features/retorno-consolidado/presentation/retorno-consolidado.component.scss`.
- `src/app/pages/relatorioremessa/relatorioremessa.component.ts`.
- `src/app/pages/relatorioremessa/relatorioremessa.component.html`.
- `src/app/shared/utils/documento/documento.utils.ts`.
- Specs diretamente relacionadas aos arquivos acima.
- `docs/work-items/STRY00144093/approvals.md`.
- `docs/work-items/STRY00144093/real-backend-integration-report.md`.

## 14. Testes e builds executados

Compilações:

- `npx --no-install tsc --noEmit -p tsconfig.spec.json`: aprovado.
- `npx --no-install tsc --noEmit --listFiles -p tsconfig.spec.json`: aprovado.
- `npx --no-install tsc --noEmit -p tsconfig.app.json`: aprovado.
- `npx --no-install tsc --noEmit --listFiles -p tsconfig.app.json`: aprovado.
- `npm run ng -- build`: aprovado, com o orçamento de bundle já excedido
  registrado anteriormente.
- `npm run build:single-spa:siacc-pixautomatico-frontend`: aprovado.

Testes direcionados:

- 3 suites do transporte, Query e Store: aprovadas.
- Serviço HTTP: 14 testes aprovados.
- Cobertura individual do serviço: 96,42% statements, 92,85% branches,
  100% functions e 96,29% lines.

Regressão integral: 162 suites e 2999 testes aprovados.

Cobertura global Jest:

- Statements: 84.03%.
- Branches: 74.69%.
- Functions: 81.59%.
- Lines: 84.71%.

Cobertura individual relevante:

- Store Consolidado: 98.84% statements, 88.88% branches, 100% functions,
  98.83% lines.
- Componente Consolidado TS/HTML: 100% em todas as métricas.
- Serviço HTTP Consolidado: 96,42% statements, 92,85% branches,
  100% functions e 96,29% lines.
- Utilitário compartilhado de autorização: 98.36% statements, 96.55%
  branches, 100% functions, 100% lines.
- Componente pai legado: 66.78% statements, 65.41% branches, 58.09%
  functions, 66.53% lines na suíte integral. Os métodos novos de autorização
  foram testados; o arquivo permanece com lacunas preexistentes em outras
  responsabilidades legadas.

LCOV: 338436 bytes, sem caracteres NUL.

XML Sonar: raiz `testExecutions`, 433088 bytes, sem caracteres NUL.

Não foi declarado Quality Gate Sonar aprovado.

## 15. Evidências sanitizadas

- Resposta GET: HTTP 403, `Acesso Negado`, sem dados bancários.
- Resposta OPTIONS: HTTP 200, origem local autorizada e método GET permitido.
- Nenhum token, cookie, identificador bancário ou conteúdo CNAB foi registrado.

## 16. Cenários não executados e respectivas razões

- Consulta autenticada e com `ACC_MATRIZ`: sessão autorizada indisponível.
- JSON real: dependente da consulta autenticada.
- Resposta vazia real: dependente de dados autenticados.
- Campos nulos: dependente de dados reais.
- 400 real: não foi possível criar dados inválidos sem alterar o contrato e sem
  uso de uma sessão autenticada.
- 403 real via frontend: não havia sessão protegida disponível no ambiente de
  execução.
- 404 no download: sem identificador real autorizado.
- 500 real: não foi induzido nem fabricado.
- Interface com dados reais: host/Shell autenticado não disponível.
- Download CNAB-750: sem registro real e sem sessão autorizada.
- Download CNAB-150: sem registro real e sem sessão autorizada.
- Salvamento no navegador: não houve Blob real recebido.

### Instruções para validação manual do responsável

1. Executar o host SIACC DES com usuário confirmado como `ACC_MATRIZ`.
2. Abrir Relatório de Remessas e confirmar que Remessas continua disponível.
3. Abrir a aba Consolidados e confirmar consulta automática na data atual.
4. Capturar a requisição sem registrar token ou cookie.
5. Confirmar HTTP 200, JSON, campos efetivos e registro vazio quando aplicável.
6. Selecionar um registro real e testar download correspondente.
7. Registrar separadamente CNAB-750 e CNAB-150 somente com dados efetivos.
8. Se houver 403 ou CORS, informar apenas status, origem e ausência/presença
   sanitizada de credenciais, sem publicar dados bancários ou credenciais.

## 17. Pendências externas

- Sessão autenticada válida no contexto do host.
- Usuário efetivamente autorizado com `ACC_MATRIZ`.
- Dados reais autorizados para consulta.
- Identificador real obtido pela consulta para teste de download.
- Evidência efetiva de `Content-Disposition` e CORS no contexto autenticado.
- Disponibilização de registros CNAB-150 quando aplicável.
- Evidência dos formatos temporais efetivamente serializados pelo backend.

## 18. Parecer conclusivo

**INTEGRAÇÃO IMPLEMENTADA — VALIDAÇÃO REAL PARCIAL OU PENDENTE.**

As correções CF-01 a CF-06 foram implementadas e cobertas por testes
direcionados, mas o HTTP 403 real não teve sua causa conclusivamente
identificada. A validação integral da integração, downloads e CNAB permanece
dependente de sessão autenticada no host SIACC DES e dados reais autorizados.
