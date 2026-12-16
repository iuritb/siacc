# STRY00144093 — Execução controlada do SR-01 — Categoria SR-A

## 1. Objetivo

Atue como agente `feature-developer`, utilizando as skills:

- `feature-implementation`;
- `acceptance-validation`;
- `api-integration`.

Execute exclusivamente o primeiro momento do saneamento residual SR-01 do INC-01, conforme o plano residual v0.2 aprovado pelo responsável.

O objetivo desta atividade é:

- Confirmar a integridade inicial.
- Complementar as três specs autorizadas.
- Demonstrar experimentalmente as incompatibilidades normativas remanescentes.
- Preservar as evidências diagnósticas.
- Confirmar a preservação dos arquivos protegidos.
- Apresentar os resultados para decisão posterior do responsável.

Não execute alterações funcionais da categoria SR-B.

## 2. Autorização expressa

Data: 16/12/2026.

Declaração do responsável:

> Autorizo exclusivamente o primeiro momento da execução do SR-01 da STRY00144093, conforme o plano residual v0.2 aprovado, condicionado à confirmação obrigatória da integridade inicial. Autorizo as alterações da categoria SR-A, os testes diagnósticos e a preservação das evidências correspondentes. A categoria SR-B permanece não autorizada até demonstração executável da incompatibilidade e nova aprovação expressa. A categoria SR-C permanece protegida. Todos os critérios técnicos e restrições permanecem vigentes. INC-01 permanece não aprovado e INC-02 a INC-06 bloqueados.

Esta autorização prevalece exclusivamente sobre os estados documentais anteriores que indicavam ausência de autorização de execução SR-A.

Não autoriza a execução integral do SR-01.

## 3. Leitura obrigatória

Consulte:

- `.github/copilot-instructions.md`.
- Instruções específicas aplicáveis ao desenvolvimento e aos testes.
- Skills indicadas.
- Documentação vigente do fluxo de desenvolvimento.
- `docs/work-items/STRY00144093/approvals.md`.
- `docs/work-items/STRY00144093/inc-01-implementation-plan.md`, v0.3 definitiva.
- `docs/work-items/STRY00144093/inc-01-sanitation-plan.md`, v0.2.
- `docs/work-items/STRY00144093/inc-01-residual-sanitation-plan.md`, v0.2 aprovado.
- Documentação arquitetural e contratual da HU.
- Os dez arquivos atuais do INC-01.
- Configurações existentes de TypeScript, Jest e cobertura, exclusivamente para leitura.

Preserve DI-01 a DI-07, RP-01 a RP-08, RF-01 a RF-03 e AR-01 a AR-05.

Não reinterprete requisitos aprovados para acomodar a implementação existente.

## 4. Precedência documental

Considere as seguintes observações da revisão documental:

### OR-01

Registros históricos de `approvals.md` que indicam SAN-01 a SAN-08 como não autorizados pertencem a momentos anteriores.

Prevalecem os registros posteriores de autorização, execução e revisão independente.

### OR-02

As restrições do plano residual relativas à criação exclusivamente documental pertencem à preparação do planejamento.

A autorização expressa atual permite somente as operações SR-A descritas neste prompt.

### OR-03

A expressão “sem repetir G0” presente em SR01-07 não dispensa a confirmação obrigatória da integridade inicial do SR-01.

Não reutilize a confirmação de integridade do saneamento anterior como substituto da verificação atual.

Não modifique os documentos para corrigir essas observações nesta atividade.

## 5. Controle obrigatório de integridade inicial — SR-G0

Antes de alterar qualquer arquivo ou executar testes, compilação ou regeneração de artefatos:

1. Identifique branch e HEAD atuais.
2. Identifique alterações staged, unstaged e arquivos não rastreados.
3. Identifique arquivos ignorados relevantes.
4. Registre as versões atuais de Node.js e npm.
5. Calcule diretamente os tamanhos e hashes SHA-256 dos dez arquivos do INC-01.
6. Calcule o tamanho e SHA-256 do HTML legado.
7. Compare individualmente os resultados com as referências abaixo.
8. Registre a condição Git dos arquivos.
9. Identifique tamanho, SHA-256 e condição Git do LCOV e XML existentes.
10. Identifique alterações preexistentes e possíveis interferências no escopo autorizado.

### Referências históricas pós-saneamento

Utilize os seguintes diretórios:

- Domain: `src/app/features/retorno-consolidado/domain/`.
- Config: `src/app/features/retorno-consolidado/config/`.
- Service: `src/app/services/retorno-consolidado/`.

| Diretório | Arquivo | Bytes | SHA-256 |
|---|---|---:|---|
| Domain | retorno-consolidado-dto.model.ts | 364 | `2CB2B62953A2DA483A93F4C4356891D6D213E35F4BA5E0D1FB0EDB2BDAF3DA54` |
| Domain | retorno-consolidado.model.ts | 353 | `A3C725ECF4B3842BC8DD4FFB70DB7FB6E6DA5F0C5B3B039264E802341DBF0E49` |
| Domain | retorno-consolidado.contracts.ts | 539 | `BD1FB7A7CA67245F7A641B64C5498E23249D4F6C4B328EC2B7CDD0CBD092B188` |
| Domain | retorno-consolidado-error.model.ts | 176 | `9B776014B7B17C7A621BCFAFC0BF88A2860135319841A89560E740810916AC24` |
| Domain | retorno-consolidado.helpers.ts | 7580 | `A728F618473C9A538160D595A6D321F2CB22CA38DB19D316CBCFF16A1F1A64FF` |
| Domain | retorno-consolidado.helpers.spec.ts | 9792 | `97A0039F13E9F81564BAA1C06B10EE133D3D29C2202EA5FA36C317C291140C85` |
| Config | retorno-consolidado-http.config.ts | 2269 | `C3B77ACEDFE896C43FFFE33A26BBD1E2D54F68603C0120CA8190B0675688E457` |
| Config | retorno-consolidado-http.config.spec.ts | 3427 | `D4B1C5478BD040E5CACC4DCC032DF12A62B6A28068D5292A3821BC523DEBBF07` |
| Service | retorno-consolidado.service.ts | 1603 | `05069F40B88F50D75AE38DDBDA853F6830FCE612648C7F262E5620A8FB99A743` |
| Service | retorno-consolidado.service.spec.ts | 10756 | `66D81215DFEAFDD10559396C2EC3EC2A51B8EAF25F5EBF88AA92DB3B011E7EB3` |

HTML legado:

- Caminho: `src/app/pages/relatorioremessa/relatorioremessa.component.html`.
- Tamanho: 25703 bytes.
- SHA-256: `CA70D71005AEC8270498797652EA7CBA18488276BEBE2FBFCDBF90F3EF336893`.

Identificadores históricos:

- Branch: `feat/prototipo-consolidado`.
- HEAD: `ac858fca49ae4aab4d92b583eb936b42e30f9d16`.

Artefatos existentes:

- `coverage/lcov.info`.
- `reports/sonarqubeTestReport.xml`.

As referências acima correspondem à baseline pós-saneamento utilizada pelo plano residual, não à baseline anterior a SAN-01 a SAN-08.

Não substitua essas referências pelos hashes anteriores ao saneamento.

### Condições de interrupção

Se qualquer um dos dez arquivos ou o HTML legado apresentar divergência não autorizada:

- Interrompa imediatamente.
- Não altere arquivos.
- Não execute testes.
- Não regenere artefatos.
- Não substitua referências históricas.
- Não restaure arquivos.
- Apresente os valores esperados e encontrados.
- Aguarde decisão expressa do responsável.

Diferenças de branch, HEAD ou artefatos devem ser avaliadas quanto à origem e ao impacto. Se houver alteração não explicada que comprometa a integridade ou o escopo, interrompa.

Alterações preexistentes devidamente identificadas não devem ser revertidas.

Se não houver ferramenta disponível para confirmar efetivamente a integridade, declare impedimento. Não simule hashes ou resultados.

Somente prossiga após SR-G0 confirmado.

## 6. Preservação das evidências anteriores

Antes da primeira execução capaz de sobrescrever relatórios:

- Preserve os artefatos existentes.
- Registre tamanho e SHA-256.
- Identifique sua origem conhecida.
- Registre eventuais limitações de associação a uma execução específica.
- Mantenha as cópias de evidência separadas dos arquivos de código e das configurações do projeto.

Não altere manualmente o conteúdo de LCOV ou XML.

Não trate a preservação dos artefatos como nova coleta de baseline histórica.

## 7. Escopo de alteração autorizado

### SR-A — Únicos arquivos autorizados para alteração

1. `src/app/features/retorno-consolidado/domain/retorno-consolidado.helpers.spec.ts`.
2. `src/app/features/retorno-consolidado/config/retorno-consolidado-http.config.spec.ts`.
3. `src/app/services/retorno-consolidado/retorno-consolidado.service.spec.ts`.

As alterações devem ser estritamente relacionadas aos seis grupos residuais.

Não refatore testes já atendidos sem necessidade demonstrada.

### SR-B — Não autorizada

`src/app/features/retorno-consolidado/config/retorno-consolidado-http.config.ts`.

Este arquivo deverá permanecer com os mesmos bytes e SHA-256 de SR-G0.

A identificação de incompatibilidade funcional não autoriza sua correção nesta atividade.

### SR-C — Preservação obrigatória

- DTO.
- Modelo de domínio.
- Contratos.
- Modelo de erro.
- Helpers funcionais.
- Serviço HTTP.
- HTML legado.
- AppModule.
- Rotas.
- Environments.
- Configurações Angular, TypeScript, Jest e Sonar.
- Dependências e lockfiles.
- Documentos existentes.
- Demais arquivos fora do escopo.

A regeneração natural dos artefatos pelos testes autorizados é permitida.

## 8. SR01-01 — Complementação de H15

Arquivo autorizado:

`retorno-consolidado.helpers.spec.ts`.

Preserve os testes existentes de descarte de propriedades adicionais.

Complemente a comprovação de RF-01 utilizando entrada sintética criada por `JSON.parse`, contendo propriedade própria `__proto__`.

O teste deverá:

1. Construir uma entrada válida conforme o contrato.
2. Incluir propriedade adicional comum.
3. Incluir `__proto__` como propriedade própria da entrada.
4. Confirmar explicitamente a presença dessa propriedade antes da validação.
5. Executar o helper existente.
6. Confirmar resultado válido.
7. Confirmar os oito campos esperados do modelo.
8. Confirmar que os valores esperados não foram sobrescritos.
9. Confirmar ausência das propriedades adicionais no modelo produzido.
10. Confirmar ausência de propagação da propriedade especial.

Não utilize exclusivamente literal de objeto que possa interpretar `__proto__` como alteração de protótipo.

Não modifique helpers funcionais ou DTO.

Se o comportamento existente não atender ao requisito, registre a incompatibilidade e mantenha o arquivo funcional protegido.

## 9. SR01-02 — Complementação de C03

Arquivo autorizado:

`retorno-consolidado-http.config.spec.ts`.

A política normativa aprovada estabelece:

- Normalização de espaços externos comuns.
- Preservação do contexto da URL.
- Remoção de todas as barras finais.
- Composição correta dos endpoints.
- Rejeição de espaços internos inválidos.
- Rejeição de caracteres de controle, inclusive externos.

Crie ou complemente casos individualizados para:

- Base HTTP válida.
- Base HTTPS válida.
- Espaço externo inicial.
- Espaço externo final.
- Espaços externos em ambos os lados.
- Preservação de contexto.
- Barra final única.
- Múltiplas barras finais.
- Composição do endpoint de consulta.
- Composição do endpoint de download.
- Combinação de contexto, espaços externos comuns e barras finais.

Preserve os casos já existentes que comprovem integralmente algum desses comportamentos.

Utilize URLs sintéticas e não realize chamadas HTTP reais.

### Resultado esperado

Uma URL válida com espaços externos comuns deverá ser normalizada e aceita.

Não altere essa expectativa para acomodar a rejeição atual de `validarBaseUrl`.

Se a implementação rejeitar uma entrada que deveria aceitar, preserve o teste normativo e registre a falha diagnóstica.

Não modifique a configuração HTTP.

## 10. SR01-03 — Complementação de C04

Arquivo autorizado:

`retorno-consolidado-http.config.spec.ts`.

Complete a matriz de entradas inválidas prevista no plano definitivo e no plano residual.

Comprove individualmente, conforme aplicável:

- Base vazia.
- Base composta exclusivamente por espaços.
- Placeholder.
- URL relativa.
- Protocolo inválido.
- Host ausente.
- Credenciais.
- Query não vazia.
- Delimitador vazio de query.
- Fragmento não vazio.
- Delimitador vazio de fragmento.
- Backslash.
- Espaços internos.
- Caracteres de controle internos.
- Caracteres de controle externos.
- URL malformada.

Inclua os exemplos normativos de delimitadores vazios:

- `https://example.invalid?`
- `https://example.invalid#`

As entradas inválidas deverão produzir `ErroTecnicoConsolidado`, com classificação `configuration`.

Não confunda espaços externos comuns, que devem ser normalizados, com caracteres de controle externos, que devem ser rejeitados.

### MC01-P02

Preserve o rótulo seguro existente para o caso contendo U+0000.

Confirme que:

- O valor real contendo U+0000 é submetido ao validador.
- O caractere não integra o nome do teste.
- A asserção negativa permanece efetiva.
- O teste não foi removido ou enfraquecido.

Não altere o rótulo novamente sem necessidade concreta.

Não modifique reporter ou configuração Jest.

Não encerre formalmente MC01-P02.

## 11. Demonstração executável da incompatibilidade SR-B

Inspecione, exclusivamente para leitura:

`retorno-consolidado-http.config.ts`.

Confronte a implementação com a política aprovada em RP-03 e DI-06.

O diagnóstico estático anterior identificou:

- Rejeição quando `value !== value.trim()`.
- Utilização de `\s` na verificação de caracteres inválidos.
- Possível rejeição de espaços externos comuns que deveriam ser normalizados.

Execute os testes normativos de C03/C04 para confirmar ou refutar esse diagnóstico.

Para cada falha, registre:

- Identificador do grupo.
- Nome do teste.
- Entrada sintética.
- Resultado esperado.
- Resultado efetivamente observado.
- Mensagem ou classificação do erro.
- Trecho e localização da implementação relacionada.
- Relação com o requisito aprovado.
- Necessidade ou não de alteração funcional.

Diferencie:

1. Incompatibilidade funcional confirmada.
2. Erro na preparação do teste.
3. Limitação de ambiente.
4. Comportamento normativo já atendido.

Não atribua automaticamente toda falha de teste à configuração HTTP.

Se a incompatibilidade funcional for confirmada, apresente proposta técnica mínima para avaliação posterior, sem aplicá-la.

A proposta deverá preservar:

- Rejeição de caracteres de controle antes que possam ser eliminados por normalização.
- Rejeição de espaços internos.
- Rejeição de backslash.
- Rejeição de credenciais.
- Rejeição de query e fragmento, inclusive delimitadores vazios.
- Rejeição de placeholders e URLs inválidas.
- Preservação do contexto.
- Remoção das barras finais.
- Configuração lazy.
- Ausência de fallback.

Não realize alteração SR-B nesta atividade.

## 12. SR01-04 — Complementação de S01

Arquivo autorizado:

`retorno-consolidado.service.spec.ts`.

Comprove o comportamento lazy para consulta e download, com argumentos válidos e inválidos.

Para cada operação:

1. Crie o Observable sem realizar inscrição.
2. Confirme ausência de exceção síncrona durante sua criação.
3. Confirme ausência de requisição HTTP antes da inscrição.
4. Realize a inscrição separadamente.
5. Para argumentos válidos, confirme a requisição esperada e conclua seu ciclo de teste.
6. Para argumentos inválidos, confirme erro reativo local com classificação `argument`.
7. Confirme ausência de requisição HTTP para argumentos inválidos.

Preserve RF-02 e os grupos S05/S06.

Não exija agendamento assíncrono artificial.

Um erro entregue sincronamente durante a inscrição pelo canal reativo não viola o requisito lazy.

Não modifique o serviço HTTP.

## 13. SR01-05 — Complementação de S04

Arquivo autorizado:

`retorno-consolidado.service.spec.ts`.

Crie casos individualizados para consulta e download utilizando configuração inválida.

Comprove:

- Criação lazy.
- Ausência de exceção síncrona durante a criação do Observable.
- Ausência de requisição antes da inscrição.
- Entrega do erro pelo canal reativo após a inscrição.
- Instância de `ErroTecnicoConsolidado`.
- Classificação `configuration`.
- Ausência explícita de requisição após a inscrição.
- Ausência de fallback.

Utilize os recursos de teste existentes para configuração injetável e `HttpTestingController`.

Não introduza scheduler, temporização artificial ou alterações no serviço.

## 14. SR01-06 — Complementação de S12

Arquivo autorizado:

`retorno-consolidado.service.spec.ts`.

Complemente a comprovação do cancelamento da consulta e preserve a comprovação existente do download.

Para ambos os métodos, conforme aplicável:

1. Realize inscrição.
2. Capture a requisição correspondente.
3. Execute unsubscribe.
4. Confirme que a requisição está efetivamente cancelada.
5. Confirme ausência de emissão indevida.
6. Confirme ausência de conclusão ou erro indevido decorrente do cancelamento.

Não simule resposta HTTP por operação incompatível com o estado cancelado do `TestRequest`.

Não altere o serviço HTTP para atender ao teste.

## 15. Preservação dos outros 27 grupos

Os demais grupos da matriz de 33 grupos foram considerados integralmente atendidos na revisão independente pós-saneamento.

Preserve:

- H01 a H14.
- C01, C02 e C05.
- S02, S03, S05 a S11 e S13.

Não remova testes existentes.

Não enfraqueça asserções.

Não introduza:

- `.skip`.
- `.only`.
- Testes vazios.
- Captura de erros que esconda falhas.
- Alteração de expectativas normativas.
- Exclusões artificiais de cobertura.
- Mocks destinados exclusivamente a ocultar incompatibilidades reais.

A preservação deverá ser avaliada por inspeção das alterações e pelos testes autorizados.

## 16. Controle de escopo anterior às validações — SR-G1

Após complementar as specs:

- Identifique os arquivos efetivamente modificados.
- Inspecione as alterações.
- Relacione cada alteração ao grupo residual correspondente.
- Confirme que somente os três arquivos SR-A foram alterados manualmente.
- Confirme a preservação de SR-B.
- Confirme a preservação de SR-C.
- Confirme a preservação do HTML legado.

Se houver alteração não autorizada, interrompa e reporte.

Não utilize operações destrutivas para ocultar ou reverter automaticamente divergências.

## 17. Compilação TypeScript

Execute:

```powershell
npx --no-install tsc --noEmit -p tsconfig.spec.json
```

Em seguida:

```powershell
npx --no-install tsc --noEmit --listFiles -p tsconfig.spec.json
```

Registre:

- Comandos.
- Códigos de saída.
- Diagnósticos.
- Presença individual dos dez arquivos do INC-01 na listagem efetiva.

Não modifique tsconfigs.

Não introduza imports artificiais destinados exclusivamente a incluir arquivos na compilação.

Se houver erro causado pelas novas specs, corrija-o dentro de SR-A.

Se a resolução exigir alteração funcional ou fora do escopo, interrompa e reporte.

## 18. Testes diagnósticos direcionados

Execute separadamente as três specs, utilizando o comando existente do projeto.

Para diagnóstico funcional isolado, desative a cobertura nessa execução específica, sem modificar a configuração Jest:

```powershell
npm test -- --runTestsByPath src/app/features/retorno-consolidado/domain/retorno-consolidado.helpers.spec.ts --coverage=false
```

```powershell
npm test -- --runTestsByPath src/app/features/retorno-consolidado/config/retorno-consolidado-http.config.spec.ts --coverage=false
```

```powershell
npm test -- --runTestsByPath src/app/services/retorno-consolidado/retorno-consolidado.service.spec.ts --coverage=false
```

Preserve imediatamente a saída e os artefatos gerados por cada execução antes que outra execução possa sobrescrevê-los.

Registre:

- Código de saída.
- Suites executadas.
- Testes aprovados.
- Testes reprovados.
- Testes não executados.
- Diagnósticos.
- Associação com os grupos residuais.

Considere a configuração `bail` existente.

Se ela impedir a execução de todos os casos diagnósticos necessários, utilize seleção nominal de testes por `--testNamePattern` ou opção de execução compatível que não altere arquivos de configuração.

Registre os comandos adicionais e sua finalidade.

Não utilize seleção de testes para ocultar falhas.

## 19. Execução diagnóstica combinada

Execute:

```powershell
npm test -- --runTestsByPath src/app/features/retorno-consolidado/domain/retorno-consolidado.helpers.spec.ts src/app/features/retorno-consolidado/config/retorno-consolidado-http.config.spec.ts src/app/services/retorno-consolidado/retorno-consolidado.service.spec.ts --coverage=false
```

Registre o resultado real.

Se houver falha normativa de C03/C04:

- Preserve a falha.
- Preserve as asserções.
- Identifique os testes efetivamente executados.
- Não declare aprovação integral das três specs.
- Não modifique SR-B.

Não interprete falha esperada para diagnóstico como aprovação do teste.

## 20. Limites das validações neste primeiro momento

A finalidade desta atividade é complementar SR-A e produzir evidência para a decisão sobre SR-B.

As seguintes validações de encerramento permanecem obrigatórias para a conclusão futura do SR-01:

- Cobertura individual direcionada dos quatro executáveis.
- Cobertura mínima de 80% por arquivo e métrica aplicável.
- Regressão integral.
- Ambos os builds.
- Validação final LCOV/XML.
- Revisão técnica independente.

Não execute a bateria final de encerramento nesta atividade.

Não declare essas validações dispensadas.

Os testes diagnósticos sem cobertura não substituem os critérios de cobertura aprovados.

Se nenhuma incompatibilidade funcional for encontrada, apresente essa conclusão e aguarde autorização para a etapa de validação final.

## 21. SR01-07 — Preservação das evidências diagnósticas

Preserve separadamente as evidências de cada execução realizada.

Para cada artefato efetivamente produzido, registre:

- Identificador da execução.
- Comando associado.
- Código de saída.
- Nome do artefato.
- Tamanho em bytes.
- SHA-256.
- Resultado da validação estrutural.
- Limitações identificadas.

Para XML naturalmente regenerado, verifique:

- Sintaxe XML.
- Elemento raiz esperado.
- Presença de fechamento válido.
- Ausência de U+0000.
- Correspondência possível com a execução identificada.
- Presença dos resultados efetivamente produzidos.

Se algum comando não produzir LCOV ou XML, registre a ausência.

Não associe artefatos antigos a uma nova execução sem evidência.

Não exija igualdade binária entre relatórios naturalmente produzidos por execuções diferentes.

Não altere manualmente os artefatos.

A complementação diagnóstica de SR01-07 não constitui encerramento de SAN-08.

## 22. Controle de integridade final — SR-G2A

Ao concluir o primeiro momento:

1. Recalcule tamanho e SHA-256 dos dez arquivos.
2. Recalcule tamanho e SHA-256 do HTML legado.
3. Compare com SR-G0.
4. Identifique as alterações efetivas das três specs.
5. Confirme que SR-B permaneceu inalterada.
6. Confirme que SR-C permaneceu inalterada.
7. Confirme que o HTML legado permaneceu inalterado.
8. Registre o estado Git final.
9. Identifique os artefatos naturalmente regenerados.
10. Identifique eventuais alterações externas ao escopo.

Apresente uma tabela individual contendo:

- Caminho.
- Categoria.
- Bytes iniciais.
- SHA-256 inicial.
- Bytes finais.
- SHA-256 final.
- Alteração autorizada ou preservação comprovada.

Qualquer divergência não autorizada deverá ser reportada como impedimento.

Não utilize apenas `git diff` como comprovação de preservação dos arquivos não rastreados ou ignorados.

## 23. Matriz residual de resultados

Apresente individualmente:

| Item | Grupo |
|---|---|
| SR01-01 | H15 |
| SR01-02 | C03 |
| SR01-03 | C04 |
| SR01-04 | S01 |
| SR01-05 | S04 |
| SR01-06 | S12 |
| SR01-07 | SAN-08 |

Para cada item, registre:

- Pendência anterior.
- Requisito aprovado.
- Alteração realizada.
- Testes correspondentes.
- Resultado executável.
- Evidência preservada.
- Necessidade de alteração funcional.
- Estado atual.
- Pendências para encerramento.

Utilize classificações objetivas:

- COMPROVADO NOS TESTES DIAGNÓSTICOS.
- INCOMPATIBILIDADE FUNCIONAL CONFIRMADA.
- PARCIALMENTE COMPROVADO.
- NÃO COMPROVADO.
- BLOQUEADO POR IMPEDIMENTO.

Não declare encerramento formal de qualquer pendência.

## 24. Proposta de alteração SR-B

Somente se houver incompatibilidade funcional confirmada, apresente uma proposta para autorização posterior contendo:

- Arquivo funcional afetado.
- Requisito normativo violado.
- Testes diagnósticos que demonstram a incompatibilidade.
- Resultado esperado.
- Resultado atual.
- Causa identificada.
- Menor alteração funcional necessária.
- Comportamentos que deverão permanecer preservados.
- Testes que deverão ser repetidos.
- Riscos de regressão.
- Critérios de aceitação.

Não aplique a proposta.

Se a resolução exigir alteração fora de SR-B, não amplie o escopo. Reporte a necessidade de decisão complementar.

## 25. Restrições absolutas

Não está autorizado:

- Alterar `retorno-consolidado-http.config.ts`.
- Alterar arquivos funcionais.
- Alterar DTO, modelos, contratos ou helpers funcionais.
- Alterar o serviço HTTP.
- Alterar HTML legado.
- Alterar AppModule, rotas ou environments.
- Alterar configurações Angular, TypeScript, Jest ou Sonar.
- Alterar reporter.
- Alterar dependências ou lockfiles.
- Instalar dependências.
- Alterar `approvals.md` ou planos aprovados.
- Criar novos documentos de planejamento.
- Alterar instruções, agentes ou skills.
- Realizar chamadas HTTP reais.
- Alterar contratos do backend.
- Introduzir Query, Gateway, Store, interceptor ou fixtures.
- Implementar interface gráfica.
- Implementar download no navegador.
- Executar INC-02 a INC-06.
- Executar commit ou push.
- Executar reset, clean, checkout, restore ou operações destrutivas.
- Encerrar formalmente MC01-P02.
- Aprovar INC-01.
- Iniciar A5 ou A6.

A autorização limita-se a SR-A, controles de integridade, compilação sem emissão, testes diagnósticos e preservação das evidências correspondentes.

## 26. Relatório final obrigatório

Apresente:

1. Resumo executivo.
2. Autorização expressa aplicada.
3. Documentos consultados.
4. Estado inicial do workspace.
5. Resultado SR-G0.
6. Tabela completa de integridade inicial.
7. Evidências anteriores preservadas.
8. Arquivos modificados.
9. Alterações H15.
10. Alterações C03.
11. Alterações C04.
12. Alterações S01.
13. Alterações S04.
14. Alterações S12.
15. Preservação dos demais grupos.
16. Resultado SR-G1.
17. Resultados da compilação.
18. Comandos e resultados diagnósticos individuais.
19. Resultado diagnóstico combinado.
20. Falhas normativas confirmadas.
21. Evidências SR01-07.
22. Resultado SR-G2A.
23. Tabela completa de integridade final.
24. Matriz SR01-01 a SR01-07.
25. Proposta SR-B, se necessária.
26. Pendências remanescentes.
27. Ressalvas de ambiente.
28. Operações não realizadas.
29. Parecer final.

Preserve as ressalvas anteriores relativas a Node.js, timers, orçamento de bundle, CommonJS e Quality Gate SonarQube.

Não atribua causalidade sem evidência.

Não declare aprovado o Quality Gate SonarQube.

## 27. Parecer final e interrupção obrigatória

Utilize exclusivamente o parecer correspondente ao resultado efetivo:

**SR-A EXECUTADA — INCOMPATIBILIDADE FUNCIONAL CONFIRMADA — AGUARDANDO AUTORIZAÇÃO ESPECÍFICA DE SR-B.**

Ou:

**SR-A EXECUTADA — INCOMPATIBILIDADE FUNCIONAL NÃO CONFIRMADA — AGUARDANDO DECISÃO SOBRE VALIDAÇÃO FINAL.**

Ou:

**SR-A EXECUTADA PARCIALMENTE — PENDÊNCIAS REMANESCENTES.**

Ou:

**SR-A BLOQUEADA — INTEGRIDADE INICIAL NÃO CONFIRMADA.**

Ou:

**SR-A BLOQUEADA — IMPEDIMENTO TÉCNICO IDENTIFICADO.**

Em todos os casos, preserve:

**SR-B NÃO AUTORIZADA.**

**SR-01 NÃO ENCERRADO.**

**MC01-P02 COM ENCERRAMENTO FORMAL PENDENTE.**

**INC-01 NÃO APROVADO.**

**INC-02 A INC-06 BLOQUEADOS.**

**A4 EM ANDAMENTO.**

**A5 E A6 PENDENTES.**

Encerre após apresentar o relatório.

Não prossiga automaticamente para SR-B ou para as validações finais.