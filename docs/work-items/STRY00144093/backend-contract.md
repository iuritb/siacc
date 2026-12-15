# Contrato estático — STRY00144093
Fonte: RemessaResource.java, ConsolidadoConsultaDTO.java, RepositorioConsolidadoService.java, RemessaResourceTest.java (lotes 2–3). Branch/commit não informados. Nenhum HTTP executado.

- GET `/consulta/consolidado/{data}` (yyyy-MM-dd, LocalDate), JSON lista, 200 inclusive vazia, 400 data inválida, 403 sem ACC_MATRIZ.
- GET `/consulta/consolidado/{id}/download` (Long), octet-stream, bytes e Content-Disposition attachment; filename="...". 200, 403, 404 inexistente, 400 se método recebe null (não garante rota HTTP sem ID). Ambos autenticados. Base URL pendente.
- Consulta por dataHoraGeracao no intervalo do dia, CNAB-750 e CNAB-150, ordem geração/id descendente; situação mais recente; convênio do primeiro item encontrado. Sem endpoint de detalhe identificado: card usa registro selecionado, sujeito a A3.

| Campo Java | Tipo | TS preliminar |
|---|---|---|
| id | Long | number |
| nomeArquivo | String | string |
| tipoArquivo | String | string |
| situacao | String | string ou null |
| dataHoraProcessamento | LocalDateTime | string |
| dataHoraSituacao | LocalTime | string ou null |
| convenio | Long | number ou null |
| sequencial | Integer | number ou null |

ISO textual, limites seguros de Long e nulabilidade restante precisam validação real. Não fechar enums sem evidência. TokenClient.java extrai realm_access.roles para perfis; ACC_MATRIZ obrigatório. Reutilizar autenticação frontend. SiaccException.java assume 500 sem status e constrói ResponseDTO com mensagem, descricao, stack, causa; mapper e serialização desconhecidos. Não exibir stack/causa ao usuário. CORS/header exposto pendente se cross-origin.
