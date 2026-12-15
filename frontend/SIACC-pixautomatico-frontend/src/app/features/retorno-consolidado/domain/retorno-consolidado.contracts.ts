import { ModeloConsolidado } from './retorno-consolidado.model';

export type CampoConsolidado = keyof ModeloConsolidado;

export interface ErroValidacaoConsolidado {
  readonly kind: 'contract';
  readonly reason: 'payload' | 'record' | 'field' | 'duplicate-id';
  readonly index?: number;
  readonly field?: CampoConsolidado;
}

export type ValidacaoConsolidadosResult =
  | { readonly type: 'valid'; readonly data: readonly ModeloConsolidado[] }
  | { readonly type: 'invalid'; readonly error: ErroValidacaoConsolidado };
