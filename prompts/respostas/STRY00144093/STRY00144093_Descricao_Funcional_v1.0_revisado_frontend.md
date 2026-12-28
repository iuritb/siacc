# STRY00144093_Descricao_Funcional_v1.0_revisado_frontend

**Classificação:** `#INTERNO.TODOS`

**HU:** STRY00144093

**Versão:** consolidação revisada da primeira versão

**Baseline preservada:** `STRY00144093_Descricao_Funcional_v1.0.docx`

**Retificação:** Atividade 41.1 — 28/12/2026

## Histórico de revisões

| Versão / atividade | Alteração |
|---|---|
| v1.0 | Baseline institucional da funcionalidade. |
| Atividade 41 | Parecer histórico de encerramento e identificação de DFN-01 a DFN-03. |
| Atividade 41.1 | Consolidação das decisões negociais aprovadas: remoção do Card Retorno Consolidado e substituição de Sequencial por Situação. |

## Sumário

1. Descrição Funcional
2. Cenários de Negócio
3. Dados de Entrada
4. Dados de Saída
5. Restrições e comportamentos vigentes
6. Referências e rastreabilidade

## 1. Descrição Funcional

A funcionalidade permite ao usuário autorizado consultar consolidados pela data
selecionada na tela existente de Relatório de Remessas e realizar o download dos
arquivos de retorno consolidados disponíveis.

O usuário deve possuir o perfil Matriz. A aba Consolidados e suas operações ficam
disponíveis somente após a confirmação do acesso.

### Comportamento vigente

- consultar consolidados pela data informada;
- apresentar os registros em tabela paginada;
- apresentar o Tipo de Remessa por `tipoArquivo`;
- apresentar o Arquivo com ação de download;
- apresentar o Convênio;
- apresentar a Situação;
- apresentar a Hora da Situação;
- disponibilizar download dos arquivos CNAB-750 e CNAB-150;
- preservar o contexto da aba Remessas;
- aplicar os estados de carregamento, vazio, erro técnico, contrato inválido e
  acesso negado.

### Decisão negocial supersessora

O Card Retorno Consolidado não integra a interface aprovada e não será restaurado.
Consequentemente, não existem exigência vigente de seleção para abrir o card,
detalhamento em card ou rolagem automática até o card.

## 2. Cenários de Negócio

### Consultar consolidados

**DADO** que o usuário possui o perfil Matriz.

**QUANDO** consulta a aba Consolidados para uma data selecionada.

**ENTÃO** a interface apresenta o resultado da consulta em tabela, incluindo
Tipo de Remessa, Arquivo, Convênio, Situação e Hora da Situação.

### Consultar sem registros

**DADO** que não existem consolidados para a data informada.

**QUANDO** a consulta é executada.

**ENTÃO** a interface apresenta o estado vazio sem card de detalhes.

### Alternar abas

**DADO** que o usuário está em Relatório de Remessas.

**QUANDO** alterna entre Remessas e Consolidados.

**ENTÃO** as funcionalidades próprias de cada aba permanecem disponíveis e
Interação e Automático permanecem restritos à aba Remessas.

### Selecionar registro

**DADO** que existem registros consolidados.

**QUANDO** o usuário seleciona uma linha da tabela.

**ENTÃO** a linha é destacada e a seleção permanece durante a paginação local.
Não há card de detalhes associado à seleção.

### Paginar

**DADO** que existem registros consolidados.

**QUANDO** o usuário altera o tamanho da página ou a página atual.

**ENTÃO** os dados são paginados localmente entre 10, 25 ou 50 registros, sem
nova consulta HTTP motivada pela paginação.

### Baixar CNAB

**DADO** que existe um arquivo consolidado disponível.

**QUANDO** o usuário aciona o botão ou link da coluna Arquivo.

**ENTÃO** o frontend solicita o download pelo identificador do registro e inicia
a transferência do arquivo recebido. O formato efetivamente disponibilizado pode
ser CNAB-750 ou CNAB-150, conforme o registro processado pelo backend.

### Tratar acesso negado

**DADO** que o usuário não possui o perfil autorizado.

**QUANDO** a consulta é realizada ou o backend retorna 403.

**ENTÃO** o acesso protegido é invalidado e a interface não apresenta dados
consolidados protegidos.

## 3. Dados de Entrada

### E001 — Data da consulta

| Item | Descrição |
|---|---|
| Campo | Data selecionada para consulta dos consolidados |
| Origem | Controle de data da aba Consolidados |
| Formato de envio | `yyyy-MM-dd` |

### E002 — Identificador do consolidado

| Item | Descrição |
|---|---|
| Campo | Identificador do registro |
| Origem | Resultado da consulta |
| Uso | Download pelo endpoint correspondente ao identificador |

### E003 — Paginação

| Item | Descrição |
|---|---|
| Página inicial | 10 registros |
| Opções | 10, 25 e 50 registros |
| Comportamento | Paginação local, sem consulta HTTP adicional |

## 4. Dados de Saída

### S001 — Tabela de consolidados

| Coluna efetiva | Campo efetivamente utilizado |
|---|---|
| Tipo de Remessa | `tipoArquivo` |
| Arquivo | `nomeArquivo`, com ação de download pelo `id` |
| Convênio | `convenio` |
| Situação | `situacao` |
| Hora da Situação | `dataHoraSituacao`, apresentada como hora |

A coluna Sequencial não é apresentada na versão atual.

### S002 — Estados da consulta

| Estado | Apresentação |
|---|---|
| Carregando | Indicador de consulta em andamento |
| Sucesso | Lista paginada de consolidados |
| Vazio | Estado sem registros |
| Contrato inválido | Estado funcional sem presumir dados inexistentes |
| Erro técnico | Estado de indisponibilidade da consulta |
| Não autorizado | Dados protegidos removidos e acesso inválido |

### S003 — Download CNAB

| Item | Descrição |
|---|---|
| Formato 750 | Download pelo mesmo transporte de download por identificador |
| Formato 150 | Download pelo mesmo transporte de download por identificador |
| Resposta | Blob binário |
| Nome | Nome seguro obtido do `Content-Disposition` ou fallback aprovado |
| Geração no frontend | Não realizada; o frontend recebe o arquivo produzido pelo backend |

## 5. Restrições e comportamentos vigentes

- Não restaurar o Card Retorno Consolidado.
- Não restaurar a coluna Sequencial.
- Não criar rolagem automática até card removido.
- Não inventar equivalências semânticas entre situação ou tipo de remessa.
- Não habilitar mocks em produção.
- Não declarar o Quality Gate SonarQube aprovado por ausência de execução direta.
- Não alterar endpoint, contrato, autenticação ou backend nesta consolidação.

## 6. Referências e rastreabilidade

- HU institucional: `user-story.md`.
- Aprovações: `approvals.md`.
- Registro da retificação: atividade 41.1.
- Matriz funcional: `functional-requirements-review-report.md`.
- Integração: `real-backend-integration-report.md`.
- Solicitação ao backend: `backend-requirements-validation-request.md`.
- Encerramento: `feature-closure-report.md`.
- Reconciliação: `closure-reconciliation-report.md`.

### Evidência da integração real

A integração real em ambiente DES foi confirmada pelo responsável com usuário
autorizado, consulta HTTP 200, presença de Authorization Bearer, resposta JSON,
apresentação dos dados e download dos arquivos CNAB-750 e CNAB-150.

Não foram anexados artefatos de evidência. O responsável confirmou a validação,
mas o agente não executou nem verificou diretamente as requisições.
