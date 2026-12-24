# Proposta de evolução dos agents e skills — STRY00144093

## Avaliação

Configuração efetivamente instalada:

- Existe o agent `feature-reviewer`;
- Não existe o agent `requirements-analyst`;
- Existem skills de análise de HU, revisão de aceite e integração HTTP;
- Existe skill `backend-contract-analysis`, aplicada nesta etapa somente para
  análise documental do contrato; não foi criada implementação.

## Lacunas identificadas

1. Falta uma configuração específica de análise/evolução funcional baseada em
   requisitos e implementação.
2. Não existe um gate reutilizável que consolide aceite negocial, A5 técnico e A6 real
   em estados separados.
3. Não existe fluxo institucional padronizado para revisar DOCX sem alterar código.
4. O `feature-reviewer` está orientado a pareceres de revisão, mas não ao encerramento
   documental, rastreabilidade entre DOCX/código/testes e solicitação ao backend.

## Proposta recomendada

Criar uma skill reutilizável para outras funcionalidades do SIACC:

- nome sugerido: `feature-closure`;
- finalidade: conferir gate A4, A5, A6, incrementos, requisitos, evidências, pendências
  materiais e documentos institucionais;
- restrição: somente leitura de código e edição exclusiva de documentos em
  `docs/work-items/`;
- saída: matriz de rastreabilidade, parecer de encerramento, solicitações ao backend
  e registro de aprovações.

Criar ou alinhar um agent `requirements-analyst` reutilizável:

- leitura da HU vigente e histórico;
- extração de atores, campos, estados e critérios;
- confronto com o DOCX institucional;
- distinção entre requisito aprovado, divergência e confirmação backend;
- pare em A1; não edita código.

## Arquivos que deveriam ser alterados

- `.github/agents/feature-reviewer.agent.md`;
- criação de `.github/agents/requirements-analyst.agent.md`;
- criação de `.github/skills/feature-closure/SKILL.md`;
- instruções ou templates para fechamento institucional em `docs/context/`;
- template reutilizável para matriz de encerramento em `docs/templates/`.

## Impactos

- Positivo: reduz divergências entre documentação, código e gates;
- Positivo: separa explicitamente aceite técnico, aceite negocial e integração real;
- Positivo: torna a revisão de DOCX rastreável e reutilizável;
- Risco: exigirá aprovação da equipe SIACC antes de alterar agentes ou skills;
- Risco: a consolidação não substitui evidências reais de backend ou Sonar.

## Decisão nesta atividade

Nenhum agent ou skill foi alterado. A proposta é exclusivamente documental.
