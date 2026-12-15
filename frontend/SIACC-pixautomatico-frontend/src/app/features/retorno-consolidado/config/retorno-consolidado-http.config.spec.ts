import { TestBed } from '@angular/core/testing';
import { environment } from '../../../../environments/environment';
import { ErroTecnicoConsolidado } from '../domain/retorno-consolidado-error.model';
import {
  montarUrlConsulta,
  montarUrlDownload,
  RETORNO_CONSOLIDADO_HTTP_CONFIG,
  validarBaseUrl
} from './retorno-consolidado-http.config';

describe('C01', () => {
  it('resolve a factory root a partir do environment', () => {
    TestBed.configureTestingModule({});
    expect(TestBed.inject(RETORNO_CONSOLIDADO_HTTP_CONFIG).baseUrl)
      .toBe(environment.backendBatchRemessa);
  });
});

describe('C02', () => {
  it('aceita override useValue nos testes', () => {
    TestBed.configureTestingModule({
      providers: [{
        provide: RETORNO_CONSOLIDADO_HTTP_CONFIG,
        useValue: { baseUrl: 'https://example.invalid/batch' }
      }]
    });
    expect(TestBed.inject(RETORNO_CONSOLIDADO_HTTP_CONFIG).baseUrl)
      .toBe('https://example.invalid/batch');
  });
});

describe('C03', () => {
  it('compõe URLs com contexto e barras finais normalizadas', () => {
    expect(validarBaseUrl('https://example.invalid/batch///')).toBe('https://example.invalid/batch');
    expect(montarUrlConsulta('https://example.invalid/batch/', '2026-12-15'))
      .toBe('https://example.invalid/batch/consulta/consolidado/2026-12-15');
    expect(montarUrlDownload('https://example.invalid/batch///', 123))
      .toBe('https://example.invalid/batch/consulta/consolidado/123/download');
  });
});

describe('C04', () => {
  it.each([
    '', '   ', '__SIACC_BATCH_REMESSA_URL__', '/relativo',
    'ftp://example.invalid', 'http:///sem-host',
    'https://usuario:senha@example.invalid',
    'https://example.invalid?x=1', 'https://example.invalid#x',
    'https://example.invalid\\batch', 'https://example.invalid/batch dois',
    'https://example.invalid/\u0000'
  ])('rejeita base invalida %p', value => {
    expect(() => validarBaseUrl(value)).toThrow(ErroTecnicoConsolidado);
  });
});

describe('C05', () => {
  it('factory não valida antecipadamente nem cria fallback', () => {
    TestBed.resetTestingModule();
    TestBed.configureTestingModule({});
    const config = TestBed.inject(RETORNO_CONSOLIDADO_HTTP_CONFIG);
    expect(config).toEqual({ baseUrl: environment.backendBatchRemessa });
  });
});
