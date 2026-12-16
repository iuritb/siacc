retorno-consolidado.model.tsexport interface ModeloConsolidado {
  readonly id: number;
  readonly nomeArquivo: string | null;
  readonly tipoArquivo: string | null;
  readonly situacao: string | null;
  readonly dataHoraProcessamento: string | null;
  readonly dataHoraSituacao: string | null;
  readonly convenio: number | null;
  readonly sequencial: number | null;
}
