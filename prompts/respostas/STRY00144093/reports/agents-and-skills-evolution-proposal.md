# Solicitação de validação backend — STRY00144093

## Objetivo

Confirmar os contratos efetivos necessários para encerrar a descrição funcional da
HU sem presumir respostas internas do backend.

## Evidência atual conhecida

- Consulta sem autenticação alcançou o backend DES e respondeu HTTP 403.
- Preflight OPTIONS para `http://localhost:4200` respondeu 200.
- Sessão autenticada com `ACC_MATRIZ` não estava disponível ao agente.
- Nenhuma resposta autenticada 200 ou Blob real foi obtida.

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
| BR-12 | O campo `sequencial` é retornado por consolidado e qual é o tipo efetivo? | Confirmar a tabela atual e a divergência encontrada no frontend. |

## Divergências do frontend ainda não resolvidas

- A tabela atual não apresenta o campo `sequencial` corretamente.
- O card Retorno Consolidado não está ativo no template atual.
- O suporte real ao CNAB-150 não foi comprovado.
- A serialização real e os campos nulos não foram confirmados.

Estas divergências não são autorizadas a serem corrigidas apenas pela documentação.
