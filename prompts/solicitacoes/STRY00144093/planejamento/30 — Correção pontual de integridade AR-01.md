# STRY00144093 — Correção pontual de integridade AR-01

## 1. Objetivo

Corrigir exclusivamente a referência SHA-256 incorreta presente no documento:

`docs/work-items/STRY00144093/inc-01-residual-sanitation-plan.md`

Mantenha a versão v0.2.

Não refaça o planejamento residual.

AR-02 a AR-05 foram considerados satisfatórios na revisão documental e não devem ser reabertos.

## 2. Inconsistência identificada

O relatório da atividade anterior declarou que AR-01 foi corrigido e que as onze referências SHA-256 possuem 64 caracteres.

Entretanto, a revisão do documento efetivamente apresentado identificou que a referência do DTO continua contendo apenas 49 caracteres.

Valor incorreto:

`2CB2B62953A2DA483A93F4C4356891D6D213E35F4BAF3DA54`

Valor histórico correto:

`2CB2B62953A2DA483A93F4C4356891D6D213E35F4BA5E0D1FB0EDB2BDAF3DA54`

Arquivo referenciado:

`src/app/features/retorno-consolidado/domain/retorno-consolidado-dto.model.ts`

Tamanho histórico: 364 bytes.

## 3. Correção autorizada

Inspecione a linha correspondente ao DTO na seção 7 do documento.

Se o valor incorreto estiver presente, substitua-o pelo valor histórico correto.

Caso o documento já contenha o valor correto, não realize alteração desnecessária. Apresente a evidência da leitura efetiva.

Preserve:

- Tamanho histórico do DTO.
- Outras dez referências SHA-256.
- Branch e HEAD históricos.
- Categorias SR-A, SR-B e SR-C.
- Matriz SR01-01 a SR01-07.
- AR-02 a AR-05.
- Comandos e critérios de encerramento.
- Estado de proposta aguardando aprovação.

Não recalcule os hashes do código-fonte.

## 4. Validação programática obrigatória

Após salvar o documento, releia seu conteúdo diretamente do arquivo.

Execute o seguinte procedimento PowerShell de leitura e validação documental:

```powershell
$path = 'docs/work-items/STRY00144093/inc-01-residual-sanitation-plan.md'

$content = Get-Content -LiteralPath $path -Raw

$expected = '2CB2B62953A2DA483A93F4C4356891D6D213E35F4BA5E0D1FB0EDB2BDAF3DA54'

$incorrect = '2CB2B62953A2DA483A93F4C4356891D6D213E35F4BAF3DA54'

$section = [regex]::Match(
    $content,
    '(?ms)^## 7\. Referências de integridade\s*\r?\n(.*?)(?=^## 8\.)'
)

if (-not $section.Success) {
    throw 'Seção 7 não localizada.'
}

$references = [regex]::Matches(
    $section.Groups[1].Value,
    '`([0-9A-Fa-f]{40,80})`'
)

$references | ForEach-Object {
    $value = $_.Groups[1].Value

    [PSCustomObject]@{
        SHA256 = $value
        Length = $value.Length
        Valid = ($value -cmatch '^[0-9A-Fa-f]{64}$')
    }
} | Format-Table -AutoSize

$dto = [regex]::Match(
    $section.Groups[1].Value,
    '(?m)^\|\s*`retorno-consolidado-dto\.model\.ts`\s*\|\s*364\s*\|\s*`([^`]+)`\s*\|'
)

if (-not $dto.Success) {
    throw 'Referência do DTO não localizada.'
}

if ($dto.Groups[1].Value -cne $expected) {
    throw 'Referência histórica do DTO incorreta.'
}

if ($content.Contains($incorrect)) {
    throw 'Referência incorreta ainda presente.'
}

if ($references.Count -ne 11) {
    throw 'Quantidade incorreta de referências.'
}

foreach ($reference in $references) {
    if ($reference.Groups[1].Value -cnotmatch '^[0-9A-Fa-f]{64}$') {
        throw 'Referência SHA-256 malformada.'
    }
}

Write-Output 'DTO_SHA256_CORRETO=True'
Write-Output 'REFERENCIAS_VALIDAS=11/11'
Write-Output 'HASH_INCORRETO_PRESENTE=False'
Write-Output 'VALIDACAO_DOCUMENTAL=APROVADA'
```

Esse procedimento valida exclusivamente o conteúdo textual do plano.

Não constitui cálculo de hashes do código-fonte nem nova coleta de baseline.

Apresente a saída efetivamente obtida. Não simule resultados.

Se qualquer verificação falhar, não declare AR-01 atendido.

## 5. Restrições

Não está autorizado:

- Alterar código ou specs.
- Alterar outros documentos.
- Atualizar approvals.md.
- Alterar configurações ou dependências.
- Executar testes, compilação ou builds.
- Recalcular hashes do código-fonte.
- Regenerar artefatos.
- Realizar nova coleta de baseline.
- Executar commit ou push.
- Executar SR-01.
- Aprovar INC-01.
- Implementar INC-02 a INC-06.
- Iniciar A5 ou A6.

A única alteração autorizada é a correção pontual da referência documental do DTO.

## 6. Relatório final

Apresente:

1. Valor encontrado antes da correção.
2. Alteração efetivamente realizada, se necessária.
3. Linha correspondente ao DTO após a leitura final do documento salvo.
4. Saída integral da validação programática.
5. Confirmação da preservação das demais referências e do escopo.
6. Operações não realizadas.
7. Parecer final.

Somente declare:

AR-01 ATENDIDO — PLANO SR-01 v0.2 APTO À APROVAÇÃO DO RESPONSÁVEL.

Se todas as verificações documentais forem efetivamente aprovadas.

Caso contrário, declare:

AR-01 NÃO ATENDIDO — APROVAÇÃO DO PLANO BLOQUEADA.

Preserve:

INC-01 NÃO APROVADO.

SR-01 NÃO AUTORIZADO PARA EXECUÇÃO.

INC-02 A INC-06 BLOQUEADOS.

A4 EM ANDAMENTO.

A5 E A6 PENDENTES.

Encerre após o relatório.