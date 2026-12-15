---
description: Regras para HUs frontend com backend indisponível e referência visual
applyTo: "src/app/**/*,docs/work-items/**/*.md"
---
Quando a HU tiver escopo mock-first autorizado, consulte as skills `figma-to-feature` e `mock-first-development` e o workflow existente. HU vigente prevalece sobre referência visual quanto a requisitos; elementos extras exigem validação. Ausência de backend não bloqueia partes independentes autorizadas. Não invente API, leiautes ou permissões. Encapsule mocks, use dados sintéticos e não confunda validação simulada com integração real. Preserve todos os gates e restrições do contexto SIACC. Para outras tarefas, não imponha mock-first.


**Limite de aplicação v1.1:** somente escopo exclusivamente mock-first vigente. Para contract-first, seguir `api-integration`; não impedir HTTP real aprovado.
