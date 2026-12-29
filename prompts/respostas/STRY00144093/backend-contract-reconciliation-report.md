# Relatório de conciliação contratual — STRY00144093

## 1. Objetivo e escopo

Este relatório concilia somente as divergências documentais remanescentes da Atividade 42:

- identificação da versão backend implantada em DES;
- implementação do download consolidado CNAB-150;
- nome e origem do campo temporal `dataHoraProcessamento`.

Não foram alterados código-fonte, testes, dependências, contratos, configurações, agents ou skills. Não houve troca de branch, fetch, pull, deploy, processamento batch ou acesso a banco.

## 2. Identificação da versão backend

### 2.1 Referências locais verificadas

Na investigação:

- branch atual: `consulta-arquivo-consolidado`;
- commit: `da2ef283990a95fc45c9df13e03ade68804562fe`;
- sujeito: `Adiciona arquivo de estrutura para processamento de remessas`;
- referência remota local: `origin/consulta-arquivo-consolidado`.

O histórico local contém commits específicos da consulta/download consolidado:

| Commit | Conteúdo |
|---|---|
| `274c1dd` | Implementação inicial dos métodos de consulta e download por data/ID |
| `53584c8` | Ajuste do conteúdo gerado para download |
| `751b7ad` | Ajustes nos testes unitários |
| `da2ef28` | Commit posterior de estrutura, não funcional |

Tags locais relevantes:

- `1.3.3.1`, apontando para `d627bbf`;
- `1.3.3.2`, apontando para `0929b55`;
- nenhuma tag local contém o commit `53584c8`;
- a tag `1.3.3.2` não tem `53584c8` como ancestral.

Os arquivos de pipeline não estão disponíveis no repositório local. Há apenas o arquivo `.github/copilot-instructions.md`; não foi localizada configuração local de Azure DevOps/GitHub Actions que identifique o artefato implantado em DES.

### 2.2 Possíveis versões alternativas

Foram encontrados:

- `origin/develop`, commit atual `cbbc80a`;
- `origin/batch-consolidado`, commit atual `bfe7e2f`;
- branch investigada `origin/consulta-arquivo-consolidado`, commit `da2ef28`.

Os ramos `develop` e `batch-consolidado` contêm o histórico posterior ao commit `53584c8` e uma implementação alternativa do download consolidado.

O primeiro commit que introduziu a consulta/download consolidado foi `274c1dd`. Em seguida, `53584c8` substituiu o download físico por reconstrução baseada no banco.

### 2.3 Conclusão sobre a versão DES

Não foi possível identificar objetivamente qual commit, branch ou tag está implantado em DES.

Consequentemente:

- não foi comprovado que DES usa `da2ef28`;
- não foi comprovado que DES usa `53584c8`;
- não foi comprovado que DES usa `cbbc80a`, `bfe7e2f` ou uma tag;
- não foi localizado artefato, build, release, pipeline ou URL DES que permita comparar o servidor com um commit.

Informação necessária para uma identificação definitiva:

- versão/commit exibido pelo sistema de build ou por endpoint de versão;
- nome do artefato publicado;
- release ou build ID;
- branch/commit associado à release DES;
- imagem ou pacote implantado no ambiente.

## 3. Histórico do download consolidado e CNAB-150

### 3.1 Versão inicial — commit `274c1dd`

Antes do ajuste posterior, o endpoint usava `ArquivoService.verificaArquivoRetornoConsolidado(...)` e retornava o arquivo físico localizado pelo nome e pelo tipo.

`ArquivoService` possui caminhos e busca distintos para CNAB-750 e CNAB-150. Portanto, essa implementação inicial tinha suporte geral a ambos no serviço de localização de arquivo.

O código efetivamente pode localizar CNAB-150 pelo diretório de retorno CNAB-150 ou pelo diretório manual CNAB-150.

### 3.2 Versão investigada — commit `53584c8`

O commit `53584c8` removeu a leitura direta do arquivo físico no endpoint consolidado.

O novo método passou a buscar itens persistidos e chamar:

`ProcessarConteudoArquivoRetorno.reconstruir(consolidado, itens)`

Esse reconstrutor explicitamente exige:

- tipo `CNAB-750`;
- `dataHoraGeracao`;
- `valorTotal`;
- itens não vazios;
- quantidade de itens compatível;
- linhas com exatamente 750 caracteres.

Portanto, a versão `53584c8` e seus descendentes que mantêm esse reconstrutor não têm suporte comprovado ao download consolidado CNAB-150.

### 3.3 Versão posterior — `origin/develop` e `origin/batch-consolidado`

Nos atuais ramos locais `origin/develop` e `origin/batch-consolidado`, o endpoint não chama mais `reconstruir(...)`.

O download obtém os itens associados ao consolidado e junta somente:

`ItemArquivoConsolidado.conteudoLinha`

As linhas são separadas por `\n`, com quebra adicional no final.

Essa implementação não exige que a linha tenha 750 caracteres e, por si só, permitiria retornar conteúdo persistido de outro tamanho, inclusive CNAB-150, caso esse conteúdo tenha sido previamente persistido.

A consulta desses ramos continua contendo `CNAB-750` e `CNAB-150` em `tipoArquivo.nome IN ?3`.

As duas limitações desta alternativa são:

- não foi identificado um gerador consolidado CNAB-150 comprobatório nesses ramos;
- não há evidência de que essas versões estejam implantadas em DES.

## 4. Reconciliação do CNAB-150

### Resultado: não conciliado por insuficiência de evidência da versão implantada

Evidências objetivas encontradas:

- fluxo convencional possui suporte geral a CNAB-150;
- a versão inicial do download consolidado podia localizar arquivos CNAB-150;
- a implementação `53584c8` passou a rejeitar reconstrutor consolidado CNAB-150;
- `develop` e `batch-consolidado` posteriores não possuem a restrição de 750 caracteres no método de download;
- não há teste unitário ou execução real neste repositório que demonstre geração consolidada CNAB-150.

O responsável confirma que, em sessão autenticada de DES, conseguiu baixar CNAB-750 e CNAB-150. Essa declaração permanece validação negocial registrada, mas não é evidência diretamente verificável pelo agente.

A divergência pode ser conciliada apenas como possibilidade:

- se DES estiver em uma versão posterior que junta `conteudoLinha` dos itens, o sucesso informado pode ser compatível;
- se DES estiver na versão `53584c8` ou anterior em que o reconstrutor exige CNAB-750, o sucesso informado não é compatível com essa implementação.

Como não há artefato ou release de DES, o CNAB-150 continua não conciliado com uma versão implantada comprovada.

## 5. Contrato temporal de `dataHoraProcessamento`

### 5.1 Nome declarado no record

Em `ConsolidadoConsultaDTO`, o componente declarado é:

`LocalDateTime dataHoraProcessamento`

Não existe campo Java chamado `dataHoraProcessamento` na entidade consolidado.

### 5.2 Nome efetivamente serializado

O record Jackson serializa o nome do componente como propriedade JSON:

`dataHoraProcessamento`

Não foi encontrado `@JsonProperty` ou outra transformação desse nome.

### 5.3 Origem na entidade

Na construção do DTO:

`consolidado.getDataHoraGeracao()`

É atribuída a `dataHoraProcessamento`.

`dataHoraGeracao` e `dataHoraProcessamento` são, portanto, nomes de conceito distintos:

- `dataHoraGeracao`: campo persistido da entidade;
- `dataHoraProcessamento`: nome da propriedade do contrato JSON.

Não há serialização direta de `dataHoraMovimento` neste campo.

### 5.4 Tipo Java

- `ConsolidadoConsultaDTO.dataHoraProcessamento`: `java.time.LocalDateTime`;
- `ConsolidadoPixAutomatico.dataHoraGeracao`: `java.time.LocalDateTime`.

### 5.5 Formato esperado

Formato ISO-8601 local produzido pelo Jackson/Quarkus, sem offset explícito, por exemplo:

`2026-11-05T12:00:00`

Frações de segundo podem aparecer conforme o valor persistido e a configuração efetiva do serializador.

Não foi localizada configuração personalizada que altere o formato deste campo. A resposta não usa um formato textual como `yyyy-MM-dd HH:mm:ss`.

### 5.6 Nulabilidade

No fluxo normal de persistência:

- `dataHoraGeracao` recebe `dataAtual`;
- `dataAtual` é produzido por `LocalDateTime.now()`;
- portanto, `dataHoraProcessamento` não é nulo.

O record não possui `@NotNull` nem validação própria. Dados legados ou inconsistentes podem violar a expectativa, mas não foi encontrada regra formal que permita nulo no fluxo normal.

### 5.7 Resultado da conciliação

BR-01 está conciliado com evidência de código:

- propriedade JSON: `dataHoraProcessamento`;
- origem: `ConsolidadoPixAutomatico.dataHoraGeracao`;
- tipo: `LocalDateTime`;
- conteúdo: data e hora sem offset;
- nulabilidade: não nula no fluxo normal.

## 6. Parecer conclusivo por divergência

| Divergência | Classificação | Parecer |
|---|---|---|
| Versão implantada em DES | Não conciliada por insuficiência de evidências | Não há release, build, artefato ou commit confirmado |
| BR-05 — suporte CNAB-150 | Não conciliada por insuficiência de evidências | Existe suporte geral e uma implementação posterior potencialmente compatível, mas não comprovada em DES |
| BR-13 — download dos dois formatos | Não conciliada por insuficiência de evidências | O mesmo endpoint existe, mas o reconstrutor 750 e a implementação posterior têm comportamentos distintos |
| BR-01 — campo temporal | Conciliada com evidência de código | `dataHoraProcessamento` é o nome JSON; origem `dataHoraGeracao` |
| Download CNAB-750 | Conciliada com evidência de código | Implementado em todos os fluxos analisados, com variações de reconstrução |
| Download CNAB-150 confirmado pelo responsável | Não convertido em evidência direta | Apenas declaração negocial registrada; artefatos indisponíveis |
| Divergência funcional CNAB-150 no reconstrutor antigo | Divergência funcional comprovada | `53584c8` rejeita CNAB-150 no reconstrutor |

## 7. Retificações necessárias nos documentos existentes

Os documentos produzidos na Atividade 42 devem registrar que:

1. o campo contratado é `dataHoraProcessamento`, mas sua origem efetiva é `dataHoraGeracao`;
2. a data da consulta usa `dataHoraGeracao`;
3. o reconstrutor antigo exige CNAB-750;
4. existe uma implementação posterior em ramos locais que não usa esse reconstrutor;
5. essa implementação posterior não prova que esteja implantada em DES;
6. o download CNAB-150 confirmado pelo responsável permanece declaração de validação real, não evidência anexada;
7. não há identificação da versão implantada em DES.

As decisões negociais de interface permanecem preservadas: aba Matriz, Situação, sem Card e sem coluna Sequencial.
