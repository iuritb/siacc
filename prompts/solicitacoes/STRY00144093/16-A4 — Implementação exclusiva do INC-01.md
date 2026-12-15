# STRY00144093 — A4 — Implementação exclusiva do INC-01

## 1. Autorização formal do responsável

Registro a seguinte autorização explícita:

"Autorizo formalmente a implementação exclusiva do INC-01 da STRY00144093, conforme o plano definitivo v0.3 aprovado com ressalvas."

Esta autorização permite implementar e executar as verificações técnicas previstas exclusivamente para o INC-01.

Não constitui aprovação antecipada do código produzido.

Não autoriza INC-02, INC-03, INC-04, INC-05, INC-06, A5 ou A6.

Atue como feature-developer, respeitando o SIACC Development Kit v1.1.1.

Utilize as skills:

- feature-implementation
- api-integration
- backend-contract-analysis

## 2. Fonte normativa obrigatória

Antes de implementar, leia integralmente:

docs/work-items/STRY00144093/inc-01-implementation-plan.md

Este documento é a fonte normativa da implementação.

Versão obrigatória: v0.3 definitiva, aprovada com ressalvas em 15/12/2026.

Leia também:

- docs/work-items/STRY00144093/approvals.md
- docs/work-items/STRY00144093/feature-technical-design.md
- docs/work-items/STRY00144093/requirements-analysis-v0.4.md
- docs/work-items/STRY00144093/technical-investigation.md
- docs/work-items/STRY00144093/backend-contract.md
- docs/work-items/STRY00144093/backend-divergences.md
- docs/work-items/STRY00144093/scope-contract-first.md

Carregue as instruções globais e específicas aplicáveis do Development Kit.

Não substitua as definições aprovadas por preferências próprias.

Não reabra decisões arquiteturais.

Em caso de conflito material entre documentos, código existente e plano aprovado, interrompa a atividade e solicite orientação.

## 3. Verificação inicial e registro da autorização

Confirme:

- A1 v0.4 aprovada.
- A2 v0.2 aprovada.
- A3 v0.3 aprovada com ressalvas.
- Plano definitivo INC-01 v0.3 aprovado com ressalvas.
- DI-01 a DI-07 aprovadas.
- Definições técnicas complementares aprovadas.
- Contract-First vigente.
- Nenhum incremento anteriormente implementado ou aprovado.

As referências residuais a propostas pendentes de aprovação nas seções técnicas do plano são históricas.

O cabeçalho, a seção 13, approvals.md e a autorização explícita desta mensagem estabelecem o estado vigente.

Antes de modificar código:

1. Inspecione git status e alterações locais existentes.
2. Identifique alterações rastreadas e arquivos não rastreados.
3. Verifique os dez caminhos previstos.
4. Confirme que nenhum arquivo planejado já existe.
5. Confirme a disponibilidade das ferramentas locais necessárias.
6. Verifique as configurações e scripts efetivamente vigentes.
7. Preserve todas as alterações preexistentes.

Se houver colisão de caminhos, incompatibilidade material ou risco de sobrescrever trabalho existente, interrompa a implementação.

Após confirmar as pré-condições, registre a autorização explícita exclusivamente em:

- docs/work-items/STRY00144093/approvals.md
- docs/work-items/STRY00144093/inc-01-implementation-plan.md

Essa é uma autorização documental adicional e restrita ao controle do gate.

Registre:

- HU STRY00144093.
- INC-01.
- Plano definitivo v0.3.
- Aprovação do plano preservada.
- Autorização explícita de implementação concedida pelo responsável.
- Data efetiva da autorização.
- Implementação INC-01 autorizada.
- Aprovação do código e do incremento ainda pendente.
- INC-02 a INC-06 não autorizados.
- A4 em andamento.
- A5 e A6 pendentes.

No plano, altere somente o cabeçalho, o registro de controle e a seção 13 naquilo que for necessário para atualizar o gate.

Não modifique as definições técnicas das seções 1 a 12.

Não crie nova versão do plano.

Releia os registros antes de iniciar a implementação.

## 4. Escopo autorizado de código

Crie exclusivamente os dez arquivos definidos na seção 8 do plano:

### Domain

- src/app/features/retorno-consolidado/domain/retorno-consolidado-dto.model.ts
- src/app/features/retorno-consolidado/domain/retorno-consolidado.model.ts
- src/app/features/retorno-consolidado/domain/retorno-consolidado.contracts.ts
- src/app/features/retorno-consolidado/domain/retorno-consolidado-error.model.ts
- src/app/features/retorno-consolidado/domain/retorno-consolidado.helpers.ts
- src/app/features/retorno-consolidado/domain/retorno-consolidado.helpers.spec.ts

### Configuração

- src/app/features/retorno-consolidado/config/retorno-consolidado-http.config.ts
- src/app/features/retorno-consolidado/config/retorno-consolidado-http.config.spec.ts

### Serviço HTTP

- src/app/services/retorno-consolidado/retorno-consolidado.service.ts
- src/app/services/retorno-consolidado/retorno-consolidado.service.spec.ts

Além desses dez arquivos, somente as duas atualizações documentais de controle expressamente autorizadas na seção anterior são permitidas.

Relatórios gerados naturalmente pelos comandos de teste, cobertura e build são permitidos como artefatos de execução. Não os utilize para modificar configurações ou mascarar resultados.

Não crie arquivos adicionais de código, configuração ou documentação sem autorização.

Não modifique arquivos existentes de código-fonte.

## 5. Decisões obrigatórias

Implemente integralmente DI-01 a DI-07 conforme o plano aprovado.

### DI-01 — Configuração HTTP

- InjectionToken com providedIn root e factory própria.
- Origem em environment.backendBatchRemessa.
- Override por useValue nos testes.
- Validação reativa por inscrição.
- Política integral de validação e composição da URL da seção 7.
- Nenhuma alteração no AppModule ou environments.
- Nenhum fallback.

### DI-02 — Nome do arquivo

- Nullable no DTO validado e modelo interno.
- Campo ausente ou tipo incompatível invalida a resposta.
- Null preservado.
- String vazia ou exclusivamente branca normalizada para null.
- String não branca preservada integralmente.
- Não fabricar nome.
- Não antecipar segurança de filename do INC-05.

### DI-03 — Datas e horários

- Data de consulta yyyy-MM-dd.
- Calendário gregoriano e anos 0001 a 9999.
- LocalDateTime e LocalTime conforme seção 5.1.
- Segundos opcionais.
- Fração de 1 a 9 dígitos somente após segundos.
- Campos temporais ausentes ou null normalizados para null.
- Valores inválidos rejeitados.
- Não converter para UTC.
- Não inferir data de situação.

### DI-04 — Validação numérica

- ID inteiro seguro positivo.
- Convênio inteiro seguro ou null.
- Sequencial dentro dos limites Java Integer ou null.
- Sem coerção, truncamento ou arredondamento.
- IDs duplicados invalidam a resposta integral.

### DI-05 — Separação de responsabilidades

- Serviço HTTP transporta.
- Helpers validam estruturalmente.
- Query futura normaliza resultados funcionais.
- Array vazio é resultado valid com data [].
- Não criar resultado funcional empty nos helpers.
- Não implementar Query ou Gateway.

### DI-06 — Erros e comportamento reativo

- Validação local dentro de defer.
- ErroTecnicoConsolidado distinto do erro de validação e de apresentação.
- Erros locais pelo canal de erro do Observable.
- Nenhuma requisição quando argumento ou configuração forem inválidos.
- Propagação de HttpErrorResponse sem normalização.
- Cancelamento por unsubscribe.
- Nenhum retry, cache, fallback ou estado no serviço.

### DI-07 — Qualidade

- Três specs obrigatórias.
- Matriz completa de testes.
- Compilação efetiva.
- Evidência de alcance dos dez arquivos.
- Cobertura mínima individual conforme seção 10.
- Regressão e build previstos.
- Evidências verificáveis.

Preserve também todas as definições técnicas complementares aprovadas.

## 6. Contrato HTTP obrigatório

Utilize exclusivamente os endpoints identificados no contrato estático do backend.

Consulta:

GET /consulta/consolidado/{data}

Download:

GET /consulta/consolidado/{id}/download

Assinaturas do serviço:

```typescript
consultarPorData(data: string): Observable<unknown>

baixarPorId(id: number): Observable<HttpResponse<Blob>>
```

Requisitos:

- HttpClient.
- Serviço injetável root.
- Constructor DI.
- Consulta sem query params adicionais.
- Download com responseType: 'blob'.
- Download com observe: 'response'.
- Preservar corpo e headers.
- Não interpretar filename.
- Não validar conteúdo para download no navegador neste incremento.
- Não inventar autenticação, bearer ou interceptor.
- Não criar endpoint de detalhes.
- Não criar endpoints alternativos.
- Não bloquear artificialmente CNAB-150.

O serviço deve nascer preparado para integração real.

A validação desta atividade será exclusivamente local e unitária, utilizando HttpTestingController.

Não realizar chamadas HTTP reais.

## 7. Validação estrutural

Implemente integralmente a matriz dos oito campos da seção 5 do plano.

Respeite as políticas individuais de presença, null, vazio, tipo, formato e limites.

A entrada HTTP permanece unknown.

Utilize DTO e modelo readonly.

O DTO deve possuir consumidor efetivo no helper, conforme dependências previstas.

Implemente as assinaturas públicas aprovadas:

```typescript
validarDataConsulta(value: unknown): value is string

validarIdConsolidado(value: unknown): value is number

validarLocalDateTime(value: unknown): value is string

validarLocalTime(value: unknown): value is string

validarPayloadConsolidados(
  value: unknown
): ValidacaoConsolidadosResult
```

Não criar contratos redundantes.

Não introduzir any para contornar validação.

Não espalhar propriedades desconhecidas do payload.

Preservar somente os oito campos validados.

Ignorar propriedades extras sem permitir sobrescrita.

Preservar a ordem da resposta.

Rejeitar integralmente respostas inválidas.

Não retornar dados parciais.

Não transformar erro em lista vazia.

## 8. Ordem de implementação

Siga a sequência obrigatória da seção 8 do plano:

1. Verificação inicial e registro da autorização.
2. DTO e modelo.
3. Contratos e erro técnico.
4. Helpers.
5. Spec dos helpers.
6. Configuração HTTP.
7. Spec da configuração.
8. Serviço HTTP.
9. Spec do serviço.
10. Compilação TypeScript.
11. Testes e cobertura.
12. Regressão e build.
13. Consolidação das evidências.

Não criar componentes, rotas ou consumidores artificiais para demonstrar a feature.

Não integrar o serviço ao legado.

Não avançar para o INC-02.

## 9. Testes unitários

Implemente todos os 33 grupos de cenários da seção 9:

- H01 a H15.
- C01 a C05.
- S01 a S13.

Casos agrupados devem possuir verificações individuais, preferencialmente parametrizadas quando adequado.

Não reduzir a matriz para facilitar cobertura.

Utilize exclusivamente dados sintéticos.

Nos testes HTTP:

- HttpClientTestingModule.
- HttpTestingController.
- verify no afterEach.
- Validação da URL e método HTTP.
- Validação da ausência de requisição em entradas inválidas.
- Verificação de corpo e headers.
- Propagação de erros HTTP e rede.
- Verificação efetiva do cancelamento.
- Inscrições independentes.
- Nenhuma chamada real.

Não mascarar requisições pendentes com ignoreCancelled global.

Não simular sucesso real do CNAB-150 como evidência de funcionamento do backend.

## 10. Execução das verificações

Execute os comandos previstos na seção 10 do plano definitivo.

Verifique previamente a disponibilidade das ferramentas locais.

Não instalar dependências.

### 10.1. Testes direcionados

Execute as três specs individualmente para diagnóstico quando necessário.

Execute obrigatoriamente o conjunto completo das três specs.

### 10.2. Cobertura direcionada

Execute o comando aprovado com runTestsByPath e collectCoverageFrom para os quatro arquivos executáveis de produção.

Não substituir essa execução exclusivamente por npm run test:coverage.

Arquivos obrigatórios na cobertura:

- retorno-consolidado-error.model.ts
- retorno-consolidado.helpers.ts
- retorno-consolidado-http.config.ts
- retorno-consolidado.service.ts

Antes que outra execução Jest sobrescreva os relatórios, preserve no relatório final as evidências da cobertura direcionada.

Apresente linhas, branches, funções e statements por arquivo.

Utilize LCOV e relatório Jest conforme o plano.

Exija no mínimo 80% em cada métrica aplicável de cada arquivo executável de produção.

Denominador zero deve ser identificado como não aplicável, com justificativa.

Arquivo ausente do LCOV não significa cobertura de 100%.

Não reduzir thresholds.

Não excluir código para elevar cobertura.

Não alterar Jest ou Sonar.

Não afirmar aprovação real do SonarQube sem resultado efetivo de análise.

### 10.3. Compilação TypeScript

Execute, conforme disponibilidade local:

```bash
npx --no-install tsc --noEmit -p tsconfig.spec.json
npx --no-install tsc --noEmit --listFiles -p tsconfig.spec.json
```

Confirme os dez caminhos no resultado de alcance.

Não considerar compilação efetiva concluída se algum arquivo estiver ausente.

Não alterar tsconfig para incluir artificialmente os arquivos.

Não instalar TypeScript.

Se a ferramenta local estiver indisponível, registre o bloqueio.

### 10.4. Regressão

Execute:

```bash
npm test
```

Registre o resultado integral da regressão.

Falhas em arquivos existentes não autorizam correções fora do escopo.

Não classificar falhas como preexistentes sem evidência.

### 10.5. Build

Execute obrigatoriamente o build Single SPA de produção previsto:

```bash
npm run build:single-spa:siacc-pixautomatico-frontend
```

O build Angular genérico é complementar, conforme seção 10.3 do plano:

```bash
npm run ng -- build
```

Confirme sua aplicabilidade e equivalência no workspace.

Não utilizar npm run build, que encadeia ng test.

Não publicar a aplicação.

Não iniciar servidor de desenvolvimento.

Não considerar o build como prova de compilação dos novos arquivos ainda não alcançados pelo grafo da aplicação.

### 10.6. Tratamento de falhas

Para cada comando executado, registre:

- Comando efetivo.
- Resultado.
- Exit code, quando disponibilizado.
- Quantidade de testes.
- Falhas.
- Evidência relevante.
- Limitações.

Corrija falhas exclusivamente dentro dos dez arquivos autorizados, quando possível.

Não alterar configurações para obter sucesso artificial.

Se houver bloqueio externo ou necessidade de ampliar escopo, interrompa e apresente a situação.

Não declarar implementação tecnicamente concluída se critérios obrigatórios permanecerem sem comprovação.

## 11. Ressalvas e divergências

Preserve RP-01 a RP-08 conforme a A3 e o plano aprovado.

Forneça evidências de implementação relativas a RP-02, RP-03 e RP-06.

Não encerrar automaticamente essas ressalvas.

Preserve D01 a D06 abertas.

Não inferir data ausente.

Não mapear tipoArquivo para Tipo de Remessa.

Não mapear RETORNADO para DISPONÍVEL.

Não afirmar suporte real ao CNAB-150.

Não calcular data de movimento a partir de suposições.

Preserve as dependências externas da A6:

- URL publicada.
- Autenticação real.
- Serialização JSON.
- Nulabilidade real.
- Precisão Long.
- CORS.
- Content-Disposition.
- Formato real dos erros.
- Geração e download reais do CNAB-150.

Não declarar CA01 ou CA02 integralmente atendidos.

## 12. Verificação final de escopo

Após implementar e executar as verificações:

1. Inspecione novamente git status.
2. Inspecione git diff dos arquivos rastreados.
3. Identifique os arquivos novos não rastreados.
4. Inspecione diretamente os dez arquivos criados.
5. Compare com o estado inicial.
6. Confirme que alterações preexistentes foram preservadas.
7. Confirme que os arquivos protegidos não foram modificados.
8. Confirme que nenhuma dependência foi adicionada.
9. Confirme que nenhum incremento futuro foi iniciado.
10. Confirme que o plano técnico aprovado permaneceu preservado.

Considere que arquivos ignorados pelo Git podem não aparecer em git status ou git diff.

Verifique diretamente os dois documentos de controle.

Não declarar integridade de arquivos ignorados exclusivamente com base em git status.

Não realizar reversão automática.

Não utilizar reset, clean, checkout ou restore destrutivo.

## 13. Relatório de implementação

Entregue um relatório completo na resposta do Copilot, sem criar arquivo adicional no repositório.

O relatório deverá conter:

### A. Resumo executivo

- HU e incremento.
- Versão do plano.
- Autorização utilizada.
- Resultado da implementação.
- Bloqueadores encontrados.

### B. Pré-condições e estado inicial

- Skills utilizadas.
- Documentos consultados.
- Estado inicial do workspace.
- Colisões verificadas.
- Alterações preexistentes preservadas.

### C. Arquivos

Tabela com:

- Caminho.
- Operação realizada.
- Responsabilidade.
- Exportações.
- Dependências.
- Spec associada.

Identificar separadamente os dez arquivos de código e os dois documentos de controle.

### D. Decisões DI-01 a DI-07

Para cada decisão:

- Implementação realizada.
- Arquivo e linhas relevantes.
- Evidência de teste.
- Resultado.
- Pendências.

### E. Matriz de testes

Apresentar todos os grupos H01–H15, C01–C05 e S01–S13.

Informar os cenários efetivamente implementados e executados.

Não confundir grupo de cenários com quantidade real de testes.

### F. Cobertura individual

Tabela por arquivo executável com:

- LF e LH.
- BRF e BRH.
- FNF e FNH.
- Percentual de linhas.
- Percentual de branches.
- Percentual de funções.
- Percentual de statements.
- Métricas não aplicáveis.
- Resultado frente ao mínimo aprovado.

### G. Compilação, regressão e build

- Comandos efetivamente executados.
- Resultados e exit codes disponíveis.
- Evidência dos dez caminhos no listFiles.
- Resultado da regressão.
- Resultado do build Single SPA.
- Limitações.

### H. Rastreabilidade

- RP-01 a RP-08.
- D01 a D06.
- Decisões complementares.
- Dependências futuras.
- Critérios de conclusão da seção 11.

### I. Controle de escopo

- Arquivos criados.
- Arquivos existentes alterados.
- Artefatos gerados.
- Estado final do workspace.
- Confirmação de preservação do legado.
- Confirmação de ausência de alterações não autorizadas.

### J. Pendências e revisão

- Problemas identificados.
- Limitações.
- Critérios ainda não comprovados.
- Evidências disponíveis para feature-reviewer.

## 14. Estado final obrigatório

A implementação não poderá ser aprovada pelo próprio feature-developer.

Se todos os critérios obrigatórios estiverem comprovados, conclua:

INC-01 IMPLEMENTADO — AGUARDANDO REVISÃO TÉCNICA INDEPENDENTE.

Se o código estiver implementado, mas houver critérios obrigatórios sem comprovação, conclua:

INC-01 IMPLEMENTADO COM PENDÊNCIAS — NÃO APTO À APROVAÇÃO.

Se a implementação não puder ser concluída, conclua:

INC-01 NÃO CONCLUÍDO — BLOQUEADORES IDENTIFICADOS.

Registre nos documentos de controle somente o estado efetivamente alcançado.

Preserve a autorização histórica do responsável.

Não registrar o incremento como aprovado.

A4 permanece em andamento.

INC-02 a INC-06 permanecem não autorizados.

A5 e A6 permanecem pendentes.

## 15. Restrições absolutas

- Não alterar o planejamento técnico aprovado.
- Não reabrir A1, A2 ou A3.
- Não alterar o Development Kit.
- Não alterar AppModule, rotas ou environments.
- Não alterar configurações Angular, TypeScript, Jest ou Sonar.
- Não alterar package.json ou lockfiles.
- Não instalar dependências.
- Não alterar o legado.
- Não modificar o protótipo.
- Não criar Query, Gateway ou Store.
- Não criar componentes ou templates.
- Não implementar autorização operacional.
- Não implementar interceptor ou mocks de desenvolvimento.
- Não implementar download pelo navegador.
- Não criar rotas temporárias.
- Não realizar chamadas HTTP reais.
- Não publicar aplicação.
- Não executar SQL ou utilizar armazenamento alternativo.
- Não realizar commit ou push.
- Não descartar alterações locais.
- Não executar reversão automática.
- Não aprovar o próprio incremento.
- Não iniciar INC-02.
- Não iniciar A5 ou A6.

Execute exclusivamente o INC-01 autorizado.

Ao concluir, entregue as evidências e aguarde a revisão técnica independente e a decisão explícita do responsável.