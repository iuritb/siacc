# Revisão dos requisitos funcionais do backend — STRY00144093

## 1. Resumo executivo

Foi investigado o backend Batch Remessa na branch `consulta-arquivo-consolidado`, commit `da2ef283990a95fc45c9df13e03ade68804562fe`.

A implementação examinada contém os dois endpoints necessários à consulta e ao download de consolidados. Ambos exigem usuário autenticado e perfil `ACC_MATRIZ`. A consulta usa a data como parâmetro no formato `yyyy-MM-dd`, filtra por `dataHoraGeracao` e devolve `ConsolidadoConsultaDTO`.

O download devolvido pelo commit investigado não lê um arquivo físico previamente gravado. Para CNAB-750, reconstrói o conteúdo a partir das entidades persistidas do consolidado e dos itens associados.

Há uma divergência relevante: o repositório possui suporte geral ao CNAB-150 e configura diretórios e layouts para esse formato, mas o gerador consolidado atual grava somente CNAB-750. Além disso, a reconstrução usada pelo download aceita explicitamente somente tipo `CNAB-750`, embora a consulta permita registros com tipo `CNAB-150`. Portanto, o download CNAB-150 confirmado pelo responsável não é comprovado pelo código deste commit e deve ser tratado como evidência negocial de ambiente real, não como comportamento implementado nesta revisão.

Nenhum código-fonte, teste, configuração ou contrato foi alterado.

## 2. Respostas BR-01 a BR-13

### BR-01 — Formato de `dataHoraProcessamento`

O campo não existe com esse nome no DTO. O campo efetivo é `dataHoraProcessamento` no contrato solicitado, mas o backend usa internamente `dataHoraGeracao`.

- Origem: `ConsolidadoPixAutomatico.dataHoraGeracao`.
- Tipo Java: `java.time.LocalDateTime`.
- Serialização: JSON ISO-8601 local, sem data de offset, por meio do serializador padrão de Jackson/Quarkus.
- Exemplo funcional: `2026-11-05T12:00:00`.
- Nulabilidade efetiva: não é definida como anulável pelo fluxo normal, pois o consolidado é persistido com `dataAtual` recebido pelo gerador. Legados ou registros inconsistentes podem aparecer nulos, mas isso não é uma regra formal do DTO.

Não há confirmação de um formato textual personalizado como `dd/MM/yyyy`.

### BR-02 — Data e hora da situação

- Campo: `dataHoraSituacao`.
- Tipo Java: `java.time.LocalTime`.
- Serialização esperada: ISO local de hora, por exemplo `09:43:00`; frações de segundo podem aparecer se existirem.
- Conteúdo: somente hora. A data foi descartada na conversão.
- Origem da hora: `EvolucaoSituacaoConsolidado.id.dataHoraSituacao`, da evolução mais recente do consolidado.

É nulo quando não existe evolução de situação associada ao consolidado. A consulta ordena as evoluções por `id.dataHoraSituacao DESC` e toma a primeira por consolidado.

### BR-03 — Nulabilidade e obrigatoriedade

O record `ConsolidadoConsultaDTO` não possui validação Bean Validation e todos os componentes Java podem ser nulos:

| Campo | Obrigatório no fluxo normal | Nulo possível |
|---|---:|---:|
| `id` | Sim | Apenas registros inconsistentes |
| `nomeArquivo` | Sim | Nulo em dado legado/inconsistente |
| `tipoArquivo` | Sim | Nulo em dado inconsistente |
| `situacao` | Sim na geração inicial | Sim, se não houver evolução |
| `dataHoraProcessamento` | Sim | Não no fluxo normal; legado/inconsistente pode quebrar expectativa |
| `dataHoraSituacao` | Sim na geração inicial | Sim, se não houver evolução |
| `convenio` | Sim quando há itens válidos | Sim, sem itens ou convênio associado |
| `sequencial` | Sim no fluxo normal | Pode ser nulo em registro legado; persistência valida valor negativo |

Os campos não são validados pelo endpoint de consulta com `@NotNull`, `@Valid` ou equivalentes. O frontend deve tratar contrato nulo/inválido sem presumir dados existentes.

### BR-04 — Tipo de arquivo

`tipoArquivo` é uma `String` proveniente de `TipoArquivoRemessa.nome`.

O endpoint consulta explicitamente os nomes `CNAB-750` e `CNAB-150`, portanto esses são os valores possíveis no conjunto retornado pelo consolidado neste código:

- `CNAB-750`;
- `CNAB-150`.

Esses nomes permitem distinguir inequívocamente o formato na resposta atual. Não foi identificado um enum backend usado diretamente no campo do DTO. O identificador numérico é exibido pelos vínculos internos, mas não é usado pelo contrato da consulta.

### BR-05 — Suporte ao CNAB-150

O projeto possui suporte geral a CNAB-150:

- constantes e parâmetros `CNAB-150`;
- diretórios de remessa e retorno `CNAB150`;
- arquivo de mapeamento `beanio_map_cnab150.xml`;
- conversão e propriedades específicas;
- método `ArquivoService.verificaArquivoRetornoConsolidado` com seleção por tipo;
- teste unitário de localização de arquivo CNAB-150.

Na versão investigada originalmente, o fluxo consolidado não gera CNAB-150:

- `GeradorArquivoConsolidado` usa o diretório CNAB-750;
- `TipoArquivoRemessa.CNAB_750` é passado ao gravador;
- `validarCaminhos750()` valida somente caminhos CNAB-750;
- `ProcessarConteudoArquivoRetorno.reconstruir()` exige `tipoArquivo.nome == "CNAB-750"`;
- o conteúdo reconstruído valida linhas fixas de 750 caracteres.

Consequentemente, não é possível comprovar pelo código deste commit que consolidados CNAB-150 sejam gerados e reconstruídos para download. A confirmação real pelo responsável demonstra que um registro CNAB-150 foi baixado em DES, mas os artefatos não estão disponíveis e não foi possível reconciliar essa execução com este commit.

**Retificação da Atividade 42.1:** foram encontrados ramos locais posteriores `origin/develop` e `origin/batch-consolidado` em que o download consolidado deixa de usar o reconstrutor 750 e passa a unir o conteúdo persistido dos itens. Essa implementação poderia ser compatível com CNAB-150, mas não é possível comprovar que seja a versão implantada em DES. Os detalhes estão no [backend-contract-reconciliation-report.md](/c:/desenvolvimento/ssh/SIACC-pixautomatico-frontend/docs/work-items/STRY00144093/backend-contract-reconciliation-report.md).

### BR-06 — Resposta de download

O download:

- usa `GET`;
- retorna `byte[]`;
- define `Content-Type: application/octet-stream`;
- não usa `File` nem streaming diretamente.
- adiciona `Content-Disposition: attachment; filename="<nomeArquivo>"`.

Para CNAB-750, o backend reconstrói cabeçalho, linhas de detalhe e rodapé, une as linhas por `\n`, adiciona uma quebra final e converte com `Charset.defaultCharset()`. Não é uma cópia direta de um arquivo existente.

Não há declaração explícita de `Content-Length` ou nome alternativo RFC 5987/5987.

### BR-07 — Nome do arquivo

O nome usado no download é `ConsolidadoPixAutomatico.nome`, persistido como `resultado.nomeArquivoRetorno`.

Os nomes são formados por `ControleService.gerarNomeArquivoRetorno(...)` com o padrão:

`DES.ACC.MZ.BBS1.M{T}{CONVENIO}.D{YYMMDD}.S{SSSSSSS}`

- `{T}`: `7` para CNAB-750 e `1` para CNAB-150;
- `{CONVENIO}`: convênio com seis dígitos;
- `{YYMMDD}`: data atual com ano de duas posições;
- `{SSSSSSS}`: sequencial com sete dígitos.

No download, o nome é rejeitado se for nulo, vazio ou contiver `/`, `\`, `"`, CR ou LF. Assim, o nome não pode subir para diretório nem quebrar o atributo HTTP.

Não há fallback de nome no backend. O frontend deve usar `Content-Disposition` quando disponível; o fallback aprovado na especificação frontend é responsabilidade da interface, não de uma regra de recuperação implementada aqui.

### BR-08 — Tratamento de erros

Consulta:

- `200`: JSON com lista, inclusive lista vazia;
- `400`: data nula ou inválida; mensagem textual `"Data de processamento inválida. Formato esperado: yyyy-MM-dd"`;
- `403`: usuário sem perfil `ACC_MATRIZ`; `"O usuário não possui o perfil necessário para uso deste recurso"`;
- `401/403`: autenticação falhou ou acesso foi negado pela camada de segurança, com problema HTTP padrão definido pelos mappers;
- `500` ou 512: falha não tratada pelo recurso pode usar o `GeneralExceptionMapper` e a estrutura `Problema`.

Download:

- `200`: binário e `Content-Disposition`;
- `400`: ID nulo;
- `404`: consolidado não encontrado; `"O arquivo solicitado não foi localizado"`;
- `403`: sem `ACC_MATRIZ`;
- erro não controlado: nome inválido ou dados inconsistentes são lançados como `SiaccException` e tratados pelo `GeneralExceptionMapper`;
- dados com nome seguro, mas registro/integridade CNAB-750 inválida: `SiaccException` do reconstrutor.

Não foi identificado endpoint específico de arquivo físico inexistente. O download reconstrói por ID e pode falhar por dados inexistentes ou inconsistentes, não por busca direta do arquivo em disco.

### BR-09 — Autenticação e CORS

Os recursos têm `@Authenticated`. Há referências OpenAPI aos esquemas SSO e LOGIN. O usuário é obtido por `TokenClient.usuario()`.

Não há configuração `quarkus.http.cors*` nem uma regra de origem/credenciais definida neste repositório. As exigências externas de CORS, gateway e credenciais não podem ser confirmadas pelo backend local. A confirmação histórica de preflight em origem `localhost:4200` não constitui configuração deste projeto.

O código efetivamente exige autenticação e verifica o perfil; não especifica CORS no backend examinado.

### BR-10 — Perfil de acesso

Os dois endpoints consolidados verificam exclusivamente `ACC_MATRIZ` por meio de `ResponsavelDTO.perfis`.

`ACC_GESTOR` e `ACC_ADMIN` não são aceitos nesses métodos, mesmo em ambiente DES. O perfil não matriz recebe HTTP 403 com a mensagem definida no recurso.

Não há autorização por linha, convênio ou tipo de arquivo; o perfil é global para consulta e download.

### BR-11 — Datas de processamento

O gerador usa `LocalDateTime.now()` como data atual. Essa data é atribuída como:

- `dataHoraMovimento`;
- `dataHoraGeracao`;
- data/hora inicial da evolução de situação.

A consulta recebe uma data e considera o intervalo `[00:00:00, dia seguinte 00:00:00)` de `dataHoraGeracao`. Não consulta `dataHoraMovimento`, `dataHoraRetorno` de remessas ou data contida no nome do arquivo.

O gerador consolidado pesquisa remessas convencionais cujo estado é `RETORNADO` e tipo CNAB-750. A janela analítica usa a última execução por convênio ou a data de retorno da remessa até o fim do dia em que o consolidado é executado.

Não foi comprovada nenhuma política institucional de fuso horário além do uso de `LocalDateTime.now()` no servidor.

### BR-12 — Situação

Sim, `situacao` é devolvida pelo consolidado.

- Tipo Java no DTO: `String`.
- Origem: nome da `TipoSituacaoArquivoConsolidado` vinculada à evolução mais recente.
- Atualização inicial: na persistência, o consolidador busca `TipoSituacaoArquivoConsolidado` com nome `RETORNADO` e cria uma evolução com a data atual.

Valores possíveis no fluxo consolidado:

- o único valor criado expressamente por este código é `RETORNADO`;
- podem existir valores históricos ou de integração diferentes, pois o campo é uma entidade de situação e a consulta não restringe o nome a um enum consolidado específico.

Não há enum consolidado com lista fechada implementada nesta camada. Os valores negociáveis `CRIADA`, `REJEITADA`, `APROVADA`, `CANCELADA`, `EXPIRADA` e `ATIVA` pertencem a `EnumStatusAtualizacaoConsolidado` das ocorrências de cobrança recorrente/recorrência e não são, por si só, situação da entidade consolidado.

Não foi identificado, neste commit, endpoint ou método posterior que atualize a situação de um consolidado depois da criação. Portanto, a atualização efetiva mais recente no fluxo normal é a própria criação como `RETORNADO`.

### BR-13 — Download dos dois formatos

Os dois formatos usam o mesmo endpoint por ID:

`GET /consulta/consolidado/{id}/download`

No mesmo método são usados `id`, validação Matriz, busca da entidade e reconstrução. Porém, há diferença de implementação:

- CNAB-750: reconstrução implementada e linha validada como 750 caracteres;
- CNAB-150: layout e arquivo físico são suportados em partes gerais do projeto, mas a reconstrução consolidada exige CNAB-750 e rejeita CNAB-150.

Portanto, a confirmação real do responsável deve ser registrada como validação funcional em DES, mas não como confirmação independente da implementação do commit investigado.

## 3. Complementação — Sequencial

`sequencial` é um campo `Integer` do DTO:

- Origem: `ConsolidadoPixAutomatico.sequencialRetorno`;
- Persistência: gerado por `ControleService.geradorSequencialConsolidado`;
- Significado: sequencial do arquivo de retorno consolidado por execução/convênio;
- Tipo: inteiro;
- Nulabilidade: pode ser nulo em dados legados ou inconsistentes.
- Validação: o gerador rejeita sequencial negativo; sequencial não é validado como positivo no restante da consulta.
- Formação: no nome do arquivo é representado com sete dígitos.

O campo não é usado na interface homologada. Permanece no contrato backend por compatibilidade e entendimento técnico.

## 4. Regras de negócio verificadas

### Objetivo e processo

O consolidado agrega itens COBR/REC bem-sucedidos de remessas CNAB-750 retornadas e transforma suas atualizações analíticas em linhas CNAB consolidadas.

### Ocorrências

São consideradas:

- remessas com `situacao = RETORNADO`;
- itens do tipo COBR ou REC;
- itens com situação do item `SUCESSO`;
- dados que possuem retorno analítico não vazio;
- atualizações diferentes de `CRIADA`.

Itens sem consulta analítica, sem cobrança/recorrência correspondente ou sem atualização posterior são removidos do conjunto consolidado.

### Atualizações

Para recorrência e cobrança recorrente, o código procura a atualização mais recente diferente de `CRIADA` e associa o status final correspondente às linhas geradas.

Os códigos do enum são:

| Status | Código REC | Código COBR |
|---|---:|---:|
| CRIADA | 11 | 27 |
| REJEITADA | 12 | 28 |
| APROVADA | 18 | vazio |
| CANCELADA | 21 | 31 |
| EXPIRADA | 26 | 33 |
| ATIVA | vazio | 29 |

Esses códigos são de registro CNAB/ocorrência analítica, não situação do consolidado retornada no endpoint.

### Situação final

A situação final de uma ocorrência é determinada pela última atualização analítica diferente de `CRIADA`, comparada por data. A implementação não cria uma situação consolidada separada além de `RETORNADO`.

### Incluídos sem alteração

Itens com apenas atualização `CRIADA` são excluídos pelo filtro consolidado. A criação inicial não gera inclusão posterior no consolidado.

### Geração sem movimentação

O gerador cria um mapa vazio quando não há convênios elegíveis ou itens. `GeradorArquivoConsolidado` não grava consolidados para mapa vazio. Não foi localizada geração de arquivo vazio ou header/rodapé como consolidado sem movimentação.

### Convênios

Os convênios elegíveis são obtidos das remessas com convênio não nulo. A geração exige VAN configurada e impede nova execução no mesmo dia ou em data futura por parâmetro por convênio.

### Arquivos

O fluxo consolidado atual grava em retorno CNAB-750, gera arquivo por convênio e gera arquivos auxiliares de controle, script e resultado. O nome segue o padrão definido em `application.properties`.

### Sequencial

O sequencial começa em `0` ou no último registrado e é incrementado até encontrar um nome de arquivo que não exista no disco, considerando também os registros anteriores. Não há limite máximo comprovado além da capacidade de representação e do nome.

### Histórico e disponibilidade

A consulta não tem limite de período explícito. Ela consulta pelo intervalo da data informada. Não foi comprovada retenção, purga ou prazo histórico.

### Falhas

Falha em um convênio é registrada em log e não interrompe o processamento dos demais convênios. Erros de persistência podem impedir o registro do consolidado. Arquivos/IDs inexistentes têm retorno 404 no download; dados inconsistentes podem gerar erro interno/Siacc.

### Retorno consolidado versus convencional

O retorno convencional está associado à remessa e possui situação/evolução da remessa. O retorno consolidado é uma agregação por convênio e data de geração, contendo itens, valor total, nome, tipo e situação de consolidado.

## 5. Matriz de rastreabilidade

| Requisito/questão | Evidência | Estado |
|---|---|---|
| Consulta por data | `RemessaResource.consultaConsolidadosPorData` | Implementado |
| Restrição Matriz | `usuarioMatriz()` | Implementado |
| Lista paginada no backend | Não implementado; backend retorna lista e frontend pagina | Responsabilidade frontend |
| Tipo de Remessa por `tipoArquivo` | `ConsolidadoConsultaDTO.tipoArquivo` | Implementado |
| Situação por `situacao` | evolução mais recente | Implementado |
| Hora da situação | `LocalTime` | Implementado |
| Download por ID | `/consulta/consolidado/{id}/download` | Implementado |
| Download CNAB-750 | reconstrução 750 de banco | Implementado |
| Download CNAB-150 | suporte geral, mas não no reconstrutor consolidado | Contraditório |
| Card não integrado | Não restaurado por decisão funcional vigente | Preservado |
| Sequencial não exibido | Campo permanece no contrato, não usado pela tabela homologada | Preservado |
| Datas independentes das abas | Responsabilidade frontend; backend recebe uma data por chamada | Exigência vigente |

## 6. Correções e complementações necessárias

Corrigir ou complementar a descrição frontend nos seguintes pontos:

1. `dataHoraProcessamento` deve ser descrito como data/hora ISO local do campo `dataHoraGeracao`, não como hora isolada.
2. `dataHoraSituacao` deve ser descrita como hora ISO local; a data não é devolvida pelo DTO.
3. Os campos são opcionais em dados inconsistentes/legados. A interface deve tratar nulos.
4. `tipoArquivo` deve declarar `CNAB-750` e `CNAB-150` como valores consultáveis.
5. O download é binário textual reconstruído pelo backend para CNAB-750; não deve afirmar que o frontend gera o conteúdo.
6. `Content-Disposition` é `attachment; filename="<nome>"`.
7. O backend não confirma download consolidado CNAB-150 neste commit, apesar da confirmação real em DES.
8. `sequencial` deve ser documentado somente como dado de integração, não como coluna frontend.

## 7. Textos propostos

### Descrição funcional

A funcionalidade permite ao usuário autorizado consultar na aba Consolidados os registros de retorno consolidado produzidos pelo Batch Remessa e solicitar o download pelo identificador do registro.

A consulta é realizada pela data selecionada na aba Consolidados. O backend utiliza a data de geração do consolidado e retorna registros ordenados pela geração mais recente.

A lista apresenta Tipo de Remessa, Arquivo, Convênio, Situação e Hora da Situação. `tipoArquivo` identifica o formato CNAB, `situacao` é obtida da evolução mais recente e `dataHoraSituacao` apresenta apenas a hora.

O download inicia a transferência por meio do identificador do consolidado e utiliza o nome recebido em `Content-Disposition`. O backend fornece o conteúdo binário do arquivo conforme o registro disponível.

Somente o perfil Matriz pode consultar e baixar consolidados.

### Cenários — consulta

**DADO** que o usuário autenticado possui o perfil `ACC_MATRIZ`.

**QUANDO** informa uma data válida no formato `yyyy-MM-dd` na aba Consolidados.

**ENTÃO** o backend consulta consolidados pela data de geração e apresenta a tabela paginada com os dados disponíveis.

**DADO** que não existe consolidado na data informada.

**QUANDO** a consulta é executada.

**ENTÃO** o backend responde HTTP 200 com uma lista vazia.

**DADO** que a data informada está vazia ou em formato diferente de `yyyy-MM-dd`.

**QUANDO** a consulta é executada.

**ENTÃO** o backend responde HTTP 400.

### Cenários — autorização

**DADO** que o usuário não possui `ACC_MATRIZ`.

**QUANDO** consulta ou solicita download.

**ENTÃO** o backend responde HTTP 403 e não disponibiliza dados protegidos.

### Cenários — download

**DADO** que existe um consolidado autorizado e disponível.

**QUANDO** o usuário solicita o download pelo `id`.

**ENTÃO** o backend responde HTTP 200 com conteúdo binário e `Content-Disposition` no formato `attachment; filename="<nomeArquivo>"`.

**DADO** que o `id` não corresponde a um consolidado.

**QUANDO** o download é solicitado.

**ENTÃO** o backend responde HTTP 404.

**DADO** que o registro não possui dados suficientes ou o tipo/formato não é suportado pelo reconstrutor.

**QUANDO** o download é solicitado.

**ENTÃO** o backend informa erro funcional/técnico e não inicia transferência.

## 8. Dados de entrada e saída

Os dados desta revisão são os descritos no documento [backend-contract-consolidated.md](/c:/desenvolvimento/ssh/SIACC-pixautomatico-frontend/docs/work-items/STRY00144093/backend-contract-consolidated.md).

## 9. Referências

- Especificação frontend: [STRY00144093_Descricao_Funcional_v1.0_revisado_frontend.md](/c:/desenvolvimento/ssh/SIACC-pixautomatico-frontend/docs/work-items/STRY00144093/STRY00144093_Descricao_Funcional_v1.0_revisado_frontend.md).
- Solicitação backend: [backend-requirements-validation-request.md](/c:/desenvolvimento/ssh/SIACC-pixautomatico-frontend/docs/work-items/STRY00144093/backend-requirements-validation-request.md).
- Reconciliação: [closure-reconciliation-report.md](/c:/desenvolvimento/ssh/SIACC-pixautomatico-frontend/docs/work-items/STRY00144093/closure-reconciliation-report.md).
- Código: [RemessaResource.java](/c:/desenvolvimento/ssh/backend/SIACC-pixautomatico-batch-remessa/src/main/java/br/gov/caixa/siacc/pix/resource/RemessaResource.java).
- DTO: [ConsolidadoConsultaDTO.java](/c:/desenvolvimento/ssh/backend/SIACC-pixautomatico-batch-remessa/src/main/java/br/gov/caixa/siacc/pix/dto/ConsolidadoConsultaDTO.java).
- Consulta/persistência: [RepositorioConsolidadoService.java](/c:/desenvolvimento/ssh/backend/SIACC-pixautomatico-batch-remessa/src/main/java/br/gov/caixa/siacc/pix/service/RepositorioConsolidadoService.java).
- Reconstrução: [ProcessarConteudoArquivoRetorno.java](/c:/desenvolvimento/ssh/backend/SIACC-pixautomatico-batch-remessa/src/main/java/br/gov/caixa/siacc/pix/service/ProcessarConteudoArquivoRetorno.java).
- Geração: [GeradorArquivoConsolidado.java](/c:/desenvolvimento/ssh/backend/SIACC-pixautomatico-batch-remessa/src/main/java/br/gov/caixa/siacc/pix/service/GeradorArquivoConsolidado.java).
- Arquivos: [ArquivoService.java](/c:/desenvolvimento/ssh/backend/SIACC-pixautomatico-batch-remessa/src/main/java/br/gov/caixa/siacc/pix/service/ArquivoService.java).
- Configuração: [application.properties](/c:/desenvolvimento/ssh/backend/SIACC-pixautomatico-batch-remessa/src/main/resources/application.properties).
