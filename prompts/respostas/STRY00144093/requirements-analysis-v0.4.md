# Solicitação de validação backend — STRY00144093

## Objetivo

Confirmar os contratos efetivos necessários para encerrar a descrição funcional da
HU sem presumir respostas internas do backend.

## Evidência atual conhecida

- Evidência histórica: consulta sem autenticação alcançou o backend DES e respondeu HTTP 403.
- Evidência histórica: preflight OPTIONS para `http://localhost:4200` respondeu 200.
- Sessão autenticada não estava disponível ao agente nas execuções anteriores.
- **Confirmação negocial técnica do responsável:** integração real em DES foi validada
  com usuário autorizado, HTTP 200, JSON com registros e downloads CNAB-750/CNAB-150.
- Os artefatos sanitizados dessas execuções não foram anexados; o agente não verificou
  diretamente as respostas nem os downloads.

## Confirmações solicitadas

| ID | Pergunta | Motivo |
|---|---|---|
| BR-01 | Qual é o formato efetivo de `dataHoraProcessamento`? | Confirmar se é ISO, data/hora separada ou outro formato. |
| BR-02 | `dataHoraSituacao` contém apenas hora ou também data? | Confirmar a regra atual e os valores nulos. |
| BR-03 | Qual é a nulabilidade real dos campos `nomeArquivo`, `tipoArquivo`, `situacao`, `dataHoraProcessamento`, `dataHoraSituacao`, `convenio` e `sequencial`? | Confirmar validação e apresentação de indisponíveis. |
| BR-04 | `tipoArquivo` identifica CNAB-750/CNAB-150 de forma inequívoca? | Confirmar Tipo de Remessa sem mapeamento artificial. |
| BR-05 | Há registros efetivos CNAB-150 disponíveis em ambiente autorizado? | Validar CA01 para os dois formatos. |
| BR-06 | O download por ID retorna Blob binário e `Content-Disposition` válido? | Confirmar nome do arquivo e acionamento. |
| BR-07 | Qual é o nome do arquivo efetivamente utilizado para CNAB-750 e CNAB-150? | Confirmar fallback e segurança do nome. |
| BR-08 | Quais respostas são usadas para arquivo inexistente, 404, 400, 403 e 500? | Confirmar mensagens e estados frontend. |
| BR-09 | Existe requisito de origem/CORS ou credenciais adicionais além do contexto de autenticação do host? | Confirmar o transporte já alinhado ao fluxo de Remessas. |
| BR-10 | O perfil `ACC_MATRIZ` é suficiente no backend real? | Confirmar autorização ponta a ponta. |
| BR-11 | Qual é a relação entre data de movimento e data de processamento usada no filtro? | Confirmar a data efetivamente usada pela consulta. |
| BR-12 | O campo `situacao` é retornado por consolidado e qual é o tipo efetivo? | Confirmar a coluna Situação aprovada. |
| BR-13 | Os downloads CNAB-750 e CNAB-150 são disponibilizados pelo mesmo endpoint por ID, e o backend aplica `Content-Disposition`? | Validar os dois formatos confirmados pelo responsável e consolidar a resposta binária efetiva. |

## Observações de consolidação 41.1

- A coluna funcionalmente aprovada é **Situação**.
- Sequencial não precisa ser exibido na interface atual.
- O Card Retorno Consolidado não será apresentado.
- A integração autenticada e os downloads dos dois formatos foram confirmados pelo
  responsável, sem evidência anexada para auditoria independente.
- As questões permanecem necessárias para confirmação documental do contrato efetivo,
  serialização, nulabilidade, CORS, nomes de arquivo e respostas de erro.

## Divergências do frontend ainda não resolvidas

- Não há divergência vigente para o Card Retorno Consolidado: foi removido por decisão
  negocial aprovada.
- Não há divergência vigente para Sequencial: a substituição pela coluna Situação foi aprovada.
- Persistem como investigações contratuais: serialização real, nulabilidade, nomes de
  arquivo, `Content-Disposition`, CORS e respostas de erro.
