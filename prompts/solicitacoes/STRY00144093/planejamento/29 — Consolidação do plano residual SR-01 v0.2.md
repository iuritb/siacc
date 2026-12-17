# STRY00144093 — Consolidação do plano residual SR-01 v0.2

## 1. Objetivo

Atue como agente `feature-architect`, utilizando as skills `feature-design` e `acceptance-validation`.

Consolide exclusivamente o documento:

`docs/work-items/STRY00144093/inc-01-residual-sanitation-plan.md`

Atualize sua versão de v0.1 para v0.2.

Preserve a estrutura, o escopo residual, as decisões normativas, as categorias de alteração e os critérios técnicos existentes.

Não refaça integralmente o planejamento.

A execução do SR-01 permanece não autorizada.

## 2. AR-01 — Correção da referência de integridade

Foi identificado erro de transcrição na seção 7 do plano v0.1.

O SHA-256 registrado para `retorno-consolidado-dto.model.ts` possui apenas 49 caracteres.

Substitua exclusivamente essa referência pelo valor histórico correto informado na revisão independente:

- Caminho: `src/app/features/retorno-consolidado/domain/retorno-consolidado-dto.model.ts`.
- Tamanho: 364 bytes.
- SHA-256: `2CB2B62953A2DA483A93F4C4356891D6D213E35F4BA5E0D1FB0EDB2BDAF3DA54`.

Não recalcule o hash nesta atividade.

Valide documentalmente que as onze referências SHA-256 da seção 7, correspondentes aos dez arquivos do INC-01 e ao HTML legado, possuem exatamente 64 caracteres hexadecimais.

Preserve as demais referências históricas.

Registre que a correção é de transcrição documental e não constitui nova comprovação de integridade do arquivo.

## 3. AR-02 — Precisão normativa de C03/C04

Corrija a redação ambígua da seção 5, especialmente a afirmação de que a política aprovada exige rejeição de espaços externos.

Preserve RP-03 e a política normativa existente:

- Espaços externos comuns devem ser normalizados.
- Espaços internos inválidos devem ser rejeitados.
- Caracteres de controle devem ser rejeitados, inclusive quando externos.
- Backslash, credenciais, placeholders, protocolos inválidos, host ausente, query e fragmento permanecem proibidos.
- Delimitadores vazios de query e fragmento devem ser rejeitados.
- O contexto existente deve ser preservado.
- Todas as barras finais devem ser removidas conforme a política aprovada.

Consolide o diagnóstico estático já identificado:

- `validarBaseUrl` rejeita valores quando `value !== value.trim()`.
- A utilização de `\s` na verificação de caracteres inválidos também impede a normalização dos espaços externos comuns.

Classifique essa ocorrência como incompatibilidade normativa identificada por inspeção estática, cuja confirmação executável ocorrerá durante o SR-01.

A inclusão condicional de `retorno-consolidado-http.config.ts` está tecnicamente justificada para futura avaliação e aprovação específica.

Preserve a categoria SR-B.

Planeje que a futura execução:

1. Confirme a integridade inicial.
2. Demonstre a incompatibilidade mediante testes específicos.
3. Realize a menor correção funcional necessária, somente se expressamente autorizada.
4. Comprove a normalização de espaços externos comuns.
5. Comprove que caracteres de controle externos e internos continuam rejeitados.

Não proponha a aplicação indiscriminada de `trim()` antes da rejeição de caracteres proibidos.

Não altere código nesta atividade.

## 4. AR-03 — Semântica reativa de S04

Corrija a expressão “assincronicamente emite configuration” da matriz SR01-05.

O requisito correto é:

- Criação lazy do Observable.
- Ausência de exceção síncrona durante sua criação.
- Ausência de requisição antes da inscrição.
- Erro local entregue pelo canal reativo após a inscrição.
- Classificação `configuration`.
- Ausência explícita de requisição após a inscrição.
- Ausência de fallback.

Não exija que a entrega do erro seja agendada assincronamente.

Não introduza requisitos de scheduler, temporização ou alteração do serviço HTTP.

Preserve a mesma distinção em S01, S05, S06 e RF-02.

## 5. AR-04 — Preservação da correção MC01-P02

A sequência futura atualmente determina corrigir o rótulo C04.

Substitua essa obrigação pela preservação e comprovação do rótulo seguro existente.

Somente permita ajuste adicional do rótulo se for identificada incompatibilidade concreta dentro da spec autorizada.

O valor contendo U+0000 deverá continuar sendo efetivamente submetido ao validador.

Não reabra MC01-P01.

Não declare MC01-P02 formalmente encerrada.

Não altere reporter, configurações ou artefatos manualmente.

## 6. AR-05 — Sequência de preservação das evidências

Ajuste a sequência futura para garantir:

1. Preservação dos artefatos existentes antes da primeira regeneração, quando necessária.
2. Compilação TypeScript sem emissão.
3. Compilação com listagem efetiva dos dez arquivos.
4. Testes direcionados.
5. Cobertura individual direcionada.
6. Validação e preservação imediata das evidências direcionadas.
7. Regressão integral.
8. Validação e preservação das evidências integrais.
9. Execução dos dois builds.
10. Integridade final.
11. Revisão técnica independente.

As evidências direcionadas devem ser preservadas antes de qualquer execução que possa sobrescrevê-las.

Registre para cada execução:

- Comando.
- Código de saída.
- Resultados.
- Diagnósticos.
- Relatório textual de cobertura.
- Tamanho e SHA-256 dos artefatos correspondentes.
- Resultado de validação dos artefatos.

Preserve a separação entre:

- Statements do relatório textual do Jest.
- Lines LH/LF.
- Branches BRH/BRF.
- Functions FNH/FNF.

Não utilize DA como contador de statements.

Não exija igualdade binária entre relatórios XML de execuções distintas.

## 7. Preservação do escopo

Mantenha integralmente SR01-01 a SR01-07.

Preserve os seis grupos residuais:

- H15.
- C03.
- C04.
- S01.
- S04.
- S12.

Preserve os outros 27 grupos e RF-01 a RF-03.

Mantenha:

- Categoria SR-A: três specs.
- Categoria SR-B: configuração HTTP, condicional.
- Categoria SR-C: demais arquivos protegidos.

Não introduza novas alterações funcionais, requisitos ou dependências.

## 8. Atualização documental

Atualize:

- Versão: v0.2.
- Estado: PROPOSTA CONSOLIDADA — AGUARDANDO REVISÃO E APROVAÇÃO DO RESPONSÁVEL.
- Histórico de revisão: preservar v0.1 e acrescentar v0.2 com AR-01 a AR-05.

Preserve os comandos completos de validação.

Preserve os critérios de cobertura individual mínima de 80% em cada métrica aplicável.

Preserve a confirmação obrigatória da integridade inicial antes da futura execução.

Não modifique os demais documentos.

## 9. Restrições

Não está autorizado:

- Alterar código ou specs.
- Alterar configuração HTTP.
- Alterar approvals.md.
- Alterar documentos existentes além do plano residual.
- Executar testes, compilação ou builds.
- Recalcular hashes dos arquivos de código.
- Realizar nova coleta de baseline.
- Regenerar artefatos.
- Instalar dependências.
- Realizar chamadas HTTP reais.
- Executar commit ou push.
- Aprovar pendências.
- Executar SR-01.
- Implementar INC-02 a INC-06.
- Iniciar A5 ou A6.

A única alteração autorizada é a consolidação documental do plano residual.

## 10. Relatório final

Apresente:

1. Documento atualizado.
2. Correções AR-01 a AR-05 individualizadas.
3. Validação documental das onze referências SHA-256.
4. Diagnóstico normativo consolidado de C03/C04.
5. Justificativa da categoria SR-B.
6. Sequência futura de validação e preservação das evidências.
7. Confirmação da preservação do escopo.
8. Ressalvas e bloqueadores.
9. Operações não realizadas.
10. Parecer final.

Finalize com um dos pareceres:

**PLANO SR-01 v0.2 APTO À REVISÃO E APROVAÇÃO DO RESPONSÁVEL.**

**PLANO SR-01 v0.2 APTO À REVISÃO COM RESSALVAS.**

**CONSOLIDAÇÃO DO PLANO SR-01 BLOQUEADA.**

Preserve:

**INC-01 NÃO APROVADO.**

**SR-01 NÃO AUTORIZADO PARA EXECUÇÃO.**

**INC-02 A INC-06 BLOQUEADOS.**

**A4 EM ANDAMENTO.**

**A5 E A6 PENDENTES.**

Encerre após o relatório.