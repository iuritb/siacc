# 42 — Investigação funcional, contratual e documental do Batch Remessa — STRY00144093

## 1. Contexto

A HU STRY00144093 — Consulta e download de arquivos de retorno consolidado CNAB no HUB SIACC — teve seu desenvolvimento frontend concluído, integração real validada pelo responsável e entrega aprovada pela equipe de negócio.

As atividades 41 e 41.1 foram concluídas no frontend, consolidando o encerramento autorizado do desenvolvimento e as decisões negociais finais.

O objetivo desta atividade é investigar o backend Batch Remessa e produzir informações técnicas e negociais necessárias à elaboração definitiva da Descrição Funcional institucional.

Esta atividade possui natureza exclusivamente investigativa e documental.

## 2. Comportamento funcional aprovado

Considere como vigente:

- Acesso à aba Consolidados no Relatório de Remessas, restrito ao perfil Matriz.
- Consulta por data.
- Datas independentes entre as abas Remessas e Consolidados.
- Apresentação dos registros em tabela paginada.
- Colunas Tipo de Remessa, Arquivo, Convênio, Situação e Hora da Situação.
- Tipo de Remessa proveniente de `tipoArquivo`.
- Situação proveniente de `situacao`.
- Download dos arquivos CNAB-750 e CNAB-150 pelo registro correspondente.

As seguintes decisões negociais foram expressamente aprovadas:

- O Card Retorno Consolidado não integra a interface.
- A coluna Sequencial foi substituída pela coluna Situação.
- A rolagem automática até o card não é mais exigida.

Não proponha restaurar esses comportamentos.

A ausência de um campo na interface não implica sua remoção do contrato backend.

## 3. Documentos de referência

Leia, quando disponíveis:

- `STRY00144093_Descricao_Funcional_v1.0.docx`;
- `STRY00144093_Descricao_Funcional_v1.0_revisado_frontend.md`;
- `backend-requirements-validation-request.md`;
- `closure-reconciliation-report.md`;
- Documentações existentes sobre retorno consolidado;
- Agents, skills e instructions aplicáveis ao projeto backend.

## 4. Investigação da implementação

Identifique os recursos REST, DTOs, entidades, enums, repositórios, serviços, configurações e testes efetivamente relacionados à funcionalidade.

Investigue especialmente, quando presentes:

- `RemessaResource.java`;
- `GeradorRemessaResource.java`;
- `ConsolidadoConsultaDTO.java`;
- `RepositorioConsolidadoService.java`;
- `ArquivoService.java`;
- `GeradorRelatorioRemessaConsolidadoService.java`;
- `GeradorArquivoConsolidado.java`;
- `GravadorRetornoConsolidado.java`;
- `ProcessarConteudoArquivoRetorno.java`;
- `DatasProcessamentoConsolidado.java`;
- `TipoArquivoRemessa.java`;
- Enums de situação;
- Respectivos testes.

Localize as implementações reais mesmo que os nomes ou caminhos sejam diferentes.

Identifique a branch e o commit investigados.

Não altere a branch atual.

## 5. Respostas às questões encaminhadas pelo frontend

Responda individualmente às questões registradas no documento atualizado após a atividade 41.1:

### BR-01 — Data e hora de processamento

Qual é o formato efetivo de `dataHoraProcessamento`?

### BR-02 — Data e hora da situação

`dataHoraSituacao` contém apenas hora ou também data? Quais são os formatos e condições de nulabilidade?

### BR-03 — Nulabilidade

Qual é a nulabilidade e obrigatoriedade dos campos retornados pela consulta?

### BR-04 — Tipo de arquivo

O campo `tipoArquivo` identifica CNAB-750 e CNAB-150 de maneira inequívoca? Quais são os valores efetivamente possíveis?

### BR-05 — Suporte ao CNAB-150

Como ocorre a geração, reconstrução e disponibilização de arquivos CNAB-150?

Diferencie suporte implementado de disponibilidade comprovada em ambiente real.

### BR-06 — Resposta de download

Qual é o conteúdo binário retornado pelo endpoint de download? Como é utilizado o header `Content-Disposition`?

### BR-07 — Nome do arquivo

Quais são as regras de formação, recuperação e validação dos nomes dos arquivos CNAB-750 e CNAB-150?

### BR-08 — Tratamento de erros

Quais são as respostas, mensagens e condições associadas aos status HTTP de erro na consulta e no download?

### BR-09 — Autenticação e CORS

Quais são as exigências de autenticação, origem, credenciais e CORS?

### BR-10 — Perfil de acesso

Quais são as regras de autorização associadas ao perfil `ACC_MATRIZ`?

### BR-11 — Datas de processamento

Qual é a relação entre data de movimento, processamento, geração e disponibilização? Qual data é efetivamente utilizada na consulta?

### BR-12 — Situação

O campo `situacao` é retornado por consolidado? Qual é sua origem, seu tipo, seus valores possíveis e o significado negocial de cada situação?

Identifique quando e como as situações são atualizadas.

### BR-13 — Download dos dois formatos

CNAB-750 e CNAB-150 são disponibilizados pelo mesmo endpoint de download por identificador? Existem diferenças no conteúdo, tratamento e nome do arquivo?

### Complementação contratual — Sequencial

Documente também a origem, significado, tipo e nulabilidade de `sequencial`, exclusivamente para entendimento do contrato backend.

Esse campo não é mais apresentado na interface homologada.

## 6. Regras de negócio do consolidado

Investigue:

1. Objetivo negocial do retorno consolidado.
2. Periodicidade e condições de geração.
3. Identificação das ocorrências incluídas no movimento.
4. Tratamento de autorizações, cobranças e agendamentos.
5. Tratamento de registros incluídos, alterados, aceitos, rejeitados, cancelados ou concluídos.
6. Determinação da situação final das ocorrências.
7. Tratamento de registros incluídos sem alterações posteriores.
8. Geração ou ausência de arquivos em dias sem movimentação.
9. Agrupamento por convênio.
10. Formação e nomenclatura dos arquivos.
11. Critérios de sequencial.
12. Diferenças entre CNAB-750 e CNAB-150.
13. Situações possíveis do consolidado.
14. Condições de consulta e disponibilidade para download.
15. Restrições de consultas históricas, quando existentes.
16. Tratamento de falhas e arquivos inexistentes.
17. Diferenças entre os retornos consolidados e os retornos convencionais de remessas.

Identifique quais regras estão efetivamente implementadas e quais possuem documentação negocial formal.

Não invente regras, valores, restrições, periodicidades ou prazos de retenção que não possam ser comprovados.

## 7. Consolidação dos contratos HTTP

Identifique os endpoints efetivamente utilizados pelo frontend para consulta e download.

Para cada endpoint, documente:

- Método HTTP;
- Caminho;
- Parâmetros;
- Tipos;
- Formatos;
- Obrigatoriedade;
- Nulabilidade;
- Valores possíveis;
- Autorização;
- Respostas HTTP;
- Mensagens;
- Content-Type;
- Content-Disposition;
- Restrições.

Crie um dicionário de dados contendo:

- `id`;
- `nomeArquivo`;
- `tipoArquivo`;
- `situacao`;
- `dataHoraProcessamento`;
- `dataHoraSituacao`;
- `convenio`;
- `sequencial`.

Para cada campo, informe origem, tipo, tamanho quando comprovado, obrigatoriedade, nulabilidade, valores possíveis, significado negocial e relevância para o frontend.

Diferencie campos exibidos na interface de campos utilizados exclusivamente no contrato de integração.

## 8. Classificação das evidências

Para cada conclusão, registre as evidências disponíveis:

- Código-fonte;
- Testes existentes;
- Documentação negocial;
- Configurações;
- Evidência de execução real, quando disponível;
- Informação confirmada pelo responsável;
- Limitação de verificação.

O responsável pelo frontend confirma que realizou a consulta em sessão autenticada, recebeu HTTP 200 e JSON com registros e executou com sucesso o download de CNAB-750 e CNAB-150.

Os artefatos dessas requisições não estão disponíveis para auditoria independente.

Não declare que o agente reproduziu ou verificou diretamente essas execuções.

Não considere a ausência desses artefatos como impedimento automático para realizar a investigação e documentação dos contratos.

## 9. Complementação da Descrição Funcional

Compare as descobertas com a especificação funcional do frontend.

Identifique:

- Requisitos corretos;
- Requisitos incompletos;
- Informações incorretas;
- Regras de negócio ausentes;
- Dependências externas;
- Restrições contratuais;
- Situações possíveis;
- Tratamentos de erros;
- Dados de entrada e saída que precisam ser complementados.

Proponha textos em linguagem funcional e negocial, seguindo a estrutura institucional:

1. Descrição Funcional.
2. Cenários de Negócio, no padrão DADO, QUANDO e ENTÃO.
3. Dados de Entrada e Saída.
4. Referências.

Não invente identificadores institucionais RN, RA ou MN.

Não transforme automaticamente regras internas do processamento backend em novos requisitos de interface.

Preserve todas as decisões negociais homologadas.

## 10. Entregáveis

Produza os seguintes documentos:

### `backend-functional-requirements-review.md`

Contendo:

- Resumo executivo;
- Respostas BR-01 a BR-13;
- Complementação sobre Sequencial;
- Regras de negócio verificadas;
- Matriz de rastreabilidade;
- Correções e complementações necessárias;
- Textos propostos para o documento institucional;
- Referências ao código e testes.

### `backend-contract-consolidated.md`

Contendo:

- Identificação da versão investigada;
- Contratos HTTP completos;
- Dicionário de dados;
- Regras de autorização;
- Situações e seus significados;
- Formatos temporais;
- Nulabilidades;
- Mensagens e erros;
- Regras de disponibilização e download;
- Evidências e limitações.

Não sobrescreva o documento Word original.

## 11. Restrições

Não altere código-fonte, testes, entidades, configurações, contratos, endpoints, agents ou skills.

Não execute operações de escrita no banco de dados.

Não acione processamento batch, geração de arquivos ou operações que modifiquem estados de negócio.

Não execute commit, push, merge ou publicação.

Não exponha tokens, credenciais, dados bancários ou conteúdos reais de arquivos CNAB.

## 12. Parecer final

Apresente o resultado da investigação, destacando as informações relevantes para a consolidação definitiva da Descrição Funcional da STRY00144093.

Informe expressamente as limitações encontradas e confirme que nenhuma alteração funcional foi realizada no projeto.