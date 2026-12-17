# STRY00144093 — Revisão técnica independente pós-saneamento INC-01

## 1. Objetivo

Atue como agente `feature-reviewer`, utilizando as skills:

- `acceptance-validation`;
- `backend-contract-analysis`;
- `api-integration`.

Realize a revisão técnica independente do INC-01 após a execução do saneamento SAN-01 a SAN-08.

Não assuma como corretas as conclusões apresentadas pelo agente implementador.

Confronte diretamente o código, os testes, os documentos normativos e as evidências executáveis.

Esta atividade não autoriza alterações de código ou documentação.

## 2. Fontes normativas

Consulte integralmente:

- `.github/copilot-instructions.md`;
- instruções específicas aplicáveis;
- `docs/context/feature-development-workflow.md`;
- `docs/work-items/STRY00144093/approvals.md`;
- `docs/work-items/STRY00144093/inc-01-implementation-plan.md`;
- `docs/work-items/STRY00144093/inc-01-sanitation-plan.md`;
- `docs/work-items/STRY00144093/feature-technical-design.md`;
- `docs/work-items/STRY00144093/backend-contract.md`;
- `docs/work-items/STRY00144093/backend-divergences.md`.

Considere como referências normativas:

- Plano definitivo INC-01 v0.3.
- DI-01 a DI-07.
- Plano de saneamento v0.2.
- RF-01 a RF-03.
- Restrições das Categorias A, B e C.
- Aprovação da MC-01 com ressalvas.
- Adequação metodológica da baseline.
- Autorização expressa de saneamento de 16/12/2026.

## 3. Estado obrigatório

Preserve:

- INC-01 implementado e saneado, mas não aprovado.
- INC-02 a INC-06 bloqueados.
- A4 em andamento.
- A5 e A6 pendentes.

A revisão não constitui autorização para implementação adicional.

## 4. Integridade antes das validações

Antes de executar testes, compilação ou builds:

1. Registre branch, HEAD e estado Git.
2. Identifique arquivos rastreados modificados, staged, não rastreados e ignorados relevantes.
3. Calcule tamanho e SHA-256 dos dez arquivos do INC-01.
4. Compare com a baseline histórica.
5. Identifique os cinco arquivos efetivamente alterados pelo saneamento.
6. Confirme a preservação integral da Categoria C.
7. Confirme a preservação da configuração HTTP não alterada.
8. Confirme a preservação do HTML legado.
9. Registre tamanho e hash dos artefatos existentes.

Apresente hashes completos de 64 caracteres.

Referência obrigatória do HTML:

- Caminho: `src/app/pages/relatorioremessa/relatorioremessa.component.html`.
- Tamanho: 25703 bytes.
- SHA-256: `CA70D71005AEC8270498797652EA7CBA18488276BEBE2FBFCDBF90F3EF336893`.

Utilize a seção 16 do plano de saneamento para as referências históricas dos dez arquivos.

Não confunda alterações autorizadas das Categorias A e B com divergências indevidas.

Caso exista alteração não autorizada em arquivo protegido, interrompa antes das validações executáveis.

Não modifique a baseline.

## 5. Revisão das evidências históricas

O relatório do implementador declarou G0 e G2 confirmados.

Entretanto:

- G0 não apresentou todos os hashes individualmente.
- G2 não apresentou todos os hashes finais.
- O hash do modelo de domínio foi transcrito incorretamente no relatório.
- O comando inicial de coleta G0 apresentou código de saída 1 no histórico.
- A primeira compilação apresentou código de saída 2 antes da correção.
- Existem pequenas diferenças nos percentuais de cobertura informados.

Investigue essas ocorrências.

Não atribua automaticamente o código de saída 1 do G0 a falha de integridade.

Verifique se pode decorrer de comandos Git de consulta, como `git check-ignore`, e se existem evidências suficientes da coleta completa.

Diferencie:

- Evidência histórica preservada.
- Informação declarada pelo implementador.
- Evidência obtida nesta revisão.
- Informação que não pode mais ser comprovada.

Uma nova medição não constitui prova retroativa de uma medição anterior.

Não invente saídas históricas ausentes.

## 6. Revisão SAN-01

Inspecione a semântica de propriedades:

- Ausentes.
- Presentes com `undefined`.
- Presentes com `null`.
- Presentes com valores válidos.
- Presentes com valores inválidos.

Confirme a correção de `nomeArquivo`, `tipoArquivo` e `situacao`.

Verifique os demais campos.

Confirme a rejeição integral de payload inválido e a ausência de retorno parcial.

Confronte a implementação com a matriz definitiva.

## 7. Revisão SAN-02

Avalie a integração efetiva de `ConsolidadoConsultaDto`.

Confirme:

- Fronteira HTTP como `unknown`.
- Validação estrutural antes da construção tipada.
- Participação funcional do DTO.
- Construção explícita do modelo de domínio.
- Preservação dos oito campos.
- Ausência de assertions indevidas.
- Ausência de propagação de propriedades extras.

Examine especificamente a alteração condicional do DTO:

- Qual era a incompatibilidade concreta da definição anterior?
- A alteração de propriedades para opcionais era necessária?
- A integração efetiva poderia ocorrer preservando a definição anterior?
- A nova definição representa adequadamente o contrato de transporte?
- A alteração respeita DI-01 a DI-07?
- A alteração introduziu redundância ou perda de precisão tipada?

Não considere uma alteração da Categoria B automaticamente justificada apenas porque a compilação passou.

Não realize refatorações.

## 8. Revisão SAN-04 e SAN-07

Revise individualmente H01 a H15.

Verifique todos os casos obrigatórios do plano definitivo.

Atenção especial:

- H06: ausência e `undefined` explícito de nomeArquivo.
- H08 e H09: limites e formatos temporais.
- H11: atomicidade da rejeição.
- H12: inteiros seguros e valores permitidos.
- H13: limites de Java Integer.
- H14: semântica dos textos opcionais.
- H15: preservação dos oito campos e descarte de propriedades extras, conforme RF-01.

Nos validadores temporais, examine:

- Correspondência integral das expressões regulares.
- Calendário gregoriano.
- Anos 0001 a 9999.
- Limites de horas, minutos e segundos.
- Frações de um a nove dígitos.
- Segundos opcionais.
- Rejeição de UTC e offsets.
- Rejeição de espaços e caracteres adicionais.
- Terminadores de linha LF e CRLF.

Verifique efetivamente o comportamento do delimitador `$` no runtime JavaScript utilizado.

Não declare defeito com base exclusivamente em uma suposição sobre expressões regulares.

Se necessário, utilize verificações isoladas e não persistentes no runtime disponível, sem criar arquivos de teste no repositório.

Não altere os validadores ou as specs.

## 9. Revisão SAN-05

Revise C01 a C05.

Confronte a configuração HTTP com a política de URL aprovada.

Examine especificamente:

- Espaços externos iniciais e finais.
- Normalização autorizada.
- HTTP e HTTPS.
- Contexto da URL.
- Barras finais.
- Credenciais.
- Query strings.
- Fragmentos.
- Delimitadores vazios de query e fragmento.
- URLs sem host.
- Placeholders.
- Backslashes.
- Caracteres de controle.

A spec recebida apresenta espaços externos como casos inválidos em C04.

Verifique se isso corresponde à política normativa ou se houve alteração indevida da expectativa dos testes.

Diferencie delimitadores vazios de host, query e fragmento.

Não modifique testes para adequá-los ao comportamento atual sem autorização.

## 10. Revisão SAN-06

Revise individualmente S01 a S13.

Verifique especialmente:

### S01

- Comportamento lazy.
- Argumentos válidos e inválidos.
- Ausência de exceção síncrona.
- Ausência de requisição antes da inscrição.

### S04

- Erro local de configuração.
- Classificação `configuration`.
- Ausência de requisição.
- Ausência de fallback.

### S05 e S06

Aplique RF-02:

- Antes da inscrição: ausência de requisição e emissão.
- Após inscrição com argumento inválido: erro reativo local.
- Classificação `argument`.
- Ausência de requisição HTTP.

Verifique se as asserções demonstram efetivamente essas propriedades.

### S10

Confirme status 400, 403, 404 e 500 em consulta e download.

Verifique preservação do erro HTTP, conforme o contrato original.

### S11

Confirme status 0 nas duas operações.

### S12

Confirme cancelamento e ausência de emissão indevida em ambas as operações.

A spec de consulta não apresenta a mesma verificação de emissão encontrada na spec de download.

Determine se o requisito está integralmente comprovado.

### S13

Confirme inscrições independentes e conclusão explícita das requisições capturadas.

Revise também os demais grupos integralmente.

Não considere suficiente apenas a aprovação dos testes.

## 11. Revisão SAN-08 e MC01-P02

Antes de regenerar artefatos, examine o LCOV e XML existentes.

Confirme:

- Existência.
- Tamanho.
- SHA-256.
- Validade sintática do XML.
- Raiz `testExecutions`.
- Ausência de U+0000.
- Quantidade de elementos `testCase`.
- Integridade estrutural do LCOV.
- Correspondência SF/end_of_record.
- Presença dos quatro executáveis.

Referências informadas pelo implementador:

LCOV:

- 329980 bytes.
- SHA-256 `90D5CFFB58044578BC89DE890F10BD4ED7B4A747181AB50D2EBF198F8DC8EB87`.
- 339 registros SF e 339 end_of_record.

XML:

- 425269 bytes.
- SHA-256 `01416BC5E11221CF8061B7F5F6673D2169EBBD0B523E267035906B98D3647A6A`.
- 2924 testes esperados.
- Ausência de U+0000.

Inspecione a alteração do rótulo parametrizado C04.

Confirme que o valor contendo U+0000 permanece efetivamente submetido ao validador.

Verifique se o problema foi resolvido na origem, sem alteração do reporter, configuração ou edição manual do XML.

Preserve a distinção entre MC01-P01 e MC01-P02.

Não reabra MC01-P01.

## 12. Revisão SAN-03

Execute:

```powershell
npx --no-install tsc --noEmit -p tsconfig.spec.json
```

Depois:

```powershell
npx --no-install tsc --noEmit --listFiles -p tsconfig.spec.json
```

Registre códigos de saída e diagnósticos.

Apresente individualmente os dez caminhos encontrados na listagem efetiva.

Não utilize uma busca genérica no workspace como prova de inclusão na compilação.

## 13. Testes direcionados

Execute:

```powershell
npm test -- --runTestsByPath src/app/features/retorno-consolidado/domain/retorno-consolidado.helpers.spec.ts src/app/features/retorno-consolidado/config/retorno-consolidado-http.config.spec.ts src/app/services/retorno-consolidado/retorno-consolidado.service.spec.ts
```

Registre:

- Código de saída.
- Suites.
- Testes aprovados.
- Testes reprovados.
- Testes ignorados.
- Diagnósticos.

Referência pós-saneamento: 3 suites e 162 testes aprovados.

Investigue divergências.

## 14. Cobertura individual direcionada

Execute:

```powershell
npm test -- --runTestsByPath src/app/features/retorno-consolidado/domain/retorno-consolidado.helpers.spec.ts src/app/features/retorno-consolidado/config/retorno-consolidado-http.config.spec.ts src/app/services/retorno-consolidado/retorno-consolidado.service.spec.ts --collectCoverageFrom=src/app/features/retorno-consolidado/domain/retorno-consolidado-error.model.ts --collectCoverageFrom=src/app/features/retorno-consolidado/domain/retorno-consolidado.helpers.ts --collectCoverageFrom=src/app/features/retorno-consolidado/config/retorno-consolidado-http.config.ts --collectCoverageFrom=src/app/services/retorno-consolidado/retorno-consolidado.service.ts
```

Confirme individualmente os quatro executáveis.

Apresente:

- Statements do relatório textual.
- Lines com LH/LF.
- Branches com BRH/BRF.
- Functions com FNH/FNF.
- Percentuais.
- Métricas não aplicáveis e respectivos denominadores.

Exija 80% em cada métrica aplicável.

Não substitua cobertura individual por global.

Antes da regressão integral, valide os artefatos direcionados e preserve suas evidências separadamente, fora do repositório, quando necessário e permitido.

Registre hashes, tamanhos, métricas e execução correspondente.

Não sobrescreva evidências históricas preservadas.

## 15. Regressão integral

Execute:

```powershell
npm test
```

Referências:

- MC-01: 157 suites e 2906 testes aprovados.
- Pós-saneamento: 157 suites e 2924 testes aprovados.

Registre resultados completos e códigos de saída.

Investigue exclusões, testes ignorados, regressões ou redução injustificada da contagem.

Valide novamente os artefatos LCOV e XML gerados naturalmente.

## 16. Builds

Execute separadamente:

```powershell
npm run ng -- build
```

```powershell
npm run build:single-spa:siacc-pixautomatico-frontend
```

Confirme:

- Códigos de saída.
- Diagnósticos.
- Ausência de NG5002.
- Avisos de bundle.
- Avisos CommonJS.
- Demais ressalvas ambientais.

Não altere ambiente ou dependências.

## 17. Matriz individual obrigatória

Apresente exatamente 33 registros individualizados:

- H01 a H15.
- C01 a C05.
- S01 a S13.

Para cada registro:

- Requisito original.
- Arquivo e localização.
- Teste correspondente.
- Asserção relevante.
- Resultado observado.
- Suficiência da evidência.
- Classificação.
- Pendência, quando existente.

Classificações:

- ATENDIDO.
- PARCIALMENTE ATENDIDO.
- NÃO ATENDIDO.
- NÃO COMPROVADO.

Não agrupe H01–H15 ou S01–S13 em uma única linha.

## 18. Matriz SAN e decisões RF

Apresente individualmente SAN-01 a SAN-08.

Informe:

- Correção realizada.
- Evidência direta.
- Resultado executável.
- Conformidade normativa.
- Pendência remanescente.
- Parecer.

Apresente também RF-01, RF-02 e RF-03 individualmente.

Avalie separadamente o encerramento técnico da MC01-P02.

## 19. Ressalvas documentais

Investigue e classifique:

- RS-01: matriz resumida dos 33 grupos.
- RS-02: hashes iniciais incompletos no relatório.
- RS-03: hashes finais incompletos e erro de transcrição.
- RS-04: divergências de cobertura entre documentos.
- RS-05: justificativa da alteração condicional do DTO.
- RS-06: ausência de evidências direcionadas separadas.
- RS-07: suficiência dos cenários de testes.

Diferencie:

- Defeito funcional.
- Insuficiência de teste.
- Insuficiência de evidência.
- Inconsistência documental.
- Ressalva ambiental.
- Limitação de verificação externa.

Não trate automaticamente uma inconsistência documental como defeito de código.

Não dispense critérios técnicos aprovados.

## 20. Integridade final da revisão

Recalcule tamanho e SHA-256 dos dez arquivos e do HTML.

Compare com os valores coletados no início desta revisão.

Confirme:

- Nenhuma alteração de código.
- Nenhuma alteração de specs.
- Nenhuma alteração de configuração.
- Nenhuma alteração documental.
- Nenhuma alteração de dependências.
- Preservação integral dos arquivos protegidos.
- Alterações exclusivamente decorrentes da regeneração natural dos artefatos autorizados.

Registre o estado Git final.

Considere que arquivos ignorados e não rastreados exigem inspeção complementar ao git diff.

## 21. Restrições

Não está autorizado:

- Corrigir código ou testes.
- Alterar documentação.
- Alterar planos ou aprovações.
- Alterar configurações.
- Instalar dependências.
- Editar manualmente relatórios.
- Realizar chamadas HTTP reais.
- Executar operações destrutivas.
- Realizar commit ou push.
- Implementar INC-02 a INC-06.
- Aprovar INC-01.
- Iniciar A5 ou A6.

Caso identifique necessidade de correção, descreva a menor alteração necessária e aguarde autorização.

Preserve a metodologia de verificação no ambiente original.

Não exija transferência externa de arquivos binários originais.

## 22. Relatório final

Apresente:

1. Resumo executivo.
2. Fontes consultadas.
3. Integridade inicial.
4. Avaliação das alterações autorizadas.
5. Justificativa técnica da alteração do DTO.
6. Matriz individual dos 33 grupos.
7. Matriz SAN-01 a SAN-08.
8. Avaliação RF-01 a RF-03.
9. Compilação efetiva.
10. Testes direcionados.
11. Cobertura individual.
12. Regressão integral.
13. Builds.
14. Validação dos artefatos direcionados.
15. Validação dos artefatos integrais.
16. Avaliação MC01-P02.
17. Avaliação RS-01 a RS-07.
18. Integridade final.
19. Defeitos e pendências remanescentes.
20. Ressalvas ambientais e documentais.
21. Operações não realizadas.
22. Parecer técnico independente.

Utilize linguagem técnica, objetiva e impessoal.

Finalize com exatamente um dos pareceres:

**INC-01 APTO À APROVAÇÃO TÉCNICA.**

**INC-01 APTO À APROVAÇÃO TÉCNICA COM RESSALVAS EXPRESSAS.**

**INC-01 NÃO APTO À APROVAÇÃO — CORREÇÕES NECESSÁRIAS.**

**REVISÃO DO INC-01 BLOQUEADA — EVIDÊNCIAS OU INTEGRIDADE INSUFICIENTES.**

Independentemente do parecer, preserve:

**INC-01 NÃO APROVADO — AGUARDANDO DECISÃO EXPRESSA DO RESPONSÁVEL.**

**INC-02 A INC-06 BLOQUEADOS.**

**A4 EM ANDAMENTO.**

**A5 E A6 PENDENTES.**

Encerre após o relatório.

Não execute correções nem atualize os documentos de acompanhamento.