Vou aplicar apenas ajustes pontuais no plano residual v0.1, preservando a estrutura e os comandos existentes.

Read , lines 1 to 170
Completed with input: {
  "path": "C:\\desenvolvimento\\ssh\\SIACC-pixautomatico-frontend\\docs\\work-items\\STRY00144093\\inc-01-residual-sanitation-plan.md",
  "view_range": [
    1,
    170
  ]
}

Read , line 171 to the end
Completed with input: {
  "path": "C:\\desenvolvimento\\ssh\\SIACC-pixautomatico-frontend\\docs\\work-items\\STRY00144093\\inc-01-residual-sanitation-plan.md",
  "view_range": [
    171,
    -1
  ]
}

Search for `[0-9A-F]{64}`

"Apply Patch" failed
Completed with input: "*** Begin Patch\n*** Update File: C:\\desenvolvimento\\ssh\\SIACC-pixautomatico-frontend\\docs\\work-items\\STRY00144093\\inc-01-residual-sanitation-plan.md\n@@\n-**Versão:** v0.1\n-**Estado:** PROPOSTA — AGUARDANDO REVISÃO E APROVAÇÃO DO RESPONSÁVEL\n+**Versão:** v0.2\n+**Estado:** PROPOSTA CONSOLIDADA — AGUARDANDO REVISÃO E APROVAÇÃO DO RESPONSÁVEL\n@@\n-| SR01-02 / C03 | normalização da URL não individualizada | Confrontar implementação com RP-03/DI-06: a política autoriza `trim` externo da base, preservação do contexto, remoção de todas das barras finais e composição exata dos endpoints. Diferenciar espaços externos comuns de controles. Planejar casos independentes para espaços iniciais/finais, contexto, barra final única/múltipla e endpoints consulta/download. | base com contexto preservado; resultado normalizado; nenhum caractere externo remanescente; controles continuam inválidos | `retorno-consolidado-http.config.spec.ts` | `retorno-consolidado-http.config.ts`, somente por incompatibilidade comprovada |\n+| SR01-02 / C03 | normalização da URL não individualizada | Confrontar implementação com RP-03/DI-06: a política autoriza normalizar espaços externos comuns, preservar o contexto, remover todas as barras finais e compor os endpoints exatamente. Diferenciar espaços externos comuns de caracteres de controle e espaços internos. Planejar casos independentes para espaços iniciais/finais, contexto, barra final única/múltipla e endpoints consulta/download. | base com contexto preservado; resultado normalizado; nenhum espaço externo comum remanescente; caracteres de controle e espaços internos continuam inválidos | `retorno-consolidado-http.config.spec.ts` | `retorno-consolidado-http.config.ts`, tecnicamente justificado por incompatibilidade normativa a confirmar |\n@@\n-| SR01-05 / S04 | configuração inválida incompleta | Criar casos separadamente para consulta e download com base inválida. Confirmar erro local reativo kind `configuration`, ausência explícita de requisição por `expectNone`, ausência de fallback e criação lazy. | cada método assincronicamente emite configuration; nenhuma requisição antes ou após inscrição; comportamento lazy preservado | `retorno-consolidado.service.spec.ts` | nenhum |\n+| SR01-05 / S04 | configuração inválida incompleta | Criar casos separadamente para consulta e download com base inválida. Confirmar criação lazy sem exceção síncrona, ausência de requisição antes da inscrição, entrega reativa após a inscrição com kind `configuration`, ausência explícita de requisição por `expectNone` após a inscrição e ausência de fallback. Não exigir agendamento assíncrono ou temporização. | sem exceção durante a criação; nenhuma requisição antes da inscrição; erro reativo configuration após a inscrição; nenhuma requisição após a inscrição; comportamento lazy preservado | `retorno-consolidado.service.spec.ts` | nenhum |\n@@\n-| SR01-07 / SAN-08 | evidências documentais incompletas | Complementar o registro da execução futura sem repetir G0. Separar textual, LCOV, XML, tamanho, SHA-256 e identificação da execução. Preservar evidências direcionadas e integrais isoladamente. Preservar a correção de MC01-P02 como pendente até decisão expressa. | manifesto por artefato; métricas separadas; validação estrutural; hashes históricos, não igualdade presumida | apenas registro documental futuro; não autoriza alteração de artefatos nesta atividade | nenhum |\n+| SR01-07 / SAN-08 | evidências documentais incompletas | Complementar o registro da execução futura sem repetir G0. Separar textual, LCOV, XML, tamanho, SHA-256 e identificação da execução. Preservar evidências direcionadas e integrais isoladamente. Preservar o rótulo seguro já corrigido de MC01-P02 e comprovar que o valor U+0000 continua submetido ao validador. Ajustar o rótulo somente se houver incompatibilidade concreta na spec autorizada. Não declarar MC01-P02 formalmente encerrada. | manifesto por artefato; métricas separadas; validação estrutural; rótulo seguro; NUL efetivamente submetido; hashes históricos sem igualdade presumida | apenas registro documental futuro; não autoriza alteração manual de artefatos nesta atividade | nenhum |\n*** End Patch\n"
Tool execution failed: Failed to apply patch: Error: Failed to find expected lines in C:\desenvolvimento\ssh\SIACC-pixautomatico-frontend\docs\work-items\STRY00144093\inc-01-residual-sanitation-plan.md:
| SR01-02 / C03 | normalização da URL não individualizada | Confrontar implementação com RP-03/DI-06: a política autoriza `trim` externo da base, preservação do contexto, remoção de todas das barras finais e composição exata dos endpoints. Diferenciar espaços externos comuns de controles. Planejar casos independentes para espaços iniciais/finais, contexto, barra final única/múltipla e endpoints consulta/download. | base com contexto preservado; resultado normalizado; nenhum caractere externo remanescente; controles continuam inválidos | `retorno-consolidado-http.config.spec.ts` | `retorno-consolidado-http.config.ts`, somente por incompatibilidade comprovada |

Edit 

Edit 

Edit 

Search for `assincronicamente|corrigir somente|espaços externos apenas|v0\.1|PROPOSTA —|e...`

Search for `[0-9A-F]{64}`

Vou fechar as correções documentais em evidências e histórico, mantendo MC01-P02 pendente e sem alterar a execução.

Edit 

Search for `[0-9A-F]{64}`

Read , lines 1 to 75
Completed with input: {
  "path": "C:\\desenvolvimento\\ssh\\SIACC-pixautomatico-frontend\\docs\\work-items\\STRY00144093\\inc-01-residual-sanitation-plan.md",
  "view_range": [
    1,
    75
  ]
}

Read , lines 62 to 105
Completed with input: {
  "path": "C:\\desenvolvimento\\ssh\\SIACC-pixautomatico-frontend\\docs\\work-items\\STRY00144093\\inc-01-residual-sanitation-plan.md",
  "view_range": [
    62,
    105
  ]
}

Read , lines 108 to 145
Completed with input: {
  "path": "C:\\desenvolvimento\\ssh\\SIACC-pixautomatico-frontend\\docs\\work-items\\STRY00144093\\inc-01-residual-sanitation-plan.md",
  "view_range": [
    108,
    145
  ]
}

Read , lines 180 to 232
Completed with input: {
  "path": "C:\\desenvolvimento\\ssh\\SIACC-pixautomatico-frontend\\docs\\work-items\\STRY00144093\\inc-01-residual-sanitation-plan.md",
  "view_range": [
    180,
    232
  ]
}

Edit 

## Documento atualizado

Atualizado para v0.2: `inc-01-residual-sanitation-plan.md`.

## Correções consolidadas

- **AR-01:** hash histórico do DTO corrigido para os 64 caracteres informados. Os outros dez hashes permanecem preservados.
- **AR-02:** diagnóstico C03/C04 atualizado para normalização de espaços externos comuns e rejeição de controles.
- **AR-03:** S04 agora descreve exclusivamente entrega reativa após inscrição, sem exigência temporal.
- **AR-04:** rótulo seguro de MC01-P02 preservado; ajuste adicional condicionado a incompatibilidade concreta.
- **AR-05:** sequência futura inclui preservação dirigida antes da regeneração integral e preservação separada das evidências.

## Validação das referências

As onze referências SHA-256 foram validadas documentadamente: dez arquivos do INC-01 e HTML legado possuem exatamente 64 caracteres hexadecimais.

A correção do DTO foi registrada como transcrição documental, sem nova comprovação de integridade.

## Diagnóstico C03/C04

A implementação atual foi confirmada estaticamente como incompatível com RP-03:

- `value !== value.trim()` impede normalização externa.
- `\s` trata espaços externos comuns como inválidos.
- Caracteres de controle continuam proibidos.
- A categoria SR-B permanece tecnicamente justificada e condicional.

## Preservação do escopo

Preservados:

- SR01-01 a SR01-07.
- H15, C03, C04, S01, S04 e S12.
- Categoria SR-A, SR-B e SR-C.
- Comandos, cobertura mínima de 80% e integridade inicial.

## Ressalvas e operações não realizadas

Não houve execução de testes, builds, compilação, regeneração, chamadas HTTP, recalculo de hashes ou alteração de código.

MC01-P02 não foi formalmente encerrada.

**PLANO SR-01 v0.2 APTO À REVISÃO E APROVAÇÃO DO RESPONSÁVEL.**

Preservados:

**INC-01 NÃO APROVADO.**

**SR-01 NÃO AUTORIZADO PARA EXECUÇÃO.**

**INC-02 A INC-06 BLOQUEADOS.**

**A4 EM ANDAMENTO.**

**A5 E A6 PENDENTES.**
