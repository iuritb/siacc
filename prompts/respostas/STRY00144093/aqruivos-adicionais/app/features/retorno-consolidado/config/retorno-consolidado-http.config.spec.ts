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
    expect(validarBaseUrl('http://example.invalid')).toBe('http://example.invalid');
    expect(validarBaseUrl('https://example.invalid')).toBe('https://example.invalid');
    expect(montarUrlConsulta('https://example.invalid/batch/', '2026-12-15'))
      .toBe('https://example.invalid/batch/consulta/consolidado/2026-12-15');
    expect(montarUrlDownload('https://example.invalid/batch///', 123))
      .toBe('https://example.invalid/batch/consulta/consolidado/123/download');
  });
});

describe('C04', () => {
  const casosInvalidos: ReadonlyArray<{ rotulo: string; valor: string }> = [
    { rotulo: 'URL vazia', valor: '' },
    { rotulo: 'URL somente com espacos', valor: '   ' },
    { rotulo: 'placeholder', valor: '__SIACC_BATCH_REMESSA_URL__' },
    { rotulo: 'URL relativa', valor: '/relativo' },
    { rotulo: 'espaco externo inicial', valor: ' https://example.invalid' },
    { rotulo: 'espaco externo final', valor: 'https://example.invalid ' },
    { rotulo: 'delimitador vazio de host HTTP', valor: 'http://' },
    { rotulo: 'delimitador vazio de host HTTPS', valor: 'https://' },
    { rotulo: 'protocolo nao permitido', valor: 'ftp://example.invalid' },
    { rotulo: 'URL malformada sem host', valor: 'http:///sem-host' },
    { rotulo: 'credenciais', valor: 'https://usuario:senha@example.invalid' },
    { rotulo: 'query string', valor: 'https://example.invalid?x=1' },
    { rotulo: 'fragmento', valor: 'https://example.invalid#x' },
    { rotulo: 'backslash', valor: 'https://example.invalid\\batch' },
    { rotulo: 'espaco interno', valor: 'https://example.invalid/batch dois' },
    { rotulo: 'URL contendo caractere NUL', valor: 'https://example.invalid/\u0000' }
  ];

  it.each(casosInvalidos)('rejeita $rotulo', ({ valor }) => {
    expect(() => validarBaseUrl(valor)).toThrow(ErroTecnicoConsolidado);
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
