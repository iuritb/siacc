# SIACC — Correção da instalação v1.1.1

Autorizo exclusivamente a correção dos problemas identificados no relatório de verificação da instalação do SIACC Copilot Development Kit v1.1.

Esta atividade é uma manutenção do kit de desenvolvimento e não representa o início de uma etapa da HU STRY00144093.

## 1. Correção das skills

Inspecione os seguintes arquivos:

- `.github/skills/user-story-analysis/SKILL.md`
- `.github/skills/feature-investigation/SKILL.md`
- `.github/skills/feature-design/SKILL.md`
- `.github/skills/feature-implementation/SKILL.md`
- `.github/skills/acceptance-validation/SKILL.md`

Remova a propriedade `disable-model-invocation: true` do frontmatter dessas cinco skills.

Preserve os nomes, descrições, demais propriedades e conteúdo das skills.

Não remova as regras de aprovação das etapas.

## 2. Correção dos agents

Inspecione os quatro agents personalizados em `.github/agents/`.

Identifique os nomes de ferramentas efetivamente suportados pela instalação atual do VS Code e do GitHub Copilot. Não invente identificadores de ferramentas.

Ajuste as capacidades conforme as responsabilidades abaixo.

### requirements-analyst

- Leitura e pesquisa.
- Edição de documentos expressamente autorizados em `docs/work-items/`.
- Proibição de alteração de código-fonte.
- Proibição de aprovação automática.

### feature-architect

- Leitura e pesquisa.
- Edição de documentos expressamente autorizados em `docs/work-items/`.
- Proibição de implementação ou alteração de código-fonte.
- Proibição de aprovação automática.

### feature-developer

- Preserve as capacidades existentes.
- Alterações de código limitadas aos incrementos expressamente autorizados.
- Execução de testes e verificações técnicas.
- Proibição de avançar automaticamente entre incrementos.

### feature-reviewer

- Leitura e pesquisa.
- Execução de testes, builds e verificações de cobertura previamente autorizados.
- Edição de documentos de validação expressamente autorizados em `docs/work-items/`.
- Proibição de corrigir automaticamente o código-fonte.
- Proibição de aprovação automática.

Para todos os agents, deixe explícito que a disponibilidade de uma ferramenta não representa autorização para utilizá-la fora do escopo aprovado.

Caso não seja possível confirmar os identificadores corretos das ferramentas, não introduza configurações especulativas. Registre a limitação no relatório.

## 3. Compatibilidade entre Mock-First e Contract-First

Leia integralmente:

- `.github/instructions/mock-first-development.instructions.md`
- `.github/instructions/backend-integration.instructions.md`
- `.github/instructions/feature-development.instructions.md`
- `.github/skills/mock-first-development/SKILL.md`
- `.github/skills/api-integration/SKILL.md`
- `.github/skills/backend-contract-analysis/SKILL.md`
- `.github/copilot-instructions.md`

Verifique e corrija eventuais conflitos, considerando:

- Mock-First aplica-se às HUs cujo escopo aprovado não contempla integração HTTP.
- Contract-First aplica-se às HUs cujo escopo aprovado contempla integração baseada em contratos existentes.
- A estratégia vigente deve ser determinada pela última revisão de escopo explicitamente aprovada.
- A existência de uma proposta de escopo não representa sua aprovação.
- Mocks podem ser utilizados em ambas as estratégias, respeitando suas finalidades.
- Em Contract-First, mocks não substituem a implementação HTTP.
- Mocks não podem ser habilitados em produção nem utilizados como fallback silencioso.

Preserve todas as demais regras técnicas e arquiteturais existentes.

## 4. Atualização do histórico documental

Leia:

- `docs/context/upgrade-v1.1.md`
- `docs/work-items/STRY00144093/approvals.md`
- `docs/work-items/STRY00144093/START-v1.1.md`

Corrija a informação desatualizada em `upgrade-v1.1.md` sobre a persistência da aprovação A1 v0.3.

O relatório de verificação identificou que essa aprovação já está registrada em `approvals.md`, com data de 19/11/2026.

Confirme essa informação diretamente no arquivo antes de atualizar a documentação.

Não altere a data, o conteúdo ou o estado da aprovação existente.

## 5. Inclusão da etapa A6

Acrescente ao registro de aprovações da HU STRY00144093 a etapa:

A6 — Validação da integração real com o backend.

Estado: PENDENTE.

A aprovação de A5 não implica aprovação automática de A6.

Preserve todos os registros anteriores.

Mantenha A1 v0.4 pendente de aprovação.

Verifique a consistência dessa etapa com os documentos do workflow integrado.

## 6. Verificação das alterações

Após aplicar as correções:

- Releia todos os arquivos modificados.
- Verifique a validade do frontmatter YAML.
- Verifique a consistência entre agents, skills e instructions.
- Inspecione o git diff.
- Confirme que nenhuma alteração foi realizada no código-fonte Angular.
- Confirme que nenhuma aprovação foi concedida automaticamente.
- Confirme que A1 v0.4 continua pendente.

## 7. Relatório final

Apresente:

1. Arquivos modificados.
2. Correções realizadas por arquivo.
3. Ferramentas configuradas em cada agent.
4. Skills ajustadas.
5. Conflitos identificados e resolvidos.
6. Estado atual das aprovações.
7. Limitações ainda existentes.
8. Resumo do git diff.
9. Verificações que exigem recarregar o VS Code.

## Restrições

- Não altere arquivos em `src/`.
- Não altere os contratos do backend.
- Não altere os requisitos funcionais da HU.
- Não instale dependências.
- Não utilize SQL ou armazenamento alternativo para registrar aprovações.
- Não faça commit ou push.
- Não aprove A1 v0.4.
- Não inicie A2.
- Preserve alterações locais anteriores que não façam parte desta manutenção.

Ao finalizar, aguarde minha autorização.