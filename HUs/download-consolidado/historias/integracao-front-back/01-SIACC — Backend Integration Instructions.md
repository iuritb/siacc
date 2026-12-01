# SIACC — Backend Integration Instructions

## Fonte dos contratos

Os contratos de integração devem ser fundamentados no código-fonte do backend, documentação oficial da API e testes existentes.

Não inventar endpoints, parâmetros, DTOs, enums ou regras de negócio.

Registrar divergências entre as fontes e solicitar esclarecimento quando necessário.

## Arquitetura

Preservar a arquitetura de features do SIACC.

Encapsular a comunicação HTTP em serviços, queries ou gateways, conforme os padrões existentes.

Componentes de apresentação não devem realizar chamadas HTTP diretamente.

Utilizar modelos de transporte compatíveis com a API e modelos internos quando houver necessidade de transformação.

## Integração HTTP

Reutilizar os mecanismos existentes de configuração de URL, autenticação, interceptação e tratamento de erros.

Não utilizar URLs de ambiente fixas nos componentes.

Respeitar os métodos HTTP, parâmetros, headers e formatos definidos pelo backend.

## Backend indisponível

A indisponibilidade temporária do backend não impede a implementação dos serviços HTTP quando seus contratos estiverem suficientemente definidos.

Utilizar fixtures compatíveis com os contratos reais para testes e simulação temporária.

Manter a simulação isolada da lógica de apresentação e de negócio.

Não utilizar fallback silencioso para mocks quando uma chamada real falhar.

Não habilitar simulações em produção.

## Download

Implementar o download conforme o contrato efetivamente identificado no backend.

Preservar o nome, o formato e o conteúdo do arquivo retornado.

Não gerar arquivos CNAB fictícios como substitutos de arquivos reais.

## Testes

Validar métodos HTTP, URLs, parâmetros, respostas, erros e transformações utilizando os recursos de teste existentes no projeto.

Diferenciar testes unitários com respostas simuladas de testes de integração com o backend real.

## Aprovação

Manter o workflow de aprovação por etapas e incrementos.

Não considerar a integração validada enquanto não houver comunicação comprovada com uma instância real do backend.