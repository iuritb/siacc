# STRY00144093 — Saneamento pontual do plano INC-01 v0.3

## Autorização

Autorizo exclusivamente o saneamento documental do plano INC-01 v0.3.

Não autorizo implementação.

Atue como feature-architect.

Utilize as skills feature-design, backend-contract-analysis e api-integration.

## Arquivo autorizado

docs/work-items/STRY00144093/inc-01-implementation-plan.md

Preserve a versão v0.3 e registre uma revisão documental complementar.

Não reescreva integralmente o documento.

Não remova seções existentes.

Não altere feature-technical-design.md ou approvals.md.

As decisões DI-01 a DI-07 já foram confirmadas pelo responsável e não deverão ser reabertas.

## Tarefa 1 — Correção temporal obrigatória

Localize e elimine a expressão:

"String vazia/null: null ou erro conforme presença aprovada."

Substitua pela política definitiva:

- String temporal válida: preservar.
- Null: preservar null.
- Campo temporal ausente: normalizar para null.
- String vazia: erro de contrato.
- String composta apenas por espaços: erro de contrato.
- Data inexistente: erro de contrato.
- Hora inválida: erro de contrato.
- Tipo incompatível: erro de contrato.
- Offset, timezone ou Z: erro de contrato.
- Fração de segundos: aceitar de um a nove dígitos, exclusivamente quando houver segundos.

Aplicar a política tanto a LocalDateTime quanto a LocalTime.

Não fabricar data para dataHoraSituacao.

Não alterar os formatos confirmados.

## Tarefa 2 — Acrescentar anexo normativo

Acrescente ao final do documento, antes do Gate, uma seção:

ANEXO NORMATIVO — CONTROLES EXECUTÁVEIS DO INC-01

O anexo deverá conter obrigatoriamente os blocos A a H abaixo.

Não substituir os blocos por resumos.

### Bloco A — Matriz integral de validação

Criar uma tabela com exatamente os oito campos:

- id
- nomeArquivo
- tipoArquivo
- situacao
- dataHoraProcessamento
- dataHoraSituacao
- convenio
- sequencial

Colunas obrigatórias:

- Campo.
- Tipo Java.
- Tipo TypeScript.
- Campo ausente.
- Null.
- Valor vazio.
- Valor válido.
- Valor inválido.
- Decisão ou evidência.

Preservar DI-01 a DI-07.

Para campos ainda sem política de presença definida, apresentar uma proposta explícita, determinística e identificada como complementar.

Não utilizar expressões abertas como "conforme necessidade".

Payload não-array, registro estruturalmente inválido e ID duplicado invalidam a resposta integral.

Array vazio é estruturalmente válido.

Propriedades adicionais desconhecidas não deverão sobrescrever campos validados.

### Bloco B — Contratos e responsabilidades

Definir assinaturas TypeScript exatas dos helpers necessários.

Definir o resultado discriminado da validação integral.

Definir o erro técnico local de configuração e argumento.

Distinguir esse erro de ErroConsolidadoSeguro.

Definir os arquivos responsáveis.

Preservar:

consultarPorData(data: string): Observable<unknown>

baixarPorId(id: number): Observable<HttpResponse<Blob>>

O serviço utiliza defer, valida configuração e argumentos, compõe URLs e transporta respostas.

Os helpers validam o payload.

A Query futura normaliza resultados funcionais.

Não criar contratos executáveis reservados a incrementos posteriores.

Definir explicitamente:

- responseType: 'blob'.
- observe: 'response'.
- GET /consulta/consolidado/{data}.
- GET /consulta/consolidado/{id}/download.

### Bloco C — Matriz de arquivos e ordem de implementação

Utilizar os dez caminhos já registrados no plano como lista inicial.

Para cada caminho, definir:

- Operação.
- Responsabilidade.
- Exports.
- Dependências.
- Spec correspondente.
- Natureza executável ou exclusivamente de tipos.

Identificar contratos que devam ser adiados para incrementos posteriores.

Preservar as três specs confirmadas.

Ordem obrigatória:

1. Verificar arquivos existentes e alterações locais.
2. Criar DTO e modelo.
3. Criar contratos necessários.
4. Criar helpers.
5. Criar testes dos helpers.
6. Criar configuração HTTP.
7. Criar testes da configuração.
8. Criar serviço HTTP.
9. Criar testes do serviço.
10. Verificar compilação.
11. Verificar cobertura individual.
12. Executar regressão aplicável.
13. Consolidar evidências para revisão.

Essa ordem é exclusivamente planejamento. Não executar nenhuma etapa.

### Bloco D — Matriz de testes

Criar uma tabela com:

- ID.
- Spec.
- Cenário.
- Entrada.
- Resultado esperado.
- Decisão relacionada.

Cobrir integralmente a matriz de validação do bloco A.

Incluir testes de:

- Factory padrão.
- Injeção root.
- Override por useValue.
- URL inválida.
- Contexto e barras finais.
- Endpoints.
- Observable sem inscrição.
- Erros locais reativos.
- Ausência de requisição após erro local.
- Payload unknown preservado.
- Array vazio preservado.
- Blob e headers.
- HTTP 400, 403, 404 e 500.
- Erro de rede.
- Cancelamento por unsubscribe.

Preservar os significados de T01, T13, T15, T16, T17 e T18.

Não exigir normalização funcional da Query nos testes do serviço.

### Bloco E — Comandos e cobertura

Inspecionar diretamente as configurações existentes.

Registrar os seguintes comandos direcionados, após conferir sua compatibilidade:

npm test -- --runTestsByPath src/app/features/retorno-consolidado/domain/retorno-consolidado.helpers.spec.ts

npm test -- --runTestsByPath src/app/features/retorno-consolidado/config/retorno-consolidado-http.config.spec.ts

npm test -- --runTestsByPath src/app/services/retorno-consolidado/retorno-consolidado.service.spec.ts

Registrar também o comando conjunto contendo os três caminhos completos.

Registrar um comando de cobertura direcionada com collectCoverageFrom explícito para todos os arquivos executáveis do incremento.

Não utilizar placeholders.

Não modificar Jest.

Não reduzir thresholds.

Definir verificação individual de coverage/lcov.info:

- Linhas: LH / LF.
- Branches: BRH / BRF.
- Funções: FNH / FNF.
- Multiplicar por 100 para obter percentual.
- Denominador zero: métrica não aplicável.

Preservar a exigência de cobertura mínima de 80% por arquivo executável alterado.

Distinguir cobertura Jest e SonarQube.

Verificar a aplicabilidade de:

npx --no-install tsc --noEmit -p tsconfig.spec.json

Apresentar evidência literal de files, include, exclude e extends.

Demonstrar como as três specs e seus imports alcançam os arquivos previstos.

Se não for suficiente, definir alternativa com ferramentas existentes.

Registrar também os comandos de build Angular, build Single SPA e regressão.

Classificar comandos obrigatórios e complementares.

Não executar nenhum comando.

### Bloco F — Critérios de conclusão e reversão

Definir critérios da futura implementação:

- Escopo respeitado.
- DI-01 a DI-07 implementadas.
- Contratos consistentes.
- Três specs aprovadas.
- Compilação efetiva.
- Cobertura individual comprovada.
- Endpoints corretos.
- Erros reativos.
- Cancelamento.
- Ausência de alterações no legado.
- Ausência de novas dependências.
- Ausência de chamadas HTTP reais nos testes.
- Evidências para feature-reviewer.
- Aprovação explícita do responsável.

Definir reversão segura dos arquivos introduzidos.

Preservar trabalho preexistente.

Não executar reversão ou comandos destrutivos.

### Bloco G — Rastreabilidade e ressalvas

Criar matriz RC-01 a RC-07.

Criar matriz RP-01 a RP-08 com estados sustentados por evidências.

Identificar especificamente RP-02, RP-03, RP-06 e RP-08.

Criar matriz D01 a D06 com:

- Divergência original.
- Impacto no INC-01.
- Tratamento.
- Incremento responsável.
- Dependência externa.
- Estado.

Consultar backend-divergences.md.

Não reconstruir divergências por memória.

Preservar todas as dependências de A6.

Não declarar CA01 integralmente atendido.

Preservar a classificação da A3 como ESTADO ATUAL CONSISTENTE, sem comprovação histórica integral.

### Bloco H — Gate

Registrar:

- Plano v0.3 saneado documentalmente.
- Decisões DI confirmadas.
- Eventuais propostas complementares pendentes.
- Implementação não autorizada.
- INC-02 a INC-06 não autorizados.
- A5 e A6 pendentes.

## Tarefa 3 — Verificação objetiva

Releia diretamente o documento após a edição.

Confirme a existência efetiva dos oito blocos A a H.

Não declare um bloco concluído se seu conteúdo estiver ausente.

Apresente uma tabela com:

- Bloco.
- Seção existente.
- Intervalo de linhas.
- Resultado da verificação.
- Pendência remanescente.

Releia também a seção DI-03 para comprovar a remoção da ambiguidade temporal.

Informe se houve falha de edição.

Não ocultar limitações.

## Restrições

- Não implementar.
- Não criar arquivos de código.
- Não criar specs.
- Não alterar configurações.
- Não alterar documentos aprovados.
- Não alterar approvals.md.
- Não alterar o Development Kit.
- Não executar comandos, testes ou builds.
- Não realizar chamadas HTTP.
- Não instalar dependências.
- Não fazer commit ou push.
- Não iniciar outro incremento.

Modificar exclusivamente inc-01-implementation-plan.md.

Aguardar aprovação explícita do responsável.