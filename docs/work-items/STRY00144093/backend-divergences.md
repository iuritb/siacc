# Divergências abertas
| ID | Evidência | Impacto / encaminhamento |
|---|---|---|
| D01 | LocalTime e toLocalTime no DTO/repositório | Data situação ausente; solicitar LocalDateTime; não completar com data processamento |
| D02 | ProcessarConteudoArquivoRetorno restringe CNAB-750 e linhas 750 | Download 150 não homologável; solicitar suporte backend |
| D03 | GeradorArquivoConsolidado usa 750 | Geração 150 não demonstrada; confirmar backend |
| D04 | tipoArquivo CNAB-750/150, HU Tipo de Remessa, Figma autorização/agendamento | Sem equivalência aprovada; confirmar semântica/campo |
| D05 | Persistência movimento e geração iguais, teste confirma | Possível conflito HU dependente dia anterior; backend responsável |
| D06 | RETORNADO no backend, DISPONÍVEL no Figma | Exibir valor API até regra aprovada |

Não remover CA01 nem inventar dados. Definir apresentação temporária de campos ausentes e comportamento 150 em A1/A3; não ocultar limitação. Responsáveis e prazos a confirmar.
