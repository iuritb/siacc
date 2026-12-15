---
name: mock-first-development
description: Planeja e implementa frontend com consultas e dados simulados quando backend ainda não existe e o escopo foi autorizado.
---
# Desenvolvimento mock-first

Leia contexto técnico, workflow e escopo aprovado. Separe modelos internos provisórios de DTOs oficiais inexistentes. Investigue padrões reais antes de propor fonte mockada encapsulada e store quando necessária. Use fixtures sintéticas tipadas e determinísticas, sem HTTP inventado. Planeje estados e interações conforme HU e decisões aprovadas; não invente regras negociais. Defina isolamento dos mocks e futura substituição sem prometer compatibilidade com API desconhecida. Não produza arquivos CNAB fictícios como válidos. Teste comportamento e cobertura por arquivo; diferencie evidência simulada de integração real. Respeite A1–A5 e autorização de cada incremento. Não avance automaticamente.


**Limite de aplicação v1.1:** somente escopo exclusivamente mock-first vigente. Para contract-first, seguir `api-integration`; não impedir HTTP real aprovado.
