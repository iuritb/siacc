import { HttpClientTestingModule, HttpTestingController } from '@angular/common/http/testing';
import { HttpErrorResponse, HttpHeaders, HttpResponse } from '@angular/common/http';
import { TestBed } from '@angular/core/testing';
import { RETORNO_CONSOLIDADO_HTTP_CONFIG } from '../../features/retorno-consolidado/config/retorno-consolidado-http.config';
import { ErroTecnicoConsolidado } from '../../features/retorno-consolidado/domain/retorno-consolidado-error.model';
import { RetornoConsolidadoService } from './retorno-consolidado.service';

describe('RetornoConsolidadoService', () => {
  let service: RetornoConsolidadoService;
  let http: HttpTestingController;

  beforeEach(() => {
    TestBed.configureTestingModule({
      imports: [HttpClientTestingModule],
      providers: [
        RetornoConsolidadoService,
        {
          provide: RETORNO_CONSOLIDADO_HTTP_CONFIG,
          useValue: { baseUrl: 'https://example.invalid/batch' }
        }
      ]
    });
    service = TestBed.inject(RetornoConsolidadoService);
    http = TestBed.inject(HttpTestingController);
  });

  afterEach(() => http.verify());

  describe('S01', () => {
    it('não executa requisição antes de subscribe', () => {
      service.consultarPorData('2026-12-15');
      service.baixarPorId(1);
      http.expectNone(() => true);
    });
  });

  describe('S02', () => {
    it('consulta por GET exato, sem params', () => {
      let recebido: unknown;
      service.consultarPorData('2026-12-15').subscribe(value => recebido = value);
      const request = http.expectOne('https://example.invalid/batch/consulta/consolidado/2026-12-15');
      expect(request.request.method).toBe('GET');
      expect(request.request.params.keys()).toEqual([]);
      request.flush([{ id: 1 }]);
      expect(recebido).toEqual([{ id: 1 }]);
    });
  });

  describe('S03', () => {
    it('download usa blob e resposta completa', () => {
      let recebido: HttpResponse<Blob> | undefined;
      service.baixarPorId(123).subscribe(response => recebido = response);
      const request = http.expectOne('https://example.invalid/batch/consulta/consolidado/123/download');
      expect(request.request.method).toBe('GET');
      expect(request.request.responseType).toBe('blob');
      const blob = new Blob(['cnab'], { type: 'application/octet-stream' });
      request.flush(blob, { status: 200, statusText: 'OK', headers: new HttpHeaders({ 'Content-Disposition': 'attachment; filename=\"retorno.txt\"' }) });
      expect(recebido?.body).toBeInstanceOf(Blob);
      expect(recebido?.headers.get('Content-Disposition')).toContain('retorno.txt');
    });
  });

  describe('S04', () => {
    it('configuração invalida produz erro reativo em ambos', () => {
      TestBed.resetTestingModule();
      TestBed.configureTestingModule({
        imports: [HttpClientTestingModule],
        providers: [
          RetornoConsolidadoService,
          { provide: RETORNO_CONSOLIDADO_HTTP_CONFIG, useValue: { baseUrl: '' } }
        ]
      });
      const invalidService = TestBed.inject(RetornoConsolidadoService);
      const invalidHttp = TestBed.inject(HttpTestingController);
      invalidService.consultarPorData('2026-12-15').subscribe({
        error: error => expect(error).toBeInstanceOf(ErroTecnicoConsolidado)
      });
      invalidService.baixarPorId(1).subscribe({
        error: error => expect(error).toBeInstanceOf(ErroTecnicoConsolidado)
      });
      http.verify();
      invalidHttp.verify();
    });
  });

  describe('S05', () => {
    it('rejeita data inválida sem requisição', () => {
      service.consultarPorData('2026-02-29').subscribe({
        error: error => expect(error).toBeInstanceOf(ErroTecnicoConsolidado)
      });
      http.expectNone(() => true);
    });
  });

  describe('S06', () => {
    it('rejeita id inválido sem requisição', () => {
      service.baixarPorId(0).subscribe({
        error: error => expect(error).toBeInstanceOf(ErroTecnicoConsolidado)
      });
      http.expectNone(() => true);
    });
  });

  describe('S07', () => {
    it.each([[], {}, [{ id: 1 }]])('preserva payload unknown %p', payload => {
      let recebido: unknown;
      service.consultarPorData('2026-12-15').subscribe(value => recebido = value);
      const request = http.expectOne('https://example.invalid/batch/consulta/consolidado/2026-12-15');
      request.flush(payload);
      expect(recebido).toEqual(payload);
    });
  });

  describe('S08', () => {
    it('preserva Blob e Content-Disposition', () => {
      let recebido: HttpResponse<Blob> | undefined;
      service.baixarPorId(10).subscribe(response => recebido = response);
      const request = http.expectOne('https://example.invalid/batch/consulta/consolidado/10/download');
      const blob = new Blob(['750']);
      request.flush(blob, { headers: { 'Content-Disposition': 'attachment; filename=\"750.txt\"' } });
      expect(recebido?.body).toBe(blob);
      expect(recebido?.headers.get('Content-Disposition')).toContain('750.txt');
    });
  });

  describe('S09', () => {
    it('download sem filename preserva resposta sem nome fabricado', () => {
      let recebido: HttpResponse<Blob> | undefined;
      service.baixarPorId(11).subscribe(response => recebido = response);
      const request = http.expectOne('https://example.invalid/batch/consulta/consolidado/11/download');
      request.flush(new Blob(['sem-nome']));
      expect(recebido?.body).toBeInstanceOf(Blob);
      expect(recebido?.headers.has('Content-Disposition')).toBe(false);
    });
  });

  describe('S10', () => {
    it.each([400, 403, 404, 500])('propaga HttpErrorResponse status %i sem normalização', status => {
      let erro: HttpErrorResponse | undefined;
      service.consultarPorData('2026-12-15').subscribe({
        error: value => erro = value
      });
      http.expectOne('https://example.invalid/batch/consulta/consolidado/2026-12-15')
        .flush({ mensagem: 'erro' }, { status, statusText: 'Erro' });
      expect(erro).toBeInstanceOf(HttpErrorResponse);
      expect(erro?.status).toBe(status);
    });

    it('propaga HttpErrorResponse no download', () => {
      let erro: HttpErrorResponse | undefined;
      service.baixarPorId(12).subscribe({ error: value => erro = value });
      http.expectOne('https://example.invalid/batch/consulta/consolidado/12/download')
        .flush(null, { status: 404, statusText: 'Nao encontrado' });
      expect(erro?.status).toBe(404);
    });
  });

  describe('S11', () => {
    it('propaga erro de rede com status 0 em consulta e download', () => {
      let consultaErro: HttpErrorResponse | undefined;
      let downloadErro: HttpErrorResponse | undefined;
      service.consultarPorData('2026-12-15').subscribe({ error: value => consultaErro = value });
      const consulta = http.expectOne('https://example.invalid/batch/consulta/consolidado/2026-12-15');
      consulta.error(new ProgressEvent('error'));
      expect(consultaErro?.status).toBe(0);

      service.baixarPorId(13).subscribe({ error: value => downloadErro = value });
      http.expectOne('https://example.invalid/batch/consulta/consolidado/13/download')
        .error(new ProgressEvent('error'));
      expect(downloadErro?.status).toBe(0);
    });
  });

  describe('S12', () => {
    it('unsubscribe cancela requisição pendente', () => {
      const subscription = service.consultarPorData('2026-12-15').subscribe();
      const request = http.expectOne('https://example.invalid/batch/consulta/consolidado/2026-12-15');
      subscription.unsubscribe();
      expect(request.cancelled).toBe(true);
    });
  });

  describe('S13', () => {
    it('duas inscrições independentes produzem duas requisições', () => {
      const observable = service.consultarPorData('2026-12-15');
      observable.subscribe();
      observable.subscribe();
      const requests = http.match(
        'https://example.invalid/batch/consulta/consolidado/2026-12-15'
      );
      expect(requests.length).toBe(2);
    });
  });
});
