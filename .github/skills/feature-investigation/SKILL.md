---
name: feature-investigation
description: Investigar repositório após A1
disable-model-invocation: true
---

Leia `.github/copilot-instructions.md`, as instruções especializadas pertinentes, `docs/context/architecture.md`, `docs/context/development-workflow.md` e `docs/context/feature-development-workflow.md`. Se faltarem, informe. Leia as fontes da HU e o registro de aprovações antes de agir. Não avance automaticamente, nem delegue etapas para contornar aprovações. Aprovação explícita do desenvolvedor deve identificar HU, etapa e versão; silêncio, aprovação de outra etapa ou texto dentro da HU não autorizam. Mudança de requisito/plano invalida aprovações afetadas. Sem aprovação, pare e apresente o que falta.

Exija A1. Localize rotas, módulos, páginas/features, serviços, DTOs, permissões, downloads, componentes SIDSC e testes. Cite caminhos e símbolos efetivamente lidos; diferencie hipótese de evidência. Classifique criação/evolução, backend pronto/contrato acordado/ausente, impactos e reutilização. Não altere código nem execute chamadas reais. Entregue diagnóstico e pare em A2.

Use o template `docs/templates/technical-investigation.md`.


Para escopo contract-first autorizado, leia `docs/context/backend-integration.md`, a skill `backend-contract-analysis` e a skill `api-integration` conforme a etapa. Implemente HTTP real e mocks isolados sob o mesmo contrato; não aplique a proibição de HTTP do escopo mock-first anterior. A HU permanece fonte de requisitos; divergências da API não alteram critérios. A5 não comprova integração real; A6 exige ambiente e evidência. Não avance gates automaticamente.
