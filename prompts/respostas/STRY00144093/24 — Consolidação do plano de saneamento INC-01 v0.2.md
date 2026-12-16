Vou consolidar a v0.2 sobre o documento existente, preservando o conteúdo aprovado e corrigindo somente diagnósticos, classificações, métricas e referências históricas exigidas pelas RS-01 a RS-08.

Read skill `feature-design`
Completed with input: {"skill":"feature-design"}

Edit 

Edit 

Edit 

Edit 

Search for `S01:|S04:|S10:|Arquivos candidatos|Cobertura global|Pré-condições|Arquivos ex...`

Read , lines 250 to 380
Completed with input: {
  "path": "C:\\desenvolvimento\\ssh\\SIACC-pixautomatico-frontend\\docs\\work-items\\STRY00144093\\inc-01-sanitation-plan.md",
  "view_range": [
    250,
    380
  ]
}

Edit 

Edit 

Edit 

Edit 

Edit 

Edit 

Edit 

Edit 

A consolidação está aplicada; vou fazer a releitura documental final para confirmar versão, estado, matriz 33, referências históricas e ausência de alterações fora do plano.

Read , lines 1 to 40
Completed with input: {
  "path": "C:\\desenvolvimento\\ssh\\SIACC-pixautomatico-frontend\\docs\\work-items\\STRY00144093\\inc-01-sanitation-plan.md",
  "view_range": [
    1,
    40
  ]
}

Read , lines 240 to 330
Completed with input: {
  "path": "C:\\desenvolvimento\\ssh\\SIACC-pixautomatico-frontend\\docs\\work-items\\STRY00144093\\inc-01-sanitation-plan.md",
  "view_range": [
    240,
    330
  ]
}

Read , lines 327 to 460
Completed with input: {
  "path": "C:\\desenvolvimento\\ssh\\SIACC-pixautomatico-frontend\\docs\\work-items\\STRY00144093\\inc-01-sanitation-plan.md",
  "view_range": [
    327,
    460
  ]
}

Read , line 460 to the end
Completed with input: {
  "path": "C:\\desenvolvimento\\ssh\\SIACC-pixautomatico-frontend\\docs\\work-items\\STRY00144093\\inc-01-sanitation-plan.md",
  "view_range": [
    460,
    -1
  ]
}

Search for `^\| (H[0-9]{2}|C0[1-5]|S[0-9]{2}) `

Search for `v0\.1|v0\.2|RS-01|RS-08|REFERÊNCIAS HISTÓRICAS|154356|CA70D710|750983F0|EAA2A...`

Edit 

## 1. Resumo executivo

Atualizado o plano de saneamento para a versão v0.2, incorporando RS-01 a RS-08 e as referências históricas de integridade disponibilizadas pelo responsável.

## 2. Documento atualizado

`inc-01-sanitation-plan.md`

## 3. Matriz RS-01 a RS-08

| RS | Tratamento |
|---|---|
| RS-01 | Defeito `undefined` limitado a `nomeArquivo`, `tipoArquivo` e `situacao`; demais campos separados por comportamento observado e lacuna de teste |
| RS-02 | S01 reclassificado como parcialmente conforme |
| RS-03 | S04 reclassificado como parcialmente conforme; S05 e S06 confrontados com classificação reativa |
| RS-04 | S07 reclassificado como conforme |
| RS-05 | H15 mantido como conforme, com evidência específica |
| RS-06 | Statements associado ao relatório textual e métricas LCOV associadas a contadores individuais |
| RS-07 | Todas as SAN-01 a SAN-08 tornadas obrigatórias para conclusão fundamentada |
| RS-08 | Arquivos divididos nas categorias A, B e C |

## 4. Classificações revisadas dos 33 grupos

- H01 a H15 revisados integralmente.
- C01 a C05 revisados integralmente.
- S01 a S13 revisados integralmente.
- S01, S04, S05, S06, S10, S12 e S13 permanecem parcialmente conformes ou com complementação necessária.
- S07 é conforme quanto à responsabilidade de preservação de payload como `unknown`.
- H15 é conforme quanto a extras, oito campos próprios e propriedades especiais.

## 5. Categorias de alteração

- Categoria A: helpers, suas specs, spec HTTP e spec do serviço.
- Categoria B: DTO e configuração HTTP, condicionados a necessidade demonstrada.
- Categoria C: modelo, contratos, erro técnico e serviço HTTP preservados.
- HTML legado e arquivos externos ao escopo protegidos.

## 6. Referências históricas incorporadas

Foram incorporados:

- Identificação histórica da coleta.
- Dez hashes e tamanhos dos arquivos autorizados.
- Hash e tamanho do HTML legado.
- Hashes e tamanhos do LCOV e XML.
- Estados Git históricos dos artefatos.
- 339 registros SF e o diagnóstico do U+0000 no XML.

Os valores não foram recalculados.

## 7. Pré-condição de integridade

**REFERÊNCIAS HISTÓRICAS DISPONÍVEIS — CORRESPONDÊNCIA ATUAL A CONFIRMAR ANTES DO SANEAMENTO.**

A confirmação dos dez arquivos e do HTML legado permanece obrigatória antes da primeira alteração.

## 8. Critérios de aceitação preservados

Compilação dos dez arquivos, 33 grupos atendidos, cobertura individual de 80% por métrica aplicável, regressão integral, dois builds, XML válido, LCOV válido e revisão independente.

## 9. Verificação documental posterior

Confirmadas a versão v0.2, o estado consolidado, a revisão RS-01 a RS-08, a matriz dos 33 grupos, as categorias A/B/C e a integridade documental do plano.

## 10. Operações não realizadas

Não foram executados testes, builds, compilação, geração de artefatos, recalculo de hashes, alterações de código ou operações Git destrutivas.

## 11. Ressalvas e bloqueadores

Persistem as limitações históricas e da conferência independente. A correspondência atual dos arquivos continua como pré-condição, mas não impede a revisão documental.

## 12. Decisões pendentes

Aguardam aprovação do responsável:

- Aprovação do plano v0.2.
- Autorização específica do saneamento.
- Confirmação da correspondência dos hashes atuais.
- Aprovação posterior do INC-01.

**PLANO DE SANEAMENTO INC-01 v0.2 — APTO À REVISÃO DO RESPONSÁVEL.**
