# Contrato consolidado do backend — STRY00144093

## 1. Versão investigada

- Repositório: `SIACC-pixautomatico-batch-remessa`;
- Branch: `consulta-arquivo-consolidado`;
- Commit: `da2ef283990a95fc45c9df13e03ade68804562fe`;
- Branch atual não foi alterada;
- Nenhuma geração batch, escrita em banco, commit, push ou operação de publicação foi executada.

Complementação da Atividade 42.1:

- não foi possível identificar o commit/artefato implantado em DES;
- o commit original `53584c8` trouxe reconstrutor exclusivo para CNAB-750;
- ramos locais posteriores `origin/develop` e `origin/batch-consolidado` substituem esse reconstrutor por união das linhas persistidas;
- essa versão posterior não prova que seja a implantação de DES;
- o mesmo contrato temporal foi conciliado como `dataHoraProcessamento` JSON originado de `dataHoraGeracao`.

## 2. Recursos HTTP

### 2.1 Consulta

| Item | Contrato |
|---|---|
| Método | `GET` |
| Caminho | `/consulta/consolidado/{data}` |
| Parâmetro de caminho | `data` |
| Tipo | `String` |
| Formato | `yyyy-MM-dd` |
| Obrigatório | Sim |
| Nulo | Não aceito |
| Exemplo | `2026-11-18` |
| Content-Type de resposta | `application/json` |
| Autorização | `@Authenticated` e perfil `ACC_MATRIZ` |

Respostas:

| Status | Corpo/condição |
|---|---|
| 200 | Lista de `ConsolidadoConsultaDTO`; pode ser lista vazia |
| 400 | Data nula ou inválida; `"Data de processamento inválida. Formato esperado: yyyy-MM-dd"` |
| 403 | Perfil ausente ou não Matriz; `"O usuário não possui o perfil necessário para uso deste recurso"` |
| 401/403 | Falha de autenticação/autorização capturada pelos mappers |
| 500/512 | Falha não controlada do servidor |

Restrição da consulta:

`dataHoraGeracao >= data 00:00:00 AND dataHoraGeracao < dia seguinte 00:00:00`

A consulta retorna somente registros cujo nome de tipo é `CNAB-750` ou `CNAB-150`, ordenados por data de geração descrescente e ID descrescente.

### 2.2 Download

| Item | Contrato |
|---|---|
| Método | `GET` |
| Caminho | `/consulta/consolidado/{id}/download` |
| Parâmetro de caminho | `id` |
| Tipo | `Long` |
| Obrigatório | Sim |
| Nulo | Rejeitado pelo recurso |
| Exemplo | `10` |
| Content-Type | `application/octet-stream` |
| Content-Disposition | `attachment; filename="<nomeArquivo>"` |
| Autorização | `@Authenticated` e perfil `ACC_MATRIZ` |

Respostas:

| Status | Corpo/condição |
|---|---|
| 200 | `byte[]` do conteúdo reconstruído e `Content-Disposition` |
| 400 | `"ID do consolidado não informado"` |
| 403 | Sem `ACC_MATRIZ`; `"O usuário não possui o perfil necessário para uso deste recurso"` |
| 404 | `"O arquivo solicitado não foi localizado"` |
| 500/512 | Nome inválido, dados inconsistentes ou falha não controlada |

O download não lê diretamente o arquivo original. Para CNAB-750, reconstrói o cabeçalho, os detalhes armazenados e o rodapé, junta as linhas com `\n` e aplica uma quebra final.

O reconstrutor consolidado atual exige tipo `CNAB-750` e linhas de detalhe com exatamente 750 caracteres. Há suporte geral a CNAB-150 no projeto, mas não há implementação comprovada neste commit para reconstrução/download consolidado CNAB-150.

## 3. Dicionário de dados

### `id`

- Origem: `ConsolidadoPixAutomatico.id`;
- Tipo JSON: número inteiro Java `Long`;
- Obrigatoriedade: gerado pelo consolidado;
- Nulabilidade: não esperado no fluxo normal;
- Valores: identificador técnico persistido;
- Significado: chave do consolidado usada no download;
- Interface: não exibido como coluna; utilizado pelo download.

### `nomeArquivo`

- Origem: `ConsolidadoPixAutomatico.nome`, persistido de `resultado.nomeArquivoRetorno`;
- Tipo JSON: `String`;
- Tamanho: não comprovado no código consolidado; banco externo pode definir.
- Obrigatoriedade: no fluxo normal;
- Nulabilidade: não validada pelo record, possível em legado/inconsistência;
- Valores: nome seguro sem `/`, `\`, `"`, CR ou LF;
- Significado: nome de retorno consolidado;
- Interface: exibido na coluna Arquivo.

### `tipoArquivo`

- Origem: `ConsolidadoPixAutomatico.tipoArquivo.nome`;
- Tipo JSON: `String`;
- Obrigatoriedade: no fluxo normal;
- Nulabilidade: possível em registro inconsistente;
- Valores possíveis na consulta: `CNAB-750`, `CNAB-150`;
- Significado: formato do consolidado;
- Interface: exibido na coluna Tipo de Remessa.

### `situacao`

- Origem: nome da situação da evolução mais recente do consolidado;
- Tipo JSON: `String`;
- Obrigatoriedade: geração inicial cria `RETORNADO`;
- Nulabilidade: nulo sem evolução;
- Valores: não há enum fechado consolidado nesta classe. O fluxo atual cria `RETORNADO`;
- Significado: situação mais recente registrada para o consolidado;
- Interface: exibida na coluna Situação.

### `dataHoraProcessamento`

- Campo Java: `dataHoraGeracao`;
- Origem: `ConsolidadoPixAutomatico.dataHoraGeracao`;
- Tipo JSON: `java.time.LocalDateTime`;
- Formato esperado: ISO-8601 local, por exemplo `2026-11-05T12:00:00`;
- Obrigatoriedade: gerado no fluxo normal;
- Nulabilidade: não esperado no fluxo normal;
- Valores: data e hora do servidor;
- Significado: data efetivamente usada pela consulta;
- Interface: não exibida diretamente.

### `dataHoraSituacao`

- Origem: `EvolucaoSituacaoConsolidado.id.dataHoraSituacao`;
- Tipo Java/JSON: `java.time.LocalTime`;
- Formato esperado: ISO local de hora, por exemplo `09:43:00`;
- Obrigatoriedade: geração inicial possui hora;
- Nulabilidade: nulo sem evolução;
- Valores: apenas hora, sem data;
- Significado: hora da evolução mais recente;
- Interface: exibida na coluna Hora da Situação.

### `convenio`

- Origem: `ItemArquivoConsolidado.itemRemessa.remessa.convenio`;
- Tipo JSON: número inteiro Java `Long`;
- Obrigatoriedade: esperado para consolidado por convênio;
- Nulabilidade: nulo sem vínculo válido ou sem itens;
- Valores: identificador numérico de convênio;
- Significado: convênio associado ao consolidado;
- Interface: exibido na coluna Convênio.

### `sequencial`

- Origem: `ConsolidadoPixAutomatico.sequencialRetorno`;
- Tipo Java/JSON: `Integer`;
- Obrigatoriedade: gerado no fluxo normal;
- Nulabilidade: possível em registro legado;
- Validação: negativo é rejeitado na persistência;
- Valores: inteiro não negativo no fluxo normal;
- Significado: sequencial do retorno consolidado;
- Interface: não exibido na interface homologada.

## 4. Regras temporais

`dataHoraGeracao` é atribuída com `LocalDateTime.now()` no gerador. A consulta transforma a data informada em:

- início: `data.atStartOfDay()`;
- fim: `data.plusDays(1).atStartOfDay()`.

Não é utilizada a data contida no nome do arquivo nem `dataHoraMovimento`.

## 5. Autorização

- O recurso é protegido por `@Authenticated`.
- A consulta e o download chamam `TokenClient.usuario()`.
- É exigido pelo menos o perfil Matriz contido em `ResponsavelDTO.perfis`.
- `ACC_GESTOR` não é aceito nesses endpoints.
- `ACC_ADMIN` não é aceito nesses endpoints consolidados.

## 6. Situação do consolidado e situações de ocorrência

### Situação persistida do consolidado

O consolidado é inicialmente persistido com situação `RETORNADO`. Não foi localizado neste commit código posterior que altere essa situação. A consulta seleciona a evolução mais recente por data/hora.

### Situações analíticas das ocorrências

`EnumStatusAtualizacaoConsolidado` define:

| Valor | Código REC | Código COBR | Significado negocial apenas conforme nome |
|---|---:|---:|---|
| `CRIADA` | 11 | 27 | Ocorrência criada; não incluída no consolidado se não houver atualização posterior |
| `REJEITADA` | 12 | 28 | Atualização rejeitada |
| `APROVADA` | 18 | — | Atualização aprovada |
| `CANCELADA` | 21 | 31 | Atualização cancelada |
| `EXPIRADA` | 26 | 33 | Atualização expirada |
| `ATIVA` | — | 29 | Atualização ativa |

Não foi comprovada descrição negocial formal adicional para cada valor além do próprio nome e do código CNAB.

## 7. Disponibilização e download

1. O registro consolidado é persistido com nome, tipo, geração, sequencial e itens.
2. A consulta localiza registros por data de geração.
3. O download localiza o consolidado por ID.
4. Valida perfil e nome do arquivo.
5. Obtém itens em ordem.
6. Reconstrói CNAB-750.
7. Retorna bytes com `Content-Disposition`.

Não há busca automática em diretório de retorno pelo nome no endpoint consolidado. `ArquivoService` possui essa capacidade geral, mas o download consolidado usa reconstrução por banco.

## 8. Regras de nomes

Padrão:

`DES.ACC.MZ.BBS1.M{T}{CONVENIO}.D{YYMMDD}.S{SSSSSSS}`

Exemplo estrutural, não contendo dado real:

- T = `7` para CNAB-750;
- convênio = seis dígitos;
- data = dois dígitos de ano, mês e dia;
- sequencial = sete dígitos.

Para CNAB-150, o mesmo padrão usa T = `1`.

## 9. Erros e mensagens

| Condição | Status | Mensagem efetiva |
|---|---:|---|
| Não autenticado | 401/403 | Problema `"Acesso Negado"` |
| Perfil não Matriz | 403 | `"O usuário não possui o perfil necessário para uso deste recurso"` |
| Data nula/inválida | 400 | `"Data de processamento inválida. Formato esperado: yyyy-MM-dd"` |
| ID nulo no download | 400 | `"ID do consolidado não informado"` |
| Consolidado não encontrado | 404 | `"O arquivo solicitado não foi localizado"` |
| Nome inseguro/inválido | 500/512 via SiaccException | `"Nome de arquivo inválido para o consolidado: {id}"` |
| Consolidado/dados inválidos | 500/512 via SiaccException | `"Dados inválidos para reconstruir o consolidado: {id}"` |
| Situação cadastrada ausente | Erro interno SiaccException | `"Situação RETORNADO do consolidado não cadastrada"` |
| Tipo não cadastrado | Erro interno SiaccException | `"Tipo de arquivo não encontrado para persistir consolidado. Tipo: {id}"` |

## 10. Evidências e limitações

### Evidências de código

- Recursos REST e validação no recurso;
- DTO com tipos Java;
- filtro de data e evolução;
- geração de consolidados e arquivos;
- nome, sequencial e diretórios;
- testes unitários dos recursos e serviços.

### Evidências de testes

- consulta Matriz retorna HTTP 200;
- data inválida retorna 400;
- perfil diferente retorna 403;
- download Matriz retorna 200 e `Content-Disposition`;
- ID inexistente retorna 404;
- ID nulo retorna 400;
- reconstrução válida CNAB-750 e rejeições de inconsistência;
- geração de nomes CNAB-150 em testes gerais.

Não foram encontrados testes do download consolidado CNAB-150 nesta investigação.

### Evidência negocial

O responsável confirma, por declaração registrada nos documentos de referência:

- sessão autenticada;
- consulta HTTP 200 com JSON;
- download realizado com sucesso para CNAB-750 e CNAB-150.

Esses artefatos não estão disponíveis para auditoria independente e o agente não reproduziu essas requisições.

### Limitações

- Não foi confirmado CORS externo ou configurações do gateway;
- Não foi localizado arquivo formal institucional de regras de periodicidade/retencao neste repositório;
- Não foi confirmada a existência real de registros CNAB-150 consolidados no ambiente;
- Não foi possível reconciliar o download CNAB-150 confirmado em DES com o reconstrutor do commit;
- Não foi identificado no commit um endpoint distinto para os dois formatos;
- Não foi executado build/teste nesta investigação documental;
- Não foram lidas respostas sanitizadas ou arquivos reais CNAB.
