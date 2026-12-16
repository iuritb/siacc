# STRY00144093 — Preparação do saneamento residual SR-01

## 1. Objetivo

Atue como agente `feature-architect`, utilizando as skills `feature-design` e `acceptance-validation`.

Prepare um plano objetivo de saneamento residual do INC-01, denominado SR-01, limitado às pendências remanescentes da revisão técnica independente pós-saneamento.

Não repita integralmente o planejamento ou a execução de SAN-01 a SAN-08.

Não implemente correções nesta atividade.

## 2. Referências normativas

Consulte:

- Instruções gerais e específicas do projeto.
- `docs/work-items/STRY00144093/approvals.md`.
- `docs/work-items/STRY00144093/inc-01-implementation-plan.md`, v0.3.
- `docs/work-items/STRY00144093/inc-01-sanitation-plan.md`, v0.2.
- `docs/work-items/STRY00144093/feature-technical-design.md`.
- `docs/work-items/STRY00144093/backend-contract.md`.
- `docs/work-items/STRY00144093/backend-divergences.md`.
- DI-01 a DI-07.
- RF-01 a RF-03.

Inspecione os dez arquivos atuais do INC-01.

Considere os seguintes resultados informados pela revisão independente:

- 27 dos 33 grupos integralmente atendidos.
- Seis grupos parcialmente atendidos: H15, C03, C04, S01, S04 e S12.
- 162 testes direcionados aprovados.
- 157 suites e 2924 testes na regressão integral.
- Compilação TypeScript aprovada.
- Ambos os builds aprovados.
- XML integral válido, com 2924 elementos testCase e sem U+0000.
- Preservação dos dez arquivos durante a revisão independente.

Esses resultados não constituem aprovação formal do INC-01.

## 3. Escopo residual obrigatório

### SR01-01 — H15

Planeje teste que utilize JSON sintético contendo propriedade própria `__proto__`.

Confirme que a propriedade realmente existe no objeto de entrada antes da validação.

Comprove:

- Preservação dos oito campos esperados.
- Descarte de propriedades extras.
- Ausência de propagação da propriedade especial.
- Preservação da semântica do modelo.
- Atendimento integral de RF-01.

Não utilize apenas literal de objeto cuja sintaxe possa alterar o protótipo em vez de criar propriedade própria.

### SR01-02 — C03

Confronte a implementação atual com a política normativa de normalização da URL.

Identifique precisamente a decisão e o trecho documental que autorizam a normalização dos espaços externos.

Planeje testes específicos para espaços externos iniciais e finais, preservação do contexto e normalização das barras finais.

Diferencie espaços externos comuns de caracteres de controle.

Não altere a política normativa.

### SR01-03 — C04

Identifique as expectativas atuais incompatíveis com a política aprovada, se existentes.

Planeje casos independentes para:

- Delimitador vazio de query.
- Delimitador vazio de fragmento.
- Caracteres de controle.
- Demais casos obrigatórios ainda não comprovados.

Preserve o rótulo seguro do caso contendo U+0000 e a submissão efetiva desse valor ao validador.

Determine se a correção exige apenas alteração da spec ou também alteração funcional da configuração HTTP.

Uma alteração funcional somente poderá ser proposta mediante demonstração concreta de incompatibilidade com a política aprovada.

Não altere expectativas para simplesmente obter testes aprovados.

### SR01-04 — S01

Planeje comprovação explícita do comportamento lazy de consulta e download, considerando argumentos válidos e inválidos.

Antes da inscrição, comprove ausência de exceção síncrona e ausência de requisição HTTP.

Após a inscrição com argumento inválido, comprove erro local reativo, classificação `argument` e ausência de requisição.

Preserve RF-02 e a cobertura dos grupos S05 e S06.

### SR01-05 — S04

Planeje comprovação explícita de erro local reativo de configuração para consulta e download.

Confirme:

- Classificação `configuration`.
- Ausência de requisição HTTP mediante asserção explícita.
- Ausência de fallback.
- Preservação do comportamento lazy.

Não altere o serviço HTTP se a implementação atual já atender ao requisito.

### SR01-06 — S12

Complemente a comprovação de cancelamento da consulta.

Planeje asserções para:

- Cancelamento efetivo da requisição.
- Ausência de emissão indevida após unsubscribe.
- Ausência de erro ou conclusão indevida após cancelamento, quando aplicável ao comportamento testado.

Preserve a comprovação existente para download.

### SR01-07 — SAN-08

Planeje a complementação documental das evidências.

Diferencie obrigatoriamente:

- Statements obtidos do relatório textual do Jest.
- Lines obtidos de LH/LF.
- Branches obtidos de BRH/BRF.
- Functions obtidos de FNH/FNF.

Não utilize registros DA como contadores de statements.

Exija cobertura mínima de 80% em cada métrica aplicável dos quatro executáveis.

Planeje a preservação separada das evidências direcionadas e integrais.

Cada artefato deverá possuir tamanho, SHA-256, identificação da execução correspondente e resultado de validação.

Não estabeleça igualdade de hashes entre XMLs naturalmente regenerados como critério de aceitação.

Diferenças entre execuções devem ser distinguidas de corrupção ou alteração indevida de um artefato específico.

Preserve a correção de MC01-P02. Seu encerramento formal depende de decisão expressa do responsável.

## 4. Pendências documentais da revisão independente

Registre que o relatório anterior:

- Não apresentou individualmente os dez caminhos encontrados na saída efetiva do TypeScript.
- Não apresentou tamanhos e hashes dos artefatos direcionados.
- Confundiu contadores de linhas com statements.
- Apresentou duas transcrições diferentes do hash final do LCOV, embora tenha identificado uma como incorreta.
- Não apresentou localizações precisas e asserções completas para todos os grupos.

Planeje a complementação dessas evidências na futura execução e revisão do SR-01.

Não invente saídas históricas ausentes.

Não repita a coleta histórica G0 apenas para produzir comprovação retroativa.

Não classifique automaticamente inconsistências documentais como defeitos funcionais.

## 5. Arquivos autorizáveis na futura execução

Categoria SR-A — Alterações previstas:

- `src/app/features/retorno-consolidado/domain/retorno-consolidado.helpers.spec.ts`.
- `src/app/features/retorno-consolidado/config/retorno-consolidado-http.config.spec.ts`.
- `src/app/services/retorno-consolidado/retorno-consolidado.service.spec.ts`.

Categoria SR-B — Alteração condicional:

- `src/app/features/retorno-consolidado/config/retorno-consolidado-http.config.ts`.

A inclusão efetiva do arquivo SR-B dependerá de justificativa técnica explícita no plano e aprovação do responsável.

Categoria SR-C — Preservação obrigatória:

- DTO.
- Modelo de domínio.
- Contratos.
- Modelo de erro.
- Helpers funcionais.
- Serviço HTTP.
- HTML legado.
- Demais arquivos fora do escopo.

Não amplie unilateralmente o escopo.

## 6. Referências de integridade pós-saneamento

Utilize as referências registradas pela revisão independente:

| Arquivo | Bytes | SHA-256 |
|---|---:|---|
| retorno-consolidado-dto.model.ts | 364 | 2CB2B62953A2DA483A93F4C4356891D6D213E35F4BA5E0D1FB0EDB2BDAF3DA54 |
| retorno-consolidado.model.ts | 353 | A3C725ECF4B3842BC8DD4FFB70DB7FB6E6DA5F0C5B3B039264E802341DBF0E49 |
| retorno-consolidado.contracts.ts | 539 | BD1FB7A7CA67245F7A641B64C5498E23249D4F6C4B328EC2B7CDD0CBD092B188 |
| retorno-consolidado-error.model.ts | 176 | 9B776014B7B17C7A621BCFAFC0BF88A2860135319841A89560E740810916AC24 |
| retorno-consolidado.helpers.ts | 7580 | A728F618473C9A538160D595A6D321F2CB22CA38DB19D316CBCFF16A1F1A64FF |
| retorno-consolidado.helpers.spec.ts | 9792 | 97A0039F13E9F81564BAA1C06B10EE133D3D29C2202EA5FA36C317C291140C85 |
| retorno-consolidado-http.config.ts | 2269 | C3B77ACEDFE896C43FFFE33A26BBD1E2D54F68603C0120CA8190B0675688E457 |
| retorno-consolidado-http.config.spec.ts | 3427 | D4B1C5478BD040E5CACC4DCC032DF12A62B6A28068D5292A3821BC523DEBBF07 |
| retorno-consolidado.service.ts | 1603 | 05069F40B88F50D75AE38DDBDA853F6830FCE612648C7F262E5620A8FB99A743 |
| retorno-consolidado.service.spec.ts | 10756 | 66D81215DFEAFDD10559396C2EC3EC2A51B8EAF25F5EBF88AA92DB3B011E7EB3 |

HTML legado:

- Caminho: `src/app/pages/relatorioremessa/relatorioremessa.component.html`.
- Bytes: 25703.
- SHA-256: `CA70D71005AEC8270498797652EA7CBA18488276BEBE2FBFCDBF90F3EF336893`.

Branch registrada: `feat/prototipo-consolidado`.

HEAD registrado: `ac858fca49ae4aab4d92b583eb936b42e30f9d16`.

Classifique esses valores como referências históricas da revisão independente, disponibilizadas pelo responsável.

Não declare que foram recalculados nesta atividade.

Planeje sua conferência obrigatória antes da primeira alteração da futura execução SR-01.

Preserve as referências históricas anteriores.

## 7. Validações futuras obrigatórias

Reutilize os comandos exatos do plano definitivo e do plano de saneamento para:

1. Compilação TypeScript sem emissão.
2. Compilação com listagem efetiva dos dez arquivos.
3. Testes direcionados das três specs.
4. Cobertura individual dos quatro executáveis.
5. Regressão integral.
6. Build Angular.
7. Build single-spa de produção.
8. Validação dos artefatos direcionados e integrais.
9. Integridade final.

Transcreva os comandos completos no plano residual.

Não execute esses comandos nesta atividade.

Preserve todos os testes existentes que estejam normativamente corretos.

Não reduza cobertura ou quantidade de cenários para facilitar aprovação.

## 8. Critérios de encerramento

O futuro SR-01 deverá comprovar:

- Atendimento integral dos seis grupos remanescentes.
- Preservação dos outros 27 grupos.
- Atendimento de RF-01 a RF-03.
- Cobertura individual mínima de 80%.
- Compilação efetiva dos dez arquivos.
- Ausência de regressões.
- Aprovação dos dois builds.
- XML válido e sem U+0000.
- Evidências direcionadas e integrais individualizadas.
- Integridade dos arquivos protegidos.
- Ausência de alterações fora do escopo.

Não exija repetição de correções já comprovadas sem identificar nova incompatibilidade concreta.

Não declare aprovado o Quality Gate SonarQube.

## 9. Documento a produzir

Crie exclusivamente:

`docs/work-items/STRY00144093/inc-01-residual-sanitation-plan.md`

Versão: v0.1.

Estado: PROPOSTA — AGUARDANDO REVISÃO E APROVAÇÃO DO RESPONSÁVEL.

Estrutura:

1. Objetivo.
2. Referências normativas.
3. Estado atual.
4. Matriz SR01-01 a SR01-07.
5. Diagnóstico normativo de C03/C04.
6. Arquivos previstos e condicionais.
7. Referências de integridade.
8. Sequência futura de execução.
9. Comandos de validação.
10. Critérios de encerramento.
11. Restrições.
12. Histórico de revisão.

Mantenha o documento proporcional ao escopo residual.

## 10. Restrições

Não está autorizado:

- Alterar código ou specs.
- Alterar documentos existentes.
- Atualizar approvals.md.
- Alterar configurações ou dependências.
- Executar testes, compilação ou builds.
- Regenerar artefatos.
- Realizar nova coleta de baseline.
- Realizar chamadas HTTP reais.
- Executar commit ou push.
- Aprovar pendências.
- Implementar INC-02 a INC-06.
- Iniciar A5 ou A6.

A criação do plano residual é a única alteração documental autorizada.

## 11. Relatório final

Apresente:

1. Fontes consultadas.
2. Diagnóstico das seis pendências.
3. Diagnóstico normativo da configuração HTTP.
4. Necessidade ou não de alteração funcional.
5. Matriz residual proposta.
6. Arquivos previstos.
7. Estratégia de validação.
8. Referências de integridade incorporadas.
9. Ressalvas e bloqueadores.
10. Documento criado.
11. Operações não realizadas.
12. Parecer sobre a prontidão do plano.

Finalize com um dos pareceres:

PLANO SR-01 APTO À REVISÃO DO RESPONSÁVEL.

PLANO SR-01 APTO À REVISÃO COM RESSALVAS.

PLANEJAMENTO SR-01 BLOQUEADO.

Preserve:

INC-01 NÃO APROVADO.

SR-01 NÃO AUTORIZADO PARA EXECUÇÃO.

INC-02 A INC-06 BLOQUEADOS.

A4 EM ANDAMENTO.

A5 E A6 PENDENTES.

Encerre após a apresentação do relatório.