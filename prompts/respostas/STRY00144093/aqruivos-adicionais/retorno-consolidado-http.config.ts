import { InjectionToken } from '@angular/core';
import { environment } from '../../../../environments/environment';
import { ErroTecnicoConsolidado } from '../domain/retorno-consolidado-error.model';
import { validarDataConsulta, validarIdConsolidado } from '../domain/retorno-consolidado.helpers';

export interface RetornoConsolidadoHttpConfig {
  readonly baseUrl: string;
}

export const RETORNO_CONSOLIDADO_HTTP_CONFIG =
  new InjectionToken<RetornoConsolidadoHttpConfig>('RETORNO_CONSOLIDADO_HTTP_CONFIG', {
    providedIn: 'root',
    factory: () => ({ baseUrl: environment.backendBatchRemessa })
  });

function temCaracterInvalido(value: string): boolean {
  return /[\\\s?#]/.test(value)
    || /[\u0000-\u001F\u007F]/.test(value);
}

export function validarBaseUrl(value: unknown): string {
  if (typeof value !== 'string'
    || /[\u0000-\u001F\u007F]/.test(value)
    || value.includes('__SIACC_')
    || temCaracterInvalido(value.replace(/^ +| +$/g, ''))) {
    throw new ErroTecnicoConsolidado('configuration', 'Configuracao HTTP invalida');
  }
  const normalizedValue = value.replace(/^ +| +$/g, '').replace(/\/+$/, '');
  if (normalizedValue.length === 0) {
    throw new ErroTecnicoConsolidado('configuration', 'Configuracao HTTP invalida');
  }
  if (!/^https?:\/\/[^/?#]+(?:[/?#]|$)/.test(normalizedValue)) {
    throw new ErroTecnicoConsolidado('configuration', 'Configuracao HTTP invalida');
  }
  let url: URL;
  try {
    url = new URL(normalizedValue);
  } catch {
    throw new ErroTecnicoConsolidado('configuration', 'Configuracao HTTP invalida');
  }
  if ((url.protocol !== 'http:' && url.protocol !== 'https:')
    || url.hostname.length === 0
    || url.username.length > 0
    || url.password.length > 0
    || url.search.length > 0
    || url.hash.length > 0) {
    throw new ErroTecnicoConsolidado('configuration', 'Configuracao HTTP invalida');
  }
  return normalizedValue;
}

export function montarUrlConsulta(baseUrl: string, data: string): string {
  if (!validarDataConsulta(data)) {
    throw new ErroTecnicoConsolidado('argument', 'Argumento invalido');
  }
  return `${validarBaseUrl(baseUrl)}/consulta/consolidado/${data}`;
}

export function montarUrlDownload(baseUrl: string, id: number): string {
  if (!validarIdConsolidado(id)) {
    throw new ErroTecnicoConsolidado('argument', 'Argumento invalido');
  }
  return `${validarBaseUrl(baseUrl)}/consulta/consolidado/${id}/download`;
}
