# Investigação do backend — STRY00144093

Atue como um arquiteto de software responsável por investigar os contratos do backend para integração com uma aplicação Angular 16.

## Contexto

A funcionalidade frontend corresponde à HU STRY00144093 — Tela de consulta e Download de arquivo consolidado CNAB no HUB.

O backend foi desenvolvido, porém ainda não está disponível no ambiente de desenvolvimento e não pode ser executado localmente neste momento.

Precisamos analisar estaticamente o código-fonte para implementar o frontend utilizando os contratos reais da API.

## Funcionalidades procuradas

- Consulta de consolidados por data.
- Listagem de consolidados.
- Consulta ou apresentação dos detalhes de um consolidado.
- Disponibilização de arquivos CNAB 750 e CNAB 150.
- Download de arquivos consolidados.
- Controle de acesso relacionado ao usuário Matriz.

## Investigação

Identifique todos os arquivos relacionados a essas funcionalidades, incluindo:

- Controllers ou Resources.
- Services e Use Cases.
- DTOs de entrada e saída.
- Enums.
- Mappers.
- Repositories, quando necessários para compreender o comportamento.
- Tratamento de exceções.
- Configurações de segurança.
- Documentação Swagger/OpenAPI.
- Testes unitários e de integração.

## Para cada endpoint encontrado, documente

- Caminho completo e método HTTP.
- Parâmetros de path e query.
- Headers exigidos.
- Corpo da requisição, quando aplicável.
- Estrutura completa da resposta.
- Tipos dos campos.
- Campos opcionais e obrigatórios.
- Formato de datas e horas.
- Possíveis valores de enums.
- Paginação, quando aplicável.
- Status HTTP.
- Estrutura das respostas de erro.
- Requisitos de autenticação e autorização.

Para endpoints de download, identifique também o formato da resposta, Content-Type, Content-Disposition e como o nome do arquivo é determinado.

## Entrega

Apresente:

1. Resumo da arquitetura do backend.
2. Lista dos arquivos relevantes com seus caminhos completos.
3. Catálogo dos endpoints encontrados.
4. Contratos de entrada e saída.
5. Exemplos de JSON fundamentados no código e nos testes existentes.
6. Fluxo de consulta e download.
7. Regras de negócio relevantes ao frontend.
8. Divergências ou informações que não puderam ser confirmadas.
9. Lista dos arquivos que devem ser compartilhados com o responsável pela arquitetura frontend.

Informe a branch e o commit analisados, caso estejam disponíveis.

Diferencie contratos comprovados pelo código de exemplos inferidos.

Não altere nenhum arquivo, não execute refatorações e não tente iniciar o backend.

Não invente endpoints ou contratos ausentes.
