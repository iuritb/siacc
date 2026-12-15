export class ErroTecnicoConsolidado extends Error {
  constructor(
    readonly kind: 'configuration' | 'argument',
    message: string
  ) {
    super(message);
  }
}
