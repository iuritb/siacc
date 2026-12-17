# 33 — Execução SR-B e conclusão técnica do saneamento residual SR-01

## 1. Contexto e autorização expressa

HU: STRY00144093 — Tela de consulta e Download de arquivo consolidado CNAB no HUB.

Etapa: A4.

Incremento: INC-01.

Atividade: segundo momento da execução do saneamento residual SR-01, conforme plano v0.2 aprovado.

O responsável concedeu a seguinte autorização expressa em 16/12/2026:

> Autorizo especificamente a alteração funcional SR-B da STRY00144093, limitada à correção normativa de C03 em retorno-consolidado-http.config.ts, condicionada à confirmação da integridade inicial pós-SR-A. Autorizo também a resolução de RA-01 a RA-03 e a execução das validações finais previstas no plano residual SR-01 v0.2. Todos os demais comportamentos aprovados e arquivos protegidos deverão ser preservados. INC-01 permanece não aprovado até revisão técnica independente e nova aprovação expressa. INC-02 a INC-06 permanecem bloqueados.

Esta autorização não representa aprovação do INC-01 nem autorização para iniciar outro incremento.

## 2. Documentação normativa

Antes de qualquer alteração ou execução, consultar:

- `.github/copilot-instructions.md`;
- instruções específicas aplicáveis de Angular, TypeScript, arquitetura, testes, desenvolvimento de features e integração backend;
- documentação arquitetural e de fluxo de desenvolvimento;
- skills `feature-implementation`, `acceptance-validation` e `api-integration`;
- `docs/work-items/STRY00144093/approvals.md`;
- `docs/work-items/STRY00144093/inc-01-implementation-plan.md`;
- `docs/work-items/STRY00144093/inc-01-sanitation-plan.md`;
- `docs/work-items/STRY00144093/inc-01-residual-sanitation-plan.md`;
- contrato backend e divergências aplicáveis;
- relatório da atividade 32 e evidências diagnósticas preservadas.

O plano residual v0.2 permanece vigente.

Não criar uma nova versão do plano.

Em caso de conflito material entre as referências normativas, interromper a atividade e reportar o conflito.

## 3. Resultado da revisão do primeiro momento

A revisão do SR-A apresentou o seguinte parecer:

SR-A EXECUTADA COM RESSALVAS — INCOMPATIBILIDADE FUNCIONAL C03 DEMONSTRADA — CORREÇÃO SR-B NECESSÁRIA.

Resultados diagnósticos reportados:

- Helpers: 119/119 testes aprovados.
- Configuração HTTP: 31/35 testes aprovados.
- Serviço HTTP: 28/28 testes aprovados.
- Total individual: 178/182 testes aprovados.
- Compilação TypeScript sem emissão: exit 0.
- Dez arquivos do INC-01 alcançados pela compilação.

A execução combinada foi interrompida pelo comportamento de `bail` após as quatro falhas de C03.

As quatro falhas correspondem à rejeição indevida de espaços externos comuns em URLs válidas.

A revisão direta das specs confirmou o atendimento de H15, S01, S04 e S12.

Foram identificadas três ressalvas adicionais:

- RA-01: C04 verifica a classe ErroTecnicoConsolidado, mas não verifica explicitamente a classificação `configuration`.
- RA-02: a tabela de integridade apresentou hashes abreviados.
- RA-03: as evidências diagnósticas preservadas precisam ser disponibilizadas e relacionadas às respectivas execuções.

SR01-07 e SAN-08 permanecem pendentes de validação final.

## 4. SR-G0B — Integridade inicial obrigatória

Antes de editar arquivos, executar testes, compilar, executar builds ou regenerar artefatos:

1. Identificar branch, HEAD, estado Git completo, alterações preexistentes, arquivos não rastreados e arquivos relevantes ignorados.
2. Identificar as versões efetivas de Node.js e npm.
3. Calcular tamanho em bytes e SHA-256 integral dos dez arquivos do INC-01 e do HTML legado protegido.
4. Comparar individualmente os resultados com as referências pós-SR-A abaixo.
5. Identificar e preservar os artefatos existentes e as evidências diagnósticas anteriores.
6. Confirmar que a autorização específica SR-B é aplicável ao estado atual.

Branch de referência:

`feat/prototipo-consolidado`

HEAD de referência:

`ac858fca49ae4aab4d92b583eb936b42e30f9d16`

### 4.1. Referências de integridade pós-SR-A

Os caminhos abaixo são relativos à raiz do repositório.

| Arquivo | Bytes | SHA-256 |
|---|---:|---|
| src/app/features/retorno-consolidado/domain/retorno-consolidado-dto.model.ts | 364 | 2CB2B62953A2DA483A93F4C4356891D6D213E35F4BA5E0D1FB0EDB2BDAF3DA54 |
| src/app/features/retorno-consolidado/domain/retorno-consolidado.model.ts | 353 | A3C725ECF4B3842BC8DD4FFB70DB7FB6E6DA5F0C5B3B039264E802341DBF0E49 |
| src/app/features/retorno-consolidado/domain/retorno-consolidado.contracts.ts | 539 | BD1FB7A7CA67245F7A641B64C5498E23249D4F6C4B328EC2B7CDD0CBD092B188 |
| src/app/features/retorno-consolidado/domain/retorno-consolidado-error.model.ts | 176 | 9B776014B7B17C7A621BCFAFC0BF88A2860135319841A89560E740810916AC24 |
| src/app/features/retorno-consolidado/domain/retorno-consolidado.helpers.ts | 7580 | A728F618473C9A538160D595A6D321F2CB22CA38DB19D316CBCFF16A1F1A64FF |
| src/app/features/retorno-consolidado/domain/retorno-consolidado.helpers.spec.ts | 11268 | 81B939AA68B5C630E81609C4A2667A88275DB853528308F06E24B4A6CEB165C6 |
| src/app/features/retorno-consolidado/config/retorno-consolidado-http.config.ts | 2269 | C3B77ACEDFE896C43FFFE33A26BBD1E2D54F68603C0120CA8190B0675688E457 |
| src/app/features/retorno-consolidado/config/retorno-consolidado-http.config.spec.ts | 5008 | 4EF55D496B6C694BF87BEAE8E86571C360A3A5139B054F5BE2075B1D64F625AE |
| src/app/services/retorno-consolidado/retorno-consolidado.service.ts | 1603 | 05069F40B88F50D75AE38DDBDA853F6830FCE612648C7F262E5620A8FB99A743 |
| src/app/services/retorno-consolidado/retorno-consolidado.service.spec.ts | 13772 | 22BFEED7D9E290D49AC3AE64F1A915C8F0C72E60FF07944E8303D9C58E4BC813 |
| src/app/pages/relatorioremessa/relatorioremessa.component.html | 25703 | CA70D71005AEC8270498797652EA7CBA18488276BEBE2FBFCDBF90F3EF336893 |

As referências dos três specs correspondem ao estado pós-SR-A. As referências dos demais arquivos correspondem aos estados históricos protegidos.

Não substituir referências esperadas por valores observados para obter artificialmente a aprovação do controle.

Qualquer divergência de integridade nos arquivos acima deve bloquear a execução até manifestação expressa do responsável.

### 4.2. Preservação das evidências anteriores

Localizar as evidências preservadas durante a atividade 32.

Referências dos artefatos anteriores ao SR-A:

| Artefato | Bytes | SHA-256 |
|---|---:|---|
| LCOV | 329980 | 90D5CFFB58044578BC89DE890F10BD4ED7B4A747181AB50D2EBF198F8DC8EB87 |
| XML | 424878 | 35EFC3E8A0133E552896A43EF3597111D3B08582DE0E3FE08FFC552DCF936DDF |

Referências dos XMLs diagnósticos SR-A:

| Artefato | Bytes | SHA-256 |
|---|---:|---|
| XML helpers | 9332 | BACD185C849B5F1F5F3119D7328BBA5D6DDEC3295371F96810BCD5D7EDD16DD8 |
| XML config | 12119 | 70606E1CD01EDB55CAD16B4427C70BB3C3CD4B8AC4F30C85318E11DF8DC54854 |
| XML service | 3603 | DD047C222E5533C9B234C63A3CA8D3A51DEA837C14D388907C41CE5BC6309021 |
| XML combinado | 21286 | 8D4419CF1003130CAD85BEF46AD718FADFD83FAE05D317ED6F337EFCC54ABB37 |

Preservar também as saídas brutas dos testes diagnósticos.

Não regenerar evidências históricas para simular correspondência com uma execução anterior.

Caso alguma evidência histórica esteja indisponível, registrar explicitamente a limitação, sem inventar conteúdo ou valores.

O LCOV existente durante os testes diagnósticos com `--coverage=false` não constitui evidência de cobertura dessas execuções.

## 5. Escopo autorizado

### 5.1. Categoria SR-B

Autorizada exclusivamente a correção funcional mínima em:

`src/app/features/retorno-consolidado/config/retorno-consolidado-http.config.ts`

Finalidade exclusiva: corrigir a incompatibilidade normativa C03 demonstrada durante o SR-A.

### 5.2. Categoria SR-A

Autorizada a complementação de RA-01 em:

`src/app/features/retorno-consolidado/config/retorno-consolidado-http.config.spec.ts`

Os demais specs devem permanecer no estado pós-SR-A, salvo necessidade estritamente demonstrada dentro do escopo aprovado. Qualquer necessidade adicional deve ser reportada antes de sua aplicação.

Não realizar refatorações cosméticas.

### 5.3. Categoria SR-C

Permanece integralmente protegida.

Preservar:

- DTO;
- modelo;
- contratos;
- modelo de erro;
- helpers funcionais;
- serviço HTTP;
- HTML legado;
- demais arquivos externos ao escopo autorizado.

Não alterar configurações globais, dependências, scripts, reporters, ambientes, arquitetura ou infraestrutura.

## 6. Correção funcional SR-B

Inspecionar a implementação existente antes de definir a alteração.

A incompatibilidade reportada está relacionada à rejeição antecipada de espaços externos comuns, antes da normalização prevista pelo contrato.

Implementar a menor alteração funcional suficiente para:

1. Rejeitar caracteres de controle presentes na entrada original, inclusive quando posicionados nas extremidades.
2. Normalizar espaços externos comuns.
3. Rejeitar entradas vazias após a normalização.
4. Validar a estrutura da URL normalizada conforme as regras existentes e aprovadas.
5. Preservar o contexto da URL.
6. Remover todas as barras finais.
7. Retornar a base normalizada.

Não ampliar a aceitação de caracteres de controle ou outras entradas anteriormente proibidas.

Não utilizar uma normalização que elimine silenciosamente caracteres de controle antes da respectiva validação.

Preservar a rejeição de:

- placeholders;
- URLs relativas;
- protocolos não permitidos;
- hosts ausentes ou inválidos;
- credenciais;
- query strings;
- delimitador vazio de query;
- fragmentos;
- delimitador vazio de fragmento;
- backslash;
- espaços internos;
- caracteres de controle;
- U+0000;
- demais entradas inválidas previstas no plano.

Preservar integralmente:

- factory root;
- InjectionToken;
- origem da configuração;
- validação tardia;
- classificação dos erros;
- ausência de fallback;
- composição dos endpoints;
- contrato público;
- comportamento lazy;
- integração com o serviço HTTP existente.

Não alterar o serviço para contornar uma falha da configuração.

Não introduzir dependências.

Não enfraquecer os quatro testes C03 que demonstraram a incompatibilidade.

## 7. Resolução de RA-01

Complementar a matriz C04 para verificar explicitamente, em cada caso inválido:

- ocorrência efetiva do erro;
- instância de ErroTecnicoConsolidado;
- classificação `kind === 'configuration'`.

A asserção deve falhar caso nenhuma exceção seja produzida.

Não substituir a verificação da classe por uma verificação exclusiva da mensagem.

Preservar todos os casos existentes.

Preservar o rótulo seguro do caso U+0000 e o valor real submetido ao validador.

Não modificar o reporter ou editar XML manualmente.

## 8. SR-G1B — Controle de escopo

Após as alterações e antes das validações finais:

- identificar as alterações efetivamente realizadas;
- apresentar o diff funcional;
- apresentar o diff da complementação RA-01;
- confirmar que somente os arquivos autorizados foram modificados manualmente;
- comparar os hashes dos arquivos protegidos com as referências pós-SR-A;
- confirmar a preservação dos demais specs;
- distinguir alterações manuais de artefatos gerados automaticamente.

Como os arquivos do INC-01 podem permanecer não rastreados, não utilizar exclusivamente `git diff` como evidência de preservação.

Utilizar também comparação de conteúdo, tamanhos e hashes.

Não executar `git add` apenas para produzir evidências de diff.

Qualquer alteração indevida deve bloquear a continuidade.

## 9. Validações finais obrigatórias

Executar as validações previstas no plano residual v0.2, preservando as evidências de cada execução antes de iniciar outra que possa sobrescrevê-las.

### 9.1. Compilação TypeScript

Executar:

```bash
npx --no-install tsc --noEmit -p tsconfig.spec.json
```

```bash
npx --no-install tsc --noEmit --listFiles -p tsconfig.spec.json
```

Registrar:

- comandos efetivamente executados;
- códigos de saída;
- diagnósticos;
- presença individual dos dez arquivos do INC-01 na listagem efetiva.

Não apresentar somente a afirmação genérica de que dez arquivos foram alcançados.

### 9.2. Testes direcionados

Executar:

```bash
npm test -- --runTestsByPath src/app/features/retorno-consolidado/domain/retorno-consolidado.helpers.spec.ts src/app/features/retorno-consolidado/config/retorno-consolidado-http.config.spec.ts src/app/services/retorno-consolidado/retorno-consolidado.service.spec.ts --coverage=false
```

Todos os testes devem passar.

A referência diagnóstica é de 182 testes distribuídos entre as três specs.

Qualquer diferença na quantidade deve ser explicada, sem redução indevida dos casos aprovados.

Demonstrar especificamente a aprovação dos quatro casos C03 anteriormente reprovados.

Demonstrar a aprovação da matriz C04 com as asserções complementadas.

Preservar a saída completa e o XML correspondente.

### 9.3. Cobertura direcionada

Executar:

```bash
npm test -- --runTestsByPath src/app/features/retorno-consolidado/domain/retorno-consolidado.helpers.spec.ts src/app/features/retorno-consolidado/config/retorno-consolidado-http.config.spec.ts src/app/services/retorno-consolidado/retorno-consolidado.service.spec.ts --collectCoverageFrom=src/app/features/retorno-consolidado/domain/retorno-consolidado-error.model.ts --collectCoverageFrom=src/app/features/retorno-consolidado/domain/retorno-consolidado.helpers.ts --collectCoverageFrom=src/app/features/retorno-consolidado/config/retorno-consolidado-http.config.ts --collectCoverageFrom=src/app/services/retorno-consolidado/retorno-consolidado.service.ts
```

Demonstrar cobertura mínima de 80% em cada métrica aplicável de cada arquivo executável:

- statements;
- branches;
- functions;
- lines.

Apresentar os percentuais individuais dos quatro arquivos.

Utilizar a saída textual do Jest para statements.

Utilizar os registros LF/LH, BRF/BRH e FNF/FNH do LCOV para complementar a comprovação das métricas correspondentes.

Não utilizar registros DA ou contagens de linhas como substitutos de statements.

Identificar explicitamente métricas não aplicáveis, com a respectiva justificativa.

Não confundir cobertura global com cobertura individual.

Preservar separadamente:

- saída textual integral;
- LCOV direcionado;
- XML direcionado;
- tamanhos;
- hashes SHA-256 integrais;
- identificação da execução de origem.

### 9.4. Regressão integral

Executar:

```bash
npm test
```

Registrar:

- código de saída;
- quantidade de suites;
- quantidade de testes;
- falhas;
- cobertura global;
- avisos;
- eventuais problemas de encerramento de workers.

A referência anterior é de 157 suites e 2924 testes aprovados.

As alterações de quantidade decorrentes dos novos testes SR-A e de RA-01 devem ser reconciliadas.

Não exigir artificialmente uma quantidade fixa se houver diferença legítima e demonstrada.

Preservar separadamente a saída integral, o LCOV e o XML da regressão.

### 9.5. Builds Angular

Executar:

```bash
npm run ng -- build
```

```bash
npm run build:single-spa:siacc-pixautomatico-frontend
```

Registrar códigos de saída, diagnósticos e avisos de cada execução.

Confirmar ausência de regressão NG5002.

Distinguir avisos históricos de novos problemas.

Não corrigir problemas externos ao escopo sem autorização.

## 10. Resolução de RA-02 e RA-03

### RA-02 — Integridade

Apresentar uma tabela completa dos dez arquivos do INC-01 e do HTML legado, contendo:

- caminho;
- categoria;
- tamanho inicial;
- SHA-256 inicial integral;
- tamanho final;
- SHA-256 final integral;
- estado Git inicial;
- estado Git final;
- resultado da comparação;
- justificativa para alterações autorizadas.

Não abreviar hashes.

### RA-03 — Evidências

Disponibilizar as evidências diagnósticas SR-A preservadas e as novas evidências finais.

Cada artefato deve possuir identificação inequívoca de sua execução de origem.

Não confundir:

- evidência histórica;
- evidência diagnóstica;
- evidência direcionada;
- evidência de cobertura direcionada;
- evidência de regressão integral.

Caso algum artefato histórico não possa ser recuperado, registrar a limitação de forma explícita.

## 11. SR01-07 e SAN-08

Validar os XMLs finais quanto a:

- existência;
- tamanho;
- SHA-256 integral;
- parsing XML bem-sucedido;
- raiz `testExecutions`;
- fechamento estrutural;
- ausência de U+0000;
- correspondência com a execução de origem.

Validar os LCOVs quanto a:

- existência;
- tamanho;
- SHA-256 integral;
- presença dos registros SF esperados;
- fechamento dos registros;
- contagens das métricas aplicáveis;
- correspondência com a execução de origem.

Não exigir igualdade de hashes entre XMLs de execuções independentes.

Não editar manualmente artefatos gerados.

Não declarar aprovação do Quality Gate SonarQube sem evidência de sua execução efetiva.

MC01-P02 deve receber parecer técnico fundamentado, mas seu encerramento formal permanece reservado ao responsável.

## 12. Matriz final de atendimento

Apresentar individualmente os 33 grupos:

- H01 a H15;
- C01 a C05;
- S01 a S13.

Para cada grupo, informar:

- requisito normativo;
- spec correspondente;
- localização dos testes;
- asserções relevantes;
- resultado observado;
- evidência;
- classificação de atendimento.

Demonstrar a preservação dos 27 grupos anteriormente atendidos e a resolução dos seis grupos residuais.

Apresentar também matrizes individuais para:

- SAN-01 a SAN-08;
- SR01-01 a SR01-07;
- RF-01 a RF-03;
- RA-01 a RA-03.

Não classificar um grupo como atendido exclusivamente porque a suite correspondente passou.

Relacionar o requisito à asserção que efetivamente o comprova.

## 13. SR-G2B — Integridade final

Após todas as validações:

1. Recalcular os tamanhos e hashes integrais dos dez arquivos do INC-01 e do HTML legado.
2. Comparar com o SR-G0B.
3. Confirmar a preservação dos arquivos protegidos.
4. Confirmar a preservação dos specs não abrangidos pela alteração RA-01.
5. Identificar as alterações autorizadas.
6. Identificar os artefatos regenerados.
7. Registrar branch, HEAD e estado Git final.
8. Confirmar ausência de operações não autorizadas.

Não utilizar ausência de diferenças em arquivos rastreados como única prova de integridade.

## 14. Critérios de conclusão técnica

A atividade somente poderá receber parecer técnico favorável para revisão independente quando:

- SR-G0B estiver confirmado;
- SR-G1B estiver confirmado;
- SR-G2B estiver confirmado;
- os quatro casos C03 estiverem aprovados;
- RA-01 estiver resolvida;
- RA-02 estiver resolvida;
- RA-03 estiver adequadamente comprovada;
- os 33 grupos estiverem atendidos;
- as três specs estiverem aprovadas;
- os dez arquivos estiverem alcançados pela compilação;
- a cobertura individual estiver atendida;
- a regressão integral estiver aprovada;
- ambos os builds estiverem aprovados;
- as evidências finais estiverem estruturalmente válidas;
- não houver regressões ou alterações indevidas.

Se algum critério não for atendido, reportar a pendência e seu impacto.

Não flexibilizar critérios para produzir um parecer favorável.

## 15. Registro documental

Após a execução, atualizar exclusivamente os registros de controle autorizados em:

- `docs/work-items/STRY00144093/approvals.md`;
- `docs/work-items/STRY00144093/inc-01-residual-sanitation-plan.md`.

Registrar a autorização específica, as atividades executadas, os resultados e as pendências.

Preservar o conteúdo normativo e o histórico das aprovações.

Não alterar a versão aprovada do plano.

Não registrar aprovação que não tenha sido concedida.

Se SR-G0B falhar, produzir somente o relatório de bloqueio, sem alterar os documentos.

## 16. Restrições permanentes

É proibido:

- iniciar INC-02 ou qualquer incremento posterior;
- executar A5 ou A6;
- realizar integração HTTP real;
- alterar arquivos protegidos;
- instalar ou atualizar dependências;
- alterar configurações globais;
- modificar scripts ou reporters;
- reduzir cobertura ou enfraquecer testes;
- editar manualmente LCOV ou XML;
- realizar commit, push, reset, stash ou operações destrutivas;
- declarar homologação de negócio;
- declarar aprovação do INC-01;
- encerrar formalmente MC01-P02;
- encerrar formalmente SR-01;
- declarar aprovação do Quality Gate sem evidência.

## 17. Relatório obrigatório

Produzir relatório estruturado contendo:

1. Resumo executivo.
2. Autorização expressa aplicada.
3. Documentação consultada.
4. Estado inicial.
5. Resultado SR-G0B.
6. Evidências anteriores preservadas.
7. Diagnóstico funcional C03.
8. Alteração SR-B realizada.
9. Resolução RA-01.
10. Diffs e controle de escopo.
11. Resultado SR-G1B.
12. Compilação TypeScript.
13. Testes direcionados.
14. Cobertura individual.
15. Regressão integral.
16. Builds.
17. Matriz dos 33 grupos.
18. Matrizes SAN, SR, RF e RA.
19. Validação LCOV/XML.
20. Inventário das evidências.
21. Resolução RA-02 e RA-03.
22. Resultado SR-G2B.
23. Parecer técnico sobre MC01-P02.
24. Pendências, limitações e avisos.
25. Operações não realizadas.
26. Parecer final.

Utilizar exclusivamente um dos pareceres:

- SR-01 TECNICAMENTE EXECUTADO — APTO À REVISÃO INDEPENDENTE.
- SR-01 TECNICAMENTE EXECUTADO COM PENDÊNCIAS — NÃO APTO À REVISÃO CONCLUSIVA.
- SR-01 BLOQUEADO.

Independentemente do parecer, preservar os estados:

- SR-01: aguardando revisão independente e decisão formal.
- MC01-P02: encerramento formal pendente.
- INC-01: NÃO APROVADO.
- INC-02 a INC-06: BLOQUEADOS.
- A4: EM ANDAMENTO.
- A5 e A6: PENDENTES.

Encerrar a atividade após apresentar o relatório e as evidências.

Aguardar nova manifestação expressa do responsável.