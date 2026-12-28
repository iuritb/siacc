# Revisão funcional da Descrição Funcional — STRY00144093

## Base da revisão

- Baseline: `STRY00144093_Descricao_Funcional_v1.0.docx`.
- Código, templates, Store, Query, Service, DTO, helpers e testes efetivamente
  presentes no repositório atual.
- Aprovações e relatórios históricos da HU.

## Matriz de rastreabilidade

| Requisito | Seção do documento | Comportamento implementado | Evidência no código | Evidência nos testes | Classificação | Alteração documental realizada | Dependência de confirmação pelo backend |
|---|---|---|---|---|---|---|---|
| Perfil Matriz e visibilidade da aba | 1; cenário Acessar/Acessar sem perfil | Aba só é criada após `ACC_MATRIZ`; Store revalida o contexto e bloqueia consulta. | `relatorioremessa.component.html`; `documento.utils.ts`; `retorno-consolidado.store.ts` | Specs do pai, utilitário e Store | Conforme | Nenhuma | Confirmação de payload efetivo e papel em sessão real |
| Perda de autorização | Cenário Tratar acesso negado | 403 invalida acesso, limpa dados e o pai volta para Remessas. | Store e `invalidarAcessoConsolidado` no componente pai | Specs da Store e do pai | Conforme no código; não confirmado real | Nenhuma | Comportamento efetivo de 403 e papel |
| Consulta inicial automática | Cenário Consultar inicialmente | `ngOnInit` altera a data e consulta; `trocarAba` consulta ao montar. | `retorno-consolidado.component.ts`; pai | Specs do componente e pai | Conforme | Nenhuma | Confirmação da resposta da data atual |
| Datas independentes por aba | Dados de Entrada E001 | Datas independentes em datapicker único no pai. | `dataFiltro`, `dataFiltroConsolidado`, `dataFiltroAtiva` | Specs do pai | Conforme | Nenhuma | Nenhuma |
| Atualizar e alternância | Cenários Alterar data/Alternar | Atualizar consulta a aba ativa; alternância consulta somente a aba selecionada. | Métodos `loadData`, `alterarDataFiltro`, `trocarAba` | Specs do pai | Conforme | Nenhuma | Nenhuma |
| Ausência de consultas duplicadas | Cenários Alternar/Alterar | Controle por `abaAtivaIndex` e Store com cancelamento por operação. | Pai e Store | Specs do pai/Store | Conforme no teste | Nenhuma | Nenhuma |
| Estados loading/erro/vazio | Cenários consultar sem registros/tratar falha | Loading, vazio, contrato inválido, erro técnico e não autorizado renderizados. | Template consolidado e Store | Specs do componente/Store | Conforme | Nenhuma | Serialização/estados HTTP reais |
| Interação e Automático | Cenário preservar Remessas | Renderizados exclusivamente em Remessas; timer verifica aba ativa. | `relatorioremessa.component.html` e `setAutoRefresh` | Specs do pai | Conforme | Nenhuma | Nenhuma |
| Colunas da tabela | S001; cenário apresentar resultados | Template define Tipo, Arquivo, Convênio, Sequencial e Hora da Situação, mas a última combinação não usa os campos corretos. | `retorno-consolidado.component.html` | Spec do componente | Divergência funcional | Nenhuma alteração feita para legitimar o comportamento | Confirmação de `sequencial`, `situacao` e `dataHoraSituacao` |
| Tipo de Remessa por `tipoArquivo` | S001 | Exibe `item.tipoArquivo` diretamente. | Template consolidado | Spec do componente | Conforme | Nenhuma | Confirmação do campo efetivo |
| Paginação local | UI-03; Dados E001 | 10/25/50, sem consulta HTTP ao paginar. | Store e MatPaginator | Specs da Store/componente | Conforme | Nenhuma | Nenhuma |
| Seleção e destaque | UI-04 | Seleção por ID e destaque da linha implementados. | Store e template | Specs de Store/componente | Conforme | Nenhuma | Nenhuma |
| Persistência/limpeza da seleção | UI-04; DF-06 | Persiste na paginação e é limpa em nova consulta. | Store `selecionar`, `limparDadosProtegidos`, `consultar` | Specs da Store | Conforme | Nenhuma | Nenhuma |
| Campos indisponíveis | S001/S002 | Null usa indicação visual. | Template, model e helpers | Specs de helpers/componente | Conforme | Nenhuma | Confirmação da nulabilidade real |
| Datas e horas | S001/S002 | Data DD/MM/AAAA e hora HH:mm:ss sem frações. | Métodos de formatação do componente | Specs do componente | Conforme no código | Nenhuma | Serialização real de `dataHoraProcessamento` e `dataHoraSituacao` |
| Card Retorno Consolidado | Cenário selecionar; S002 | A implementação está em comentário HTML; não é renderizada no DOM. | `retorno-consolidado.component.html` | Teste verifica ausência do título antes da seleção, mas não demonstra card ativo | Divergência funcional | Nenhuma; requisito foi preservado | Confirmação dos dados de processamento |
| Atualização do card após seleção | UI-04/UI-05 | Não há card ativo para atualizar. | Store mantém seleção; bloco de card comentado | Spec existente não valida card ativo | Divergência funcional | Nenhuma | Nenhuma |
| Rolagem automática | UI-05 | Método de rolagem existe, mas não encontra o card comentado no DOM. | `ngAfterViewChecked` e `ViewChild` | Spec do componente | Divergência funcional | Nenhuma | Nenhuma |
| CNAB-750/CNAB-150 | CA01; S003 | Endpoint por ID e Blob implementados, sem seleção especial por tipo. | Service, Store e download helper | Specs direcionadas | Complementação documental necessária; confirmação real pendente | Nenhuma | Confirmação dos dois formatos processados e nomes reais |
| Identificação/nome do arquivo | S003 | Header precede nome da consulta; nome inválido gera falha. | Download helper e Store | Specs de helpers/Store | Conforme no código | Nenhuma | Exposição de `Content-Disposition` |
| Download independente da seleção | Cenário baixar | Clique impede propagação para seleção. | Template e `iniciarDownload` | Spec do componente | Conforme | Nenhuma | Nenhuma |
| Falhas de download/arquivo inexistente | Cenário tratar falha | Resposta não OK e Blob inválido são tratados. | Service, Store e helper | Specs de Service/Store/helper | Conforme no código | Nenhuma | Confirmar 404/Blob/JSON/HTML reais |
| Respostas inválidas | Cenário tratar falha | Payload e Blob são validados, com estado específico. | Helpers, Query e Store | Specs dos helpers/Query/Store | Conforme no código | Nenhuma | Confirmar contrato efetivo |

## Achados materiais

### DFN-01 — Card não ativo

O bloco que renderiza o título “Retorno Consolidado” e seus cinco campos está envolvido
em comentário HTML. Portanto, o comportamento documentado não existe no DOM atual.

Classificação: **Divergência funcional**.

Tratamento documental: nenhuma alteração foi feita no requisito para ajustar o
documento ao código.

### DFN-02 — Colunas de tabela divergentes

O `matColumnDef="sequencial"` está associado a `item.situacao`, e o cabeçalho mostra
“Situação”. Como consequência, o campo Sequencial não é exibido e a Situação aparece
sob rótulo incorreto.

Classificação: **Divergência funcional**. O documento já exige Sequencial; não foi
alterado para legitimar o comportamento divergente do código.

### DFN-03 — Validação backend parcial

Não foram confirmados em sessão autenticada: serialização de datas, nulabilidade,
`Content-Disposition`, CNAB-750 real, CNAB-150 real e perfil efetivo.

Classificação: **Confirmação pelo backend necessária**.

## Alterações editoriais

## Retificação da Atividade 41.1

### DFN-01 — Card Retorno Consolidado

Classificação atual: **alteração negocial aprovada** e requisito histórico supersedido.

Não houve divergência funcional vigente: a equipe de negócio decidiu expressamente
não apresentar os detalhes consolidados na interface. O card não será restaurado,
inclusive em seleção, paginação ou rolagem.

Os seguintes elementos históricos ficam sem exigência na versão final:

- renderização do Card Retorno Consolidado;
- seleção destinada à apresentação do card;
- atualização do card após seleção;
- rolagem automática até o card.

### DFN-02 — Coluna Sequencial

Classificação atual: **alteração negocial aprovada** e requisito histórico supersedido.

A composição vigente da tabela deve ser: Tipo de Remessa, Arquivo, Convênio,
Situação e Hora da Situação. O campo apresentado na coluna efetiva é `situacao`.
O `matColumnDef="sequencial"` pode ser mantido somente como nome técnico interno.

Não é exigida a apresentação do campo `sequencial` na interface atual.

### DFN-03 — Integração autenticada

Classificação atual: **integração validada pelo responsável**.

Foi confirmada pelo responsável a consulta real em DES, resposta HTTP 200,
presença de Authorization Bearer, registros JSON, downloads CNAB-750/CNAB-150
e apresentação na interface. Esta confirmação não substitui evidência anexada
para auditoria independente e não é registrada como execução diretamente
verificada pelo agente.

### Rastreamento atualizado

| Elemento | Estado 41.1 |
|---|---|
| CA01 | Vigente para disponibilização/download CNAB-750 e CNAB-150; confirmação real registrada pelo responsável. |
| CA02 | Reorientado: a apresentação na tabela vigora; o bloco histórico de dados do card foi supersedido. |
| REQ-01 | Vigente quanto à consulta e tabela, com Situação substituindo Sequencial. |
| REQ-02 | Supersedido: título e detalhes do card não integram a interface aprovada. |
| DEC-04 | Supersedido: não há card oculto ou ativo após seleção. |
| DEC-05 | Vigente quanto ao download na coluna Arquivo. |
| UI-04 | Vigente apenas para seleção, destaque e persistência relevantes à tabela; não exige card. |
| UI-05 | Supersedido quanto à rolagem até card. |
| DF-05, DF-06 | Adequados: estados da tabela prevalecem; card não é criado ou atualizado. |

### Alterações editoriais produzidas

Foi criada a especificação revisada em Markdown institucional, preservada como
fallback seguro ao não haver edição automática segura do DOCX.
