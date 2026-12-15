# STRY00144093 — Aprovação Formal da A3 v0.3

Aprovo explicitamente a etapa A3 — Planejamento Arquitetural e Técnico — v0.3 da HU STRY00144093, com as ressalvas e pré-condições descritas neste prompt.

A estratégia Contract-First permanece aprovada e vigente.

Esta aprovação consolida a arquitetura e o planejamento incremental, mas não autoriza implementação.

Autorizo exclusivamente a consolidação documental e o registro desta aprovação.

## 1. Contexto

Atue como feature-architect.

Utilize as skills:

- feature-design
- api-integration
- backend-contract-analysis

Leia:

- docs/work-items/STRY00144093/feature-technical-design.md
- docs/work-items/STRY00144093/approvals.md
- docs/work-items/STRY00144093/requirements-analysis-v0.4.md
- docs/work-items/STRY00144093/technical-investigation.md
- docs/work-items/STRY00144093/backend-contract.md
- docs/work-items/STRY00144093/backend-divergences.md
- docs/work-items/STRY00144093/scope-contract-first.md
- docs/work-items/STRY00144093/user-story.md

Confirme A1 v0.4 e A2 v0.2 aprovadas.

Confirme que a A3 v0.3 é a versão vigente aguardando aprovação.

Não reinicie o planejamento.

Não produza uma A3 v0.4.

## 2. Arquitetura aprovada

Ficam aprovados:

- Feature dedicada retorno-consolidado.
- Arquitetura orientada a features.
- Componente OnPush.
- Signal Store com provider local.
- Query/Gateway tipado.
- Serviço HTTP utilizando HttpClient.
- Configuração injetável da URL base.
- environment.backendBatchRemessa como candidato, sem afirmar URL real confirmada.
- Validação defensiva de payload recebido como unknown.
- Rejeição integral de respostas estruturalmente inválidas.
- IDs numéricos inteiros seguros.
- Cancelamento esperado por unsubscribe.
- switchMap e takeUntilDestroyed.
- Identidade de operação quando necessária.
- Interceptor HTTP exclusivo de desenvolvimento.
- Isolamento produtivo por fileReplacements, sujeito à comprovação no INC-03.
- HttpTestingController para testes HTTP.
- Separação entre recebimento do arquivo e disparo pelo navegador.
- Controle de acesso exclusivo ACC_MATRIZ.
- Preservação da aba Remessas.
- Integração ao legado somente no INC-06.
- Separação entre validação técnica A5 e integração real A6.

Preserve integralmente DA-C01 a DA-C08 e DF-01 a DF-08.

Preserve os significados de DA-01 a DA-17.

## 3. Ressalvas da aprovação

Registre RP-01 a RP-08 em uma seção específica de ressalvas e pré-condições.

Cada ressalva deverá conter:

- Identificador.
- Descrição.
- Tratamento obrigatório.
- Incremento responsável.
- Evidência esperada.
- Estado.

### RP-01 — Consistência dos contratos

Corrigir documentalmente nesta aprovação:

- Utilizar ModeloConsolidado como nomenclatura única do modelo interno.
- Ajustar ConsultaConsolidadoResult para referenciar o modelo correto.
- Remover DownloadConsolidadoResult redundante.
- Preservar RecebimentoConsolidadoResult.
- Preservar DisparoDownloadConsolidadoResult.
- Não incluir Blob no resultado de disparo quando desnecessário.
- Não introduzir resultado abort sem produtor concreto.

### RP-02 — Validação e nulabilidade

Pré-condição obrigatória do INC-01.

Antes de autorizar implementação, consolidar uma matriz de validação por campo:

- id
- nomeArquivo
- tipoArquivo
- situacao
- dataHoraProcessamento
- dataHoraSituacao
- convenio
- sequencial

Definir presença obrigatória, nulabilidade, tipos, formatos e comportamento diante de dados inválidos.

Distinguir evidência estática de tolerância defensiva provisória.

Resolver a incompatibilidade entre nomeArquivo anulável no DTO e obrigatório no modelo interno.

Não inventar dados.

Não omitir registros inválidos silenciosamente.

### RP-03 — Configuração HTTP

Pré-condição obrigatória do INC-01.

Definir:

- Caminho exato do arquivo de configuração.
- InjectionToken ou mecanismo equivalente fundamentado.
- Provider e escopo.
- Origem da URL.
- Composição segura dos endpoints.
- Tratamento de URL vazia ou placeholder.
- Substituição em testes.

Não criar URL fictícia para produção.

Não inventar autenticação.

Não utilizar mocks como fallback.

### RP-04 — Autorização

Pré-condição do INC-02 e do INC-06, conforme responsabilidade.

Definir o arquivo exato responsável pela verificação segura de ACC_MATRIZ.

Não reutilizar fallback permissivo.

HTTP 403 deverá invalidar operações e impedir reabilitação imediata pelo mesmo token local.

No INC-06, o componente pai deverá preservar a rejeição de acesso durante seu próprio ciclo de vida, inclusive após destruição do componente filho.

Não criar mecanismo global de autenticação sem evidência.

### RP-05 — Isolamento e ativação de mocks

Pré-condição obrigatória do INC-03.

Definir mecanismo concreto de ativação e desativação.

Definir seleção dos cenários simulados.

Definir indicação visual inequívoca do modo simulado.

Valor padrão desativado.

Confirmar todas as configurações produtivas relevantes do Angular e Single SPA.

Impedir importação produtiva direta ou indireta de fixtures.

Comprovar ausência de registro produtivo e exclusão do grafo de dependências.

Não considerar apenas busca de nomes minificados no bundle como prova suficiente.

Não modificar a aba Remessas.

### RP-06 — Escopo executável dos incrementos

Antes de autorizar cada incremento, consolidar:

- Arquivos exatos a criar.
- Arquivos exatos a modificar.
- Responsabilidade de cada arquivo.
- Arquivos protegidos.
- Specs exatas.
- Comandos sem placeholders.
- Cobertura mínima de 80% por arquivo de código alterado.
- Evidências de compilação e execução aplicáveis.
- Critérios objetivos de conclusão.
- Reversão segura mediante autorização.

Não afirmar que o build Angular valida arquivos ainda não alcançados pelo grafo de compilação.

Não criar rota temporária ou shell de demonstração sem autorização.

No INC-03, esclarecer que a alteração do AppModule fica limitada ao registro dos providers de simulação, sem exposição da feature nem substituição do protótipo.

A declaração e integração dos componentes permanecem reservadas ao INC-06.

### RP-07 — Download seguro

Pré-condição obrigatória do INC-05.

Rejeitar respostas JSON/HTML inesperadas quando identificáveis, inclusive em HTTP 200.

Preservar:

- Validação do Blob.
- Filename* válido antes de filename válido.
- Fallback para nomeArquivo válido.
- Erro quando não houver nome seguro.
- Ausência de nome genérico.
- Ausência de extensão inventada.
- Utilitário local de download.
- Revogação segura de object URL.
- Limpeza em caso de exceção.
- Feedback de disparo sem afirmar salvamento.
- Controle de downloads por id.
- Clique no download sem alterar seleção.

Não bloquear CNAB-150 artificialmente.

### RP-08 — Rastreabilidade documental

Corrigir nesta aprovação:

- Atualizar a árvore consolidada com os arquivos de providers, configuração de simulação e utilitário de download já previstos.
- Harmonizar referências cruzadas.
- Corrigir referências de versão desatualizadas.
- Recuperar CA01 e CA02 literalmente de suas fontes.
- Preservar REQ, DEC, DF e D conforme documentos aprovados.
- Não modificar o significado dos requisitos.
- Identificar pendências que serão fechadas antes dos respectivos incrementos.

Não declarar CA01 integralmente atendido.

Não encerrar D01 a D06 apenas por tratamento frontend.

## 4. Sequência aprovada

Preserve:

- INC-01 — Contratos e integração HTTP.
- INC-02 — Camada de aplicação.
- INC-03 — Simulação Contract-First.
- INC-04 — Apresentação.
- INC-05 — Download e refinamentos.
- INC-06 — Integração com o legado.

Nenhum incremento está autorizado por esta mensagem.

Cada incremento exigirá autorização explícita própria, após fechamento das respectivas pré-condições.

## 5. Registro da aprovação

Atualize exclusivamente:

- docs/work-items/STRY00144093/feature-technical-design.md
- docs/work-items/STRY00144093/approvals.md

No planejamento:

- Preservar versão v0.3.
- Alterar estado para APROVADA COM RESSALVAS.
- Registrar a data efetiva.
- Registrar aprovação explícita do responsável.
- Preservar histórico v0.1, v0.2 e v0.3.
- Preservar RA-01 a RA-10 e CF-01 a CF-10.
- Registrar RP-01 a RP-08.
- Identificar quais ressalvas foram corrigidas documentalmente.
- Identificar quais permanecem como pré-condições.
- Não classificar pendências futuras como resolvidas.

Em approvals.md:

- Preservar A1 v0.3 histórica.
- Preservar A1 v0.4 aprovada.
- Preservar A2 v0.2 aprovada.
- Registrar A3 v0.3 aprovada com ressalvas.
- Manter A4 pendente de autorização.
- Manter INC-01 a INC-06 não autorizados.
- Manter A5 pendente.
- Manter A6 pendente de A5 e autorização própria.

A aprovação da A3 não constitui aceite funcional da HU.

## 6. Verificação de persistência

Após editar, releia os dois arquivos diretamente do workspace.

Confirme:

- Versão.
- Estado.
- Data.
- Registro da aprovação.
- RP-01 a RP-08.
- A1 e A2 preservadas.
- A4, A5 e A6 pendentes.
- Nenhum incremento autorizado.

Apresente trechos literais que comprovem a persistência.

Informe os caminhos exatos dos arquivos atualizados.

## 7. Relatório final

Apresente:

1. Skills utilizadas.
2. Arquivos efetivamente alterados.
3. Correções documentais realizadas.
4. Matriz RP-01 a RP-08.
5. Aprovação registrada.
6. Pré-condições pendentes do INC-01.
7. Dependências externas preservadas.
8. Confirmação de releitura.
9. Próxima ação recomendada.

A próxima ação deverá ser a consolidação do escopo executável do INC-01, sem implementação automática.

## 8. Restrições

- Não alterar código-fonte.
- Não alterar configurações.
- Não alterar o protótipo.
- Não alterar documentos aprovados da A1 ou A2.
- Não alterar instructions, agents ou skills.
- Não criar documentos adicionais.
- Não instalar dependências.
- Não executar testes, builds ou cobertura.
- Não realizar chamadas HTTP.
- Não fazer commit ou push.
- Não descartar alterações locais.
- Não iniciar A4.
- Não autorizar INC-01.
- Não aprovar A5 ou A6.

Ao concluir, aguarde minha autorização explícita para a próxima ação.