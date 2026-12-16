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
  it('aceita base HTTP valida', () => {
    expect(validarBaseUrl('http://example.invalid')).toBe('http://example.invalid');
  });
  it('aceita base HTTPS valida', () => {
    expect(validarBaseUrl('https://example.invalid')).toBe('https://example.invalid');
  });
  it('normaliza espaco externo inicial', () => {
    expect(validarBaseUrl(' https://example.invalid')).toBe('https://example.invalid');
  });
  it('normaliza espaco externo final', () => {
    expect(validarBaseUrl('https://example.invalid ')).toBe('https://example.invalid');
  });
  it('normaliza espacos externos em ambos os lados', () => {
    expect(validarBaseUrl('  https://example.invalid  ')).toBe('https://example.invalid');
  });
  it('preserva o contexto da URL', () => {
    expect(validarBaseUrl('https://example.invalid/batch')).toBe('https://example.invalid/batch');
  });
  it('remove uma barra final', () => {
    expect(validarBaseUrl('https://example.invalid/batch/')).toBe('https://example.invalid/batch');
  });
  it('remove multiplas barras finais', () => {
    expect(validarBaseUrl('https://example.invalid/batch////')).toBe('https://example.invalid/batch');
  });
  it('compõe o endpoint de consulta', () => {
    expect(montarUrlConsulta('https://example.invalid/batch/', '2026-12-15'))
      .toBe('https://example.invalid/batch/consulta/consolidado/2026-12-15');
  });
  it('compõe o endpoint de download', () => {
    expect(montarUrlDownload('https://example.invalid/batch///', 123))
      .toBe('https://example.invalid/batch/consulta/consolidado/123/download');
  });
  it('combina contexto, espacos externos comuns e barras finais', () => {
    expect(validarBaseUrl('  https://example.invalid/batch/contexto///  '))
      .toBe('https://example.invalid/batch/contexto');
  });
});

describe('C04', () => {
  const casosInvalidos: ReadonlyArray<{ rotulo: string; valor: string }> = [
    { rotulo: 'URL vazia', valor: '' },
    { rotulo: 'URL somente com espacos', valor: '   ' },
    { rotulo: 'placeholder', valor: '__SIACC_BATCH_REMESSA_URL__' },
    { rotulo: 'URL relativa', valor: '/relativo' },
    { rotulo: 'delimitador vazio de host HTTP', valor: 'http://' },
    { rotulo: 'delimitador vazio de host HTTPS', valor: 'https://' },
    { rotulo: 'protocolo nao permitido', valor: 'ftp://example.invalid' },
    { rotulo: 'URL malformada sem host', valor: 'http:///sem-host' },
    { rotulo: 'host ausente', valor: 'https:///batch' },
    { rotulo: 'credenciais', valor: 'https://usuario:senha@example.invalid' },
    { rotulo: 'query string', valor: 'https://example.invalid?x=1' },
    { rotulo: 'delimitador vazio de query', valor: 'https://example.invalid?' },
    { rotulo: 'fragmento', valor: 'https://example.invalid#x' },
    { rotulo: 'delimitador vazio de fragmento', valor: 'https://example.invalid#' },
    { rotulo: 'backslash', valor: 'https://example.invalid\\batch' },
    { rotulo: 'espaco interno', valor: 'https://example.invalid/batch dois' },
    { rotulo: 'caractere de controle interno', valor: 'https://example.invalid/batch\u0001' },
    { rotulo: 'caractere de controle externo inicial', valor: '\u0001https://example.invalid' },
    { rotulo: 'caractere de controle externo final', valor: 'https://example.invalid\u0001' },
    { rotulo: 'URL malformada', valor: 'https://[example.invalid' },
    { rotulo: 'URL contendo caractere NUL', valor: 'https://example.invalid/\u0000' }
  ];

  it.each(casosInvalidos)('rejeita $rotulo', ({ valor }) => {
    let erro: unknown;
    try {
      validarBaseUrl(valor);
    } catch (capturado) {
      erro = capturado;
    }
    expect(erro).toBeInstanceOf(ErroTecnicoConsolidado);
    if (erro instanceof ErroTecnicoConsolidado) {
      expect(erro.kind).toBe('configuration');
    }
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
