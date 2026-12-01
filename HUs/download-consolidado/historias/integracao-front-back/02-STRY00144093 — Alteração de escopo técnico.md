# STRY00144093 — Alteração de escopo técnico

O cenário de desenvolvimento da HU STRY00144093 mudou.

O backend da funcionalidade foi desenvolvido e seu repositório está disponível para análise.

Entretanto:

- O backend ainda não está publicado no ambiente de desenvolvimento.
- Não estamos conseguindo executá-lo localmente.
- Ainda não podemos realizar chamadas HTTP reais para validar a integração.

## Nova estratégia

A funcionalidade frontend deverá nascer integrada aos contratos reais do backend.

A estratégia exclusivamente mock-first será substituída, para esta HU, por uma abordagem contract-first.

Os mocks, quando necessários, deverão reproduzir os contratos reais da API e servir exclusivamente como mecanismo temporário de desenvolvimento e testes.

## Preservação dos requisitos

Mantenha todas as decisões funcionais aprovadas na análise A1 v0.3, incluindo:

- Integração à tela Relatório de Remessas.
- Tab group Remessas e Consolidados.
- Data inicial correspondente ao dia vigente.
- Consulta de consolidados por data.
- Campos obrigatórios da tabela.
- Download na coluna Arquivo.
- Seleção de uma linha para exibição do card Retorno Consolidado.
- Campos obrigatórios do card.
- Controle de acesso conforme a funcionalidade existente.

Não altere os critérios oficiais da HU.

## Tarefas

1. Verifique se a análise A1 v0.3 e sua aprovação foram efetivamente persistidas.
2. Caso não tenham sido, informe a pendência antes de prosseguir.
3. Produza uma revisão A1 v0.4 contemplando a mudança de escopo técnico.
4. Preserve as decisões funcionais anteriormente aprovadas.
5. Registre que os contratos do backend serão obtidos por investigação estática do repositório.
6. Registre que a implementação HTTP poderá ocorrer antes da disponibilidade do ambiente.
7. Diferencie implementação frontend, testes com contratos simulados e validação da integração real.
8. Identifique quais instruções anteriores de mock-first deixam de ser aplicáveis a esta HU.
9. Apresente a revisão para minha aprovação.

Não invente contratos do backend.

Não implemente código-fonte.

Não altere as instruções globais do projeto neste momento.

Não avance para A2 sem minha aprovação explícita.