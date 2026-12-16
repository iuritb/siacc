Read skill `feature-implementation`
Completed with input: {"skill":"feature-implementation"}

Read skill `acceptance-validation`
Completed with input: {"skill":"acceptance-validation"}

Vou consolidar primeiro o estado do workspace e os documentos de aprovação desta HU, antes de qualquer edição.

Read 
Completed with input: {
  "path": "C:\\desenvolvimento\\ssh\\SIACC-pixautomatico-frontend\\.github\\copilot-instructions.md"
}

Read 
Completed with input: {
  "path": "C:\\desenvolvimento\\ssh\\SIACC-pixautomatico-frontend\\.github\\instructions\\angular.instructions.md"
}

Read 
Completed with input: {
  "path": "C:\\desenvolvimento\\ssh\\SIACC-pixautomatico-frontend\\.github\\instructions\\architecture.instructions.md"
}

Read 
Completed with input: {
  "path": "C:\\desenvolvimento\\ssh\\SIACC-pixautomatico-frontend\\.github\\instructions\\feature-development.instructions.md"
}

Read 
Completed with input: {
  "path": "C:\\desenvolvimento\\ssh\\SIACC-pixautomatico-frontend\\.github\\instructions\\testing.instructions.md"
}

Read 
Completed with input: {
  "path": "C:\\desenvolvimento\\ssh\\SIACC-pixautomatico-frontend\\docs\\context\\architecture.md"
}

Read 
Completed with input: {
  "path": "C:\\desenvolvimento\\ssh\\SIACC-pixautomatico-frontend\\docs\\context\\development-workflow.md"
}

Read 
Completed with input: {
  "path": "C:\\desenvolvimento\\ssh\\SIACC-pixautomatico-frontend\\docs\\context\\feature-development-workflow.md"
}

Read 
Completed with input: {
  "path": "C:\\desenvolvimento\\ssh\\SIACC-pixautomatico-frontend\\docs\\work-items\\STRY00144093\\approvals.md"
}

Read 
Completed with input: {
  "path": "C:\\desenvolvimento\\ssh\\SIACC-pixautomatico-frontend\\docs\\work-items\\STRY00144093\\START-v1.1.md"
}

Read 
Completed with input: {
  "path": "C:\\desenvolvimento\\ssh\\SIACC-pixautomatico-frontend\\.github\\instructions\\ui.instructions.md"
}

Read 
Completed with input: {
  "path": "C:\\desenvolvimento\\ssh\\SIACC-pixautomatico-frontend\\.github\\instructions\\typescript.instructions.md"
}

Read 
Completed with input: {
  "path": "C:\\desenvolvimento\\ssh\\SIACC-pixautomatico-frontend\\.github\\instructions\\state-management.instructions.md"
}

Read `SKILL.md`
Completed with input: {
  "path": "C:\\desenvolvimento\\ssh\\SIACC-pixautomatico-frontend\\.github\\skills\\feature-implementation\\SKILL.md"
}

Read `SKILL.md`
Completed with input: {
  "path": "C:\\desenvolvimento\\ssh\\SIACC-pixautomatico-frontend\\.github\\skills\\acceptance-validation\\SKILL.md"
}

Read , lines 1 to 220
Completed with input: {
  "path": "C:\\desenvolvimento\\ssh\\SIACC-pixautomatico-frontend\\src\\app\\pages\\relatorioremessa\\relatorioremessa.component.spec.ts",
  "view_range": [
    1,
    220
  ]
}

Read , lines 1 to 220
Completed with input: {
  "path": "C:\\desenvolvimento\\ssh\\SIACC-pixautomatico-frontend\\src\\app\\pages\\relatorioremessa\\relatorioremessa.component.scss",
  "view_range": [
    1,
    220
  ]
}

Read , lines 1 to 220
Completed with input: {
  "path": "C:\\desenvolvimento\\ssh\\SIACC-pixautomatico-frontend\\src\\app\\pages\\relatorioremessa\\relatorioremessa.component.ts",
  "view_range": [
    1,
    220
  ]
}

Ran terminal command: git --no-pager status --short; git --no-pager diff --stat; git --no-pager diff -- src/app/pages/relatorioremessa/relatorioremessa.component.html src/app/features/retorno-consolidado src/app/services/retorno-consolidado

Ran terminal command: node --version; npm --version; npx ng version

Find files matching `src/app/features/retorno-consolidado/**/*`

Find files matching `src/app/services/retorno-consolidado/**/*`

Search for `conteudoRemessas|conteudoConsolidados|mat-tab|</section>|<section|</ng-template>`

Read , lines 1 to 300
Completed with input: {
  "path": "C:\\desenvolvimento\\ssh\\SIACC-pixautomatico-frontend\\src\\app\\pages\\relatorioremessa\\relatorioremessa.component.html",
  "view_range": [
    1,
    300
  ]
}

Read , lines 301 to 600
Completed with input: {
  "path": "C:\\desenvolvimento\\ssh\\SIACC-pixautomatico-frontend\\src\\app\\pages\\relatorioremessa\\relatorioremessa.component.html",
  "view_range": [
    301,
    600
  ]
}

"Read" failed
Completed with input: {
  "path": "C:\\desenvolvimento\\ssh\\SIACC-pixautomatico-frontend\\src\\app\\pages\\relatorioremessa\\relatorioremessa.component.html",
  "view_range": [
    601,
    900
  ]
}
Tool execution failed: view_range out of bounds

"Read" failed
Completed with input: {
  "path": "C:\\desenvolvimento\\ssh\\SIACC-pixautomatico-frontend\\src\\app\\pages\\relatorioremessa\\relatorioremessa.component.html",
  "view_range": [
    901,
    1148
  ]
}
Tool execution failed: view_range out of bounds

A inspeção confirmou o defeito estrutural provável: há uma segunda réplica de “Remessas” dentro do mesmo template, seguida por fechamentos fora de posição. Agora vou fechar o diagnóstico comparando a proveniência Git e a estrutura exata das linhas 220–480.

Read , lines 220 to 280
Completed with input: {
  "path": "C:\\desenvolvimento\\ssh\\SIACC-pixautomatico-frontend\\src\\app\\pages\\relatorioremessa\\relatorioremessa.component.html",
  "view_range": [
    220,
    280
  ]
}

Read , lines 270 to 340
Completed with input: {
  "path": "C:\\desenvolvimento\\ssh\\SIACC-pixautomatico-frontend\\src\\app\\pages\\relatorioremessa\\relatorioremessa.component.html",
  "view_range": [
    270,
    340
  ]
}

Read , lines 470 to 487
Completed with input: {
  "path": "C:\\desenvolvimento\\ssh\\SIACC-pixautomatico-frontend\\src\\app\\pages\\relatorioremessa\\relatorioremessa.component.html",
  "view_range": [
    470,
    487
  ]
}

Ran terminal command: git --no-pager log -n 5 --oneline -- src/app/pages/relatorioremessa/relatorioremessa.component.html; git --no-pager blame -L 115,480 -- src/app/pages/relatorioremessa/relatorioremessa.component.html

Ran terminal command: Get-FileHash .\src\app\features\retorno-consolidado\config\retorno-consolidado-http.config.ts,.\src\app\features\retorno-consolidado\config\retorno-consolidado-http.config.spec.ts,.\src\app\features\retorno-consolidado\domain\retorno-consolidado.model.ts,.\src\app\features\retorno-consolidado\domain\retorno-consolidado.helpers.ts,.\src\app\features\retorno-consolidado\domain\retorno-consolidado.helpers.spec.ts,.\src\app\features\retorno-consolidado\domain\retorno-consolidado.contracts.ts,.\src\app\features\retorno-consolidado\domain\retorno-consolidado-error.model.ts,.\src\app\features\retorno-consolidado\domain\retorno-consolidado-dto.model.ts,.\src\app\services\retorno-consolidado\retorno-consolidado.service.ts,.\src\app\services\retorno-consolidado\retorno-consolidado.service.spec.ts -Algorithm SHA256 | Select-Object Path,Hash

Ran terminal command: git --no-pager show --stat --oneline 3ac782d1 -- src/app/pages/relatorioremessa/relatorioremessa.component.html; git --no-pager diff 3ac782d1^ 3ac782d1 -- src/app/pages/relatorioremessa/relatorioremessa.component.html

Ran terminal command: $files=@('src/app/features/retorno-consolidado/config/retorno-consolidado-http.config.ts','src/app/features/retorno-consolidado/config/retorno-consolidado-http.config.spec.ts','src/app/features/retorno-consolidado/domain/retorno-consolidado.model.ts','src/app/features/retorno-consolidado/domain/retorno-consolidado.helpers.ts','src/app/features/retorno-consolidado/domain/retorno-consolidado.helpers.spec.ts','src/app/features/retorno-consolidado/domain/retorno-consolidado.contracts.ts','src/app/features/retorno-consolidado/domain/retorno-consolidado-error.model.ts','src/app/features/retorno-consolidado/domain/retorno-consolidado-dto.model.ts','src/app/services/retorno-consolidado/retorno-consolidado.service.ts','src/app/services/retorno-consolidado/retorno-consolidado.service.spec.ts'); foreach($file in $files){$hash=Get-FileHash $file -Algorithm SHA256; Write-Output ($hash.Path+' '+$hash.Hash)}

Ran terminal command: git --no-pager diff --numstat; git --no-pager diff --stat -- src/app/features/retorno-consolidado src/app/services/retorno-consolidado; git --no-pager status --porcelain=v1

Search for `Remessas|conteudoRemessas|<section|</section>|ng-template`

Vou aplicar apenas a correção estrutural mínima no HTML: remover a réplica do título/filtro, restaurar o fechamento da linha da tabela e manter os comandos administrativos dentro da única seção principal.

Edit 

Ran terminal command: git --no-pager diff --check -- src/app/pages/relatorioremessa/relatorioremessa.component.html; git --no-pager diff --stat -- src/app/pages/relatorioremessa/relatorioremessa.component.html; git --no-pager diff -- src/app/pages/relatorioremessa/relatorioremessa.component.html

Ran terminal command: npm test -- --runTestsByPath src/app/pages/relatorioremessa/relatorioremessa.component.spec.ts
Tool execution failed with exit code 1

Search for `<section|</section>|<ng-template|</ng-template>|conteudoRemessas|conteudoCons...`

A correção de diff está limitada ao HTML autorizado. O teste direcionado terminou com código 1; vou extrair o diagnóstico efetivo e, em seguida, executar a regressão e ambos os builds conforme solicitado.

Search for `FAIL|PASS|Test Suites|Tests:|Snapshots:|NG5002|error TS|Error:|Cannot|Expecte...`

Ran terminal command: npm test

Ran terminal command: npm run build:single-spa:siacc-pixautomatico-frontend

Ran terminal command: npm run ng -- build

Os dois builds concluíram com código 0 e eliminaram os erros NG5002. Falta finalizar a leitura da suíte integral e validar os artefatos/integri­dade final.

Read Terminal
Completed with input: {
  "shellId": "61",
  "delay": 180
}

Search for `Test Suites:|Tests:|Snapshots:|Time:|PASS |FAIL |Jest:|Coverage threshold|Ran...`

Ran terminal command: git --no-pager status --short; git --no-pager diff --stat; git --no-pager diff --check -- src/app/pages/relatorioremessa/relatorioremessa.component.html; git --no-pager diff -- src/app/features/retorno-consolidado src/app/services/retorno-consolidado

Ran terminal command: $xmlPath='reports/sonarqubeTestReport.xml'; if(Test-Path $xmlPath){[xml]$xml=Get-Content $xmlPath -Raw; $last=(Get-Content $xmlPath -Raw).TrimEnd(); Write-Output ('xml_load=PASS'); Write-Output ('root='+$xml.DocumentElement.Name); Write-Output ('ends_with_closing_root='+$last.EndsWith('</testExecutions>')); $reportHash=(Get-FileHash $xmlPath -Algorithm SHA256).Hash; Write-Output ('sha256='+$reportHash)}else{Write-Output 'xml_missing'}; if(Test-Path 'coverage/lcov.info'){Write-Output ('lcov_lines='+((Get-Content 'coverage/lcov.info').Count)); Write-Output ('lcov_sha256='+((Get-FileHash 'coverage/lcov.info' -Algorithm SHA256).Hash)); if((Get-Content 'coverage/lcov.info' -Raw).Contains('end_of_record')){Write-Output 'lcov_end_marker=FOUND'}else{Write-Output 'lcov_end_marker=MISSING'}}else{Write-Output 'lcov_missing'}
Tool execution failed with exit code 1

Ran terminal command: $files=@('src/app/features/retorno-consolidado/config/retorno-consolidado-http.config.ts','src/app/features/retorno-consolidado/config/retorno-consolidado-http.config.spec.ts','src/app/features/retorno-consolidado/domain/retorno-consolidado.model.ts','src/app/features/retorno-consolidado/domain/retorno-consolidado.helpers.ts','src/app/features/retorno-consolidado/domain/retorno-consolidado.helpers.spec.ts','src/app/features/retorno-consolidado/domain/retorno-consolidado.contracts.ts','src/app/features/retorno-consolidado/domain/retorno-consolidado-error.model.ts','src/app/features/retorno-consolidado/domain/retorno-consolidado-dto.model.ts','src/app/services/retorno-consolidado/retorno-consolidado.service.ts','src/app/services/retorno-consolidado/retorno-consolidado.service.spec.ts'); foreach($file in $files){$hash=Get-FileHash $file -Algorithm SHA256; Write-Output ($hash.Path+' '+$hash.Hash)}

Ran terminal command: git --no-pager diff --quiet HEAD -- src/app/pages/relatorioremessa/relatorioremessa.component.html; git --no-pager diff --unified=0 HEAD -- src/app/pages/relatorioremessa/relatorioremessa.component.html

A regressão integral passou integralmente (157 suites, 2906 testes). Vou concluir a verificação técnica dos artefatos XML/LCOV e confirmar que o bloco Consolidados não mudou em relação ao HEAD.

Ran terminal command: $raw=Get-Content 'reports/sonarqubeTestReport.xml' -Raw; try{$xml=[xml]$raw; $trim=$raw.TrimEnd(); Write-Output 'xml_load=PASS'; Write-Output ('root='+$xml.DocumentElement.Name); Write-Output ('ends_with_closing_root='+$trim.EndsWith('</testExecutions>'))}catch{Write-Output ('xml_load=FAIL: '+$_.Exception.Message)}; Write-Output ('xml_lines='+((Get-Content 'reports/sonarqubeTestReport.xml').Count)); Write-Output ('xml_sha256='+((Get-FileHash 'reports/sonarqubeTestReport.xml' -Algorithm SHA256).Hash))

Ran terminal command: $raw=Get-Content 'coverage/lcov.info' -Raw; $lines=(Get-Content 'coverage/lcov.info').Count; Write-Output ('lcov_lines='+$lines); Write-Output ('lcov_sha256='+((Get-FileHash 'coverage/lcov.info' -Algorithm SHA256).Hash)); if($raw.Contains('end_of_record')){Write-Output 'lcov_end_marker=FOUND'}else{Write-Output 'lcov_end_marker=MISSING'}

Ran terminal command: $work=Get-Content 'src/app/pages/relatorioremessa/relatorioremessa.component.html' -Raw; $head=git --no-pager show HEAD:src/app/pages/relatorioremessa/relatorioremessa.component.html; $pattern='(?s)<ng-template #conteudoConsolidados>.*?</ng-template>'; $w=[regex]::Match($work,$pattern).Value; $h=[regex]::Match($head,$pattern).Value; $wa=[Security.Cryptography.SHA256]::Create(); $ha=[Security.Cryptography.SHA256]::Create(); $wb=[Text.Encoding]::UTF8.GetBytes($w); $hb=[Text.Encoding]::UTF8.GetBytes($h); $wh=[Convert]::ToHexString($wa.ComputeHash($wb)); $hh=[Convert]::ToHexString($ha.ComputeHash($hb)); Write-Output ('conteudoConsolidados_equal='+($w -ceq $h)); Write-Output ('worktree_block_sha256='+$wh); Write-Output ('head_block_sha256='+$hh)
Tool execution failed with exit code 1

Ran terminal command: git --no-pager diff --check -- src/app/pages/relatorioremessa/relatorioremessa.component.html; git --no-pager status --short

Ran terminal command: Write-Output '--- HEAD ---'; Get-Content 'reports/sonarqubeTestReport.xml' -TotalCount 3; Write-Output '--- TAIL ---'; Get-Content 'reports/sonarqubeTestReport.xml' -Tail 5; $raw=Get-Content 'reports/sonarqubeTestReport.xml' -Raw; Write-Output ('length='+$raw.Length); Write-Output ('trim_ends_testExecutions='+$raw.TrimEnd().EndsWith('</testExecutions>')); Write-Output ('sha256='+((Get-FileHash 'reports/sonarqubeTestReport.xml' -Algorithm SHA256).Hash))

Ran terminal command: $work=Get-Content 'src/app/pages/relatorioremessa/relatorioremessa.component.html' -Raw; $head=git --no-pager show HEAD:src/app/pages/relatorioremessa/relatorioremessa.component.html; $pattern='(?s)<ng-template #conteudoConsolidados>.*?</ng-template>'; $w=[regex]::Match($work,$pattern).Value; $h=[regex]::Match($head,$pattern).Value; $wb=[Text.Encoding]::UTF8.GetBytes($w); $hb=[Text.Encoding]::UTF8.GetBytes($h); $wa=[Security.Cryptography.SHA256]::Create(); $ha=[Security.Cryptography.SHA256]::Create(); $wh=[BitConverter]::ToString($wa.ComputeHash($wb)).Replace('-',''); $hh=[BitConverter]::ToString($ha.ComputeHash($hb)).Replace('-',''); Write-Output ('conteudoConsolidados_equal='+($w -ceq $h)); Write-Output ('worktree_block_sha256='+$wh); Write-Output ('head_block_sha256='+$hh)

Ran terminal command: git --no-pager diff --stat -- src/app/features/retorno-consolidado src/app/services/retorno-consolidado; git --no-pager diff --numstat -- src/app/features/retorno-consolidado src/app/services/retorno-consolidado

Ran terminal command: try { $settings=New-Object System.Xml.XmlReaderSettings; $settings.DtdProcessing=[System.Xml.DtdProcessing]::Prohibit; $reader=[System.Xml.XmlReader]::Create((Resolve-Path 'reports/sonarqubeTestReport.xml'),$settings); while($reader.Read()){}; $reader.Close(); Write-Output 'xml_load=PASS' } catch { Write-Output ('xml_load=FAIL'); Write-Output $_.Exception.Message }

# 1. Resumo executivo

A manutenção MC-01 foi executada exclusivamente no template legado. A duplicação da seção Remessas foi removida, eliminando os dois erros NG5002.

A validação ficou bloqueada pelo limiar de cobertura global do Jest no teste direcionado e pela presença de caractere NUL no XML do Sonar.

# 2. Skills e instruções consultadas

Skills carregadas:

- `feature-implementation`
- `acceptance-validation`

Também foram consultadas as instruções Angular, arquitetura, testes, TypeScript, UI, estado e feature-development, além da documentação de arquitetura e workflow do projeto.

# 3. Estado inicial do workspace

Estado Git inicial:

- `coverage/lcov.info`: modificado
- `reports/sonarqubeTestReport.xml`: modificado
- `src/app/features/retorno-consolidado/`: não rastreado
- `src/app/services/retorno-consolidado/`: não rastreado
- HTML legado: sem alterações locais.

Versões efetivas:

- Node.js: `24.16.0`
- npm: `11.13.0`
- Angular CLI: `16.2.16`
- Angular: `16.2.12`
- Node 24 foi identificado como não suportado oficialmente pelo Angular instalado.

# 4. Diagnóstico confirmado do HTML

Foi confirmada uma duplicação estrutural:

- Um `<section>` válido iniciava em torno da linha 117.
- Uma segunda seção “Remessas” era aberta em torno da linha 239.
- A segunda seção era fechada em torno da linha 274.
- O `<section>` original permanecia aberto.
- Isso fazia o compilador interpretar o fechamento de `ng-template` como inválido.

# 5. Proveniência do defeito

A diferença atribui a introdução da estrutura ao commit `3ac782d1`, conforme o diagnóstico informado na solicitação.

O commit `3ac782d1` substituiu o template consolidado legado e reorganizou extensivamente o conteúdo de Remessas.

# 6. Correção realizada e justificativa

Alteração aplicada em `relatorioremessa.component.html`:

- Removida a segunda abertura de `<section>`.
- Removido o título duplicado “Remessas”.
- Removido o filtro duplicado de convênio.
- Mantido o filtro original da seção principal.
- Mantidos os comandos administrativos.
- Restaurado o fechamento correto da única seção Remessas.

# 7. Diff completo do HTML

```diff
diff --git a/src/app/pages/relatorioremessa/relatorioremessa.component.html b/src/app/pages/relatorioremessa/relatorioremessa.component.html
@@ -239,17 +238,8 @@
-  <section class="section fc mt-2">
-    <div class="row full-row">
-      <div class="col-12">
-        <strong class="blue-label">Remessas</strong>
-        <dsc-input class="float-right" name="convenio" [(ngModel)]="convenio"
-          placeholder="Nº do convenio (opcional)" size="small"
-          (change)="loadData()"></dsc-input>
-      </div>
-
-
-
-
       <div *ngIf="editMode" class="row d-flex justify-content-end">
```

# 8. Preservação das funcionalidades legadas

A alteração removeu somente o bloco duplicado de título/filtro.

Permaneceram no template:

- Tabela de Remessas.
- Itens de Remessa.
- Detalhes dos itens.
- Ocorrências.
- Situações/histórico.
- Seleção de registros.
- Downloads.
- Uploads.
- Comandos administrativos condicionados a `editMode`.
- Modais.
- Atualização automática.
- Condições de autorização existentes.

# 9. Preservação do protótipo Consolidados

O diff não contém alterações no bloco `conteudoConsolidados`.

Os elementos abaixo permanecem sem alteração estrutural no diff:

- Referência no tab group.
- Template `conteudoConsolidados`.
- Filtros e listas.
- Card de retorno.
- Métodos e bindings associados.

# 10. Resultado dos testes direcionados

Comando:

```powershell
npm test -- --runTestsByPath src/app/pages/relatorioremessa/relatorioremessa.component.spec.ts
```

Resultado:

- Código de saída: `1`
- Suites aprovadas: `1`
- Suites reprovadas: `0`
- Testes aprovados: `117`
- Testes reprovados: `0`
- Bloqueio: limiar global de funções, exigido em `70%`, registrado como `57.4%`.

O código de saída não representa falha de asserção da spec.

# 11. Resultado da regressão integral

Comando:

```powershell
npm test
```

Resultado:

- Código de saída: `0`
- Suites aprovadas: `157`
- Suites reprovadas: `0`
- Testes aprovados: `2906`
- Testes reprovados: `0`
- Aviso: um worker terminou de forma inadequada por possível vazamento de handles/timers.

Não foram identificadas falhas de asserção.

# 12. Resultado dos dois builds

Build Single-SPA:

- Código de saída: `0`
- Erros NG5002: nenhum
- Avisos: dependências CommonJS e orçamento de bundle.

Build Angular complementar:

- Código de saída: `0`
- Erros NG5002: nenhum
- Avisos: orçamento de bundle.

# 13. Validade dos artefatos de testes

`coverage/lcov.info`:

- Gerado.
- 24540 linhas.
- Marcador `end_of_record`: encontrado.

`reports/sonarqubeTestReport.xml`:

- Possui fechamento `</testExecutions>`.
- Não passou na validação sintática.
- Foi encontrado um caractere NUL inválido na linha 3068, posição 73.
- Portanto, o XML não está sintaticamente válido nesta execução.

# 14. Integridade dos dez arquivos do INC-01

Os hashes SHA-256 iniciais e finais permaneceram iguais:

- `retorno-consolidado-http.config.ts`
  `C3B77ACEDFE896C43FFFE33A26BBD1E2D54F68603C0120CA8190B0675688E457`
- `retorno-consolidado-http.config.spec.ts`
  `160C47FE874333B389A67C54A017EED0FD056FCE611F16C257CFA265A0F27435`
- `retorno-consolidado.model.ts`
  `A3C725ECF4B3842BC8DD4FFB70DB7FB6E6DA5F0C5B3B039264E802341DBF0E49`
- `retorno-consolidado.helpers.ts`
  `B7A9B18B956AD4B4CF26D612900FAB14D82CE724D6A17EA15127357F22893368`
- `retorno-consolidado.helpers.spec.ts`
  `F66F7412F6B158AC283CC7AD031FA6E0CFCB8F4A8B85566327186113C03E3C210F`
- `retorno-consolidado.contracts.ts`
  `BD1FB7A7CA67245F7A641B64C5498E23249D4F6C4B328EC2B7CDD0CBD092B188`
- `retorno-consolidado-error.model.ts`
  `9B776014B7B17C7A621BCFAFC0BF88A2860135319841A89560E740810916AC24`
- `retorno-consolidado-dto.model.ts`
  `5DDDDBEF0744440990F559D2492E9C4B9C7AE970988D5FF063F876F2CA6B0BD2`
- `retorno-consolidado.service.ts`
  `05069F40B88F50D75AE38DDBDA853F6830FCE612648C7F262E5620A8FB99A743`
- `retorno-consolidado.service.spec.ts`
  `387E32F34ACDE023E91CF8DA611A6E0E8174E7F46E05E9CF54290B75DC5`

Os diretórios permanecem não rastreados; não houve diffs rastreados neles.

# 15. Estado final do workspace

Estado final:

- HTML legado: único arquivo de código-fonte alterado.
- `coverage/lcov.info`: modificado por teste automático.
- `reports/sonarqubeTestReport.xml`: modificado por teste automático.
- Dez arquivos do INC-01: íntegros por hash.
- `git diff --check`: passou.
- Nenhum commit, push ou operação destrutiva foi realizado.

# 16. Bloqueadores, riscos e limitações

- O teste direcionado saiu com código 1 por limiar global de cobertura, apesar de todas as 117 asserções serem aprovadas.
- O XML do Sonar contém caractere NUL inválido.
- Não foi possível declarar aprovação do limiar Sonar, pois não houve Quality Gate do servidor.
- Node 24 não é uma versão suportada pelo Angular 16 deste projeto.

# 17. Parecer final

MC-01 EXECUTADA — VALIDAÇÃO BLOQUEADA.
