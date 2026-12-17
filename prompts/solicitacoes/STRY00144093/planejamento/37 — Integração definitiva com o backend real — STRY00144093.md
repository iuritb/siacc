# 37 — Integração definitiva com o backend real — STRY00144093

## 1. Objetivo

Concluir a integração real da funcionalidade Retorno Consolidado com o backend publicado no ambiente DES, utilizando o mecanismo oficial de autenticação e comunicação HTTP já empregado pelas funcionalidades existentes do SIACC.

Esta atividade complementa as atividades 34, 34.1, 35 e 36.

Aproveitar integralmente a implementação existente. Não reiniciar a feature, não repetir incrementos concluídos e não produzir um novo planejamento extenso.

Executar investigação, correção, testes e integração de maneira consolidada, interrompendo somente diante de bloqueador material ou necessidade de decisão fora do escopo autorizado.

## 2. Documentos de referência

Consultar os documentos vigentes da STRY00144093, especialmente:

- approvals.md;
- real-backend-integration-report.md;
- backend-contract.md;
- backend-divergences.md;
- integration-test-plan.md;
- feature-technical-design.md;
- decisões funcionais e arquiteturais aprovadas;
- resultados das atividades 34 a 36.

Preservar o histórico documental e considerar as decisões mais recentes para determinar o estado vigente.

A antecipação de A6 permanece autorizada, sem implicar aprovação formal de A4, A5 ou A6.

## 3. Novas evidências de integração

Foram obtidas capturas de chamadas reais bem-sucedidas dos endpoints existentes de Remessas no contexto autenticado do host SIACC DES.

A chamada GET de `/consulta/itemRemessa/{remessaId}` apresentou:

- HTTP 200 OK;
- Authorization: Bearer JWT;
- Content-Type da requisição: text/plain;
- Accept: */*;
- Content-Type da resposta: application/json;charset=UTF-8;
- Access-Control-Allow-Origin correspondente ao host SIACC DES;
- Access-Control-Allow-Credentials: false.

O JWT da chamada funcional contém o perfil ACC_MATRIZ em realm_access.roles.

A chamada anterior de Consolidados apresentou:

- GET `/consulta/consolidado/2026-12-16`;
- ausência observada do header Authorization;
- HTTP 403 Forbidden;
- resposta estruturada AcessoNegado.

Essas evidências demonstram uma diferença concreta na propagação da autenticação entre as chamadas.

A ausência do Bearer constitui a principal hipótese técnica a investigar, sem atribuir definitivamente a causa do 403 antes da validação.

Não utilizar, copiar, persistir ou reproduzir tokens provenientes de capturas de requisições.

## 4. Ressalvas da atividade 36

Tratar as seguintes ressalvas durante esta atividade:

RI-01 — A autenticação HTTP real de Consolidados não foi comprovada.

RI-02 — A configuração withCredentials: true não adiciona automaticamente Authorization: Bearer e pode ser incompatível com o comportamento CORS observado.

RI-03 — O componente pai RelatorioRemessaComponent permanece abaixo do critério aprovado de cobertura individual.

RI-04 — As correções funcionais e visuais realizadas na atividade 36 ainda dependem de confirmação em execução real.

Não declarar essas ressalvas resolvidas sem evidências.

## 5. Contrato real confirmado

Backend:

`environment.backendBatchRemessa`

URL DES confirmada:

`https://siacc-pixautomatico-batch-remessa-des.apps.nprd.caixa`

Resource:

`RemessaResource.java`

Path da classe:

`/consulta`

A classe utiliza @Authenticated e declara os esquemas de segurança SSO e LOGIN.

### Consulta de consolidados

GET `/consulta/consolidado/{data}`

- Data no formato yyyy-MM-dd.
- Retorno JSON.
- Lista de ConsolidadoConsultaDTO.
- HTTP 200 para consulta realizada, inclusive lista vazia.
- HTTP 400 para data inválida.
- HTTP 403 para ausência da autorização necessária.

### Download

GET `/consulta/consolidado/{id}/download`

- Identificador Long obtido na consulta.
- Retorno application/octet-stream.
- Content-Disposition com filename.
- HTTP 403 para ausência da autorização necessária.
- HTTP 404 quando o consolidado não é localizado.
- HTTP 400 para identificador nulo caso a requisição alcance o método nessa condição.

Ambos os endpoints utilizam a seguinte regra de autorização:

```java
private boolean usuarioMatriz() {
    ResponsavelDTO responsavel = tokenClient.usuario();
    return responsavel != null
        && responsavel.getPerfis() != null
        && responsavel.getPerfis().contains(ACC_MATRIZ);
}
```

Não alterar os endpoints confirmados.

Não criar rotas alternativas ou endpoints de detalhamento inexistentes.

Não utilizar endpoints de geração, alteração, exclusão ou reinicialização para preparar dados de teste.

## 6. Identificar o transporte autenticado existente

Rastrear o fluxo completo de uma consulta funcional de Remessas, desde o componente até a requisição enviada ao backend.

Investigar especialmente:

- RelatorioRemessaComponent;
- RelatorioService;
- SharedRequestHelperService;
- main.single-spa.ts;
- single-spa-props.ts;
- propriedades e serviços recebidos do host;
- interfaces relacionadas ao contexto autenticado;
- chamadas fetch e HttpClient;
- eventuais interceptors ou adaptadores;
- mecanismo efetivo de renovação e propagação da autenticação.

Identificar precisamente em qual ponto o header Authorization é adicionado às chamadas existentes.

Distinguir:

1. Fonte das permissões do usuário.
2. Fonte oficial da credencial de acesso.
3. Transporte responsável pelo envio da credencial.
4. Mecanismo de atualização da credencial.

O objeto tokenParsed utilizado para verificar permissões não deve ser tratado como se fosse automaticamente o access token.

Não inferir nomes de propriedades, chaves de armazenamento ou serviços de autenticação sem verificar o código existente.

Se o mecanismo de autenticação estiver encapsulado em um transporte fornecido pelo host, reutilizar esse transporte conforme sua interface oficial.

Se a origem da autenticação estiver fora do código disponível, documentar a dependência e solicitar somente a informação técnica estritamente necessária.

## 7. Corrigir a camada HTTP de Consolidados

Adaptar RetornoConsolidadoService e, quando necessário, seus adaptadores imediatos para utilizar o mesmo mecanismo autenticado empregado pelas chamadas funcionais de Remessas.

Preservar:

- contratos públicos da feature, sempre que tecnicamente possível;
- Query;
- Store baseada em Signals;
- validação do DTO;
- tratamento de erros;
- cancelamento de requisições;
- proteção contra respostas obsoletas;
- recebimento de conteúdo binário;
- tratamento seguro de nomes de arquivos.

Não impor fetch ou HttpClient como solução antecipada.

A escolha deverá decorrer da investigação do mecanismo oficial.

Caso seja necessário substituir o transporte atual por fetch autenticado, preservar o comportamento reativo e garantir cancelamento efetivo por AbortController ou mecanismo equivalente compatível com o transporte utilizado.

Reavaliar withCredentials: true.

Remover essa configuração se ela não fizer parte do mecanismo oficial necessário à integração.

Não manter uma configuração de credenciais incompatível com o CORS efetivamente observado.

Garantir que o Bearer seja enviado exclusivamente ao backend autorizado, por meio do mecanismo oficial, sem propagação indiscriminada para outros destinos.

Não criar um interceptor global desnecessário.

Não implementar autenticação paralela, login próprio ou renovação independente de tokens.

Não utilizar tokens fixos, credenciais extraídas de capturas ou permissões artificiais.

## 8. Preservar autorização e comportamento funcional

Manter as correções da atividade 36:

- Aba Consolidados disponível exclusivamente para ACC_MATRIZ.
- Aba oculta quando o contexto não confirmar autorização.
- Consulta automática ao acessar a aba.
- Consulta automática após alteração da data.
- Atualização manual.
- Estado de data independente de Remessas.
- Data inicial correspondente ao dia atual.
- Limpeza da seleção em nova consulta.
- Card Retorno Consolidado somente após seleção explícita.
- Cancelamento das operações quando houver perda de autorização.
- Retorno à aba Remessas após perda de acesso.
- Preservação do bloqueio decorrente de 403 no contexto autenticado rejeitado.
- Preservação integral da aba Remessas.

Verificar se o contexto de autenticação pode ser disponibilizado ou atualizado após a inicialização do componente.

Não depender exclusivamente de uma leitura prematura de permissões se o mecanismo oficial disponibilizar atualizações posteriores.

Não reabilitar automaticamente um contexto rejeitado pelo backend.

Distinguir falha de autenticação, ausência de autorização, falha de transporte e erro contratual.

## 9. Execução funcional exclusivamente real

A execução normal da funcionalidade deverá consultar exclusivamente o backend real.

Garantir:

- ausência de card de simulação;
- ausência de checkbox ou seletor de cenários;
- ausência de fixtures apresentadas como dados reais;
- ausência de fallback automático para mocks;
- ausência de headers exclusivos de simulação nas chamadas reais;
- ausência de ativação residual da simulação por configurações antigas da interface.

Preservar os mocks necessários aos testes automatizados.

A infraestrutura exclusiva de desenvolvimento, se mantida, deverá permanecer isolada, explicitamente desativada no fluxo funcional real e ausente do artefato produtivo.

Não remover testes existentes apenas porque a integração real está disponível.

## 10. Validar consulta real

No contexto oficial de uma sessão autenticada com ACC_MATRIZ, validar:

1. Abertura da aba Consolidados.
2. Disparo automático da consulta.
3. URL correta.
4. Método GET.
5. Presença do mecanismo oficial de autenticação.
6. Ausência de headers exclusivos de simulação.
7. Resultado HTTP 200.
8. Content-Type da resposta.
9. Estrutura efetiva do JSON.
10. Apresentação dos registros retornados.
11. Tratamento de lista vazia.
12. Alteração de data.
13. Atualização manual.
14. Seleção explícita de um registro.
15. Exibição dos cinco campos do card Retorno Consolidado.

Não considerar um HTTP 200 com lista vazia suficiente para comprovar a serialização dos campos de um registro.

Não considerar respostas de Remessas equivalentes às respostas de Consolidados.

Registrar somente evidências efetivamente observadas.

Caso o agente não disponha de uma sessão oficial autenticada, concluir todas as correções possíveis e fornecer um procedimento manual objetivo para a validação restante.

Não realizar novas chamadas anônimas repetitivas para tentar comprovar integração autenticada.

## 11. Validar o DTO real

Comparar a resposta efetivamente recebida de Consolidados com o contrato aprovado:

- id;
- nomeArquivo;
- tipoArquivo;
- situacao;
- dataHoraProcessamento;
- dataHoraSituacao;
- convenio;
- sequencial.

Verificar:

- tipos efetivamente serializados;
- nulabilidades;
- campos ausentes;
- formatos de LocalDateTime;
- formatos de LocalTime;
- segurança numérica dos identificadores;
- valores efetivos de tipoArquivo e situacao.

Ajustar a validação somente quando houver evidência contratual suficiente.

Não enfraquecer a validação indiscriminadamente para aceitar qualquer payload.

Não fabricar a data da situação quando o backend retornar somente horário.

Não inferir Tipo de Remessa a partir de tipoArquivo sem equivalência contratual confirmada.

Não substituir RETORNADO por DISPONÍVEL sem decisão funcional fundamentada.

## 12. Validar download real

Utilizar exclusivamente identificadores retornados por uma consulta real autorizada.

Validar:

- autenticação oficial;
- endpoint correto;
- HTTP 200;
- conteúdo binário;
- Content-Type;
- disponibilidade de Content-Disposition para leitura pelo JavaScript;
- nome do arquivo;
- conteúdo não vazio, quando exigido pelo contrato;
- ausência de resposta JSON ou HTML interpretada como CNAB;
- disparo do download;
- revogação de object URL;
- tratamento de erros;
- feedback coerente ao usuário.

Preservar a prioridade aprovada de identificação do nome:

1. filename* válido;
2. filename válido;
3. nomeArquivo válido proveniente do DTO;
4. erro seguro quando não houver nome válido.

Não presumir que Content-Disposition esteja acessível ao JavaScript apenas porque aparece nas ferramentas de rede do navegador.

Verificar eventual necessidade de Access-Control-Expose-Headers no backend ou gateway.

Não alterar o backend nesta atividade.

Validar separadamente CNAB-750 e CNAB-150, conforme registros reais disponíveis.

Não declarar ambos os formatos validados quando somente um tiver sido observado.

Não introduzir bloqueios artificiais por formato ou situação.

## 13. Preservar e verificar o layout

Confirmar as correções da atividade 36 no contexto do host SIACC:

- largura integral do container útil;
- ausência de controles de simulação;
- distribuição adequada da tabela;
- alinhamento dos controles de data e atualização;
- apresentação do card funcional;
- ausência de invasão do menu lateral;
- preservação da interface de Remessas.

Investigar eventuais restrições de largura impostas por containers ancestrais caso a largura local de 100% não seja suficiente.

Realizar apenas ajustes diretamente relacionados aos problemas observados.

Não introduzir novos elementos funcionais sem necessidade.

## 14. Testes obrigatórios

Atualizar os testes do transporte HTTP para validar o mecanismo efetivamente adotado, não apenas withCredentials.

Cobrir:

- obtenção da autenticação pelo mecanismo oficial;
- propagação da autenticação na consulta;
- propagação da autenticação no download;
- ausência de contexto autenticado;
- renovação de contexto, quando aplicável;
- ausência de envio de credenciais para destinos não autorizados;
- erros 401 e 403;
- falhas de rede;
- cancelamento;
- respostas obsoletas;
- validação do JSON;
- recebimento binário;
- ausência de simulação no fluxo real;
- regressão de Remessas.

Utilizar credenciais exclusivamente fictícias nos testes.

Manter o critério de cobertura mínima de 80% em cada métrica aplicável de cada arquivo executável criado ou alterado.

Tratar a ressalva RI-03 do componente pai com testes comportamentais relevantes, sem refatorar responsabilidades legadas apenas para elevar cobertura.

Se o critério não puder ser atendido dentro do escopo, apresentar a pendência quantitativa e não presumir sua dispensa.

## 15. Validação técnica

Executar:

- TypeScript de aplicação sem emissão;
- TypeScript de testes sem emissão;
- listagem efetiva dos arquivos compilados;
- testes direcionados;
- cobertura individual;
- regressão integral Jest;
- build Angular;
- build produtivo Single-SPA;
- verificação de isolamento produtivo da simulação;
- validação sintática do XML de testes;
- verificação binária de ausência de caracteres NUL;
- registro dos artefatos LCOV e XML.

Utilizar como referência os resultados da atividade 36:

- 162 suites aprovadas;
- 3014 testes aprovados;
- builds aprovados;
- cobertura global de linhas de 84,68%.

Justificar as diferenças após a implementação.

Não modificar thresholds, exclusões de cobertura ou configurações de qualidade para obter aprovação artificial.

## 16. Divergências contratuais

Reavaliar D-01 a D-06 exclusivamente com base em novas evidências reais ou contratuais.

Preservar como pendentes as divergências que não puderem ser comprovadamente resolvidas.

Distinguir:

- implementação frontend concluída;
- integração HTTP comprovada;
- disponibilidade real de dados;
- funcionamento real do download;
- validação de cada formato CNAB;
- aderência integral aos critérios de aceitação.

Não confundir essas condições.

## 17. Documentação

Atualizar os documentos existentes:

- real-backend-integration-report.md;
- backend-contract.md, se houver confirmação ou alteração contratual;
- backend-divergences.md, se houver novas evidências;
- approvals.md, exclusivamente para registro técnico e estado vigente;
- demais documentos diretamente afetados, quando necessário.

Registrar:

- mecanismo oficial de autenticação identificado;
- causa comprovada ou hipótese remanescente do HTTP 403;
- decisão sobre o transporte;
- decisão sobre withCredentials;
- correções RI-01 a RI-04;
- evidências reais sanitizadas;
- resultados dos testes;
- pendências externas.

Preservar o histórico das atividades anteriores.

Não incluir tokens, cookies, credenciais, identificadores pessoais ou conteúdo bancário sensível nos documentos.

## 18. Restrições

- Preservar Angular 16.
- Preservar a arquitetura aprovada.
- Não introduzir dependências.
- Não alterar o backend.
- Não executar operações mutáveis no backend.
- Não flexibilizar ACC_MATRIZ.
- Não contornar SSO, autenticação ou autorização.
- Não desabilitar mecanismos de segurança do navegador.
- Não realizar refatorações globais.
- Não enfraquecer testes.
- Não executar commit, push ou publicação.
- Não realizar operações destrutivas.
- Não iniciar A5.
- Não declarar aprovação formal de A4 ou A6.

## 19. Relatório final consolidado

Entregar um único relatório contendo:

1. Estado inicial do repositório.
2. Diagnóstico da autenticação existente.
3. Comparação entre o transporte de Remessas e Consolidados.
4. Causa comprovada ou hipótese remanescente do 403.
5. Solução implementada.
6. Decisão sobre withCredentials.
7. Arquivos afetados.
8. Estado das ressalvas RI-01 a RI-04.
9. Resultado da consulta real.
10. Resultado da validação do DTO.
11. Resultado do download real.
12. Resultado individual para CNAB-750 e CNAB-150.
13. Validação funcional e visual.
14. Resultados dos testes e cobertura.
15. Resultados dos builds.
16. Preservação de Remessas.
17. Isolamento da simulação.
18. Divergências remanescentes.
19. Bloqueadores externos.
20. Procedimento manual restante, quando necessário.
21. Parecer técnico final.

Classificar o resultado em uma das seguintes situações:

- INTEGRAÇÃO REAL VALIDADA — APTA À REVISÃO TÉCNICA INDEPENDENTE.
- INTEGRAÇÃO IMPLEMENTADA — VALIDAÇÃO REAL PARCIAL OU PENDENTE.
- INTEGRAÇÃO BLOQUEADA — DEPENDÊNCIA MATERIAL IDENTIFICADA.

Somente utilizar a primeira classificação quando houver evidências suficientes de consulta e download reais, atendimento dos critérios técnicos aplicáveis e ausência de bloqueadores materiais.

Não declarar integração concluída com base exclusivamente em mocks, preflight CORS, chamadas anônimas ou testes unitários.

Ao finalizar, aguardar a avaliação do responsável funcional e a revisão técnica independente.