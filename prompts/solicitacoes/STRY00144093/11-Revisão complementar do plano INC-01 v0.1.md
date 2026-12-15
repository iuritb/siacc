# STRY00144093 — Revisão complementar do plano INC-01 v0.1

## 1. Autorização

Autorizo exclusivamente a revisão técnica e documental do plano de implementação do INC-01.

A A3 v0.3 permanece aprovada com ressalvas.

O INC-01 ainda não está autorizado para implementação.

Utilize o agente feature-architect e as skills feature-design, backend-contract-analysis e api-integration.

Preserve todas as decisões funcionais e arquiteturais anteriormente aprovadas.

## 2. Objetivo

Produzir a versão v0.2 de:

docs/work-items/STRY00144093/inc-01-implementation-plan.md

Resolver as correções RC-01 a RC-07 descritas abaixo.

Não repetir integralmente a investigação A2 ou o planejamento A3.

## 3. RC-01 — Registro definitivo da configuração HTTP

Consolidar uma solução completa de injeção de dependência.

Avaliar preferencialmente:

- InjectionToken com providedIn: 'root'.
- Factory declarada no próprio token.
- Origem padrão environment.backendBatchRemessa.
- Substituição por useValue nos testes.
- Validação da URL no momento da operação HTTP.
- Nenhuma alteração do AppModule.

Não manter em aberto a escolha entre provider root e provider local.

Não declarar provider sem definir seu registro efetivo.

Definir o comportamento diante de:

- URL HTTP ou HTTPS válida.
- URL vazia.
- Espaços.
- Placeholder produtivo não substituído.
- Protocolo inválido.
- URL relativa.
- Query string.
- Fragmento.
- Credenciais incorporadas na URL.
- Contexto existente.
- Barras finais.

Não inventar URL ou contexto.

Apresentar assinaturas conceituais completas e testes correspondentes.

## 4. RC-02 — Nulabilidade de nomeArquivo

Reavaliar a política de rejeição integral da consulta quando nomeArquivo estiver indisponível.

Considerar a seguinte proposta:

- DTO validado: nomeArquivo: string | null.
- ModeloConsolidado: nomeArquivo: string | null.
- Campo ausente, null, vazio ou composto apenas por espaços: normalizar para null.
- Tipo não textual e não nulo: erro estrutural.
- Não fabricar nomes.
- Não invalidar automaticamente a consulta por indisponibilidade do nome.
- Preservar o ID válido.
- Não impedir automaticamente o recebimento binário.
- Não utilizar nome inseguro como fallback.

A validação de segurança do nome utilizado pelo navegador permanece reservada ao INC-05.

Preservar a prioridade:

1. filename* válido.
2. filename válido.
3. nomeArquivo válido do DTO.

Se não houver nome seguro, aplicar a política aprovada para o INC-05, sem inventar nome genérico.

Registrar a alteração de nulabilidade como proposta aguardando aprovação explícita.

Não modificar silenciosamente o contrato aprovado da A3.

## 5. RC-03 — Formatos determinísticos de datas

Eliminar expressões abertas como "ISO ou equivalente".

Definir formatos provisórios explícitos para:

- Data da consulta: yyyy-MM-dd.
- LocalDateTime: yyyy-MM-ddTHH:mm, com segundos opcionais e fração de até nove dígitos quando houver segundos.
- LocalTime: HH:mm, com segundos opcionais e fração de até nove dígitos quando houver segundos.

Avaliar os formatos acima considerando o contrato Java conhecido.

Definir:

- Datas inexistentes.
- Anos bissextos.
- Limites de horas, minutos e segundos.
- Frações inválidas.
- Strings vazias.
- Espaços.
- Null.
- Campos ausentes.
- Offset.
- Timezone.
- Sufixo Z.

Não utilizar Date.parse como única validação.

Não aplicar conversão UTC.

Não fabricar a data de dataHoraSituacao.

Definir comportamento determinístico para cada formato inválido.

Registrar que a representação JSON real continua pendente de A6.

## 6. RC-04 — Restrições numéricas

Reavaliar restrições sem evidência de negócio.

Considerar:

- id: inteiro seguro positivo, como política defensiva provisória.
- convenio: inteiro seguro ou null, sem restrição de positividade não comprovada.
- sequencial: inteiro dentro dos limites Java Integer ou null.

Definir comportamento para:

- Zero.
- Negativos.
- Frações.
- NaN.
- Infinity.
- Valores inseguros.
- Strings numéricas.
- Campos ausentes.
- Null.
- IDs duplicados.

Não converter automaticamente strings em números.

Não recuperar artificialmente precisão perdida.

Distinguir regra comprovada de hipótese defensiva.

## 7. RC-05 — Responsabilidades do serviço e dos testes

Preservar:

RetornoConsolidadoService.consultarPorData(data: string): Observable<unknown>

RetornoConsolidadoService.baixarPorId(id: number): Observable<HttpResponse<Blob>>

O serviço é responsável pelo transporte HTTP e pela validação dos argumentos e da configuração necessários à emissão da requisição.

Os helpers são responsáveis pela validação estrutural do payload.

A Query/Gateway do INC-02 será responsável pela orquestração e normalização funcional.

Corrigir a matriz de testes.

Especialmente:

- T01: entrada válida deve representar o array esperado pela API.
- T13: serviço deve preservar o payload recebido, inclusive [] ou objeto inesperado, sem produzir empty ou contract.
- T15: verificar propagação dos erros HTTP conforme o contrato de transporte.
- T16: verificar propagação de erro de rede.
- T17: comprovar cancelamento efetivo da requisição por unsubscribe.
- T18: comprovar falha local e ausência de requisição quando a configuração for inválida.

Não exigir do serviço resultados que serão produzidos somente pela Query.

Definir assinaturas exatas dos helpers e suas responsabilidades.

Expandir a matriz de testes com caminhos completos, entradas, resultados esperados e regras cobertas.

## 8. RC-06 — Contratos de erros

Definir a representação de:

- Erro de configuração.
- Erro de argumento.
- Erro de contrato.
- Erro HTTP.
- Erro de rede.
- HTTP 403.

Distinguir erro técnico de transporte de ErroConsolidadoSeguro.

Definir se erros locais serão lançados sincronamente ou emitidos pelo canal de erro do Observable.

Priorizar consistência com o fluxo reativo.

Não duplicar normalização entre service, helpers e Query.

Não incluir tokens, stack, causa interna ou mensagens sensíveis em erros destinados à apresentação.

Reavaliar quais contratos devem efetivamente ser criados no INC-01.

Contratos reservados a incrementos futuros devem permanecer documentados, sem implementação antecipada.

## 9. RC-07 — Cobertura e compilação

Consolidar comandos executáveis com base na configuração real do workspace.

Apresentar:

- Comando direcionado de cada spec.
- Comando conjunto.
- Comando de cobertura direcionada.
- Inclusão explícita dos arquivos executáveis relevantes.
- Comando de verificação TypeScript.
- Comando de build.
- Procedimento de verificação individual do LCOV.
- Métricas que serão verificadas.

Avaliar a aplicabilidade de:

npx --no-install tsc --noEmit -p tsconfig.spec.json

Não presumir que esse comando seja suficiente sem analisar includes, excludes e dependências do tsconfig.

Não permitir instalação automática de ferramentas.

Se o comando não alcançar todos os arquivos planejados, apresentar alternativa fundamentada sem modificar configurações.

Definir testes para:

- Factory padrão do InjectionToken.
- Override do token.
- Validação de URL.
- Composição dos endpoints.
- Helpers.
- Serviço HTTP.

Determinar se a configuração HTTP necessita de spec própria.

Atualizar a matriz de arquivos caso necessário.

Preservar o requisito de cobertura mínima de 80% por arquivo executável alterado.

Não confundir cobertura global, cobertura Jest e cobertura efetivamente calculada pelo SonarQube.

Não executar comandos nesta revisão.

## 10. Consistência documental

Revisar a consistência entre:

- Matriz de validação.
- Assinaturas conceituais.
- Matriz de arquivos.
- Responsabilidades.
- Matriz de testes.
- Comandos.
- Critérios de conclusão.
- Dependências externas.

Verificar se as correções anteriores da RP-08 estão efetivamente presentes no feature-technical-design.md.

Apresentar evidências literais das correções.

Não reabrir a A3.

Não modificar feature-technical-design.md nesta atividade.

Se houver necessidade de nova correção arquitetural ou documental, apresentar a proposta separadamente.

## 11. Entregável autorizado

Modificar exclusivamente:

docs/work-items/STRY00144093/inc-01-implementation-plan.md

Atualizar para:

- Versão: v0.2.
- Estado: AGUARDANDO APROVAÇÃO.
- Gate: preparação documental, sem autorização de implementação.

Preservar histórico da v0.1.

Registrar RC-01 a RC-07 e suas resoluções propostas.

Manter RP-02, RP-03 e RP-06 aguardando aprovação das definições consolidadas.

Preservar todas as dependências externas e divergências D01 a D06.

## 12. Verificação final

Releia diretamente o documento atualizado.

Apresente:

1. Resumo executivo.
2. Matriz RC-01 a RC-07.
3. Política final proposta de validação.
4. Configuração HTTP definitiva proposta.
5. Contratos e responsabilidades.
6. Matriz final de arquivos.
7. Matriz de testes corrigida.
8. Comandos exatos.
9. Estratégia de cobertura e compilação.
10. Evidências das correções RP-08.
11. Decisões que exigem aprovação.
12. Evidências literais da persistência da v0.2.
13. Parecer sobre prontidão para implementação.

## 13. Restrições

- Não implementar código.
- Não criar arquivos de código-fonte.
- Não criar specs.
- Não alterar configurações.
- Não alterar AppModule.
- Não alterar environments.
- Não alterar o legado.
- Não alterar o protótipo.
- Não alterar approvals.md.
- Não alterar feature-technical-design.md.
- Não alterar o Development Kit.
- Não instalar dependências.
- Não executar comandos.
- Não executar testes ou builds.
- Não realizar chamadas HTTP.
- Não fazer commit ou push.
- Não descartar alterações locais.
- Não autorizar INC-01.
- Não iniciar INC-02.
- Não aprovar A4, A5 ou A6.

Aguarde minha aprovação explícita do plano v0.2 e autorização própria de implementação.