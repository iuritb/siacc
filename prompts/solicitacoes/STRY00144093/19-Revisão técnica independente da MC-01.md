# STRY00144093 — Revisão técnica independente da MC-01

## 1. Objetivo e autorização

Realize a revisão técnica independente da manutenção corretiva MC-01 executada no template legado do RelatorioRemessaComponent.

Atue como feature-reviewer.

Carregue a skill acceptance-validation e consulte as instruções aplicáveis do projeto SIACC.

Esta atividade autoriza exclusivamente inspeção, leitura e execução das verificações locais especificadas neste prompt.

Não autoriza edição de código, configurações ou documentos.

O INC-01 permanece congelado e não aprovado.

O INC-02 permanece bloqueado.

## 2. Contexto

A MC-01 foi autorizada exclusivamente para corrigir:

src/app/pages/relatorioremessa/relatorioremessa.component.html

O feature-developer apresentou o parecer:

MC-01 EXECUTADA — VALIDAÇÃO BLOQUEADA.

Resultados relatados:

- Dois erros NG5002 eliminados.
- 117 testes direcionados aprovados.
- Código de saída 1 no teste direcionado por cobertura global de funções de 57,4%, inferior ao limiar de 70%.
- Regressão integral: 157 suites e 2906 testes aprovados, código de saída 0.
- Build Single-SPA de produção: código de saída 0.
- Build Angular complementar: código de saída 0.
- Dez arquivos do INC-01 preservados por SHA-256.
- XML de execução inválido por caractere NUL na linha 3068, posição 73.

Não considere essas informações como evidência suficiente sem realizar as verificações independentes aplicáveis.

## 3. Fontes de controle

Consulte:

- docs/work-items/STRY00144093/approvals.md
- docs/work-items/STRY00144093/inc-01-implementation-plan.md
- docs/work-items/STRY00144093/feature-technical-design.md
- Instruções de arquitetura, Angular, testes e desenvolvimento incremental.
- Configuração Jest.
- Configuração SonarQube.
- package.json.
- README.

Preserve os gates e decisões aprovadas.

## 4. Estado inicial e integridade

Registre:

- git status --short
- git diff --stat
- git diff do HTML autorizado
- git diff --check do HTML autorizado
- Estado de rastreamento dos dez arquivos do INC-01.
- Hash SHA-256 dos dez arquivos do INC-01.

Inclua arquivos não rastreados na verificação.

Compare os hashes iniciais com os finais desta revisão.

Não utilize somente git diff como evidência de integridade dos arquivos não rastreados.

Quando disponíveis, compare também com os hashes registrados no relatório de execução da MC-01.

## 5. Revisão direta do HTML

Compare o HTML atual com o HEAD.

Confirme que:

1. A segunda abertura indevida de section foi removida.
2. O título duplicado Remessas foi removido.
3. O filtro duplicado de convênio foi removido.
4. A div que envolve a tabela foi fechada corretamente.
5. A seção principal Remessas possui estrutura válida.
6. Os comandos administrativos permanecem condicionados a editMode.
7. As tabelas e os bindings originais foram preservados.
8. As funcionalidades de download, upload, seleção, atualização e modais foram preservadas.
9. As demais seções não foram alteradas.
10. O tab group foi preservado.
11. O bloco conteudoConsolidados permanece integralmente inalterado.
12. Não existem alterações adicionais fora do escopo autorizado.

Uma comparação externa entre o HTML original e o HTML corrigido confirmou uma única alteração localizada, substituindo o bloco duplicado por um fechamento de div.

Confirme essa constatação no workspace.

Não altere o HTML.

## 6. Investigação prioritária do XML existente

Antes de executar novos testes que possam sobrescrever o relatório existente, investigue:

reports/sonarqubeTestReport.xml

Registre:

- Existência do arquivo.
- Tamanho.
- SHA-256.
- Validade sintática.
- Existência do elemento raiz testExecutions.
- Existência do fechamento do elemento raiz.
- Quantidade de caracteres NUL.
- Posição dos caracteres inválidos.
- Linha e coluna do primeiro erro.
- Elemento ou atributo XML afetado.
- Arquivo de teste associado ao registro inválido, quando identificável.

Utilize somente recursos disponíveis no ambiente, como PowerShell, Node.js ou bibliotecas padrão.

Não instale ferramentas.

Não reproduza caracteres NUL literalmente na resposta. Represente-os por notação escapada, como U+0000 ou \u0000.

Não edite o XML.

### 6.1. Hipótese a investigar

Verifique se o caractere inválido foi introduzido pelo nome de um caso de teste parametrizado, especialmente nos testes do INC-01 relacionados à validação de caracteres de controle em strings ou URLs.

Investigue, quando aplicável:

- test.each
- it.each
- Interpolação de valores em descrições de testes.
- Placeholders de formatação.
- Valores contendo caracteres de controle.
- Comportamento do reporter jest-sonar instalado.

A hipótese não deve ser considerada confirmada sem evidência direta.

Não execute correções.

### 6.2. Classificação da origem

Classifique a origem do problema como:

- Associada ao INC-01, com evidência direta.
- Associada ao legado, com evidência direta.
- Associada ao reporter, com evidência direta.
- Associada a múltiplos fatores.
- Origem inconclusiva.

Justifique a classificação.

Se o problema estiver associado a descrições de testes do INC-01, indique a correção mínima recomendada para o futuro saneamento SAN-08.

A correção proposta deve preservar os valores de entrada, as asserções e a finalidade dos testes.

Não proponha remover testes ou sanitizar manualmente o XML gerado.

## 7. Verificação funcional direcionada

Execute:

```powershell
npm test -- --runTestsByPath src/app/pages/relatorioremessa/relatorioremessa.component.spec.ts --coverage=false
```

Esta execução tem finalidade exclusivamente funcional.

A opção coverage=false é restrita a este comando e não autoriza alterações na configuração do Jest.

Registre:

- Código de saída.
- Suites aprovadas e reprovadas.
- Testes aprovados e reprovados.
- Diagnósticos.
- Avisos.

Não utilize esse resultado como comprovação de cobertura.

Avalie separadamente a execução anterior com cobertura, que apresentou 117 testes aprovados e código de saída 1 por limiar global de funções.

Classifique se existe:

- Falha funcional.
- Falha exclusiva de limiar de cobertura na execução isolada.
- Outra causa.
- Evidência insuficiente.

Não altere thresholds.

## 8. Regressão integral

Execute:

```powershell
npm test
```

Registre:

- Código de saída.
- Suites aprovadas e reprovadas.
- Testes aprovados e reprovados.
- Resultado dos limiares globais.
- Avisos de workers, handles ou timers.
- Diagnósticos relevantes.

Não corrija problemas adicionais.

Caso exista aviso de encerramento inadequado de worker, registre sua ocorrência e possíveis causas sustentadas pelas evidências disponíveis.

Não atribua o aviso à MC-01 sem comprovação.

## 9. Verificação dos artefatos após a regressão

Após a conclusão efetiva da regressão, verifique novamente:

- coverage/lcov.info
- reports/sonarqubeTestReport.xml

Para o LCOV, registre:

- Tamanho.
- SHA-256.
- Quantidade de registros SF.
- Quantidade de marcadores end_of_record.
- Consistência estrutural básica.

Para o XML, repita as verificações da seção 6.

Compare a ocorrência do problema antes e depois da regressão.

Não modifique os artefatos.

Não declare aprovação do Quality Gate SonarQube.

## 10. Builds

Execute:

```powershell
npm run build:single-spa:siacc-pixautomatico-frontend
```

```powershell
npm run ng -- build
```

Registre separadamente:

- Código de saída.
- Erros.
- Avisos.
- Existência ou ausência dos erros NG5002 originais.

Confirme se a correção estrutural restabeleceu a compilação do template legado.

Não altere configurações para obter sucesso.

## 11. Avaliação do ambiente

Confirme as versões efetivas de Node.js, npm e Angular.

Registre a incompatibilidade conhecida entre Node.js 24 e Angular 16.

Diferencie:

- Risco de ambiente.
- Falha efetivamente observada.
- Causa comprovada.

Não alterar versões ou instalar dependências.

## 12. Avaliação dos critérios da MC-01

Apresente uma matriz individual contendo:

- Eliminação dos erros NG5002.
- Remoção da duplicação estrutural.
- Preservação das funcionalidades legadas.
- Preservação do protótipo Consolidados.
- Resultado funcional da spec direcionada.
- Resultado do comando direcionado original com cobertura.
- Resultado da regressão integral.
- Resultado dos dois builds.
- Integridade dos dez arquivos do INC-01.
- Ausência de alterações fora do escopo.
- Validade dos artefatos de execução.

Classifique cada item como:

- ATENDIDO.
- NÃO ATENDIDO.
- ATENDIDO COM RESSALVA.
- NÃO COMPROVADO.

Não modifique unilateralmente os critérios originalmente autorizados.

A execução funcional sem cobertura é uma evidência complementar. Não transforma retroativamente o código de saída 1 do comando original em sucesso.

Qualquer aceitação de ressalva ou adequação dos critérios permanece sob responsabilidade do usuário.

## 13. Classificação das pendências

Avalie:

MC01-P01 — Limiar de cobertura na execução direcionada.

MC01-P02 — XML inválido por caractere NUL.

MC01-R01 — Versão de Node.js não suportada.

MC01-R02 — Possível vazamento de handles/timers.

MC01-R03 — Avisos de orçamento de bundle.

MC01-R04 — Avisos CommonJS.

MC01-R05 — Quality Gate SonarQube não executado.

Para cada item, apresente:

- Evidência.
- Origem comprovada ou hipótese.
- Impacto.
- Relação com a MC-01.
- Relação com o INC-01.
- Classificação.
- Tratamento mínimo recomendado.
- Necessidade ou não de autorização adicional.

Não transfira automaticamente uma pendência para outro incremento sem justificativa.

## 14. Integridade final

Repita as verificações Git e SHA-256.

Confirme que:

- Nenhum código foi editado durante a revisão.
- Nenhum documento de controle foi alterado.
- Os dez arquivos do INC-01 permaneceram intactos.
- O HTML corrigido permaneceu intacto durante a revisão.
- Somente artefatos naturais das verificações foram atualizados, quando aplicável.

## 15. Relatório final

Entregue:

1. Resumo executivo.
2. Skills e instruções consultadas.
3. Estado inicial do workspace.
4. Revisão do diff do HTML.
5. Preservação das funcionalidades.
6. Preservação do protótipo Consolidados.
7. Diagnóstico do XML anterior à execução.
8. Investigação da origem do caractere NUL.
9. Resultado funcional dos testes direcionados.
10. Resultado da regressão integral.
11. Validação dos artefatos posteriores.
12. Resultado dos dois builds.
13. Avaliação do ambiente.
14. Matriz dos critérios da MC-01.
15. Classificação das pendências.
16. Integridade dos arquivos do INC-01.
17. Estado final do workspace.
18. Limitações da revisão.
19. Recomendação ao responsável.

Conclua com exatamente um dos seguintes pareceres:

- MC-01 APTA À APROVAÇÃO DO RESPONSÁVEL.
- MC-01 APTA À APROVAÇÃO COM RESSALVAS EXPRESSAS DO RESPONSÁVEL.
- MC-01 NÃO APTA À APROVAÇÃO — CORREÇÕES NECESSÁRIAS.
- MC-01 NÃO APTA À APROVAÇÃO — BLOQUEIO EXTERNO.
- REVISÃO INCONCLUSIVA — EVIDÊNCIA INSUFICIENTE.

A segunda opção somente poderá ser utilizada se o objetivo corretivo estiver comprovadamente atendido, não houver regressão funcional identificada e as pendências restantes estiverem claramente delimitadas, com seus impactos e critérios não atendidos explicitados.

Nenhum parecer constitui aprovação automática.

## 16. Restrições absolutas

- Não editar código.
- Não editar testes.
- Não editar o HTML.
- Não editar documentos.
- Não editar manualmente relatórios.
- Não alterar configurações.
- Não alterar thresholds.
- Não instalar dependências.
- Não alterar versões.
- Não realizar chamadas HTTP reais.
- Não realizar commit ou push.
- Não descartar alterações locais.
- Não sanear o INC-01.
- Não aprovar a MC-01.
- Não aprovar o INC-01.
- Não iniciar INC-02, A5 ou A6.

Encerre após entregar o relatório e aguarde decisão explícita do responsável.