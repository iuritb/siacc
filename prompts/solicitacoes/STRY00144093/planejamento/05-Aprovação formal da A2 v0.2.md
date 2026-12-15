# STRY00144093 — Aprovação formal da A2 v0.2

Aprovo explicitamente a etapa A2 — Investigação Técnica Integrada — v0.2 da HU STRY00144093, com as ressalvas técnicas e dependências externas documentadas.

A estratégia Contract-First permanece aprovada e vigente.

Autorizo exclusivamente a consolidação documental e o registro desta aprovação.

## 1. Documentos de referência

Releia:

- docs/work-items/STRY00144093/technical-investigation.md
- docs/work-items/STRY00144093/approvals.md
- docs/work-items/STRY00144093/requirements-analysis-v0.4.md
- docs/work-items/STRY00144093/scope-contract-first.md
- docs/work-items/STRY00144093/backend-contract.md
- docs/work-items/STRY00144093/backend-divergences.md

Confirme que a investigação corresponde à versão v0.2 e que A1 v0.4 está formalmente aprovada.

## 2. Correções documentais finais

Antes de registrar a aprovação, realize exclusivamente as seguintes correções de consistência documental.

### CD-01 — Controle de acesso

Corrija o item 6 da seção 20 de technical-investigation.md.

A restrição ACC_MATRIZ não deve ser considerada exclusiva do card.

A funcionalidade completa deve considerar o perfil Matriz, incluindo consulta, acesso aos dados, seleção, detalhes e download.

A forma definitiva de controlar a visibilidade da aba Consolidados permanece reservada à A3.

Preserve o comportamento legado da aba Remessas.

### CD-02 — Cobertura

Corrija a seção 14 para estabelecer que a cobertura mínima de 80% por arquivo de código alterado é uma exigência de qualidade do projeto/Sonar, não um critério funcional específico da HU.

Mantenha a distinção entre essa exigência e os thresholds globais do Jest.

### CD-03 — Consistência documental

Harmonize exclusivamente as afirmações contraditórias remanescentes relacionadas a:

- Correspondência provável, mas não validada em runtime, de backendBatchRemessa.
- Controle de acesso da funcionalidade completa.
- Ausência de bloqueadores efetivos ao desenvolvimento Contract-First.
- Pendências de validação real versus impedimentos à implementação.

Não introduza novas decisões funcionais ou arquiteturais.

Registre CD-01 a CD-03 no histórico documental como correções de consolidação da versão v0.2, sem alterar o conteúdo substantivo aprovado.

## 3. Ressalvas preservadas

Registre que a aprovação da A2 não resolve:

- D01 a D06.
- Confirmação da URL efetiva dos endpoints.
- Serialização e nulabilidade reais.
- Precisão dos identificadores Long.
- Autenticação ponta a ponta.
- CORS.
- Exposição de Content-Disposition.
- Formato real das respostas de erro.
- Suporte efetivo ao CNAB-150.
- Origem Git do protótipo existente.

A origem Git e as alterações locais deverão ser verificadas antes de qualquer incremento que substitua o protótipo.

Caso essa verificação continue indisponível, solicite evidência ao responsável antes da substituição.

## 4. Registro da aprovação

Atualize exclusivamente:

- docs/work-items/STRY00144093/technical-investigation.md
- docs/work-items/STRY00144093/approvals.md

Em technical-investigation.md:

- Preserve a versão v0.2.
- Altere o estado para APROVADA.
- Registre a aprovação explícita e suas ressalvas.
- Preserve o histórico RT-01 a RT-06.
- Acrescente as correções documentais CD-01 a CD-03.

Em approvals.md:

- Registre A2 v0.2 como APROVADA.
- Registre a data efetiva da aprovação.
- Registre esta mensagem como evidência da aprovação explícita.
- Preserve integralmente o histórico da A1.
- Mantenha A3, A4, A5 e A6 pendentes.
- Não registre autorização de implementação.

A aprovação da A2 não representa aprovação arquitetural, autorização de implementação, validação real do backend ou aceitação integral da HU.

## 5. Verificação de persistência

Após atualizar os dois documentos:

1. Releia ambos integralmente.
2. Confirme versão e estado.
3. Confirme a persistência das correções documentais.
4. Confirme a preservação das divergências e ressalvas.
5. Confirme que A3 permanece pendente.
6. Informe os arquivos efetivamente alterados.

Caso não possua ferramenta de edição disponível, informe a limitação e não declare que a aprovação foi persistida.

## 6. Restrições

- Não altere código-fonte.
- Não altere configurações.
- Não altere o protótipo.
- Não altere documentos aprovados da A1.
- Não altere agents, instructions ou skills.
- Não instale dependências.
- Não execute testes, builds ou cobertura.
- Não realize chamadas HTTP reais.
- Não faça commit ou push.
- Não descarte alterações locais.
- Não inicie A3.
- Não implemente a funcionalidade.

Ao finalizar, apresente a confirmação documental da aprovação da A2 v0.2 e aguarde autorização explícita para iniciar A3.