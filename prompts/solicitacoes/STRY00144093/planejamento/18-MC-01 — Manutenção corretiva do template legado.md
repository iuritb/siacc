# STRY00144093 — MC-01 — Manutenção corretiva do template legado

## 1. Autorização formal

O responsável autorizou explicitamente a execução da manutenção corretiva MC-01, exclusivamente para corrigir o template HTML legado do componente `RelatorioRemessaComponent`.

Esta autorização não representa aprovação do INC-01, autorização para seu saneamento ou autorização para iniciar o INC-02.

Atue como `feature-developer`.

Carregue as skills:

- `feature-implementation`
- `acceptance-validation`

Consulte as instruções aplicáveis do projeto SIACC antes de iniciar.

## 2. Contexto

Durante a revisão independente do INC-01, foram identificados dois erros de compilação Angular no template legado:

- NG5002: Unexpected closing tag "section", anteriormente identificado na linha 274, coluna 5.
- NG5002: Unexpected closing tag "ng-template", anteriormente identificado na linha 479, coluna 3.

Esses erros impediram a conclusão da regressão integral e dos builds Angular.

A revisão anterior apresentou evidências de que o defeito já existia no HEAD e atribuiu as linhas problemáticas ao commit `3ac782d16`.

A investigação complementar identificou uma provável duplicação parcial da estrutura da seção Remessas, incluindo repetição do título e do filtro de convênio, além de elementos HTML com fechamento inconsistente.

Confirme essas constatações diretamente no workspace antes de editar. As referências de linha são indicativas e não substituem a inspeção do código atual.

## 3. Objetivo

Restabelecer a validade estrutural do template HTML legado, eliminando os erros NG5002 sem introduzir mudanças funcionais, arquiteturais ou visuais desnecessárias.

## 4. Escopo autorizado

O único arquivo de código-fonte autorizado para edição é:

`src/app/pages/relatorioremessa/relatorioremessa.component.html`

Os seguintes arquivos podem ser consultados, mas não modificados:

- `relatorioremessa.component.ts`
- `relatorioremessa.component.scss`
- `relatorioremessa.component.spec.ts`
- Arquivos de configuração Angular, TypeScript e Jest.
- Documentação técnica e instruções do projeto.

Os artefatos gerados naturalmente pelos comandos de teste e build podem ser atualizados. Registre essas alterações separadamente das alterações de código-fonte.

## 5. Congelamento do INC-01

Preserve integralmente os dez arquivos existentes do INC-01, incluindo seus conteúdos e estado de rastreamento no Git.

Não altere arquivos nas seguintes áreas:

- `src/app/features/retorno-consolidado/`
- `src/app/services/retorno-consolidado/`

Não corrija nenhuma das não conformidades INC01-REV-01 a INC01-REV-05 ou das pendências SAN-01 a SAN-08 durante esta manutenção.

Não altere o planejamento, os contratos, os testes ou os documentos de aprovação do INC-01.

## 6. Inspeção inicial obrigatória

Antes de editar:

1. Consulte as instruções aplicáveis do projeto.
2. Registre o estado inicial do Git com `git status --short`, `git diff --stat` e os diffs pertinentes.
3. Leia integralmente o HTML do componente legado.
4. Consulte o TypeScript, o SCSS e a spec para compreender os comportamentos que precisam ser preservados.
5. Confirme a existência e a estrutura dos templates `conteudoRemessas` e `conteudoConsolidados`.
6. Identifique precisamente as tags duplicadas, abertas ou fechadas incorretamente.
7. Verifique a proveniência do defeito mediante consultas Git somente leitura.
8. Registre as versões efetivas de Node.js, npm e Angular.
9. Registre uma evidência verificável da integridade inicial dos dez arquivos do INC-01, preferencialmente por hashes SHA-256.

Se houver alterações locais inesperadas no HTML autorizado, não as sobrescreva. Avalie se é possível preservar integralmente essas alterações; caso contrário, interrompa a execução e reporte o impedimento.

## 7. Correção autorizada

Realize exclusivamente a menor alteração estrutural necessária para corrigir o HTML.

A estrutura pretendida deve preservar uma única seção principal Remessas, contendo:

- Título existente.
- Filtro de convênio existente.
- Tabela de Remessas existente.
- Comandos administrativos existentes, respeitando suas condições de exibição.

Preserve as demais seções e funcionalidades legadas, incluindo:

- Itens de Remessa.
- Detalhes dos itens.
- Ocorrências.
- Situações.
- Seleção de registros.
- Downloads existentes.
- Uploads existentes.
- Comandos administrativos.
- Modais.
- Atualização automática.
- Condições relacionadas ao modo de edição.
- Condições de autorização existentes.

A remoção de elementos duplicados é permitida exclusivamente quando sua duplicidade for comprovada e sua remoção não eliminar uma funcionalidade legítima.

Não adicione fechamentos de tags indiscriminadamente apenas para satisfazer o compilador.

Não reformate integralmente o arquivo.

## 8. Preservação do protótipo Consolidados

O bloco `ng-template #conteudoConsolidados` deve permanecer integralmente inalterado.

Preserve também:

- Sua referência no tab group.
- Seus bindings.
- Seus eventos.
- Seus filtros.
- Suas tabelas.
- Seu card.
- Suas condições de exibição.
- Seus métodos associados.

Não substitua, integre, remova ou evolua o protótipo.

Sua substituição pertence ao INC-06 e não está autorizada nesta manutenção.

## 9. Restrições

É expressamente proibido:

- Alterar qualquer outro arquivo de código-fonte.
- Refatorar o componente legado.
- Alterar o TypeScript, o SCSS ou a spec do componente.
- Alterar configurações de ambiente.
- Alterar permissões ou regras de autorização.
- Alterar serviços, rotas ou endpoints.
- Alterar dependências ou instalar pacotes.
- Alterar versões de Node.js, npm ou Angular.
- Modificar configurações de cobertura ou testes.
- Desabilitar, ignorar ou remover testes.
- Executar chamadas HTTP reais.
- Executar operações SQL.
- Realizar commit, push, stash, reset, checkout destrutivo ou descarte de alterações.
- Alterar os documentos de aprovação.
- Aprovar automaticamente a MC-01 ou o INC-01.
- Iniciar o INC-02 ou qualquer outro incremento.

Não amplie o escopo para corrigir problemas adicionais encontrados durante a execução.

## 10. Validação obrigatória

Após a correção, execute os comandos abaixo utilizando exclusivamente as dependências já disponíveis no workspace.

### 10.1. Testes direcionados do componente legado

```powershell
npm test -- --runTestsByPath src/app/pages/relatorioremessa/relatorioremessa.component.spec.ts
```

Registre:

- Código de saída.
- Quantidade de suites aprovadas e reprovadas.
- Quantidade de testes aprovados e reprovados.
- Diagnósticos eventualmente encontrados.

### 10.2. Regressão integral

```powershell
npm test
```

Registre os resultados completos.

Se houver falhas adicionais, identifique suas causas aparentes e evidências, mas não as corrija automaticamente.

### 10.3. Build Single-SPA de produção

```powershell
npm run build:single-spa:siacc-pixautomatico-frontend
```

### 10.4. Build Angular complementar

```powershell
npm run ng -- build
```

Execute os dois builds, mesmo que um deles falhe, desde que não exista impedimento operacional que torne sua execução insegura ou impossível.

Registre separadamente os códigos de saída e os diagnósticos.

### 10.5. Artefatos de testes

Verifique, quando gerados:

- `coverage/lcov.info`
- `reports/sonarqubeTestReport.xml`

Confirme se o XML está completo e sintaticamente válido, utilizando recursos já disponíveis no ambiente, sem instalar dependências.

Não edite manualmente os relatórios gerados.

A revisão anterior recebeu um XML aparentemente truncado. Registre se o problema voltou a ocorrer, sem atribuir uma causa não comprovada.

A validação desses artefatos não representa saneamento ou aprovação da pendência SAN-08 do INC-01.

## 11. Verificação final de integridade

Ao concluir:

1. Execute novamente `git status --short` e `git diff --stat`.
2. Apresente o diff completo do HTML corrigido.
3. Execute `git diff --check` para o arquivo autorizado.
4. Confirme que somente o HTML autorizado sofreu alteração de código-fonte durante esta manutenção.
5. Confirme que o bloco `conteudoConsolidados` permaneceu inalterado.
6. Compare os hashes finais dos dez arquivos do INC-01 com os hashes iniciais.
7. Confirme a preservação das alterações locais preexistentes.
8. Separe os artefatos gerados automaticamente das alterações de código-fonte.

Não utilize apenas `git diff` para comprovar a integridade dos arquivos não rastreados do INC-01.

## 12. Critérios de conclusão

A MC-01 estará apta a ser encaminhada para revisão independente somente se:

- Os dois erros NG5002 originais forem eliminados.
- A duplicação estrutural indevida da seção Remessas for eliminada.
- Os comportamentos existentes forem preservados.
- O protótipo Consolidados permanecer intacto.
- Os testes direcionados do componente legado forem aprovados.
- A regressão integral for aprovada.
- Os dois builds forem aprovados.
- Os dez arquivos do INC-01 permanecerem integralmente preservados.
- Nenhuma alteração de código-fonte fora do escopo for realizada.

Caso algum critério não seja atendido, registre a pendência explicitamente.

Diferencie a eliminação do defeito original da existência de eventuais bloqueios adicionais de ambiente ou regressão.

Não declare aprovação parcial como aprovação integral.

## 13. Relatório obrigatório de execução

Entregue um relatório organizado nas seguintes seções:

1. Resumo executivo.
2. Skills e instruções consultadas.
3. Estado inicial do workspace.
4. Diagnóstico confirmado do HTML.
5. Proveniência do defeito.
6. Correção realizada e justificativa.
7. Diff completo do HTML.
8. Preservação das funcionalidades legadas.
9. Preservação do protótipo Consolidados.
10. Resultado dos testes direcionados.
11. Resultado da regressão integral.
12. Resultado dos dois builds.
13. Validade dos artefatos de testes.
14. Integridade dos dez arquivos do INC-01.
15. Estado final do workspace.
16. Bloqueadores, riscos e limitações.
17. Parecer final.

Diferencie claramente evidências obtidas por inspeção estática, resultados efetivamente executados e inferências.

Não invente resultados, não omita falhas e não declare como executado um comando que não foi realizado.

Finalize com exatamente um dos seguintes pareceres:

- MC-01 EXECUTADA — APTA À REVISÃO INDEPENDENTE.
- MC-01 EXECUTADA — VALIDAÇÃO BLOQUEADA.
- MC-01 EXECUTADA — CORREÇÕES ADICIONAIS NECESSÁRIAS.
- MC-01 NÃO EXECUTADA — IMPEDIMENTO IDENTIFICADO.

## 14. Encerramento obrigatório

Encerre a execução após apresentar o relatório.

Aguarde a revisão independente e a aprovação explícita do responsável.

O INC-01 permanece congelado e não aprovado.

O INC-02 permanece bloqueado.

Não prossiga automaticamente.