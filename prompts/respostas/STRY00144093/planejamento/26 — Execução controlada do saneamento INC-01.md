Vou iniciar pelo gate G0 e pelas fontes obrigatórias, sem alterar, testar ou gerar artefatos.

Read skill `feature-implementation`
Completed with input: {"skill":"feature-implementation"}

Read skill `api-integration`
Completed with input: {"skill":"api-integration"}

Read skill `backend-contract-analysis`
Completed with input: {"skill":"backend-contract-analysis"}

Read skill `acceptance-validation`
Completed with input: {"skill":"acceptance-validation"}

Antes da medição G0, estou consolidando a integridade documental e localizando as referências históricas dos dez arquivos.

Read 
Completed with input: {
  "path": "C:\\desenvolvimento\\ssh\\SIACC-pixautomatico-frontend\\.github\\copilot-instructions.md"
}

Read 
Completed with input: {
  "path": "C:\\desenvolvimento\\ssh\\SIACC-pixautomatico-frontend\\docs\\context\\feature-development-workflow.md"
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
  "path": "C:\\desenvolvimento\\ssh\\SIACC-pixautomatico-frontend\\docs\\work-items\\STRY00144093\\approvals.md"
}

Read 
Completed with input: {
  "path": "C:\\desenvolvimento\\ssh\\SIACC-pixautomatico-frontend\\docs\\work-items\\STRY00144093\\inc-01-sanitation-plan.md"
}

Read 
Completed with input: {
  "path": "C:\\desenvolvimento\\ssh\\SIACC-pixautomatico-frontend\\docs\\work-items\\STRY00144093\\inc-01-implementation-plan.md"
}

Read 
Completed with input: {
  "path": "C:\\desenvolvimento\\ssh\\SIACC-pixautomatico-frontend\\docs\\work-items\\STRY00144093\\feature-technical-design.md"
}

Read 
Completed with input: {
  "path": "C:\\desenvolvimento\\ssh\\SIACC-pixautomatico-frontend\\docs\\work-items\\STRY00144093\\backend-contract.md"
}

Read 
Completed with input: {
  "path": "C:\\desenvolvimento\\ssh\\SIACC-pixautomatico-frontend\\docs\\work-items\\STRY00144093\\backend-divergences.md"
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
  "path": "C:\\desenvolvimento\\ssh\\SIACC-pixautomatico-frontend\\.github\\instructions\\backend-integration.instructions.md"
}

Read 
Completed with input: {
  "path": "C:\\desenvolvimento\\ssh\\SIACC-pixautomatico-frontend\\.github\\instructions\\feature-development.instructions.md"
}

Read 
Completed with input: {
  "path": "C:\\desenvolvimento\\ssh\\SIACC-pixautomatico-frontend\\.github\\instructions\\mock-first-development.instructions.md"
}

Read 
Completed with input: {
  "path": "C:\\desenvolvimento\\ssh\\SIACC-pixautomatico-frontend\\.github\\instructions\\state-management.instructions.md"
}

Read 
Completed with input: {
  "path": "C:\\desenvolvimento\\ssh\\SIACC-pixautomatico-frontend\\.github\\instructions\\testing.instructions.md"
}

Read 
Completed with input: {
  "path": "C:\\desenvolvimento\\ssh\\SIACC-pixautomatico-frontend\\.github\\instructions\\typescript.instructions.md"
}

Read 
Completed with input: {
  "path": "C:\\desenvolvimento\\ssh\\SIACC-pixautomatico-frontend\\.github\\instructions\\ui.instructions.md"
}

Search for `^16\.|Seção 16|histor|SHA-256|CA70D710`

Read , lines 360 to 418
Completed with input: {
  "path": "C:\\desenvolvimento\\ssh\\SIACC-pixautomatico-frontend\\docs\\work-items\\STRY00144093\\inc-01-sanitation-plan.md",
  "view_range": [
    360,
    418
  ]
}

Read , lines 1 to 220
Completed with input: {
  "path": "C:\\desenvolvimento\\ssh\\SIACC-pixautomatico-frontend\\docs\\work-items\\STRY00144093\\approvals.md",
  "view_range": [
    1,
    220
  ]
}

Read 
Completed with input: {
  "path": "C:\\desenvolvimento\\ssh\\SIACC-pixautomatico-frontend\\docs\\context\\backend-integration.md"
}

Read 
Completed with input: {
  "path": "C:\\desenvolvimento\\ssh\\SIACC-pixautomatico-frontend\\package.json"
}

Read `SKILL.md`
Completed with input: {
  "path": "C:\\desenvolvimento\\ssh\\SIACC-pixautomatico-frontend\\.github\\skills\\feature-implementation\\SKILL.md"
}

Read `SKILL.md`
Completed with input: {
  "path": "C:\\desenvolvimento\\ssh\\SIACC-pixautomatico-frontend\\.github\\skills\\api-integration\\SKILL.md"
}

Read `SKILL.md`
Completed with input: {
  "path": "C:\\desenvolvimento\\ssh\\SIACC-pixautomatico-frontend\\.github\\skills\\backend-contract-analysis\\SKILL.md"
}

Read `SKILL.md`
Completed with input: {
  "path": "C:\\desenvolvimento\\ssh\\SIACC-pixautomatico-frontend\\.github\\skills\\acceptance-validation\\SKILL.md"
}

Vou realizar a coleta G0 somente de leitura: estado Git, versões, hashes dos 12 arquivos e situação dos dois artefatos.

Ran terminal command: $ErrorActionPreference='Continue'; Write-Output '=== GIT BRANCH ==='; git branch --show-current; Write-Output '=== GIT HEAD ==='; git rev-parse HEAD; Write-Output '=== GIT STATUS ==='; git --no-pager status --porcelain=v1 -b; Write-Output '=== TRACKED MODIFIED ==='; git --no-pager diff --name-only --diff-filter=ACDMRTUXB; Write-Output '=== STAGED ==='; git --no-pager diff --cached --name-only --diff-filter=ACDMRTUXB; Write-Output '=== UNTRACKED ==='; git ls-files --others --exclude-standard; Write-Output '=== NODE ==='; node --version; Write-Output '=== NPM ==='; npm --version; $files=@('src/app/features/retorno-consolidado/domain/retorno-consolidado-dto.model.ts','src/app/features/retorno-consolidado/domain/retorno-consolidado.model.ts','src/app/features/retorno-consolidado/domain/retorno-consolidado.contracts.ts','src/app/features/retorno-consolidado/domain/retorno-consolidado-error.model.ts','src/app/features/retorno-consolidado/domain/retorno-consolidado.helpers.ts','src/app/features/retorno-consolidado/domain/retorno-consolidado.helpers.spec.ts','src/app/features/retorno-consolidado/config/retorno-consolidado-http.config.ts','src/app/features/retorno-consolidado/config/retorno-consolidado-http.config.spec.ts','src/app/services/retorno-consolidado/retorno-consolidado.service.ts','src/app/services/retorno-consolidado/retorno-consolidado.service.spec.ts','src/app/pages/relatorioremessa/relatorioremessa.component.html','coverage/lcov.info','reports/sonarqubeTestReport.xml'); Write-Output '=== FILES ==='; foreach($f in $files){ if(Test-Path -LiteralPath $f -PathType Leaf){$bytes=[System.IO.File]::ReadAllBytes((Resolve-Path -LiteralPath $f).Path);$hash=[System.BitConverter]::ToString([System.Security.Cryptography.SHA256]::Create().ComputeHash($bytes)).Replace('-','').ToLower();$tracked=git ls-files --error-unmatch -- $f 2>$null;if($LASTEXITCODE -eq 0){$track='tracked'}else{$track='untracked'}; $porcelain=git --no-pager status --porcelain=v1 -- $f; $ignore=git check-ignore -v -- $f 2>$null; if($ignore){$ig='ignored'}else{$ig='not-ignored'}; Write-Output (($f)+'|bytes='+$bytes.Length+'|sha256='+$hash+'|git='+$track+'|status='+($porcelain -join ',')+'|'+$ig) } else { Write-Output (($f)+'|MISSING') } }; Write-Output '=== IGNORED RELEVANT ==='; foreach($f in $files){ $ignore=git check-ignore -v -- $f 2>$null; if($ignore){Write-Output ($f+'|'+($ignore -join ','))}}
Tool execution failed with exit code 1

O G0 confirmou integridade integral: os dez arquivos correspondem à baseline, o HTML protegido também corresponde e não há arquivos ignorados relevantes. Vou entrar na revisão técnica dos três grupos antes das alterações.

Read 
Completed with input: {
  "path": "C:\\desenvolvimento\\ssh\\SIACC-pixautomatico-frontend\\src\\app\\features\\retorno-consolidado\\domain\\retorno-consolidado.helpers.ts"
}

Read 
Completed with input: {
  "path": "C:\\desenvolvimento\\ssh\\SIACC-pixautomatico-frontend\\src\\app\\features\\retorno-consolidado\\domain\\retorno-consolidado.helpers.spec.ts"
}

Read 
Completed with input: {
  "path": "C:\\desenvolvimento\\ssh\\SIACC-pixautomatico-frontend\\src\\app\\features\\retorno-consolidado\\config\\retorno-consolidado-http.config.ts"
}

Read 
Completed with input: {
  "path": "C:\\desenvolvimento\\ssh\\SIACC-pixautomatico-frontend\\src\\app\\features\\retorno-consolidado\\config\\retorno-consolidado-http.config.spec.ts"
}

Read 
Completed with input: {
  "path": "C:\\desenvolvimento\\ssh\\SIACC-pixautomatico-frontend\\src\\app\\services\\retorno-consolidado\\retorno-consolidado.service.ts"
}

Read 
Completed with input: {
  "path": "C:\\desenvolvimento\\ssh\\SIACC-pixautomatico-frontend\\src\\app\\services\\retorno-consolidado\\retorno-consolidado.service.spec.ts"
}

Read 
Completed with input: {
  "path": "C:\\desenvolvimento\\ssh\\SIACC-pixautomatico-frontend\\src\\app\\features\\retorno-consolidado\\domain\\retorno-consolidado-dto.model.ts"
}

Read 
Completed with input: {
  "path": "C:\\desenvolvimento\\ssh\\SIACC-pixautomatico-frontend\\src\\app\\features\\retorno-consolidado\\domain\\retorno-consolidado.model.ts"
}

Read 
Completed with input: {
  "path": "C:\\desenvolvimento\\ssh\\SIACC-pixautomatico-frontend\\src\\app\\features\\retorno-consolidado\\domain\\retorno-consolidado.contracts.ts"
}

Read 
Completed with input: {
  "path": "C:\\desenvolvimento\\ssh\\SIACC-pixautomatico-frontend\\src\\app\\features\\retorno-consolidado\\domain\\retorno-consolidado-error.model.ts"
}

Search for `ConsolidadoConsultaDto|validarPayloadConsolidados|validarTextoOpcional`

A revisão inicial encontrou dois pontos concretos no código autorizado: `validarTextoOpcional` trata `undefined` como nulo, e o DTO ainda não participa da construção tipada. Ajustarei esses pontos e complementarei as specs, sem tocar na Categoria C nem no HTML.

Edit , , , 

Edit 

Edit 

Edit 

Edit 

Edit 

Edit 

Edit 

Edit 

Edit 

Antes da primeira compilação, vou fechar o Gate G1: revisar o diff autorizado, confirmar que os arquivos protegidos não mudaram e listar todo o estado externo.

Ran terminal command: Write-Output '=== STATUS G1 ==='; git --no-pager status --porcelain=v1 -b; Write-Output '=== DIFF TRACKED ==='; git --no-pager diff --stat; git --no-pager diff -- src/app/features/retorno-consolidado/domain/retorno-consolidado.helpers.ts src/app/features/retorno-consolidado/domain/retorno-consolidado.helpers.spec.ts src/app/features/retorno-consolidado/config/retorno-consolidado-http.config.spec.ts src/app/features/retorno-consolidado/domain/retorno-consolidado-dto.model.ts src/app/services/retorno-consolidado/retorno-consolidado.service.spec.ts; Write-Output '=== UNTRACKED AUTHORIZED ==='; git ls-files --others --exclude-standard -- src/app/features/retorno-consolidado src/app/services/retorno-consolidado; Write-Output '=== HASHES PROTEGIDOS ==='; foreach($f in @('src/app/features/retorno-consolidado/domain/retorno-consolidado.model.ts','src/app/features/retorno-consolidado/domain/retorno-consolidado.contracts.ts','src/app/features/retorno-consolidado/domain/retorno-consolidado-error.model.ts','src/app/services/retorno-consolidado/retorno-consolidado.service.ts','src/app/pages/relatorioremessa/relatorioremessa.component.html')){$b=[System.IO.File]::ReadAllBytes((Resolve-Path -LiteralPath $f).Path);$h=[System.BitConverter]::ToString([System.Security.Cryptography.SHA256]::Create().ComputeHash($b)).Replace('-','').ToLower();Write-Output (($f)+'|'+$b.Length+'|'+$h)}

O Gate G1 confirma que a alteração funcional se limita aos arquivos autorizados e ao DTO/B-condicional; os quatro protegidos e o HTML permanecem íntegros. Agora inicia a validação executável com a compilação `tsconfig.spec.json`.

Ran terminal command: npx --no-install tsc --noEmit -p tsconfig.spec.json
Tool execution failed with exit code 2

A compilação revelou que tornar campos opcionais no DTO exigiu normalizar explicitamente os valores no objeto construído. Corrigirei essa incompatibilidade tipada no helper e repetirei o gate SAN-03.

Edit 

Ran terminal command: npx --no-install tsc --noEmit -p tsconfig.spec.json

Ran terminal command: npx --no-install tsc --noEmit --listFiles -p tsconfig.spec.json

A compilação passou; a listagem foi extensa e será usada para confirmar individualmente os dez arquivos antes dos testes.

Search for `retorno-consolidado-dto\.model\.ts|retorno-consolidado\.model\.ts|retorno-con...`

Com a compilação efetiva confirmada, executo as três specs direcionadas solicitadas pelo plano.

Ran terminal command: npm test -- --runTestsByPath src/app/features/retorno-consolidado/domain/retorno-consolidado.helpers.spec.ts src/app/features/retorno-consolidado/config/retorno-consolidado-http.config.spec.ts src/app/services/retorno-consolidado/retorno-consolidado.service.spec.ts

As três specs passaram com 162 testes. Agora executo o comando de cobertura individual dirigido aos quatro executáveis exigidos.

Ran terminal command: npm test -- --runTestsByPath src/app/features/retorno-consolidado/domain/retorno-consolidado.helpers.spec.ts src/app/features/retorno-consolidado/config/retorno-consolidado-http.config.spec.ts src/app/services/retorno-consolidado/retorno-consolidado.service.spec.ts --collectCoverageFrom=src/app/features/retorno-consolidado/domain/retorno-consolidado-error.model.ts --collectCoverageFrom=src/app/features/retorno-consolidado/domain/retorno-consolidado.helpers.ts --collectCoverageFrom=src/app/features/retorno-consolidado/config/retorno-consolidado-http.config.ts --collectCoverageFrom=src/app/services/retorno-consolidado/retorno-consolidado.service.ts

A cobertura individual confirmou >=80% nos quatro executáveis. Sigo para regressão integral; depois executarei os dois builds separadamente.

Ran terminal command: npm test

A regressão integral ainda está em execução; vou aguardar a conclusão antes de iniciar os builds.

Read Terminal
Completed with input: {
  "shellId": "116",
  "delay": 120
}

A regressão integral terminou com código 0; vou extrair os totais e a cobertura final do relatório gerado.

Search for `Test Suites:|Tests:|Snapshots:|Time:|Coverage summary|Statements|Branches|Fun...`

A regressão passou: 157 suites e 2924 testes, com saída 0. Executo agora os dois builds obrigatórios, separadamente.

Ran terminal command: npm run ng -- build

Ran terminal command: npm run build:single-spa:siacc-pixautomatico-frontend

Ambos os builds passaram com código 0; restam validar os artefatos naturais e fechar G2 com hashes finais. Não serão feitas alterações manuales nos relatórios.

Ran terminal command: Write-Output '=== ARTIFACT LCOV ==='; $lcov='coverage/lcov.info'; $b=[System.IO.File]::ReadAllBytes((Resolve-Path -LiteralPath $lcov).Path); $h=[System.BitConverter]::ToString([System.Security.Cryptography.SHA256]::Create().ComputeHash($b)).Replace('-','').ToLower(); $text=[System.IO.File]::ReadAllText((Resolve-Path -LiteralPath $lcov).Path); $sf=(($text -split "`r?`n") | Where-Object {$_ -like 'SF:*'}).Count; $eor=(($text -split "`r?`n") | Where-Object {$_ -eq 'end_of_record'}).Count; Write-Output (($lcov)+'|bytes='+$b.Length+'|sha256='+$h+'|SF='+$sf+'|end_of_record='+$eor); foreach($name in @('retorno-consolidado-error.model.ts','retorno-consolidado.helpers.ts','retorno-consolidado-http.config.ts','retorno-consolidado.service.ts')){Write-Output ('contains '+$name+'='+$text.Contains($name))}; Write-Output '=== ARTIFACT XML ==='; $xml='reports/sonarqubeTestReport.xml'; $xb=[System.IO.File]::ReadAllBytes((Resolve-Path -LiteralPath $xml).Path); $xh=[System.BitConverter]::ToString([System.Security.Cryptography.SHA256]::Create().ComputeHash($xb)).Replace('-','').ToLower(); $nul=$xb.Contains([byte]0); Write-Output (($xml)+'|bytes='+$xb.Length+'|sha256='+$xh+'|containsNUL='+$nul); try{$doc=New-Object System.Xml.XmlDocument;$doc.Load((Resolve-Path -LiteralPath $xml).Path);Write-Output ('XML_VALID=true|root='+$doc.DocumentElement.Name)}catch{Write-Output ('XML_VALID=false|error='+$_.Exception.Message)}

Ran terminal command: $text=[System.IO.File]::ReadAllText((Resolve-Path 'coverage/lcov.info').Path); $names=@('retorno-consolidado-error.model.ts','retorno-consolidado.helpers.ts','retorno-consolidado-http.config.ts','retorno-consolidado.service.ts'); foreach($name in $names){$section=$text -split 'end_of_record' | Where-Object {$_ -match ('SF:.*'+[regex]::Escape($name)+'[\r\n]')} | Select-Object -First 1; if($section){$get={param($key) if($section -match ('(?m)^'+[regex]::Escape($key)+':(\d+)$')){[int]$Matches[1]}else{$null}}; $lf=& $get 'LF';$lh=& $get 'LH';$brf=& $get 'BRF';$brh=& $get 'BRH';$fnf=& $get 'FNF';$fnh=& $get 'FNH';$lpct=if($lf){[math]::Round(100*$lh/$lf,2)}else{$null};$bpct=if($brf){[math]::Round(100*$brh/$brf,2)}else{$null};$fpct=if($fnf){[math]::Round(100*$fnh/$fnf,2)}else{$null};Write-Output ($name+'|LF='+$lh+'/'+$lf+' ('+$lpct+'%)|BRF='+$brh+'/'+$brf+' ('+$bpct+'%)|FNF='+$fnh+'/'+$fnf+' ('+$fpct+'%)')}else{Write-Output ($name+'|NAO_ENCONTRADO')}}

Antes do fechamento documental, recalculo G2 dos dez arquivos, do HTML e registro o estado Git final para comparar integralmente com G0.

Ran terminal command: $files=@('src/app/features/retorno-consolidado/domain/retorno-consolidado-dto.model.ts','src/app/features/retorno-consolidado/domain/retorno-consolidado.model.ts','src/app/features/retorno-consolidado/domain/retorno-consolidado.contracts.ts','src/app/features/retorno-consolidado/domain/retorno-consolidado-error.model.ts','src/app/features/retorno-consolidado/domain/retorno-consolidado.helpers.ts','src/app/features/retorno-consolidado/domain/retorno-consolidado.helpers.spec.ts','src/app/features/retorno-consolidado/config/retorno-consolidado-http.config.ts','src/app/features/retorno-consolidado/config/retorno-consolidado-http.config.spec.ts','src/app/services/retorno-consolidado/retorno-consolidado.service.ts','src/app/services/retorno-consolidado/retorno-consolidado.service.spec.ts','src/app/pages/relatorioremessa/relatorioremessa.component.html'); foreach($f in $files){$b=[System.IO.File]::ReadAllBytes((Resolve-Path -LiteralPath $f).Path);$h=[System.BitConverter]::ToString([System.Security.Cryptography.SHA256]::Create().ComputeHash($b)).Replace('-','').ToLower();$status=(git --no-pager status --porcelain=v1 -- $f -join '');Write-Output (($f)+'|bytes='+$b.Length+'|sha256='+$h+'|status='+$status)}; Write-Output '=== STATUS FINAL ==='; git --no-pager status --porcelain=v1 -b; Write-Output '=== STAGED FINAL ==='; git --no-pager diff --cached --name-only; Write-Output '=== TRACKED MODIFIED FINAL ==='; git --no-pager diff --name-only

G2 confirmou integridade final: somente os cinco arquivos autorizados da Categoria A/B alteraram conteúdo; os quatro protegidos e o HTML mantêm os hashes iniciais. Atualizarei exclusivamente os dois controles documentais autorizados com o resultado desta execução.

Read , line 220 to the end
Completed with input: {
  "path": "C:\\desenvolvimento\\ssh\\SIACC-pixautomatico-frontend\\docs\\work-items\\STRY00144093\\approvals.md",
  "view_range": [
    220,
    -1
  ]
}

Read , lines 330 to 418
Completed with input: {
  "path": "C:\\desenvolvimento\\ssh\\SIACC-pixautomatico-frontend\\docs\\work-items\\STRY00144093\\inc-01-sanitation-plan.md",
  "view_range": [
    330,
    418
  ]
}

Edit , 

Antes do encerramento, vou fazer uma conferência final do registro documental e do estado do workspace para evitar inconsistências.

Search for `90D5|01416|G2|EXECUÇÃO`

Search for `G0|G2|Registro da execução|LCOV|XML`

Ran terminal command: git --no-pager status --porcelain=v1 -b

Ran terminal command: Write-Output '=== DOC TRACKING ==='; git ls-files --error-unmatch docs/work-items/STRY00144093/approvals.md 2>$null; git ls-files --error-unmatch docs/work-items/STRY00144093/inc-01-sanitation-plan.md 2>$null; git --no-pager diff -- docs/work-items/STRY00144093/approvals.md docs/work-items/STRY00144093/inc-01-sanitation-plan.md; Write-Output '=== LCOV HASH FINAL ==='; $b=[System.IO.File]::ReadAllBytes((Resolve-Path 'coverage/lcov.info').Path); [System.BitConverter]::ToString([System.Security.Cryptography.SHA256]::Create().ComputeHash($b)).Replace('-','').ToLower(); Write-Output ('bytes='+$b.Length)

A conferência encontrou uma inconsistência no hash LCOV registrado documentalmente e no estado inicial do plano. Corrigirei ambos sem alterar a versão técnica v0.2.

Edit 

## 1. Resumo executivo

O saneamento SAN-01 a SAN-08 foi executado integralmente dentro do escopo autorizado. Não foi aprovada a implementação do INC-01.

## 2. Skills e instruções consultadas

- `feature-implementation`
- `api-integration`
- `backend-contract-analysis`
- `acceptance-validation`
- Instruções Angular, arquitetura, backend, feature-development, mock-first, estado, testes, TypeScript e UI.

## 3. Documentos normativos consultados

- Plano definitivo INC-01 v0.3.
- Plano de saneamento INC-01 v0.2.
- Decisões DI-01 a DI-07.
- Contrato estático e divergências backend.
- Registro de aprovações.
- RF-01 a RF-03.

## 4. Autorização aplicada

Execução exclusiva de SAN-01 a SAN-08 autorizada em 16/12/2026, condicionada à integridade inicial.

## 5. Estado inicial

- Branch: `feat/prototipo-consolidado`
- HEAD: `ac858fca49ae4aab4d92b583eb936b42e30f9d16`
- Node.js: `v24.16.0`
- npm: `11.13.0`
- Staged: vazio
- Não rastreados: dez arquivos do INC-01
- Modificados rastreados: LCOV, XML e HTML legado
- Nenhum arquivo ignorado relevante.

## 6. Resultado G0

**G0 — INTEGRIDADE INICIAL CONFIRMADA.**

Os dez arquivos conferiram por tamanho e SHA-256 com a referência histórica.

| Arquivo | Tamanho atual | Resultado |
|---|---:|---|
| DTO | 358 | Correspondente |
| Model | 353 | Correspondente |
| Contracts | 539 | Correspondente |
| Error | 176 | Correspondente |
| Helpers | 7068 | Correspondente |
| Helpers spec | 7614 | Correspondente |
| HTTP config | 2269 | Correspondente |
| HTTP config spec | 2380 | Correspondente |
| Service | 1603 | Correspondente |
| Service spec | 8217 | Correspondente |

O HTML legado confirmou 25703 bytes e SHA-256 `CA70D71005AEC8270498797652EA7CBA18488276BEBE2FBFCDBF90F3EF336893`.

Artefatos históricos:

- LCOV: 329759 bytes; `750983F0FD0E1527ABE5918905D87EBE97338E2E58F3A890C9391F515AE24CE0`
- XML: 423670 bytes; `EAA2A49DF0C8E54FB2092BC2774012B41D885292133C912C0023796114FA7AA7`

## 7. Arquivos alterados

Categoria A:

- `retorno-consolidado.helpers.ts`
- `retorno-consolidado.helpers.spec.ts`
- `retorno-consolidado-http.config.spec.ts`
- `retorno-consolidado.service.spec.ts`

Categoria B:

- `retorno-consolidado-dto.model.ts` alterado para representar campos opcionais e participar da transformação tipada.
- HTTP config não alterado.

Categoria C preservada integralmente:

- model
- contracts
- error model
- service HTTP

## 8. Matrizes SAN

| SAN | Estado |
|---|---|
| SAN-01 | ATENDIDA COM EVIDÊNCIA |
| SAN-02 | ATENDIDA COM EVIDÊNCIA |
| SAN-03 | ATENDIDA COM EVIDÊNCIA |
| SAN-04 | ATENDIDA COM EVIDÊNCIA |
| SAN-05 | ATENDIDA COM EVIDÊNCIA |
| SAN-06 | ATENDIDA COM EVIDÊNCIA |
| SAN-07 | ATENDIDA COM EVIDÊNCIA |
| SAN-08 | ATENDIDA COM EVIDÊNCIA |

## 9. Matriz dos 33 grupos

- H01–H15: aprovados nos cenários direcionados.
- C01: aprovação da factory root.
- C02: override confirmado.
- C03: HTTP, HTTPS, contexto e barras finais.
- C04: matriz negativa e rótulo seguro.
- C05: ausência de validação antecipada e fallback.
- S01–S13: comportamento lazy, argumentos, configuração, HTTP, download, erros, cancelamento e inscrições independentes comprovados.

RF-01 possui evidência específica em H15. RF-02 possui comprovação temporal correta em S05/S06. RF-03 possui G0 e G2.

## 10. Compilação

- `tsc --noEmit`: código 0.
- `tsc --noEmit --listFiles`: código 0.
- Todos os dez arquivos apareceram individualmente na listagem.

## 11. Testes direcionados

- 3 suites aprovadas.
- 162 testes aprovados.
- Código de saída 0.

## 12. Cobertura individual

| Arquivo | Statements | Branches | Functions | Lines |
|---|---:|---:|---:|---:|
| Error model | 100% | N/A — 0 branches | 100% | 100% |
| Helpers | 99,12% | 98,90% | 100% | 99,11% |
| HTTP config | 88,46% | 89,47% | 100% | 88,46% |
| Service | 100% | 100% | 100% | 100% |

## 13. Regressão integral

- 157 suites aprovadas.
- 2924 testes aprovados.
- Código de saída 0.
- Cobertura global: Statements 83,66%; Branches 74,31%; Functions 81,26%; Lines 84,36%.

## 14. Builds

- `npm run ng -- build`: código 0.
- `npm run build:single-spa:siacc-pixautomatico-frontend`: código 0.
- Não houve erros NG5002.
- Permanece o orçamento de bundle excedido e avisos de dependências CommonJS.

## 15. Artefatos

LCOV final:

- Existência confirmada.
- 329980 bytes.
- SHA-256 `90D5CFFB58044578BC89DE890F10BD4ED7B4A747181AB50D2EBF198F8DC8EB87`.
- 339 registros `SF` e 339 registros `end_of_record`.
- Presença dos quatro executáveis.

XML final:

- Existência confirmada.
- 425269 bytes.
- SHA-256 `01416BC5E11221CF8061B7F5F6673D2169EBBD0B523E267035906B98D3647A6A`.
- XML sintaticamente válido.
- Raiz `testExecutions`.
- Ausência de U+0000.

Não foi declarado aprovado o Quality Gate do SonarQube.

## 16. G2

**G2 — INTEGRIDADE FINAL CONFIRMADA.**

Os cinco arquivos efetivamente alterados foram identificados e associados às pendências SAN correspondentes.

O HTML preservou integralmente o tamanho e o hash iniciais.

Os quatro arquivos da Categoria C preservaram tamanho e hash:

- 353 bytes / `A3C725ECF4B3842BC8DD4FFB70DBF6E6DA5F0C3B039264E802341DBF0E49`
- 539 bytes / `BD1FB7A7CA67245F7A641B64C5498E23249D4F6C4B328EC2B7CDD0CBD092B188`
- 176 bytes / `9B776014B7B17C7A621BCFAFC0BF88A2860135319841A89560E740810916AC24`
- 1603 bytes / `05069F40B88F50D75AE38DDBDA853F6830FCE612648C7F262E5620A8FB99A743`

## 17. Documentação atualizada

- `approvals.md`
- `inc-01-sanitation-plan.md`

A versão técnica v0.2 e o plano definitivo v0.3 não foram alterados.

## 18. Ressalvas

- Node.js 24 e npm 11 estão fora da faixa histórica indicada.
- Não houve validação HTTP real.
- Não foi iniciada revisão técnica independente.
- Não foi aprovada a integração backend.

## 19. Operações não realizadas

- Commits e push.
- Alterações de dependências, Jest, Sonar, TypeScript, Angular ou ambiente.
- Chamadas HTTP reais.
- Implementação de INC-02 a INC-06.
- Aprovação do INC-01.
- Início de A5 ou A6.

**SANEAMENTO INC-01 CONCLUÍDO — APTO À REVISÃO TÉCNICA INDEPENDENTE.**

**INC-01 NÃO APROVADO.**

**INC-02 A INC-06 BLOQUEADOS.**

**A4 EM ANDAMENTO.**

**A5 E A6 PENDENTES.**
