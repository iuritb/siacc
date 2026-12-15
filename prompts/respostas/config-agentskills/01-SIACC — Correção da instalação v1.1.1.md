Relatório final: correção v1.1.1
As correções foram aplicadas. As aprovações da HU e o código Angular em src/ ficaram intactos, e não houve commit.

1. Arquivos modificados
Skills (5): user-story-analysis, feature-investigation, feature-design, feature-implementation e acceptance-validation.
Skills (2): api-integration e mock-first-development.
Agents (4): requirements-analyst, feature-architect, feature-developer e feature-reviewer.
Instructions (3): mock-first-development, backend-integration e feature-development.
Instruções gerais: .github/copilot-instructions.md.
Documentação: docs/context/upgrade-v1.1.md e docs/work-items/STRY00144093/approvals.md.
2. Correções por arquivo
5 skills de etapa: removi disable-model-invocation: true. Nome, descrição, regras de gate e o restante do conteúdo ficaram intactos.
Os 4 agents: acrescentei um parágrafo "Limites das ferramentas". Ele diz que a disponibilidade de uma ferramenta não autoriza usá-la fora do escopo aprovado, e proíbe registrar ou presumir aprovação.
upgrade-v1.1.md: substituí a frase desatualizada. Agora ele diz que A1 v0.3 já está em approvals.md (19/11/2026) e que A1 v0.4 está pendente. Também acrescentei uma nota sobre a v1.1.1.
approvals.md: incluí a linha "A6 — Validação da integração real com o backend", com estado PENDENTE. Ela exige A5 aprovada e autorização própria. Mantive o formato CRLF do arquivo e as linhas anteriores.
3. Ferramentas por agent
Usei os aliases padrão do VS Code (read, search, edit, execute). Não consegui confirmar a lista de identificadores na documentação do VS Code, então não verifiquei se o VS Code os aceita nesta instalação.

Agent	Ferramentas
requirements-analyst	read, search, edit
feature-architect	read, search, edit
feature-reviewer	read, search, execute, edit
feature-developer	Sem tools declarado, preservando a configuração anterior (ferramentas padrão)
Nos três agents que têm edit, a restrição a docs/work-items/ está só no texto do agent, não em configuração.

4. Skills ajustadas
Cinco skills de etapa: sem disable-model-invocation.
api-integration e mock-first-development: receberam o parágrafo "Estratégia vigente".
5. Conflitos resolvidos
Acrescentei o parágrafo "Estratégia vigente (v1.1.1)" em copilot-instructions.md, nas 3 instructions e nas 2 skills (api-integration e mock-first-development). Ele diz que:

A estratégia vigente é a da última revisão de escopo explicitamente aprovada em approvals.md.
Uma proposta não aprovada não altera a estratégia.
Mock-First vale quando o escopo aprovado não prevê HTTP, e Contract-First quando prevê integração baseada em contratos.
Mocks podem existir nas duas estratégias, mas em Contract-First não substituem o HTTP.
Mocks não podem ser habilitados em produção nem servir de fallback silencioso.
Não alterei backend-contract-analysis, pois não tem conflito. Também não alterei o parágrafo contract-first já presente em agents, skills e instructions. Ele continua condicionado a "escopo contract-first autorizado".

6. Estado das aprovações
A1 v0.3: aprovada em 19/11/2026, sem alteração.
A1 v0.4: pendente. Ela existe só como documento (requirements-analysis-v0.4.md e scope-contract-first.md), sem linha em approvals.md. Não criei essa linha, para não registrar nada que não foi aprovado.
A2, A3, A4, A5: pendentes.
A6: pendente (linha nova).
Estratégia vigente da HU: Mock-First, porque o escopo contract-first não foi aprovado.
7. Limitações
Git não rastreia os arquivos alterados. .github/ e docs/ estão no .gitignore (linhas 48 e 49), então git diff não mostra nada deles. git status em src/, package.json e package-lock.json está limpo. Fiz a verificação relendo os arquivos e checando o frontmatter.
A descrição dos agents ainda diz "sem editar código". Isso continua verdadeiro, pois eles só editam documentos.
O feature-developer herda todas as ferramentas, incluindo edit e execute, e os limites dele estão só no texto.
A restrição de edit a docs/work-items/ não é imposta pelo VS Code em nenhum dos agents.
O feature-development.instructions.md ainda cita "cinco gates". O A6 está descrito na extensão v1.1 de feature-development-workflow.md, que não alterei.
8. Resumo do git diff
Não há diff em src/ nem nos manifestos. As alterações em .github/ e docs/ estão ignoradas pelo Git, então não há diff para mostrar.

9. Recarregar o VS Code
Execute "Developer: Reload Window" e depois confirme:

Que as 9 skills aparecem como reconhecidas.
Que os agents (e as variantes vscode-agent-*) refletem as novas tools sem erro de validação.
Que instructions e skills estão recarregadas.
Aguardo sua autorização.
