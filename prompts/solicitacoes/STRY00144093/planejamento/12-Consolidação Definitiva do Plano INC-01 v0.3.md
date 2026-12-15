# STRY00144093 — Consolidação Definitiva do Plano INC-01 v0.3

## 1. Autorização e objetivo

Autorizo exclusivamente a consolidação técnica e documental do plano INC-01 — Contratos e integração HTTP da HU STRY00144093.

As decisões DI-01 a DI-07 foram explicitamente confirmadas pelo responsável.

Não solicito uma nova avaliação aberta de alternativas arquiteturais.

O objetivo desta atividade é incorporar as decisões confirmadas, eliminar as ambiguidades restantes da v0.2, recuperar os controles perdidos da v0.1 e verificar a integridade da A3 aprovada.

Produza a versão v0.3 do plano.

Estado obrigatório:

AGUARDANDO APROVAÇÃO DO PLANO — IMPLEMENTAÇÃO NÃO AUTORIZADA.

Esta autorização não permite implementação.

## 2. Agente e skills

Atue como feature-architect.

Utilize:

- feature-design
- backend-contract-analysis
- api-integration

Respeite o SIACC Development Kit v1.1.1.

Não altere agents, instructions ou skills.

## 3. Documentos obrigatórios

Consulte:

- docs/work-items/STRY00144093/inc-01-implementation-plan.md
- docs/work-items/STRY00144093/feature-technical-design.md
- docs/work-items/STRY00144093/approvals.md
- docs/work-items/STRY00144093/requirements-analysis-v0.4.md
- docs/work-items/STRY00144093/technical-investigation.md
- docs/work-items/STRY00144093/backend-contract.md
- docs/work-items/STRY00144093/backend-divergences.md
- docs/work-items/STRY00144093/scope-contract-first.md
- docs/work-items/STRY00144093/integration-test-plan.md

Recupere também a versão v0.1 do plano INC-01 a partir do histórico desta conversa, caso esteja disponível.

Não presumir acesso a versões anteriores inexistentes.

Se a v0.1 não estiver acessível, informe a limitação e reconstrua os controles obrigatórios descritos neste prompt, sem afirmar que recuperou literalmente o documento anterior.

Confirme:

- A1 v0.4 aprovada.
- A2 v0.2 aprovada.
- A3 v0.3 aprovada com ressalvas.
- Contract-First vigente.
- INC-01 ainda não autorizado.
- INC-02 a INC-06 não autorizados.
- A5 pendente.
- A6 pendente de A5 e autorização própria.

## 4. Verificação da integridade da A3

Esta verificação deverá ocorrer antes de editar o plano INC-01.

Na revisão anterior, foi informado:

"Vou consolidar as correções finais no plano, atualizar a referência da árvore no A3 e preparar a reapresentação v0.2 para revisão."

Posteriormente, foi informado:

"Nenhum outro documento foi alterado."

Existe uma inconsistência entre essas afirmações.

Não concluir automaticamente que houve alteração indevida.

Verifique diretamente:

- feature-technical-design.md
- approvals.md
- Histórico de edições disponível na conversa.
- Histórico ou comparação de versões disponível no workspace, caso acessível sem executar comandos.

Confirme no documento A3:

- Versão v0.3.
- Estado APROVADA COM RESSALVAS.
- Data e registro da aprovação.
- DA-01 a DA-17.
- DA-C01 a DA-C08.
- DF-01 a DF-08.
- RP-01 a RP-08.
- D01 a D06.
- Sequência INC-01 a INC-06.
- Ausência de autorização de implementação.
- Preservação das dependências externas.

Verifique especificamente se houve alteração na árvore de arquivos ou nas referências ao INC-01 durante a revisão anterior.

Apresente uma das conclusões:

- INTEGRIDADE CONFIRMADA: existe evidência suficiente de comparação com a versão anterior.
- ESTADO ATUAL CONSISTENTE: conteúdo vigente conferido, mas não há comparação histórica suficiente.
- DIVERGÊNCIA IDENTIFICADA: alteração ou inconsistência comprovada.
- VERIFICAÇÃO INCONCLUSIVA: evidência insuficiente.

Não utilizar apenas o estado limpo do Git como comprovação, considerando que documentos podem estar ignorados.

Não executar comandos Git nesta atividade.

Não corrigir, restaurar ou modificar feature-technical-design.md.

Não modificar approvals.md.

Se houver divergência material, descreva-a e aguarde autorização específica para correção.

## 5. DI-01 — Configuração HTTP confirmada

A decisão está fechada.

Utilizar InjectionToken com providedIn: 'root' e factory própria.

Não utilizar provider separado sem registro efetivo.

Não utilizar provider local como alternativa.

Não alterar AppModule.

O contrato conceitual obrigatório é:

```typescript
export interface RetornoConsolidadoHttpConfig {
  readonly baseUrl: string;
}

export const RETORNO_CONSOLIDADO_HTTP_CONFIG =
  new InjectionToken<RetornoConsolidadoHttpConfig>(
    'RETORNO_CONSOLIDADO_HTTP_CONFIG',
    {
      providedIn: 'root',
      factory: () => ({
        baseUrl: environment.backendBatchRemessa
      })
    }
  );
```

Caminho previsto:

src/app/features/retorno-consolidado/config/retorno-consolidado-http.config.ts

A factory deverá apenas disponibilizar a configuração.

Não validar a URL durante a criação do token.

A validação deverá ocorrer quando uma operação HTTP for inscrita, conforme DI-06.

O serviço deverá utilizar o token por injeção de dependência.

O token deverá permitir substituição por useValue em testes.

Não criar RETORNO_CONSOLIDADO_HTTP_CONFIG_PROVIDER redundante.

Não modificar environments.

### 5.1. Política da URL base

Consolidar:

- HTTP e HTTPS absolutos: aceitos quando válidos.
- URL vazia: erro de configuração.
- URL composta apenas por espaços: erro de configuração.
- Placeholder não substituído: erro de configuração.
- URL relativa: erro de configuração.
- Protocolo diferente de HTTP/HTTPS: erro de configuração.
- Credenciais incorporadas: erro de configuração.
- Query string: erro de configuração.
- Fragmento: erro de configuração.
- URL malformada: erro de configuração.
- Contexto existente no caminho: preservar.
- Barras finais: normalizar para composição correta.
- Nenhum fallback para mocks.

Definir tratamento de espaços externos e múltiplas barras finais.

Não alterar o hostname ou o contexto configurado.

Não criar URL fictícia produtiva.

A URL real publicada permanece pendente de A6.

### 5.2. Endpoints

Utilizar exclusivamente:

GET /consulta/consolidado/{data}

GET /consulta/consolidado/{id}/download

Não criar query params.

Não criar endpoint de detalhes.

Não criar endpoint de geração.

Definir assinaturas exatas dos helpers responsáveis pela validação e composição da URL.

### 5.3. Testes

A spec própria da configuração deverá comprovar:

- Factory padrão do InjectionToken.
- Origem environment.backendBatchRemessa.
- Resolução do token sem provider manual adicional.
- Override por useValue.
- URL válida.
- Preservação de contexto.
- Normalização de barras.
- Rejeição de configuração inválida.

Não executar os testes nesta atividade.

## 6. DI-02 — Nulabilidade de nomeArquivo confirmada

O responsável confirmou:

```typescript
readonly nomeArquivo: string | null;
```

Aplicar ao DTO validado e ao ModeloConsolidado.

Política obrigatória:

| Entrada | Resultado |
|---|---|
| String não vazia | Preservar |
| Null | Preservar null |
| String vazia | Normalizar para null |
| Apenas espaços | Normalizar para null |
| Campo ausente | Erro estrutural |
| Tipo não textual e não nulo | Erro estrutural |

Não fabricar nome.

Não invalidar a consulta exclusivamente porque nomeArquivo está explicitamente nulo ou vazio.

Não bloquear automaticamente o recebimento binário por ID quando nomeArquivo estiver indisponível.

Não confundir indisponibilidade do nome com ausência do campo.

A segurança do filename utilizado pelo navegador permanece no INC-05.

Preservar a prioridade:

1. filename* válido.
2. filename válido.
3. nomeArquivo válido do DTO.
4. Erro quando não houver nome seguro.

Não inventar nome genérico ou extensão.

Registrar DI-02 como refinamento confirmado pelo responsável para o INC-01.

Não modificar a A3 nesta atividade.

## 7. DI-03 — Datas e horários confirmados

Utilizar formatos locais explícitos.

### 7.1. Data da consulta

Formato obrigatório:

yyyy-MM-dd

Validar:

- Ano com quatro dígitos.
- Mês.
- Dia.
- Quantidade de dias do mês.
- Ano bissexto.
- Datas inexistentes.

Não utilizar conversão UTC.

Não utilizar Date.parse como única validação.

Não emitir requisição com data inválida.

### 7.2. dataHoraProcessamento

Formatos provisórios aceitos:

- yyyy-MM-ddTHH:mm
- yyyy-MM-ddTHH:mm:ss
- yyyy-MM-ddTHH:mm:ss seguido de fração de um a nove dígitos.

A fração somente será aceita quando houver segundos.

Validar os componentes de calendário e horário.

### 7.3. dataHoraSituacao

Formatos provisórios aceitos:

- HH:mm
- HH:mm:ss
- HH:mm:ss seguido de fração de um a nove dígitos.

Não acrescentar data.

Não inferir data a partir da consulta.

Não converter para timezone.

### 7.4. Política obrigatória dos campos temporais

| Entrada | Resultado |
|---|---|
| String válida | Preservar |
| Null | Preservar null |
| Campo ausente | Normalizar para null |
| String vazia | Erro de contrato |
| Apenas espaços | Erro de contrato |
| Data inexistente | Erro de contrato |
| Hora inválida | Erro de contrato |
| Tipo incompatível | Erro de contrato |
| Offset | Erro de contrato |
| Timezone | Erro de contrato |
| Sufixo Z | Erro de contrato |
| Fração inválida | Erro de contrato |

Limites:

- Horas: 00 a 23.
- Minutos: 00 a 59.
- Segundos: 00 a 59.

Não manter expressões como:

- ISO ou equivalente.
- Null ou erro.
- Conforme necessidade.
- Validar posteriormente.

A serialização real continua pendente de A6.

A formatação visual pt-BR não pertence ao INC-01.

## 8. DI-04 — Validação numérica confirmada

### 8.1. id

Aceitar exclusivamente number inteiro seguro e positivo.

Utilizar Number.isSafeInteger.

Rejeitar:

- Zero.
- Negativos.
- Frações.
- NaN.
- Infinity.
- Strings numéricas.
- Valores inseguros.
- Null.
- Campo ausente.

IDs duplicados invalidam a resposta integral.

Não arredondar.

Não converter números inseguros em strings.

Não recuperar artificialmente precisão perdida.

### 8.2. convenio

Aceitar:

- Inteiro seguro.
- Null.

Não impor positividade sem evidência de negócio.

Zero e negativos são aceitos provisoriamente.

Rejeitar:

- Frações.
- NaN.
- Infinity.
- Valores inseguros.
- Strings numéricas.

### 8.3. sequencial

Aceitar:

- Inteiro dentro do intervalo Java Integer.
- Null.

Limites:

- Mínimo: -2147483648.
- Máximo: 2147483647.

Não impor positividade sem evidência.

Rejeitar frações, strings e valores fora dos limites.

### 8.4. Campos ausentes

Para convenio e sequencial, registrar explicitamente a política de presença.

A proposta complementar é considerar campo ausente um erro estrutural, distinguindo ausência de null explícito.

Caso essa política contrarie evidência do contrato aprovado, apresentar a divergência.

Não tratar a proposta complementar como decisão funcional previamente confirmada.

A precisão e a representação JSON real dos tipos Java permanecem pendentes de A6.

## 9. Recuperar a matriz integral de validação RP-02

A versão v0.2 eliminou parte da matriz existente na v0.1.

Recuperar uma matriz completa para:

- id
- nomeArquivo
- tipoArquivo
- situacao
- dataHoraProcessamento
- dataHoraSituacao
- convenio
- sequencial

Para cada campo, registrar:

- Tipo Java.
- Tipo esperado no DTO validado.
- Tipo no ModeloConsolidado.
- Presença obrigatória ou tolerância de ausência.
- Aceitação de null.
- Aceitação de string vazia.
- Formato válido.
- Limites.
- Comportamento diante de ausência.
- Comportamento diante de null.
- Comportamento diante de tipo incorreto.
- Comportamento diante de valor inválido.
- Evidência estática.
- Política defensiva.
- Decisão DI relacionada.
- Testes correspondentes.
- Dependência de A6.

Para tipoArquivo e situacao:

- Não criar enums fechados sem evidência.
- Preservar strings desconhecidas não vazias.
- Não mapear tipoArquivo para Tipo de Remessa.
- Não mapear RETORNADO para DISPONÍVEL.
- Não bloquear CNAB-150.

Recuperar da v0.1 a política de presença e nulabilidade desses campos, quando disponível.

Se ainda houver lacuna, apresentar uma proposta determinística claramente identificada para aprovação.

Não inventar regra de negócio.

### 9.1. Política integral do payload

Preservar:

- Array vazio válido: sucesso vazio na futura Query.
- Resposta não-array: erro de contrato.
- Corpo ausente: erro de contrato.
- Elemento não-objeto: erro de contrato.
- Registro estruturalmente inválido: rejeição integral.
- ID inválido ou duplicado: rejeição integral.
- Não omitir registros silenciosamente.
- Não fabricar informações.
- Não converter erro em lista vazia.

Definir tratamento de propriedades adicionais desconhecidas.

Não permitir que propriedades adicionais sobrescrevam os campos validados do modelo.

Distinguir ausência tolerada por decisão confirmada de ausência estruturalmente inválida.

## 10. DI-05 — Responsabilidades confirmadas

### 10.1. RetornoConsolidadoService

Assinaturas públicas obrigatórias:

```typescript
consultarPorData(data: string): Observable<unknown>

baixarPorId(id: number): Observable<HttpResponse<Blob>>
```

Responsabilidades:

- Injetar HttpClient.
- Injetar configuração HTTP.
- Validar configuração.
- Validar argumentos necessários à requisição.
- Compor endpoints.
- Executar GET.
- Preservar payload unknown da consulta.
- Preservar resposta binária e headers.
- Propagar erros de transporte.

Para download:

- responseType: 'blob'.
- observe: 'response'.

O serviço não deverá:

- Validar integralmente o payload da consulta.
- Produzir resultado success, empty ou contract da Query.
- Normalizar erros para apresentação.
- Criar object URL.
- Disparar download pelo navegador.
- Gerenciar estado.
- Gerenciar seleção.
- Implementar autorização operacional.
- Implementar concorrência da Store.

### 10.2. Helpers

Responsabilidades:

- Validação de datas locais.
- Validação de identificadores.
- Validação de números.
- Validação estrutural do payload.
- Detecção de duplicidade.
- Normalização permitida.
- Transformação para ModeloConsolidado.

Definir assinaturas TypeScript exatas.

Adotar resultado discriminado para validação integral do payload.

Estrutura conceitual recomendada:

```typescript
type ValidacaoConsolidadosResult =
  | {
      readonly type: 'valid';
      readonly data: readonly ModeloConsolidado[];
    }
  | {
      readonly type: 'invalid';
      readonly error: ErroValidacaoConsolidado;
    };
```

O array vazio continua sendo estruturalmente válido.

A interpretação funcional de consulta vazia pertence à futura Query.

Definir o contrato ErroValidacaoConsolidado sem incluir payload bruto ou dados sensíveis.

A nomenclatura acima é uma proposta complementar para consolidar DI-05, não uma autorização para alterar decisões arquiteturais aprovadas.

Não criar abstrações redundantes.

### 10.3. Query/Gateway

Reservada ao INC-02.

Responsável pela:

- Orquestração do serviço e helpers.
- Interpretação de sucesso e vazio.
- Normalização funcional de erros.
- Entrega de resultados à Store.

Não criar Query/Gateway no INC-01.

### 10.4. Contratos futuros

Identificar quais contratos serão efetivamente criados no INC-01 e quais permanecerão documentados para os incrementos seguintes.

Não implementar antecipadamente:

- Resultado de disparo pelo navegador.
- Controle de concorrência da Store.
- Feedback visual.
- Contratos de componentes.
- Mecanismos de simulação.

Preservar ModeloConsolidado como nomenclatura única do modelo interno.

Não restaurar DownloadConsolidadoResult redundante.

## 11. DI-06 — Erros reativos confirmados

Utilizar defer para que a validação de configuração e argumentos ocorra durante a inscrição no Observable.

Estrutura conceitual:

```typescript
return defer(() => {
  // Validar configuração.
  // Validar argumentos.
  // Compor URL.
  // Retornar Observable do HttpClient.
});
```

Não implementar código-fonte nesta atividade.

### 11.1. Erros locais

Erros de configuração e argumentos deverão ser emitidos pelo canal de erro do Observable.

Não lançar erros de validação sincronamente durante a chamada pública do método.

Definir representação técnica determinística para:

- configuration
- argument

Definir o tipo ou classe responsável.

Definir o arquivo exato.

Definir como a futura Query distinguirá erros locais de HttpErrorResponse.

Não incluir URL completa, credenciais ou conteúdo sensível em mensagens destinadas à apresentação.

### 11.2. Erros de contrato

Produzidos pelos helpers.

Representados por resultado discriminado.

Não emitidos pelo serviço HTTP como resultado funcional da consulta.

### 11.3. Erros HTTP

Propagar o HttpErrorResponse pelo Observable.

Preservar status necessário à futura Query.

Não converter erro em sucesso.

Não converter erro em array vazio.

Não implementar normalização duplicada.

### 11.4. HTTP 403

Preservar o status 403 para o futuro tratamento de autorização.

A invalidação de autorização pertence ao INC-02 e INC-06.

Não antecipar Store ou comunicação com componente pai.

### 11.5. Erros de rede

Propagar pelo canal de erro do Observable.

A normalização segura para apresentação pertence à Query.

### 11.6. Cancelamento

Utilizar unsubscribe.

Não introduzir AbortController.

Não criar variante abort.

Não emitir erro funcional para cancelamento esperado.

Não implementar switchMap no serviço.

Testar que:

- A requisição não é emitida antes da inscrição.
- Configuração inválida gera erro reativo.
- Argumento inválido gera erro reativo.
- Nenhuma requisição é emitida em caso de erro local.
- Unsubscribe cancela a requisição pendente.

## 12. DI-07 — Qualidade confirmada

O INC-01 deverá possuir três specs:

1. src/app/features/retorno-consolidado/domain/retorno-consolidado.helpers.spec.ts

2. src/app/features/retorno-consolidado/config/retorno-consolidado-http.config.spec.ts

3. src/app/services/retorno-consolidado/retorno-consolidado.service.spec.ts

A cobertura mínima será de 80% por arquivo executável alterado.

Não utilizar cobertura global como substituição.

Não declarar cobertura de 100% para arquivos exclusivamente de tipos.

## 13. Recuperar a matriz de arquivos RP-06

A versão v0.2 apresenta dez caminhos previstos:

- src/app/features/retorno-consolidado/domain/retorno-consolidado-dto.model.ts
- src/app/features/retorno-consolidado/domain/retorno-consolidado.model.ts
- src/app/features/retorno-consolidado/domain/retorno-consolidado.contracts.ts
- src/app/features/retorno-consolidado/domain/retorno-consolidado-error.model.ts
- src/app/features/retorno-consolidado/domain/retorno-consolidado.helpers.ts
- src/app/features/retorno-consolidado/domain/retorno-consolidado.helpers.spec.ts
- src/app/features/retorno-consolidado/config/retorno-consolidado-http.config.ts
- src/app/features/retorno-consolidado/config/retorno-consolidado-http.config.spec.ts
- src/app/services/retorno-consolidado/retorno-consolidado.service.ts
- src/app/services/retorno-consolidado/retorno-consolidado.service.spec.ts

Consolidar a lista definitiva proposta.

Não presumir que todos os dez arquivos são necessários apenas porque foram listados.

Caso algum arquivo contenha exclusivamente contratos reservados ao INC-02 ou INC-05, identificar a necessidade de adiamento.

Não ampliar o escopo sem justificativa.

Para cada arquivo, registrar:

- Caminho completo.
- Operação prevista.
- Responsabilidade.
- Exports públicos.
- Dependências.
- Consumidores.
- Spec correspondente.
- Natureza executável ou exclusivamente de tipos.
- Critério de conclusão.
- Incremento responsável.

Não criar arquivos vazios.

Não criar arquivos de código nesta atividade.

## 14. Recuperar a ordem interna de implementação

Restaurar uma sequência executável para o INC-01.

Ordem recomendada:

1. Verificação dos caminhos e alterações locais.
2. DTO e modelo interno.
3. Contratos necessários.
4. Helpers de validação.
5. Testes dos helpers.
6. Configuração HTTP.
7. Testes da configuração.
8. Serviço HTTP.
9. Testes do serviço.
10. Verificação TypeScript.
11. Cobertura individual.
12. Regressão aplicável.
13. Revisão do escopo e evidências.

Identificar dependências entre subtarefas.

Não executar nenhuma delas nesta atividade.

## 15. Recuperar a matriz integral de testes

Preservar os identificadores de testes existentes na v0.1, quando recuperáveis.

Não alterar o significado de identificadores anteriores sem registrar a mudança.

Novos cenários deverão receber identificadores complementares.

Cada teste deverá conter:

- Identificador.
- Caminho completo da spec.
- Unidade testada.
- Cenário.
- Entrada.
- Resultado esperado.
- Decisão DI relacionada.
- Regra coberta.
- Evidência esperada.

### 15.1. Helpers

Cobrir, no mínimo:

- Array válido.
- Array vazio.
- Payload não-array.
- Corpo ausente.
- Elemento inválido.
- Campo obrigatório ausente.
- Campo temporal ausente.
- Campo temporal nulo.
- Nome nulo.
- Nome vazio.
- Nome composto apenas por espaços.
- Nome ausente.
- Nome com tipo incompatível.
- ID inválido.
- ID duplicado.
- ID inseguro.
- ID zero.
- ID negativo.
- ID textual.
- Convênio nulo.
- Convênio zero.
- Convênio negativo.
- Convênio inseguro.
- Sequencial nos limites de Integer.
- Sequencial fora dos limites.
- Números fracionários.
- NaN e Infinity.
- Datas inexistentes.
- Ano bissexto.
- Horários inválidos.
- Frações temporais válidas e inválidas.
- Offset e timezone.
- Sufixo Z.
- Preservação de LocalTime sem data.
- Tipo de arquivo desconhecido válido.
- Situação desconhecida válida.
- Propriedades adicionais.
- Rejeição integral de resposta inválida.

Ajustar entradas e resultados à matriz de validação consolidada.

### 15.2. Configuração HTTP

Cobrir:

- Factory padrão.
- Injeção automática do token root.
- Override por useValue.
- URL HTTP.
- URL HTTPS.
- URL vazia.
- URL relativa.
- Placeholder.
- Protocolo inválido.
- Credenciais incorporadas.
- Query string.
- Fragmento.
- Contexto existente.
- Barras finais.
- URL malformada.

### 15.3. Serviço HTTP

Utilizar HttpTestingController.

Cobrir:

- Observable sem inscrição não emite requisição.
- Método GET.
- URL exata da consulta.
- Data válida.
- Data inválida.
- URL exata do download.
- ID válido.
- ID inválido.
- Preservação do array recebido.
- Preservação de array vazio.
- Preservação de objeto inesperado como unknown.
- Recebimento de Blob.
- Preservação de HttpResponse.
- Preservação de Content-Disposition.
- Ausência de header opcional.
- HTTP 400.
- HTTP 403.
- HTTP 404.
- HTTP 500.
- Erro de rede.
- Configuração inválida.
- Argumento inválido.
- Emissão reativa de erros locais.
- Ausência de requisição após erro local.
- Cancelamento por unsubscribe.
- Ausência de requisições pendentes.

Não testar responsabilidades futuras da Query no serviço.

Não utilizar mocks produtivos.

Não realizar chamadas HTTP reais.

## 16. Comandos exatos de execução

Verificar diretamente:

- package.json.
- jest.config.ts.
- tsconfig.json.
- tsconfig.spec.json.
- tsconfig.app.json.
- angular.json.
- sonar.properties.

Não executar comandos nesta preparação.

### 16.1. Testes direcionados

Consolidar comandos completos para as três specs.

Candidatos:

```bash
npm test -- --runTestsByPath src/app/features/retorno-consolidado/domain/retorno-consolidado.helpers.spec.ts
```

```bash
npm test -- --runTestsByPath src/app/features/retorno-consolidado/config/retorno-consolidado-http.config.spec.ts
```

```bash
npm test -- --runTestsByPath src/app/services/retorno-consolidado/retorno-consolidado.service.spec.ts
```

### 16.2. Execução conjunta

Consolidar um único comando contendo os três caminhos completos.

Não utilizar placeholders.

### 16.3. Cobertura direcionada

Apresentar um comando Jest completo que:

- Execute as três specs.
- Habilite cobertura.
- Inclua explicitamente todos os arquivos executáveis previstos.
- Gere evidência por arquivo.
- Preserve as configurações existentes.

Avaliar collectCoverageFrom e demais opções CLI efetivamente suportadas pela versão Jest do projeto.

Não modificar jest.config.ts.

Não excluir arquivos executáveis.

Não reduzir thresholds.

Não apresentar comando genérico sem caminhos.

Considerar o ambiente Windows do workspace e a sintaxe de terminal aplicável.

### 16.4. Cobertura individual

Definir como consultar:

coverage/lcov.info

Identificar:

- SF: arquivo.
- LF: linhas instrumentadas.
- LH: linhas cobertas.
- BRF: branches instrumentados.
- BRH: branches cobertos.
- FNF: funções instrumentadas.
- FNH: funções cobertas.

Definir o cálculo das métricas.

Distinguir cobertura de linhas, branches e funções.

Distinguir a cobertura Jest da cobertura combinada utilizada pelo SonarQube.

Não afirmar que a cobertura local comprova automaticamente aprovação no SonarQube.

A métrica de cobertura do projeto deverá ser preservada.

Caso não exista evidência suficiente sobre a métrica exata exigida pelo quality gate, identificar essa limitação e propor a verificação local conservadora, sem alterar a configuração.

### 16.5. Compilação TypeScript

Avaliar concretamente:

```bash
npx --no-install tsc --noEmit -p tsconfig.spec.json
```

Inspecionar:

- extends.
- files.
- include.
- exclude.
- Tipos Jest.
- Dependências importadas pelas specs.

Demonstrar por que os arquivos previstos serão alcançados ou não.

Não utilizar apenas a expressão "comando candidato".

Definir o comando planejado definitivo, condicionado à execução futura.

Caso o comando não seja suficiente, propor alternativa que utilize as ferramentas já instaladas.

Não instalar ferramentas.

Não modificar tsconfigs.

### 16.6. Builds e regressão

Verificar a aplicabilidade de:

```bash
npm run ng -- build
```

```bash
npm run build:single-spa:siacc-pixautomatico-frontend
```

```bash
npm test
```

Distinguir:

- Teste unitário.
- Verificação TypeScript.
- Build Angular.
- Build Single SPA.
- Regressão da aplicação existente.

Não afirmar que o build alcança automaticamente arquivos ainda não integrados.

Registrar quais comandos são obrigatórios para o INC-01 e quais são verificações complementares, com justificativa.

Não executar nenhum comando nesta atividade.

## 17. Recuperar os critérios de conclusão da implementação

Os critérios da v0.2 descrevem predominantemente a preparação documental.

Restaurar critérios específicos para a futura implementação.

O INC-01 somente poderá ser recomendado para aprovação após evidência de:

- Escopo respeitado.
- Arquivos autorizados exclusivamente.
- DTO e modelo consistentes.
- DI-01 a DI-07 implementadas.
- Validação determinística.
- Rejeição integral de payload estruturalmente inválido.
- IDs seguros.
- InjectionToken root funcional.
- Factory padrão funcional.
- Override em testes.
- URL validada antes da emissão HTTP.
- Endpoints corretos.
- Consulta JSON.
- Recebimento binário.
- Preservação dos headers.
- Erros locais reativos.
- Propagação de erros HTTP.
- Cancelamento.
- Três specs aprovadas.
- Cobertura individual exigida.
- Compilação efetiva.
- Ausência de novas dependências.
- Ausência de alterações no legado.
- Ausência de chamadas HTTP reais nos testes.
- Ausência de mocks produtivos.
- Dependências externas preservadas.
- Revisão técnica pelo feature-reviewer.
- Aprovação explícita do responsável.

Distinguir claramente:

1. Plano preparado.
2. Plano aprovado.
3. Implementação autorizada.
4. Implementação concluída.
5. Testes aprovados.
6. Revisão técnica concluída.
7. Incremento aprovado.

Não declarar nenhuma condição futura como já satisfeita.

## 18. Recuperar o procedimento de reversão segura

Identificar:

- Arquivos novos previstos.
- Arquivos existentes eventualmente afetados.
- Alterações exclusivas do incremento.
- Dependências introduzidas.
- Evidências necessárias antes da reversão.
- Necessidade de autorização.

A reversão deverá preservar trabalho preexistente.

Não recomendar:

- git reset destrutivo.
- git clean.
- checkout destrutivo.
- descarte indiscriminado de arquivos.

Não executar reversão.

## 19. Arquivos protegidos

Preservar integralmente:

- src/app/app.module.ts
- src/app/app-routing.module.ts
- src/main.single-spa.ts
- src/environments/environment.ts
- src/environments/environment.prod.ts
- angular.json
- package.json
- Lockfiles.
- Configurações Jest.
- Configurações Sonar.
- Tsconfigs.
- RelatorioRemessaComponent.
- Protótipo existente.
- Aba Remessas.
- Aba Consolidados existente.
- Serviços legados.
- approvals.md.
- feature-technical-design.md.
- Documentos aprovados da A1 e A2.
- Instructions.
- Agents.
- Skills.

Não criar interceptor, Store, Query, componente ou utilitário de download pelo navegador.

Não antecipar INC-02 a INC-06.

## 20. Rastreabilidade e dependências externas

Recuperar a rastreabilidade explícita de:

- RP-02.
- RP-03.
- RP-06.
- RP-08.
- RC-01 a RC-07.
- DI-01 a DI-07.
- DF-01 a DF-08.
- DA-C01 a DA-C08.
- D01 a D06.

Não alterar significados anteriores.

Para cada divergência D01 a D06, registrar:

- Descrição original.
- Relação com INC-01.
- Tratamento aplicável.
- Incremento responsável.
- Dependência externa.
- Condição de encerramento.
- Estado.

Preservar como pendências externas:

- URL publicada.
- Autenticação real pelo HUB.
- Serialização JSON.
- Nulabilidade real.
- Precisão de Long.
- CORS.
- Content-Disposition.
- Formato real dos erros HTTP.
- Suporte real ao CNAB-150.
- Divergências D01 a D06.
- Proveniência do protótipo, reservada ao INC-06.

Não declarar CA01 integralmente atendido.

Não encerrar divergências por tratamento visual.

Não realizar chamadas HTTP.

## 21. Estado da RP-08

Verificar as correções documentais da A3 sem editar o documento.

Apresentar evidências relativas a:

- Histórico da aprovação.
- Árvore consolidada.
- Caminhos completos.
- Redação original de CA01 e CA02.
- Estados das decisões DA.
- Referências cruzadas.
- Estados das ressalvas.

Se algum item continuar incorreto, registrar RP-08 como parcialmente pendente.

Não declarar RP-08 corrigida sem evidência.

Não permitir que uma pendência meramente documental reabra automaticamente a arquitetura aprovada.

Caso exista inconsistência material que afete o INC-01, identificar seu impacto e solicitar autorização específica.

## 22. Matriz de consolidação das decisões

Apresentar matriz DI-01 a DI-07 contendo:

- Identificador.
- Decisão confirmada.
- Seção do plano.
- Arquivos previstos.
- Testes correspondentes.
- Evidência documental.
- Estado.

Utilizar o estado:

CONFIRMADA PELO RESPONSÁVEL — IMPLEMENTAÇÃO PENDENTE.

Não reabrir alternativas já decididas.

Não confundir confirmação das decisões com aprovação integral do plano.

Apresentar também matriz RC-01 a RC-07 contendo:

- Problema original.
- Correção consolidada.
- Decisão DI relacionada.
- Seção correspondente.
- Limitação remanescente.
- Estado.

Não declarar correção concluída se ainda houver ambiguidade material.

## 23. Entregável autorizado

Modificar exclusivamente:

docs/work-items/STRY00144093/inc-01-implementation-plan.md

Identificação obrigatória:

INC-01 — Contratos e Integração HTTP — v0.3

Estado:

AGUARDANDO APROVAÇÃO DO PLANO.

Gate:

A4 — preparação documental; implementação não autorizada.

Preservar o histórico v0.1 e v0.2.

Registrar as decisões DI-01 a DI-07 como confirmadas.

O documento final deverá conter:

- Objetivo.
- Escopo.
- Fora do escopo.
- Pré-condições.
- Evidências consultadas.
- Verificação da integridade da A3.
- Matriz integral de validação.
- Contratos conceituais.
- Configuração HTTP definitiva.
- Estratégia de erros reativos.
- Matriz de arquivos.
- Dependências.
- Ordem interna de implementação.
- Matriz integral de testes.
- Comandos exatos.
- Estratégia de cobertura.
- Estratégia de compilação.
- Critérios de conclusão.
- Reversão segura.
- Arquivos protegidos.
- Rastreabilidade.
- Dependências externas.
- Matriz RC.
- Matriz DI.
- Estado das ressalvas.
- Gate de autorização.

Não substituir matrizes detalhadas por resumos.

Não eliminar controles anteriores para reduzir o tamanho do documento.

Não criar outros documentos.

## 24. Verificação final de consistência

Após a edição, releia integralmente o arquivo diretamente do workspace.

Verifique:

- InjectionToken com factory própria.
- Ausência de provider redundante.
- Ausência de alternativas de DI não resolvidas.
- Nulabilidade de nomeArquivo consistente.
- Formatos temporais determinísticos.
- Política numérica consistente.
- Matriz de validação completa.
- Assinaturas dos helpers definidas.
- Service sem responsabilidades da Query.
- Erros locais reativos por defer.
- Três specs previstas.
- Comandos completos.
- Cobertura individual.
- Compilação fundamentada.
- Ordem interna recuperada.
- Critérios de conclusão da implementação.
- Reversão segura.
- D01 a D06 preservadas.
- RP-08 classificada conforme evidência.
- A3 não modificada nesta atividade.
- approvals.md não modificado.
- Nenhum incremento autorizado.

Não considerar suficiente uma confirmação genérica.

## 25. Relatório final obrigatório

Apresente:

1. Resumo executivo.
2. Skills utilizadas.
3. Documentos consultados.
4. Resultado da verificação de integridade da A3.
5. Evidências e limitações dessa verificação.
6. Matriz DI-01 a DI-07.
7. Matriz RC-01 a RC-07.
8. Matriz integral de validação.
9. Configuração HTTP definitiva.
10. Contratos e responsabilidades.
11. Matriz definitiva de arquivos.
12. Ordem interna de implementação.
13. Matriz de testes.
14. Comandos exatos.
15. Estratégia de cobertura individual.
16. Estratégia de compilação.
17. Controles da v0.1 recuperados ou reconstruídos.
18. Estado RP-01 a RP-08.
19. Dependências externas.
20. Eventuais decisões complementares pendentes.
21. Evidências literais de persistência da v0.3.
22. Arquivo efetivamente modificado.
23. Parecer fundamentado sobre prontidão.

Utilizar uma das conclusões:

- PRONTO PARA APROVAÇÃO DO PLANO INC-01 v0.3.
- PRONTO COM RESSALVAS EXPLICITAMENTE IDENTIFICADAS.
- NÃO PRONTO — BLOQUEADORES MATERIAIS IDENTIFICADOS.

Não declarar implementação autorizada.

## 26. Restrições finais

- Não implementar código.
- Não criar arquivos de código-fonte.
- Não criar specs.
- Não modificar AppModule.
- Não modificar environments.
- Não modificar angular.json.
- Não modificar package.json.
- Não modificar lockfiles.
- Não modificar tsconfigs.
- Não modificar Jest ou Sonar.
- Não alterar o legado.
- Não alterar o protótipo.
- Não alterar feature-technical-design.md.
- Não alterar approvals.md.
- Não alterar documentos aprovados.
- Não alterar o Development Kit.
- Não criar A3 v0.4.
- Não instalar dependências.
- Não executar comandos.
- Não executar testes.
- Não executar builds.
- Não executar cobertura.
- Não realizar chamadas HTTP.
- Não utilizar SQL ou armazenamento alternativo.
- Não fazer commit ou push.
- Não descartar alterações locais.
- Não iniciar implementação.
- Não iniciar INC-02.
- Não aprovar A4, A5 ou A6.

A autorização atual é exclusivamente documental.

Ao concluir, aguarde minha aprovação explícita do plano INC-01 v0.3 e autorização própria de implementação.