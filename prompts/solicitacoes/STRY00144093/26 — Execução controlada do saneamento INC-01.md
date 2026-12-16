# STRY00144093 — Execução controlada do saneamento INC-01

## 1. Identificação e objetivo

Atue como agente `feature-developer`, utilizando as skills:

- `feature-implementation`;
- `api-integration`;
- `backend-contract-analysis`;
- `acceptance-validation`.

Execute exclusivamente o saneamento das pendências SAN-01 a SAN-08 do INC-01 da HU STRY00144093.

A execução está condicionada à confirmação obrigatória da integridade inicial e ao cumprimento integral do plano de saneamento v0.2, aprovado com RF-01 a RF-03.

Não implemente funcionalidades pertencentes a incrementos posteriores.

## 2. Autorização expressa do responsável

A autorização concedida em 16/12/2026 é:

> Autorizo exclusivamente a execução do saneamento SAN-01 a SAN-08 do INC-01 da STRY00144093, conforme o plano de saneamento v0.2 aprovado com RF-01 a RF-03, condicionada à confirmação obrigatória da integridade inicial. Todas as restrições, categorias de alteração e critérios técnicos permanecem vigentes. INC-01 permanece não aprovado e INC-02 a INC-06 bloqueados.

Esta autorização não permite:

- Expandir o escopo.
- Modificar arquivos protegidos.
- Alterar critérios de aceitação.
- Dispensar pendências.
- Aprovar o próprio incremento.
- Iniciar etapas posteriores.

## 3. Leitura obrigatória das fontes

Consulte integralmente:

- `.github/copilot-instructions.md`;
- instruções específicas de arquitetura, Angular, TypeScript, testes, desenvolvimento de features e integração backend;
- `docs/context/feature-development-workflow.md`;
- `docs/work-items/STRY00144093/approvals.md`;
- `docs/work-items/STRY00144093/inc-01-implementation-plan.md`;
- `docs/work-items/STRY00144093/inc-01-sanitation-plan.md`;
- `docs/work-items/STRY00144093/feature-technical-design.md`;
- `docs/work-items/STRY00144093/backend-contract.md`;
- `docs/work-items/STRY00144093/backend-divergences.md`.

Consulte também os arquivos de configuração existentes necessários para confirmar os comandos de validação.

Confirme:

- Plano definitivo INC-01 v0.3 aprovado.
- Decisões DI-01 a DI-07 vigentes.
- Plano de saneamento v0.2 aprovado.
- RF-01 a RF-03 registradas.
- MC-01 encerrada com ressalvas.
- MC01-P01 aceita.
- MC01-P02 encaminhada ao SAN-08.
- INC-01 não aprovado.
- INC-02 a INC-06 bloqueados.

A autorização expressa deste prompt permite a execução condicionada do saneamento, ainda que os documentos consultados indiquem autorização anteriormente pendente.

Caso exista outra divergência normativa relevante, interrompa a atividade.

## 4. Gate obrigatório G0 — Integridade inicial

Esta etapa deve ocorrer antes de qualquer alteração de arquivo, execução de testes, compilação, build ou regeneração de artefatos.

### 4.1 Estado inicial

Registre:

- Branch atual.
- HEAD atual.
- Estado Git.
- Arquivos rastreados modificados.
- Arquivos staged.
- Arquivos não rastreados.
- Condição de arquivos ignorados relevantes.
- Versões atuais de Node.js e npm.

Utilize operações exclusivamente de leitura.

Não altere a branch, o índice Git ou o workspace.

### 4.2 Verificação dos dez arquivos

Utilize as referências históricas presentes na seção 16 do plano de saneamento v0.2.

Para cada um dos dez arquivos:

1. Confirme sua existência.
2. Calcule o tamanho em bytes.
3. Calcule o SHA-256 diretamente sobre os bytes do arquivo.
4. Valide o formato hexadecimal de 64 caracteres.
5. Compare o tamanho com a referência histórica.
6. Compare o hash com a referência histórica.
7. Identifique sua condição de rastreamento pelo Git.

Apresente uma tabela contendo:

- Caminho relativo.
- Tamanho histórico.
- Tamanho atual.
- SHA-256 histórico.
- SHA-256 atual.
- Estado Git.
- Resultado da comparação.

Não normalize quebras de linha, encoding, espaços ou conteúdo antes do cálculo.

### 4.3 Verificação do HTML legado

Verifique:

`src/app/pages/relatorioremessa/relatorioremessa.component.html`

Referência histórica:

- Tamanho: 25703 bytes.
- SHA-256: `CA70D71005AEC8270498797652EA7CBA18488276BEBE2FBFCDBF90F3EF336893`.

Confirme a correspondência integral.

O HTML permanece protegido durante toda a atividade.

### 4.4 Artefatos existentes

Identifique o estado inicial de:

- `coverage/lcov.info`;
- `reports/sonarqubeTestReport.xml`.

Registre existência, tamanho, hash e condição Git.

Preserve a distinção entre os artefatos históricos e os que serão produzidos nesta atividade.

A invalidade histórica do XML relacionada à MC01-P02 não constitui, isoladamente, impedimento para o saneamento autorizado.

Divergências nos artefatos deverão ser registradas e avaliadas quanto ao impacto na confiabilidade das evidências.

### 4.5 Decisão obrigatória do G0

Se qualquer um dos dez arquivos ou o HTML apresentar divergência não autorizada de hash ou tamanho:

- Interrompa imediatamente.
- Não altere arquivos.
- Não execute testes ou builds.
- Não recrie a baseline.
- Não substitua referências históricas.
- Apresente as divergências ao responsável.
- Aguarde autorização complementar.

A existência de alterações preexistentes já documentadas não constitui automaticamente impedimento.

Entretanto, alterações não explicadas que comprometam a delimitação do escopo deverão ser tratadas como bloqueadoras.

Somente prossiga quando a integridade inicial estiver confirmada e não houver impedimento material.

Registre:

**G0 — INTEGRIDADE INICIAL CONFIRMADA.**

Não solicite uma nova autorização para iniciar SAN-01 a SAN-08 caso G0 seja integralmente atendido, pois a autorização condicionada já foi concedida.

## 5. Limites de alteração

### Categoria A — Alterações previstas

Estão autorizadas alterações necessárias nos seguintes arquivos:

- `src/app/features/retorno-consolidado/domain/retorno-consolidado.helpers.ts`;
- `src/app/features/retorno-consolidado/domain/retorno-consolidado.helpers.spec.ts`;
- `src/app/features/retorno-consolidado/config/retorno-consolidado-http.config.spec.ts`;
- `src/app/services/retorno-consolidado/retorno-consolidado.service.spec.ts`.

### Categoria B — Alterações condicionais

- `src/app/features/retorno-consolidado/domain/retorno-consolidado-dto.model.ts`;
- `src/app/features/retorno-consolidado/config/retorno-consolidado-http.config.ts`.

Somente altere esses arquivos quando houver necessidade técnica comprovada.

Antes da alteração, identifique:

- Pendência atendida.
- Defeito ou incompatibilidade comprovada.
- Motivo pelo qual a alteração é necessária.
- Compatibilidade com o plano definitivo v0.3.
- Impacto sobre os contratos existentes.

Não realize refatorações oportunistas.

### Categoria C — Preservação obrigatória

- `src/app/features/retorno-consolidado/domain/retorno-consolidado.model.ts`;
- `src/app/features/retorno-consolidado/domain/retorno-consolidado.contracts.ts`;
- `src/app/features/retorno-consolidado/domain/retorno-consolidado-error.model.ts`;
- `src/app/services/retorno-consolidado/retorno-consolidado.service.ts`.

Esses quatro arquivos deverão permanecer integralmente preservados.

Se identificar necessidade de alteração em qualquer um deles, interrompa a atividade e solicite autorização complementar.

### Arquivos externos

Preserve todos os demais arquivos de código, testes e configuração, incluindo o HTML corrigido pela MC-01.

A regeneração natural dos artefatos de testes, cobertura e build é permitida exclusivamente como consequência dos comandos autorizados.

Não edite esses artefatos manualmente.

## 6. SAN-01 — Tratamento de propriedades explicitamente indefinidas

Corrija a semântica de `undefined` explícito conforme o plano definitivo v0.3.

Trate separadamente:

- Propriedade ausente.
- Propriedade presente com `undefined`.
- Propriedade presente com `null`.
- Propriedade presente com valor válido.
- Propriedade presente com valor inválido.

Corrija o comportamento comprovadamente inadequado de `validarTextoOpcional` para:

- `nomeArquivo`;
- `tipoArquivo`;
- `situacao`.

Preserve as regras aprovadas:

- `nomeArquivo` ausente é inválido.
- `nomeArquivo` explicitamente indefinido é inválido.
- `nomeArquivo` nulo, vazio ou composto somente por espaços é normalizado para `null`.
- Texto válido não branco é preservado integralmente.
- Campos opcionais ausentes seguem a normalização definida no plano.
- Propriedades explicitamente indefinidas são rejeitadas.
- Valores de tipo incompatível são rejeitados.

Confirme também a semântica dos campos numéricos e temporais.

Não atribua defeitos inexistentes a esses campos.

Não introduza valores artificiais.

Preserve a rejeição integral de payloads inválidos.

## 7. SAN-02 — Integração efetiva do DTO

Integre efetivamente `ConsolidadoConsultaDto` à cadeia de validação.

Preserve a fronteira HTTP como `unknown`.

O DTO deverá participar funcionalmente da validação ou transformação tipada, após narrowing estrutural comprovado.

Não utilize:

- `any`;
- `as ConsolidadoConsultaDto` para contornar validação;
- Double assertions;
- Assertions destinadas a ocultar incompatibilidades;
- Imports artificiais para inclusão na compilação;
- Conversão direta de payload desconhecido para modelo de domínio.

Preserve a construção explícita de `ModeloConsolidado`, contendo exclusivamente os oito campos previstos.

Não modifique a responsabilidade do serviço HTTP.

Não implemente Query, Gateway ou Store.

Uma importação nominal do DTO não constitui atendimento do SAN-02.

## 8. SAN-04 — Complementação dos testes dos helpers

Revise integralmente os grupos H01 a H15 do plano definitivo v0.3.

Preserve todos os cenários existentes válidos.

Complemente os casos obrigatórios ainda não comprovados, incluindo:

### H06

- Ausência de `nomeArquivo`.
- Propriedade própria com `undefined`.
- Rejeição estrutural correspondente.

### H08 e H09

- Formatos temporais locais.
- Ausência e nulidade.
- `undefined` explícito.
- Valores vazios.
- Espaços indevidos.
- Limites de calendário e horário.
- Segundos opcionais.
- Frações permitidas e proibidas.
- UTC e offsets.
- Tipos incompatíveis.

### H11

- Registro válido seguido de inválido.
- Registro inválido seguido de válido.
- Duplicidade de identificadores.
- Ausência de retorno parcial.

### H12

- Inteiros seguros.
- Zero e valores negativos permitidos.
- Limites aplicáveis.
- Ausência e nulidade.
- `undefined` explícito.
- Valores fracionários.
- NaN e infinitos.
- Strings.
- Inteiros inseguros.

### H13

- Limites de Java Integer.
- Ausência e nulidade.
- `undefined` explícito.
- Valores externos aos limites.
- Frações.
- NaN e infinitos.
- Tipos incompatíveis.

### H14

- Textos opcionais.
- Textos desconhecidos válidos.
- Ausência e nulidade.
- `undefined` explícito.
- Valores não textuais.

### H15 — RF-01

Confirme o requisito original de:

- Preservação dos oito campos.
- Descarte de campos adicionais.
- Ausência de propagação de propriedades extras.
- Ausência de sobrescrita por propriedades especiais.

Avalie a suficiência dos testes existentes.

Complemente a comprovação quando necessário, sem ampliar arbitrariamente o escopo.

Não considere H15 dispensado em razão da classificação documental anterior.

## 9. SAN-07 — Formatos temporais

Trate esta pendência em conjunto com os testes dos helpers.

Preserve:

- Data de consulta exatamente `yyyy-MM-dd`.
- Calendário gregoriano.
- Anos de 0001 a 9999.
- LocalDateTime sem timezone.
- LocalTime sem data anexada.
- Segundos opcionais.
- Frações de um a nove dígitos somente após segundos.
- Preservação integral das strings válidas.

Comprove a rejeição de:

- Datas inexistentes.
- Anos fora dos limites.
- Horários inválidos.
- Frações sem segundos.
- Frações superiores a nove dígitos.
- UTC e offsets.
- Espaços ou caracteres adicionais incompatíveis.
- `undefined` explícito.
- Tipos inválidos.

Não utilize a data atual para completar campos ausentes.

Não converta valores locais para UTC.

Verifique efetivamente os comportamentos de fronteira dos validadores.

Caso a implementação existente esteja conforme, conclua SAN-07 mediante evidência dos testes, sem alterações desnecessárias.

## 10. SAN-05 — Configuração HTTP

Revise C01 a C05 integralmente.

Preserve:

- InjectionToken root.
- Factory baseada em `environment.backendBatchRemessa`.
- Ausência de validação antecipada na factory.
- Possibilidade de override.
- Ausência de fallback silencioso.
- Validação antes da requisição HTTP.

Complete os casos aprovados referentes a:

- HTTP e HTTPS.
- Normalização de espaços externos.
- Preservação do contexto da URL.
- Remoção de barras finais.
- Placeholders.
- Credenciais.
- Query strings.
- Fragmentos.
- Backslashes.
- Caracteres de controle.
- URLs malformadas.
- Delimitadores vazios previstos na matriz original.

Não amplie a política de URL sem autorização.

Somente modifique `retorno-consolidado-http.config.ts` se um defeito efetivo for comprovado.

## 11. SAN-08 — Correção da MC01-P02

Corrija a descrição parametrizada do cenário C04 responsável pela inclusão de U+0000 no relatório XML.

Separe o rótulo descritivo do valor efetivamente testado.

Exemplo conceitual:

```typescript
{
  rotulo: 'URL contendo caractere NUL',
  valor: 'https://example.invalid/\u0000'
}
```

Utilize o rótulo seguro na descrição do teste.

Preserve o caractere U+0000 no valor efetivamente submetido ao validador.

Preserve:

- Valores testados.
- Asserções.
- Finalidade.
- Cobertura dos casos negativos.

Identifique outros casos existentes que possam inserir caracteres de controle em descrições.

Se a correção necessária estiver fora dos arquivos autorizados, registre o impedimento e solicite autorização complementar.

Não:

- Remova casos negativos.
- Substitua o valor inválido por um valor diferente.
- Sanitize manualmente o XML.
- Modifique o reporter.
- Altere Jest.
- Reduza thresholds.

A correção deverá ser comprovada mediante regeneração natural do XML durante os testes.

## 12. SAN-06 — Serviço HTTP

Revise S01 a S13 integralmente.

Preserve o serviço HTTP existente e complemente seus testes.

### S01 — Comportamento lazy

Comprove para consulta e download:

- Argumentos válidos.
- Argumentos inválidos.
- Ausência de requisição na criação do Observable.
- Ausência de exceção síncrona.
- Ausência de requisição antes da inscrição.

### S04 — Configuração inválida

Comprove para ambos os métodos:

- Erro reativo local.
- Classe de erro esperada.
- Classificação `configuration`.
- Ausência de requisição.
- Ausência de fallback.

### S05 e S06 — RF-02

A interpretação normativa obrigatória é:

Na criação do Observable:

- Nenhuma exceção síncrona.
- Nenhuma requisição HTTP.

Antes da inscrição:

- Nenhuma requisição.
- Nenhuma emissão.

Após a inscrição com argumento inválido:

- Emissão do erro reativo local.
- Classificação `argument`.
- Nenhuma requisição HTTP.

Não teste a emissão do erro antes da inscrição como comportamento esperado.

### S07

Preserve a resposta de consulta como `unknown`.

Não transfira a validação estrutural para o serviço.

### S10

Comprove propagação dos status:

- 400;
- 403;
- 404;
- 500.

Para consulta e download.

Preserve o `HttpErrorResponse` original conforme o contrato aprovado.

### S11

Confirme erro de rede com status 0 em ambas as operações.

### S12

Comprove:

- Cancelamento da consulta.
- Cancelamento do download.
- Ausência de emissão indevida após cancelamento.

### S13

Comprove inscrições independentes para consulta e download.

Capture individualmente as requisições.

Conclua ou cancele explicitamente todas as requisições capturadas.

Não utilize `verify()` isoladamente como evidência de conclusão das requisições obtidas por `match()`.

Preserve os demais grupos S02, S03, S08 e S09 e todos os requisitos originais.

## 13. Gate G1 — Revisão do escopo implementado

Antes das validações executáveis:

- Identifique todos os arquivos alterados.
- Revise o conteúdo das alterações.
- Associe cada alteração a SAN-01 a SAN-08.
- Confirme a preservação da Categoria C.
- Confirme a preservação do HTML legado.
- Confirme a ausência de alterações externas não autorizadas.
- Justifique eventuais alterações da Categoria B.

Não confie exclusivamente em `git diff`, pois os arquivos do INC-01 podem estar não rastreados.

Utilize também os hashes iniciais e a inspeção direta dos arquivos.

Se identificar alteração não autorizada, interrompa e reporte.

Não realize reversão destrutiva.

## 14. SAN-03 — Compilação efetiva

Execute:

```powershell
npx --no-install tsc --noEmit -p tsconfig.spec.json
```

Depois:

```powershell
npx --no-install tsc --noEmit --listFiles -p tsconfig.spec.json
```

Registre:

- Comandos.
- Códigos de saída.
- Diagnósticos.
- Presença individual dos dez arquivos na listagem.

A compilação deverá alcançar efetivamente todos os dez arquivos.

Não considere suficiente apenas o código de saída 0.

Não modifique tsconfigs para incluir artificialmente arquivos.

Não instale ferramentas caso o comando não esteja disponível.

## 15. Testes direcionados

Execute as três specs conforme os comandos do plano de saneamento v0.2.

```powershell
npm test -- --runTestsByPath src/app/features/retorno-consolidado/domain/retorno-consolidado.helpers.spec.ts src/app/features/retorno-consolidado/config/retorno-consolidado-http.config.spec.ts src/app/services/retorno-consolidado/retorno-consolidado.service.spec.ts
```

Registre:

- Código de saída.
- Suites executadas.
- Testes aprovados.
- Testes reprovados.
- Testes ignorados.
- Diagnósticos.
- Correspondência com os 33 grupos aprovados.

Caso execute também as specs individualmente, preserve seus resultados separadamente.

Não introduza `.skip`, `.only`, exclusões ou mecanismos destinados a ocultar falhas.

O aumento da quantidade de testes não comprova, isoladamente, atendimento da matriz.

## 16. Cobertura individual direcionada

Execute:

```powershell
npm test -- --runTestsByPath src/app/features/retorno-consolidado/domain/retorno-consolidado.helpers.spec.ts src/app/features/retorno-consolidado/config/retorno-consolidado-http.config.spec.ts src/app/services/retorno-consolidado/retorno-consolidado.service.spec.ts --collectCoverageFrom=src/app/features/retorno-consolidado/domain/retorno-consolidado-error.model.ts --collectCoverageFrom=src/app/features/retorno-consolidado/domain/retorno-consolidado.helpers.ts --collectCoverageFrom=src/app/features/retorno-consolidado/config/retorno-consolidado-http.config.ts --collectCoverageFrom=src/app/services/retorno-consolidado/retorno-consolidado.service.ts
```

Para cada arquivo executável, comprove:

- Statements >= 80%.
- Branches >= 80%.
- Functions >= 80%.
- Lines >= 80%.

Utilize:

- Relatório textual individual para Statements.
- LF e LH do LCOV para Lines.
- BRF e BRH do LCOV para Branches.
- FNF e FNH do LCOV para Functions.

Apresente numeradores, denominadores e percentuais das métricas disponíveis.

Métricas sem denominador mensurável deverão ser identificadas como não aplicáveis mediante evidência.

Não substitua cobertura individual por cobertura global.

Não altere thresholds.

Não declare código de saída 0 quando houver falha de threshold global.

Preserve separadamente as evidências direcionadas antes de executar a regressão integral.

## 17. Regressão integral

Execute:

```powershell
npm test
```

Registre:

- Código de saída.
- Total de suites.
- Total de testes.
- Falhas.
- Testes ignorados.
- Cobertura global.
- Cobertura individual relevante.
- Avisos de execução.

Utilize como referência histórica da revisão independente da MC-01:

- 157 suites aprovadas.
- 2906 testes aprovados.
- Código de saída 0.

A quantidade atual poderá aumentar em consequência dos novos cenários.

Não exija igualdade artificial da contagem.

Investigue reduções, exclusões ou regressões.

Preserve as ressalvas conhecidas de ambiente.

Não atribua automaticamente novos problemas ao ambiente ou ao código legado sem evidência.

## 18. Builds obrigatórios

Execute separadamente:

```powershell
npm run ng -- build
```

```powershell
npm run build:single-spa:siacc-pixautomatico-frontend
```

Registre para cada build:

- Código de saída.
- Diagnósticos.
- Erros.
- Avisos.
- Resultado final.

Confirme a ausência dos erros NG5002 anteriormente corrigidos pela MC-01.

Preserve as ressalvas relativas a:

- Compatibilidade de Node.js.
- Orçamento de bundle.
- Dependências CommonJS.
- Demais avisos existentes.

Não altere ambiente, dependências ou configurações para obter aprovação artificial dos builds.

Não substitua os dois comandos por `npm run build`.

## 19. Validação dos artefatos — SAN-08

Valide os artefatos gerados naturalmente pelas execuções.

### LCOV

Confirme:

- Existência.
- Tamanho.
- SHA-256.
- Estrutura consistente.
- Correspondência entre registros SF e end_of_record.
- Presença dos quatro arquivos executáveis.
- Métricas individuais.
- Correspondência com a execução identificada.

### XML

Confirme:

- Existência.
- Tamanho.
- SHA-256.
- Validade sintática mediante parser XML.
- Elemento raiz esperado.
- Fechamento integral.
- Ausência de U+0000.
- Presença dos testes executados.
- Consistência com a execução correspondente.

Valide e preserve separadamente as evidências da execução direcionada e da regressão integral.

Identifique qual execução produziu cada artefato.

Não edite manualmente LCOV ou XML.

Não declare aprovado o Quality Gate do SonarQube.

## 20. Tratamento de falhas durante a execução

Caso uma validação identifique defeito pertencente ao escopo autorizado, corrija-o dentro das categorias permitidas e repita as validações afetadas.

Registre as tentativas e os resultados anteriores.

Não oculte falhas intermediárias.

Interrompa a atividade quando:

- A correção exigir alteração da Categoria C.
- A correção exigir alteração de arquivo externo.
- Houver necessidade de modificar dependências ou configurações.
- Houver divergência de contrato aprovado.
- Houver impedimento ambiental que não possa ser resolvido dentro da autorização.
- Não for possível preservar os critérios técnicos.
- For necessária decisão adicional do responsável.

Não amplie o escopo para obter sucesso.

## 21. Gate G2 — Integridade final

Após as validações:

1. Recalcule os hashes e tamanhos dos dez arquivos.
2. Compare com os valores iniciais confirmados em G0.
3. Identifique arquivos efetivamente alterados.
4. Justifique cada alteração.
5. Confirme a preservação dos quatro arquivos da Categoria C.
6. Confirme a preservação dos arquivos condicionais não modificados.
7. Recalcule o hash e tamanho do HTML legado.
8. Confirme a correspondência integral do HTML.
9. Registre o estado Git final.
10. Identifique alterações decorrentes da regeneração natural dos artefatos.
11. Confirme a ausência de alterações externas não autorizadas.

Apresente os hashes completos, sem truncamento.

Não utilize exclusivamente o estado Git como prova de preservação.

## 22. Matriz final dos 33 grupos

Apresente individualmente:

- H01 a H15.
- C01 a C05.
- S01 a S13.

Para cada grupo, informe:

- Requisito original.
- Estado anterior.
- Alteração realizada ou evidência de preservação.
- Testes específicos correspondentes.
- Resultado efetivo.
- SAN relacionado.
- Ressalvas remanescentes.

Não agrupe identificadores de forma que impeça sua verificação individual.

RF-01 deverá possuir evidência específica.

RF-02 deverá possuir comprovação temporal correta.

RF-03 deverá possuir evidência de integridade inicial e final.

## 23. Matriz final SAN-01 a SAN-08

Para cada pendência, apresente:

- Diagnóstico inicial.
- Arquivos envolvidos.
- Correção realizada.
- Evidência de validação.
- Critério objetivo atendido.
- Estado final.
- Limitações.

Estados permitidos:

- ATENDIDA COM EVIDÊNCIA.
- NÃO ATENDIDA.
- BLOQUEADA POR IMPEDIMENTO.

Quando não houver necessidade de alteração de código, demonstre o atendimento mediante evidência.

Não classifique uma pendência inteira como não aplicável.

Não declare todas as pendências atendidas apenas porque os testes passaram.

## 24. Registro documental autorizado

Após a execução, atualize exclusivamente os controles de acompanhamento em:

- `docs/work-items/STRY00144093/approvals.md`;
- `docs/work-items/STRY00144093/inc-01-sanitation-plan.md`.

Preserve o conteúdo técnico aprovado e todo o histórico.

Registre:

- Autorização expressa de 16/12/2026.
- Resultado do G0.
- Execução efetivamente realizada.
- Pendências atendidas ou bloqueadas.
- Resultado das validações.
- Resultado do G2.
- Necessidade de revisão técnica independente.
- Estado não aprovado do INC-01.
- Bloqueio dos incrementos posteriores.

Se G0 falhar, não modifique os documentos; apresente somente o relatório do impedimento.

Não altere a versão técnica v0.2.

Não altere o plano definitivo INC-01 v0.3.

Não registre aprovação do incremento.

## 25. Restrições absolutas

Não está autorizado:

- Implementar INC-02 a INC-06.
- Implementar Query, Gateway ou Store.
- Implementar autenticação ou autorização de usuário.
- Implementar interceptor de simulação.
- Criar fixtures de integração posteriores.
- Implementar componentes ou interface visual.
- Implementar disparo de download no navegador.
- Integrar a feature ao componente legado.
- Alterar o HTML legado.
- Alterar AppModule ou rotas.
- Alterar environments.
- Alterar angular.json.
- Alterar Jest, TypeScript ou Sonar.
- Alterar package.json ou dependências.
- Instalar ferramentas.
- Realizar chamadas HTTP reais.
- Alterar contratos backend.
- Alterar instruções, agentes ou skills.
- Realizar commit ou push.
- Executar reset, clean, checkout, restore ou operações destrutivas.
- Aprovar o INC-01.
- Iniciar A5 ou A6.

Utilize linguagem estritamente técnica, objetiva e impessoal.

Inclua somente informações necessárias à execução e ao controle técnico da HU.

## 26. Relatório final obrigatório

Apresente:

1. Resumo executivo.
2. Skills e instruções consultadas.
3. Documentos normativos consultados.
4. Autorização aplicada.
5. Estado inicial do workspace.
6. Resultado detalhado do G0.
7. Arquivos alterados e respectivas justificativas.
8. Alterações condicionais da Categoria B.
9. Matriz SAN-01 a SAN-08.
10. Matriz dos 33 grupos.
11. Resultado da compilação.
12. Comprovação individual dos dez arquivos em `--listFiles`.
13. Resultado dos testes direcionados.
14. Cobertura individual dos quatro executáveis.
15. Resultado da regressão integral.
16. Resultado dos dois builds.
17. Validação do LCOV.
18. Validação do XML.
19. Tratamento da MC01-P02.
20. Resultado do G2.
21. Documentos efetivamente atualizados.
22. Ressalvas, falhas e impedimentos.
23. Operações não realizadas.
24. Estado final dos gates.
25. Relação das evidências disponíveis para revisão independente.

Não apresente resultados estimados como resultados executados.

Não omita códigos de saída diferentes de zero.

Finalize com exatamente um dos pareceres:

**SANEAMENTO INC-01 CONCLUÍDO — APTO À REVISÃO TÉCNICA INDEPENDENTE.**

**SANEAMENTO INC-01 EXECUTADO PARCIALMENTE — PENDÊNCIAS REMANESCENTES.**

**SANEAMENTO INC-01 BLOQUEADO — INTEGRIDADE INICIAL NÃO CONFIRMADA.**

**SANEAMENTO INC-01 BLOQUEADO — IMPEDIMENTO TÉCNICO IDENTIFICADO.**

Em todos os casos, preserve:

**INC-01 NÃO APROVADO.**

**INC-02 A INC-06 BLOQUEADOS.**

**A4 EM ANDAMENTO.**

**A5 E A6 PENDENTES.**

Encerre a atividade imediatamente após o relatório.

Não inicie a revisão técnica independente nem qualquer incremento posterior.