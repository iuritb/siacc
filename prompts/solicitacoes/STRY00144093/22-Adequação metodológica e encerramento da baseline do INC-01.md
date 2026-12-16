# STRY00144093 — Adequação metodológica e encerramento da baseline do INC-01

## 1. Objetivo

Atue como agente `feature-reviewer`, utilizando a skill `acceptance-validation`.

Registre documentalmente a adequação metodológica da verificação de integridade do INC-01, considerando as características reais do ambiente de trabalho do responsável.

Esta atividade substitui a proposta anterior de exportação da baseline em Base64.

Não constitui autorização para saneamento, implementação ou aprovação do INC-01.

## 2. Contexto operacional

O responsável utiliza dois ambientes distintos:

### Dell-work

Ambiente de desenvolvimento corporativo que contém:

- Repositório original do SIACC.
- Código-fonte efetivamente implementado.
- VS Code e GitHub Copilot.
- Histórico e estado Git.
- Ambiente de compilação.
- Execução dos testes.
- Relatórios de cobertura.
- Artefatos originais de validação.

O Dell-work constitui a fonte de verdade técnica do projeto.

### Dell-personal

Ambiente auxiliar utilizado pelo responsável para interação com o ChatGPT, análise técnica, planejamento e elaboração de prompts.

Os arquivos disponibilizados para análise externa podem ser reproduções dos originais e não necessariamente cópias binariamente idênticas.

A reprodução de arquivos pode introduzir diferenças de:

- Finais de linha.
- Codificação.
- Espaços e formatação.
- Quebras de linha finais.
- Representação de caracteres de controle.
- Conteúdo reproduzido.
- Estrutura de empacotamento.

Não presuma que todas as divergências sejam exclusivamente de formatação.

Qualquer compartilhamento externo deve respeitar as políticas de segurança, confidencialidade e propriedade intelectual da organização.

Não proponha mecanismos para contornar restrições corporativas de transferência de arquivos.

## 3. Fontes obrigatórias

Consulte:

- `.github/copilot-instructions.md`;
- `docs/context/feature-development-workflow.md`;
- `docs/work-items/STRY00144093/approvals.md`;
- `docs/work-items/STRY00144093/inc-01-implementation-plan.md`;
- relatório da complementação das evidências de integridade produzido anteriormente;
- manifesto de integridade original, caso permaneça disponível.

Confirme os estados vigentes.

Não invente informações ausentes.

## 4. Resultados da coleta original

Preserve os resultados obtidos no Dell-work:

- Dez arquivos do INC-01 identificados.
- Tamanhos individuais registrados.
- SHA-256 completos registrados.
- Condição de rastreamento Git identificada.
- Baseline complementar do HTML legado registrada.
- LCOV identificado e analisado.
- XML identificado e analisado.
- Manifesto de integridade produzido.
- ZIP original produzido e verificado.
- Preservação do workspace relatada.
- Igualdade dos hashes iniciais e finais relatada.

Preserve a identificação da baseline:

- Branch: `feat/prototipo-consolidado`.
- HEAD: `ac858fca49ae4aab4d92b583eb936b42e30f9d16`.
- ZIP: `STRY00144093-INC01-baseline-pre-saneamento.zip`.
- Tamanho original: 154356 bytes.
- SHA-256 original: `FCFA683DAD13591D08FC5BC28A300F9303591CD870361FC68187B5169F81C850`.

Essas informações constituem referências históricas da coleta original.

Não declare que foram recalculadas nesta atividade.

## 5. Resultados da conferência externa

Registre os resultados da análise realizada no ChatGPT:

- Oito dos dez arquivos do INC-01 apresentaram correspondência binária.
- A divergência do HTML legado foi explicada por uma quebra de linha adicional ao final do arquivo.
- A divergência do LCOV foi explicada pela conversão de finais de linha LF para CRLF.
- O XML recebido externamente apresentou truncamento.
- Dois arquivos TypeScript apresentaram divergências não explicadas integralmente.
- O ZIP recebido externamente não apresentou correspondência binária com o ZIP original.

Arquivos TypeScript divergentes:

- `src/app/features/retorno-consolidado/domain/retorno-consolidado.model.ts`;
- `src/app/services/retorno-consolidado/retorno-consolidado.service.spec.ts`.

Preserve esses resultados como limitações da conferência externa.

Não os descarte, não os substitua e não declare que todas as divergências foram resolvidas.

O contexto operacional informado pelo responsável fornece uma explicação plausível para essas diferenças, mas não comprova individualmente suas causas.

Não há evidência suficiente para afirmar que houve alteração indevida dos arquivos originais no Dell-work.

## 6. Decisão metodológica vigente

Registre a seguinte adequação:

**O Dell-work passa a ser formalmente reconhecido como fonte de verdade técnica para a verificação de integridade, compilação, execução de testes, cobertura e estado do repositório.**

A baseline original coletada nesse ambiente será utilizada como referência operacional para o saneamento do INC-01.

A conferência externa continuará sendo utilizada para análise auxiliar, revisão de código, interpretação de evidências e planejamento.

Entretanto, a correspondência binária entre arquivos originais e reproduções externas deixa de constituir um requisito obrigatório para o prosseguimento do fluxo.

Essa adequação:

- Não elimina a exigência de hashes completos.
- Não elimina a verificação de integridade no ambiente original.
- Não elimina a necessidade de revisão independente.
- Não elimina os critérios técnicos do plano v0.3.
- Não reduz a cobertura mínima exigida.
- Não autoriza alterações fora do escopo.
- Não constitui aprovação do INC-01.
- Não comprova retroativamente a preservação histórica dos arquivos.
- Não autoriza compartilhamento externo de informações restritas.

## 7. Controles obrigatórios para o saneamento

Registre que, antes de qualquer alteração futura do INC-01, o agente executor deverá:

1. Identificar os dez arquivos autorizados.
2. Recalcular seus hashes SHA-256 no Dell-work.
3. Comparar os resultados com a baseline original.
4. Verificar o tamanho individual dos arquivos.
5. Verificar o estado Git.
6. Verificar o hash do HTML legado corrigido.
7. Identificar divergências anteriores ao saneamento.
8. Interromper a execução em caso de divergência não autorizada.
9. Reportar qualquer impedimento ao responsável.

Após o saneamento, deverá:

1. Recalcular os hashes.
2. Identificar exatamente os arquivos modificados.
3. Justificar cada alteração em relação ao escopo autorizado.
4. Confirmar a preservação dos arquivos não autorizados.
5. Confirmar a preservação do HTML legado.
6. Apresentar evidências de compilação, testes e cobertura.
7. Submeter o resultado à revisão técnica independente.

Esses controles deverão ser realizados no Dell-work.

Nesta atividade, apenas registre essas exigências.

Não execute o saneamento nem realize nova coleta de hashes.

## 8. Tratamento da MC01-P02

Preserve o encaminhamento documental da MC01-P02 ao SAN-08.

O XML original permanece sintaticamente inválido em razão do caractere U+0000 identificado na descrição de um caso de teste parametrizado.

O diagnóstico anterior relaciona o problema ao caso C04 de `retorno-consolidado-http.config.spec.ts`.

A correção futura deverá preservar os valores testados e as asserções, evitando a inclusão de caracteres de controle nos nomes dos testes.

Não implemente essa correção nesta atividade.

Não sanitize manualmente o XML.

A validação do XML regenerado deverá ocorrer no Dell-work durante o saneamento e a revalidação independente.

## 9. Encerramento da atividade de baseline

Registre a seguinte classificação:

**BASELINE DO INC-01 ACEITA COMO REFERÊNCIA OPERACIONAL NO AMBIENTE ORIGINAL, COM RESSALVA DE VERIFICAÇÃO EXTERNA.**

A complementação das evidências será considerada suficiente para a preparação do saneamento, condicionando sua futura execução à confirmação dos hashes originais no Dell-work.

Não classifique a baseline como integralmente comprovada por conferência binária externa.

Não declare que os arquivos reproduzidos externamente são idênticos aos originais.

Não execute a proposta anterior de exportação em Base64.

## 10. Escopo documental autorizado

Atualize exclusivamente:

`docs/work-items/STRY00144093/approvals.md`

Acrescente uma seção identificada como:

### Adequação metodológica da verificação de integridade do INC-01

Registre:

- Data efetiva da decisão.
- Contexto operacional.
- Fonte de verdade técnica.
- Resultados da coleta original.
- Limitações da conferência externa.
- Decisão metodológica.
- Controles obrigatórios antes e depois do saneamento.
- Classificação da baseline.
- Preservação dos gates.

Preserve integralmente o histórico das aprovações anteriores.

Não altere o plano definitivo INC-01 v0.3.

Não altere instruções globais, agentes, skills ou documentos arquiteturais.

Não crie documentos adicionais.

## 11. Estados vigentes

| Controle | Estado |
|---|---|
| A1 | Aprovada |
| A2 | Aprovada |
| A3 | Aprovada |
| A4 | Em andamento |
| MC-01 | Encerrada com ressalvas |
| Plano INC-01 v0.3 | Aprovado com ressalvas |
| Baseline INC-01 | Aceita operacionalmente, com ressalva externa |
| Confirmação dos hashes antes do saneamento | Obrigatória |
| Preparação do saneamento | Próxima atividade |
| SAN-01 a SAN-08 | Execução não autorizada |
| INC-01 | Implementado, não aprovado |
| INC-02 a INC-06 | Bloqueados |
| A5 | Pendente |
| A6 | Pendente |

A aceitação operacional da baseline permite preparar o saneamento, mas não autoriza sua execução.

## 12. Restrições absolutas

Não está autorizado:

- Alterar código-fonte.
- Alterar testes.
- Alterar o HTML legado.
- Alterar configurações.
- Alterar dependências.
- Alterar o plano definitivo v0.3.
- Executar testes ou builds.
- Executar compilação.
- Regenerar LCOV ou XML.
- Recriar a baseline.
- Gerar novos pacotes de transferência.
- Exportar arquivos em Base64.
- Executar SAN-01 a SAN-08.
- Realizar chamadas HTTP reais.
- Instalar ferramentas.
- Realizar commit, push ou operações destrutivas.
- Aprovar o INC-01.
- Iniciar INC-02.
- Iniciar A5 ou A6.

## 13. Verificação posterior

Releia integralmente o `approvals.md` atualizado.

Confirme:

- Preservação do histórico.
- Registro correto da fonte de verdade técnica.
- Preservação das limitações da conferência externa.
- Aceitação operacional da baseline.
- Obrigatoriedade da confirmação dos hashes antes do saneamento.
- Preservação da MC01-P02 no SAN-08.
- Ausência de autorização de implementação.
- Preservação de todos os gates.

Caso não consiga realizar a edição documental, informe o impedimento sem declarar o registro concluído.

## 14. Relatório final obrigatório

Apresente:

1. Resumo executivo.
2. Instruções e documentos consultados.
3. Documento efetivamente modificado.
4. Adequação metodológica registrada.
5. Resultados históricos preservados.
6. Limitações da conferência externa.
7. Classificação vigente da baseline.
8. Controles obrigatórios para o saneamento.
9. Matriz atualizada dos gates.
10. Verificação posterior à edição.
11. Operações não realizadas.
12. Bloqueadores ou divergências.

Se o registro for concluído corretamente, finalize com:

**ADEQUAÇÃO METODOLÓGICA REGISTRADA.**

**BASELINE DO INC-01 ACEITA COMO REFERÊNCIA OPERACIONAL, COM RESSALVA DE VERIFICAÇÃO EXTERNA.**

**PREPARAÇÃO DO SANEAMENTO LIBERADA — EXECUÇÃO NÃO AUTORIZADA.**

**INC-02 BLOQUEADO.**

Encerre sua atuação após o relatório, aguardando nova instrução do responsável.