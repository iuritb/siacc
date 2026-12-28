# Relatório de encerramento — STRY00144093

## Estado executivo

**Encerramento negocial informado:** aprovado pela equipe de negócio, conforme
declaração do responsável.

**Encerramento técnico:** não confirmado integralmente.

**Motivo:** o código atual apresenta divergências materiais com CA02 e com a tabela
prevista pela HU: o Card Retorno Consolidado está comentado e a coluna intitulada
“Situação” ocupa o lugar do campo sequencial. Além disso, a integração real continua
parcial, sem sessão autenticada, dados reais e validação dos dois CNAB.

## Conferência do repositório

- Branch: `previa/2026-pi-4-sprint-4`.
- HEAD: `1f71af3b2fdf72234e014c75a9a24f82ce808e26`.
- Estado Git: limpo.
- Nenhuma alteração de código, teste, ambiente, endpoint, commit, push ou publicação
  foi realizada nesta atividade.

## Estados A1 a A6

| Gate | Estado |
|---|---|
| A1 | Aprovada v0.4 |
| A2 | Aprovada com ressalvas |
| A3 | Aprovada com ressalvas |
| A4 | Implementação existente; aprovação técnica final não completa |
| A5 | Aprovação negocial informada; evidência técnica final não completa |
| A6 | Parcial; validação integral pendente |

## Incrementos e ajustes

- INC-01 a INC-03: implementados, com ressalvas históricas;
- INC-04: parcialmente conforme devido ao card comentado e à tabela divergente;
- INC-05: implementação de download presente; backend real não validado;
- INC-06: integração da aba presente;
- UI-01 a UI-08: implementação presente; UI-02 e UI-05 têm efeitos impedidos pelas
  divergências acima.

## Controle de acesso

A aba Consolidados usa `verificarUsuario(PERMISSAO_ACC_MATRIZ)` e a Store revalida
o contexto. A resposta 403 invalida o acesso, limpa dados protegidos e muda o estado
para não autorizado. Não foi verificado ponta a ponta no host autenticado.

## Integração real

Evidência histórica disponível:

- desenvolvimento DES alcançado;
- consulta sem sessão autenticada respondeu 403;
- preflight OPTIONS recebeu 200 para origem local;
- autenticação efetiva, JSON real, nulabilidades, download real, nomes de arquivo,
  CNAB-750/150 e `Content-Disposition` não comprovados.

## Preservação de legados

Os evidenciamentos históricos registram:

- aba Remessas preservada;
- Interação e Automático restritos a Remessas;
- timer automático suspenso em Consolidados;
- duas datas independentes;
- builds e regressão Jest aprovados em execuções históricas.

No componente pai atual, a cobertura individual histórica permanece abaixo de 80%,
conforme registradas em relatórios anteriores. Isso não invalida a regressão, mas
permanece como pendência de qualidade por arquivo.

## Evidências de testes e builds

Não foram executados novos testes nesta atividade. Foram preservados os resultados
históricos do repositório:

- 162 suítes aprovadas em relatórios históricos;
- testes funcionais de Consolidados e refinamentos UI aprovados;
- builds Angular e Single SPA aprovados;
- cobertura global histórica acima dos limites globais;
- cobertura individual da feature registrada acima de 80%;
- componente pai legado registrado abaixo de 80%.

Não foi declarado aprovado Quality Gate SonarQube.

## Parecer

## Retificação da Atividade 41.1 — 28/12/2026

**Encerramento negocial:** aprovado pela equipe de negócio, conforme declaração
do responsável.

**Encerramento do desenvolvimento:** autorizado pelo responsável.

**Encerramento técnico documental:** concluído com ressalvas explicitadas abaixo.

### Decisões negociais incorporadas

1. **DFN-01 — Card Retorno Consolidado:** reclassificado como alteração negocial
   aprovada e requisito histórico supersedido. O card não será restaurado.
2. **DFN-02 — Coluna Sequencial:** reclassificado como alteração negocial aprovada.
   A tabela vigente apresenta a coluna Situação; `sequencial` pode permanecer como
   identificador técnico interno sem caracterizar divergência funcional.
3. **DFN-03 — Integração autenticada:** a integração real em DES é registrada como
   validada pelo responsável. Não há anexos auditáveis nesta sessão; a execução não
   é atribuída ao agente.

### Estados após a retificação

| Gate / controle | Estado final |
|---|---|
| A4 | Implementação concluída e encerramento autorizado pelo responsável. |
| A5 | Aceite negocial aprovado; validação técnica direta limitada aos documentos disponíveis. |
| A6 | Integração real confirmada pelo responsável; evidências independentes anexadas não disponíveis. |
| INC-01 a INC-06 | Implementação registrada; nenhum incremento exige restauração do card ou Sequencial. |
| UI-01 a UI-08 | UI-02 usa a coluna Situação vigente; UI-05 não exige rolagem até card removido. |
| Card Retorno Consolidado | Removido da especificação vigente e não será restaurado. |
| Quality Gate SonarQube | Não declarado aprovado nesta atividade. |

### Ressalvas preservadas

- Ausência de artefatos anexados para auditoria independente da execução em DES.
- Cobertura individual do componente pai legado permanece uma pendência separada
  de qualidade, conforme evidências históricas.
- Questões contratuais remanescentes são encaminhadas ao backend por BR-01 a BR-13.
- Nenhum teste, build, Sonar ou requisição foi executado nesta retificação.

**Parecer final: desenvolvimento encerrado com autorização do responsável, com
DFN-01 e DFN-02 consolidados como decisões negociais vigentes e a integração real
registrada como validação do responsável, distinta de evidência diretamente verificada
pelo agente.**
