# STRY00144093 — Registro formal da aprovação da MC-01

## 1. Objetivo

Atue exclusivamente como agente `feature-reviewer`, utilizando a skill `acceptance-validation`, para registrar documentalmente a aprovação formal da manutenção corretiva MC-01 da STRY00144093.

Esta atividade não constitui uma nova revisão técnica, implementação, manutenção corretiva ou autorização de saneamento.

## 2. Decisão formal do responsável

O responsável pela HU declarou expressamente:

> Aprovo formalmente a MC-01 da STRY00144093 com as ressalvas apresentadas. Aceito a limitação MC01-P01, autorizo o encaminhamento documental da MC01-P02 para o SAN-08 e exijo a complementação das evidências de integridade antes do saneamento. Prepare o prompt de registro formal da aprovação, sem autorizar alterações de código ou iniciar o INC-02.

Esta declaração constitui a autorização exclusiva para o registro documental da aprovação da MC-01.

Não amplie sua interpretação.

## 3. Fontes obrigatórias

Consulte, antes de qualquer edição:

- `.github/copilot-instructions.md`;
- instruções específicas aplicáveis ao desenvolvimento incremental e à validação;
- `docs/context/feature-development-workflow.md`;
- `docs/work-items/STRY00144093/approvals.md`;
- `docs/work-items/STRY00144093/inc-01-implementation-plan.md`;
- documentação existente da MC-01;
- parecer da revisão independente da MC-01 produzido na conversa atual;
- registros existentes das pendências de saneamento do INC-01.

Identifique os documentos efetivamente existentes.

Não invente nomes, caminhos, versões, evidências ou registros históricos.

Em caso de divergência documental, preserve o histórico e registre a decisão mais recente do responsável como vigente.

## 4. Escopo documental autorizado

Está autorizada exclusivamente a atualização de:

1. `docs/work-items/STRY00144093/approvals.md`;
2. documento de controle da MC-01 já existente, caso exista;
3. registro existente das pendências de saneamento do INC-01, exclusivamente para encaminhar a MC01-P02 ao SAN-08.

Caso não exista documento específico para algum desses controles, registre a informação em `approvals.md`, sem criar novos documentos desnecessários.

Não altere o plano definitivo v0.3 do INC-01, o desenho técnico aprovado, os requisitos aprovados ou as instruções do kit Copilot.

Não modifique o conteúdo histórico dos pareceres técnicos.

## 5. Registro da aprovação

Registre:

- HU: STRY00144093.
- Identificador: MC-01.
- Natureza: manutenção corretiva do componente legado Relatório de Remessas.
- Decisão: APROVADA COM RESSALVAS EXPRESSAS DO RESPONSÁVEL.
- Data: data efetiva da decisão, sem inventar ou retroagir datas.
- Responsável: responsável pela HU.
- Fundamento: parecer favorável da revisão técnica independente.
- Escopo: correção estrutural do template legado, preservando suas funcionalidades e o protótipo Consolidados.

A aprovação encerra a MC-01 quanto ao seu objetivo corretivo.

Não declare que todos os artefatos de execução estão válidos.

## 6. Evidências da revisão independente

Registre como resultados relatados e verificados pelo agente revisor:

- eliminação dos erros NG5002;
- remoção da duplicação estrutural do HTML;
- preservação das funcionalidades legadas;
- preservação do protótipo Consolidados;
- teste funcional direcionado: 117 testes aprovados, código de saída 0, com cobertura desativada exclusivamente nessa execução;
- regressão integral: 157 suítes e 2.906 testes aprovados, código de saída 0;
- build Single-SPA: código de saída 0;
- build Angular complementar: código de saída 0;
- ausência de erros NG5002 nos dois builds.

Preserve os resultados globais relatados:

| Métrica | Resultado |
|---|---:|
| Statements | 83,63% |
| Branches | 74,14% |
| Functions | 81,26% |
| Lines | 84,32% |

Não interprete cobertura global como comprovação automática da cobertura individual exigida para o INC-01.

Não declare aprovação do Quality Gate do SonarQube.

## 7. Tratamento da MC01-P01

Registre:

- Identificador: MC01-P01.
- Natureza: limitação da execução direcionada com cobertura.
- Resultado original: 117 testes aprovados e código de saída 1.
- Causa identificada: cobertura global de funções de 57,4%, inferior ao limiar global de 70%, em execução isolada.
- Execução funcional complementar: 117 testes aprovados, código de saída 0, sem cobertura.
- Regressão integral com cobertura: código de saída 0.
- Decisão do responsável: limitação expressamente aceita.

Classificação final:

**MC01-P01 — LIMITAÇÃO ACEITA PELO RESPONSÁVEL.**

Não reclassifique o resultado original como código de saída 0.

Não transfira essa pendência para o SAN-08.

Não altere thresholds, configuração Jest ou testes legados.

## 8. Tratamento da MC01-P02

Registre:

- Identificador: MC01-P02.
- Natureza: XML de execução de testes sintaticamente inválido.
- Artefato: `reports/sonarqubeTestReport.xml`.
- Origem identificada: caso parametrizado C04 de `retorno-consolidado-http.config.spec.ts`.
- Mecanismo observado: interpolação de valor contendo U+0000 na descrição do teste por meio de `it.each` e `%p`, posteriormente incorporada ao XML pelo reporter.
- Impacto: impossibilidade de declarar válido o relatório XML destinado ao SonarQube.
- Relação com INC-01: direta.
- Destino: SAN-08.

Classificação final:

**MC01-P02 — ENCAMINHADA DOCUMENTALMENTE AO SAN-08, AGUARDANDO AUTORIZAÇÃO DE SANEAMENTO.**

Preserve a recomendação técnica de separar o rótulo descritivo do valor efetivamente testado, mantendo os valores, as asserções e a finalidade dos testes.

Não implemente essa recomendação.

Não remova o caso de teste.

Não sanitize manualmente o XML.

Não altere o reporter ou a configuração Jest.

O encaminhamento documental não constitui autorização de execução do SAN-08.

## 9. Complementação obrigatória das evidências de integridade

Registre que a revisão independente relatou a preservação dos dez arquivos do INC-01, mas apresentou hashes SHA-256 incompletos para parte deles.

Registre também que a análise externa dos artefatos enviados identificou divergências de tamanho e hash em relação aos arquivos descritos no parecer do Copilot.

O XML recebido externamente apresentou truncamento. A causa da divergência durante a transferência não foi comprovada.

Essas limitações não constituem evidência de alteração indevida dos arquivos.

O responsável exige, como pré-condição obrigatória para o saneamento do INC-01:

- identificação individual dos dez arquivos autorizados;
- caminho completo relativo à raiz do repositório;
- hash SHA-256 completo, com exatamente 64 caracteres hexadecimais, para cada arquivo;
- tamanho em bytes de cada arquivo;
- identificação da condição de rastreamento pelo Git;
- estabelecimento de baseline anterior ao saneamento;
- identificação dos artefatos LCOV e XML com seus respectivos tamanhos e hashes;
- preservação dos bytes originais dos artefatos durante eventual transferência, preferencialmente por ZIP.

Classifique esse controle como:

**PENDENTE — COMPLEMENTAÇÃO OBRIGATÓRIA ANTES DO SANEAMENTO.**

Nesta atividade, registre a exigência, mas não execute a coleta de hashes ou a geração do baseline.

Não declare essa pré-condição atendida.

## 10. Ressalvas adicionais

Preserve as seguintes ressalvas da revisão independente:

| Identificador | Ressalva | Tratamento |
|---|---|---|
| MC01-R01 | Node.js 24 fora da faixa suportada pelo Angular 16 | Risco de ambiente registrado |
| MC01-R02 | Avisos relacionados a timers | Sem ampliação de escopo |
| MC01-R03 | Orçamento de bundle excedido | Análise técnica separada |
| MC01-R04 | Avisos de dependências CommonJS | Análise técnica separada |
| MC01-R05 | Quality Gate do SonarQube não comprovado | Validação externa pendente |

Não declare essas ressalvas resolvidas.

Não atribua causalidade ao INC-01 ou à MC-01 sem evidência.

Não classifique automaticamente os avisos como preexistentes quando não houver baseline que comprove essa condição.

## 11. Preservação dos gates

O registro deve manter os seguintes estados:

| Controle | Estado |
|---|---|
| A1 | Aprovação vigente preservada |
| A2 | Aprovação vigente preservada |
| A3 | Aprovação vigente preservada |
| A4 | Em andamento |
| MC-01 | Aprovada com ressalvas |
| Plano definitivo INC-01 v0.3 | Aprovação vigente preservada |
| INC-01 | Implementado, ainda não aprovado, aguardando saneamento e revalidação |
| Evidências de integridade | Complementação pendente |
| SAN-08 | Encaminhamento documental autorizado; execução não autorizada |
| Demais pendências de saneamento | Estados anteriores preservados |
| INC-02 a INC-06 | Bloqueados |
| A5 | Pendente |
| A6 | Pendente |

A aprovação da MC-01 não encerra A4.

A aprovação da MC-01 não constitui aprovação do INC-01.

A aprovação da MC-01 não autoriza o início de qualquer incremento posterior.

Preserve todas as decisões, restrições, ressalvas e aprovações anteriores que não tenham sido expressamente modificadas pelo responsável.

## 12. Restrições absolutas

Nesta atividade é proibido:

- alterar código-fonte;
- alterar arquivos de teste;
- alterar o HTML legado;
- alterar os dez arquivos do INC-01;
- implementar SAN-08;
- executar qualquer outro saneamento;
- alterar configurações, dependências ou thresholds;
- alterar arquivos de ambiente;
- executar testes, builds ou compilação;
- regenerar LCOV ou XML;
- executar comandos de coleta de evidências;
- realizar chamadas HTTP reais;
- instalar dependências;
- realizar commit, push ou operações destrutivas;
- aprovar o INC-01;
- iniciar, preparar ou implementar INC-02;
- iniciar A5 ou A6;
- modificar as instruções, agentes ou skills do kit Copilot.

Utilize somente as operações de leitura, busca e edição documental necessárias ao registro autorizado.

## 13. Verificação posterior à edição

Após registrar a aprovação, releia integralmente os documentos modificados.

Confirme:

- registro explícito da decisão do responsável;
- preservação do histórico;
- aceitação da MC01-P01;
- encaminhamento documental da MC01-P02 ao SAN-08;
- manutenção da invalidade do XML como pendência;
- exigência de complementação das evidências;
- ausência de autorização de saneamento;
- preservação dos gates;
- ausência de aprovação indevida do INC-01;
- ausência de autorização do INC-02.

Não utilize apenas `git diff` como evidência de alteração documental, considerando que documentos locais podem estar ignorados pelo Git.

Caso não consiga editar os documentos autorizados, informe o bloqueador e apresente o registro proposto, sem declarar que a aprovação foi persistida.

## 14. Relatório final obrigatório

Apresente:

1. Resumo executivo.
2. Skills e instruções consultadas.
3. Fontes documentais consultadas.
4. Relação exata dos documentos modificados.
5. Registro da aprovação da MC-01.
6. Tratamento da MC01-P01.
7. Encaminhamento da MC01-P02.
8. Ressalvas preservadas.
9. Pré-condições pendentes para o saneamento.
10. Matriz atualizada dos gates.
11. Verificação documental posterior à edição.
12. Declaração das operações não realizadas.
13. Bloqueadores, divergências ou limitações encontrados.

Não apresente como concluída nenhuma atividade que não tenha sido efetivamente realizada.

Se o registro documental for concluído corretamente, encerre com:

**MC-01 APROVADA COM RESSALVAS — REGISTRO FORMAL CONCLUÍDO.**

**INC-01 AGUARDANDO COMPLEMENTAÇÃO DAS EVIDÊNCIAS, SANEAMENTO AUTORIZADO POSTERIORMENTE E REVALIDAÇÃO.**

**INC-02 NÃO AUTORIZADO.**

Encerre sua atuação imediatamente após o relatório, aguardando nova instrução expressa do responsável.