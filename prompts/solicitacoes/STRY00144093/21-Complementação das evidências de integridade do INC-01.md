# STRY00144093 — Complementação das evidências de integridade do INC-01

## 1. Objetivo

Atue como `feature-reviewer`, utilizando a skill `acceptance-validation`.

Realize exclusivamente a complementação das evidências de integridade exigidas pelo responsável na aprovação formal da MC-01.

Estabeleça uma baseline verificável dos dez arquivos do INC-01 antes de qualquer saneamento.

Esta atividade não autoriza alterações de código, testes, configurações ou documentos de controle.

## 2. Contexto e estado vigente

- HU: STRY00144093.
- A1, A2 e A3 aprovadas.
- A4 em andamento.
- MC-01 aprovada com ressalvas em 16/12/2026.
- Plano definitivo INC-01 v0.3 aprovado com ressalvas.
- INC-01 implementado, mas não aprovado.
- MC01-P01 aceita pelo responsável.
- MC01-P02 encaminhada documentalmente ao SAN-08.
- SAN-01 a SAN-08 ainda não autorizados para execução.
- Complementação das evidências obrigatória antes do saneamento.
- INC-02 a INC-06 bloqueados.
- A5 e A6 pendentes.

A revisão anterior apresentou hashes SHA-256 incompletos para parte dos arquivos.

Também foram identificadas divergências entre os artefatos descritos pelo Copilot e os arquivos recebidos externamente.

Essas limitações não constituem evidência de alteração indevida.

## 3. Fontes obrigatórias

Consulte:

- `.github/copilot-instructions.md`;
- instruções aplicáveis de desenvolvimento incremental e testes;
- `docs/context/feature-development-workflow.md`;
- `docs/work-items/STRY00144093/approvals.md`;
- `docs/work-items/STRY00144093/inc-01-implementation-plan.md`.

Confirme os estados vigentes antes de iniciar.

Não modifique esses documentos.

## 4. Inventário obrigatório do INC-01

A baseline deve contemplar exatamente os seguintes dez arquivos:

### Domain

1. `src/app/features/retorno-consolidado/domain/retorno-consolidado-dto.model.ts`
2. `src/app/features/retorno-consolidado/domain/retorno-consolidado.model.ts`
3. `src/app/features/retorno-consolidado/domain/retorno-consolidado.contracts.ts`
4. `src/app/features/retorno-consolidado/domain/retorno-consolidado-error.model.ts`
5. `src/app/features/retorno-consolidado/domain/retorno-consolidado.helpers.ts`
6. `src/app/features/retorno-consolidado/domain/retorno-consolidado.helpers.spec.ts`

### Configuração

7. `src/app/features/retorno-consolidado/config/retorno-consolidado-http.config.ts`
8. `src/app/features/retorno-consolidado/config/retorno-consolidado-http.config.spec.ts`

### Serviço

9. `src/app/services/retorno-consolidado/retorno-consolidado.service.ts`
10. `src/app/services/retorno-consolidado/retorno-consolidado.service.spec.ts`

Confirme a correspondência dessa relação com o plano definitivo v0.3.

Caso algum arquivo esteja ausente ou exista divergência, registre o impedimento.

Não crie, restaure, mova ou renomeie arquivos.

## 5. Estado inicial do workspace

Execute consultas Git somente leitura:

```powershell
git rev-parse --show-toplevel
git rev-parse HEAD
git branch --show-current
git status --short --untracked-files=all
git diff --stat
git diff --cached --stat
```

Registre:

- Branch atual.
- Identificador completo do HEAD.
- Alterações rastreadas.
- Alterações staged.
- Arquivos não rastreados.
- Arquivos ignorados relevantes.
- Estado do HTML legado corrigido pela MC-01.

Não altere o estado do Git.

Não execute operações de sincronização, descarte ou mudança de branch.

## 6. Coleta de integridade

Para cada um dos dez arquivos, obtenha diretamente do sistema de arquivos:

- Caminho relativo à raiz do repositório.
- Existência.
- Tamanho exato em bytes.
- Hash SHA-256 completo.
- Condição de rastreamento pelo Git.
- Existência de alterações staged ou unstaged, quando aplicável.
- Condição de arquivo ignorado, quando aplicável.

Utilize recursos nativos disponíveis, preferencialmente PowerShell.

Exemplo de coleta individual:

```powershell
$arquivo = Get-Item -LiteralPath $caminho
$hash = Get-FileHash -LiteralPath $caminho -Algorithm SHA256

[PSCustomObject]@{
    Caminho = $caminho
    TamanhoBytes = $arquivo.Length
    SHA256 = $hash.Hash
    HashValido = ($hash.Hash -match '^[0-9A-Fa-f]{64}$')
}
```

Utilize `git ls-files`, `git status` e `git check-ignore`, conforme necessário, para identificar a condição de rastreamento.

Não utilize apenas `git diff` para verificar arquivos não rastreados.

### 6.1. Requisitos obrigatórios dos hashes

Cada SHA-256 deve:

- Possuir exatamente 64 caracteres hexadecimais.
- Ser obtido diretamente dos bytes do arquivo.
- Ser apresentado integralmente.
- Não conter reticências.
- Não ser abreviado.
- Não ser reconstruído manualmente.
- Não ser substituído por um valor ilustrativo.

Valide programaticamente o comprimento e o formato de todos os hashes antes de apresentar o relatório.

Caso algum hash seja inválido, repita sua coleta.

## 7. Baseline complementar do HTML legado

Obtenha também tamanho e SHA-256 completo de:

`src/app/pages/relatorioremessa/relatorioremessa.component.html`

Esse arquivo constitui uma referência complementar de preservação da MC-01.

Ele não integra os dez arquivos autorizados do INC-01.

Não modifique seu conteúdo.

Registre separadamente sua condição de rastreamento e alterações existentes.

## 8. Artefatos de testes existentes

Inspecione, sem regenerar:

- `coverage/lcov.info`
- `reports/sonarqubeTestReport.xml`

Para cada artefato, registre:

- Existência.
- Caminho relativo.
- Tamanho exato em bytes.
- SHA-256 completo.
- Data de última modificação.
- Condição de rastreamento ou arquivo ignorado.

Não execute testes para produzir novos artefatos.

Não edite os artefatos existentes.

### 8.1. Verificação do LCOV

Registre:

- Quantidade de registros SF.
- Quantidade de marcadores end_of_record.
- Consistência estrutural básica.
- Existência dos registros referentes aos quatro arquivos executáveis do INC-01.

Não declare cobertura atualizada do código com base exclusivamente nesse artefato.

A associação entre o LCOV existente e a última execução deve ser descrita conforme as evidências disponíveis.

### 8.2. Verificação do XML

Registre:

- Validade sintática.
- Existência do elemento raiz testExecutions.
- Existência do fechamento do elemento raiz.
- Quantidade de caracteres NUL.
- Linha e coluna do primeiro erro, quando identificável.
- Elemento ou atributo afetado.
- Caso de teste associado, quando identificável.

Preserve o diagnóstico anterior relacionado ao C04, sem presumir que o arquivo atual necessariamente possui conteúdo idêntico ao analisado anteriormente.

Represente caracteres de controle por notação escapada.

Não reproduza caracteres NUL literalmente na resposta.

Não sanitize, corrija ou reescreva o XML.

A invalidade conhecida do XML não impede, por si só, a coleta da baseline de integridade.

## 9. Pacote de evidências

Prepare um pacote ZIP contendo cópias binariamente idênticas de:

- Dez arquivos do INC-01.
- HTML legado corrigido pela MC-01.
- LCOV existente.
- XML existente.
- Manifesto de integridade.

Preserve no ZIP os caminhos relativos dos arquivos em relação à raiz do repositório.

O manifesto deve conter:

- Identificação da HU.
- Identificação da atividade.
- Data e horário efetivos da coleta.
- Branch e HEAD.
- Relação individual dos arquivos.
- Tamanhos em bytes.
- Hashes SHA-256 completos.
- Condição de rastreamento.
- Classificação dos artefatos.
- Limitações identificadas.

Nome sugerido:

`STRY00144093-INC01-baseline-pre-saneamento.zip`

Crie o ZIP e o manifesto exclusivamente em um diretório temporário ou de exportação fora do repositório.

Não adicione novos arquivos ao workspace do projeto.

Não inclua:

- Credenciais.
- Tokens.
- Arquivos de ambiente.
- Dados bancários reais.
- Dados pessoais.
- Conteúdo não relacionado ao escopo.
- Diretório .git.
- node_modules.

Utilize somente ferramentas já disponíveis no ambiente.

Não instale dependências.

### 9.1. Verificação do pacote

Após gerar o ZIP:

1. Confirme que todos os arquivos esperados estão presentes.
2. Verifique se os caminhos internos estão corretos.
3. Compare os tamanhos dos arquivos empacotados com os originais.
4. Calcule os hashes dos conteúdos empacotados.
5. Compare esses hashes com o manifesto.
6. Confirme a preservação dos bytes originais do XML, inclusive caracteres inválidos.
7. Calcule o SHA-256 completo do próprio ZIP.
8. Registre o tamanho exato do ZIP.
9. Informe seu caminho absoluto para que o responsável possa localizá-lo.

Se for necessário extrair o pacote para verificação, utilize exclusivamente um diretório temporário fora do repositório.

Não sobrescreva arquivos existentes.

Caso não seja possível gerar ou verificar o ZIP, informe o impedimento sem declarar o pacote concluído.

## 10. Verificação final do workspace

Repita:

```powershell
git status --short --untracked-files=all
git diff --stat
git diff --cached --stat
```

Recalcule os hashes dos dez arquivos do INC-01 e do HTML legado.

Confirme:

- Igualdade entre hashes iniciais e finais.
- Preservação dos tamanhos dos arquivos.
- Preservação do estado de rastreamento.
- Ausência de alterações adicionais de código.
- Ausência de alterações documentais.
- Preservação dos artefatos originais.
- Ausência de novos arquivos dentro do repositório.

Caso exista qualquer divergência, investigue exclusivamente por leitura e reporte.

Não tente restaurar arquivos.

## 11. Limites da comprovação

Diferencie explicitamente:

1. Integridade atual dos arquivos.
2. Preservação dos arquivos durante esta coleta.
3. Correspondência entre os arquivos originais e os empacotados.
4. Correspondência com versões históricas.

A geração de uma nova baseline não comprova retroativamente que os arquivos permaneceram inalterados durante todas as atividades anteriores.

Quando os hashes históricos forem incompletos ou indisponíveis, classifique a comparação histórica como não comprovada.

Não invente evidências para preencher essa lacuna.

## 12. Restrições absolutas

Não está autorizado:

- Alterar código-fonte.
- Alterar testes.
- Alterar o HTML legado.
- Alterar documentos de controle.
- Alterar configurações.
- Alterar dependências.
- Executar testes ou builds.
- Executar compilação TypeScript.
- Regenerar relatórios.
- Corrigir o XML.
- Implementar SAN-01 a SAN-08.
- Realizar chamadas HTTP reais.
- Instalar ferramentas.
- Realizar commit, push, stash, reset ou operações destrutivas.
- Iniciar INC-02 a INC-06.
- Aprovar INC-01.
- Iniciar A5 ou A6.

A única criação de arquivos autorizada é a produção do pacote de evidências e de seus arquivos auxiliares fora do repositório.

## 13. Relatório obrigatório

Apresente:

1. Resumo executivo.
2. Skills e instruções consultadas.
3. Estado inicial do workspace.
4. Inventário dos dez arquivos.
5. Tabela completa de tamanhos, hashes e rastreamento.
6. Validação programática dos hashes.
7. Baseline complementar do HTML legado.
8. Verificação do LCOV.
9. Verificação do XML.
10. Conteúdo do pacote ZIP.
11. Verificação de integridade do pacote.
12. Caminho, tamanho e SHA-256 completo do ZIP.
13. Comparação dos estados inicial e final.
14. Limitações da comparação histórica.
15. Bloqueadores e pendências.
16. Parecer final.

Apresente todos os hashes integralmente, preferencialmente em tabela ou bloco de código.

Não substitua a tabela por uma afirmação genérica de que os hashes foram conferidos.

## 14. Critérios de conclusão

A complementação estará apta à conferência externa quando:

- Os dez arquivos forem identificados.
- Todos os hashes forem completos e válidos.
- Os tamanhos forem registrados.
- O rastreamento Git for identificado.
- O HTML legado possuir baseline complementar.
- Os artefatos existentes forem identificados e analisados.
- O ZIP for gerado e verificado.
- O manifesto corresponder aos arquivos empacotados.
- Os originais permanecerem inalterados.
- O workspace permanecer preservado.

Finalize com exatamente um dos seguintes pareceres:

**BASELINE DO INC-01 COLETADA — APTA À CONFERÊNCIA EXTERNA.**

**BASELINE DO INC-01 COLETADA COM PENDÊNCIAS — COMPLEMENTAÇÃO NECESSÁRIA.**

**BASELINE DO INC-01 NÃO CONCLUÍDA — IMPEDIMENTO IDENTIFICADO.**

Não declare a pré-condição de saneamento definitivamente atendida antes da conferência externa pelo responsável.

Encerre a atividade após apresentar o relatório.

O INC-01 permanece não aprovado.

O saneamento permanece não autorizado.

O INC-02 permanece bloqueado.