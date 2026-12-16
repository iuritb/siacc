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
    it('consulta válida permanece lazy antes da inscrição', () => {
      const consulta = service.consultarPorData('2026-12-15');
      http.expectNone(() => true);
      consulta.subscribe();
      http.expectOne('https://example.invalid/batch/consulta/consolidado/2026-12-15')
        .flush([]);
    });

    it('download válido permanece lazy antes da inscrição', () => {
      const download = service.baixarPorId(1);
      http.expectNone(() => true);
      download.subscribe();
      http.expectOne('https://example.invalid/batch/consulta/consolidado/1/download')
        .flush(new Blob(['cnab']));
    });

    it('consulta com argumento inválido cria Observable lazy e entrega erro após subscribe', () => {
      let observableErro: unknown;
      let erro: unknown;
      expect(() => {
        observableErro = service.consultarPorData('2026-02-29');
      }).not.toThrow();
      http.expectNone(() => true);
      expect(observableErro).toBeDefined();
      (observableErro as { subscribe: (observer: { error: (value: unknown) => void }) => void })
        .subscribe({ error: value => erro = value });
      expect(erro).toBeInstanceOf(ErroTecnicoConsolidado);
      if (erro instanceof ErroTecnicoConsolidado) {
        expect(erro.kind).toBe('argument');
      }
      http.expectNone(() => true);
    });

    it('download com argumento inválido cria Observable lazy e entrega erro após subscribe', () => {
      let observableErro: unknown;
      let erro: unknown;
      expect(() => {
        observableErro = service.baixarPorId(0);
      }).not.toThrow();
      http.expectNone(() => true);
      (observableErro as { subscribe: (observer: { error: (value: unknown) => void }) => void })
        .subscribe({ error: value => erro = value });
      expect(erro).toBeInstanceOf(ErroTecnicoConsolidado);
      if (erro instanceof ErroTecnicoConsolidado) {
        expect(erro.kind).toBe('argument');
      }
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
    it('consulta com configuração invalida cria Observable lazy e entrega erro reativo', () => {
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
      let observable: unknown;
      let consultaErro: unknown;
      expect(() => {
        observable = invalidService.consultarPorData('2026-12-15');
      }).not.toThrow();
      invalidHttp.expectNone(() => true);
      (observable as { subscribe: (observer: { error: (value: unknown) => void }) => void })
        .subscribe({ error: error => consultaErro = error });
      expect(consultaErro).toBeInstanceOf(ErroTecnicoConsolidado);
      if (consultaErro instanceof ErroTecnicoConsolidado) {
        expect(consultaErro.kind).toBe('configuration');
      }
      invalidHttp.expectNone(() => true);
      invalidHttp.verify();
    });

    it('download com configuração invalida cria Observable lazy e entrega erro reativo', () => {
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
      let observable: unknown;
      let downloadErro: unknown;
      expect(() => {
        observable = invalidService.baixarPorId(1);
      }).not.toThrow();
      invalidHttp.expectNone(() => true);
      (observable as { subscribe: (observer: { error: (value: unknown) => void }) => void })
        .subscribe({ error: error => downloadErro = error });
      expect(downloadErro).toBeInstanceOf(ErroTecnicoConsolidado);
      if (downloadErro instanceof ErroTecnicoConsolidado) {
        expect(downloadErro.kind).toBe('configuration');
      }
      invalidHttp.expectNone(() => true);
      invalidHttp.verify();
    });
  });

  describe('S05', () => {
    it('rejeita data inválida sem requisição', () => {
      const observable = service.consultarPorData('2026-02-29');
      http.expectNone(() => true);
      let erro: unknown;
      observable.subscribe({ error: value => erro = value });
      expect(erro).toBeInstanceOf(ErroTecnicoConsolidado);
      if (erro instanceof ErroTecnicoConsolidado) {
        expect(erro.kind).toBe('argument');
      }
      http.expectNone(() => true);
    });
  });

  describe('S06', () => {
    it('rejeita id inválido sem requisição', () => {
      const observable = service.baixarPorId(0);
      http.expectNone(() => true);
      let erro: unknown;
      observable.subscribe({ error: value => erro = value });
      expect(erro).toBeInstanceOf(ErroTecnicoConsolidado);
      if (erro instanceof ErroTecnicoConsolidado) {
        expect(erro.kind).toBe('argument');
      }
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

    it.each([400, 403, 404, 500])('propaga HttpErrorResponse no download status %i', status => {
      let erro: HttpErrorResponse | undefined;
      service.baixarPorId(12).subscribe({ error: value => erro = value });
      http.expectOne('https://example.invalid/batch/consulta/consolidado/12/download')
        .flush(null, { status, statusText: 'Erro' });
      expect(erro).toBeInstanceOf(HttpErrorResponse);
      expect(erro?.status).toBe(status);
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
    it('unsubscribe cancela requisição pendente da consulta', () => {
      let proximaEmissao = false;
      let erroIndevido = false;
      let concluidaIndevida = false;
      const subscription = service.consultarPorData('2026-12-15').subscribe({
        next: () => proximaEmissao = true,
        error: () => erroIndevido = true,
        complete: () => concluidaIndevida = true
      });
      const request = http.expectOne('https://example.invalid/batch/consulta/consolidado/2026-12-15');
      subscription.unsubscribe();
      expect(request.cancelled).toBe(true);
      expect(proximaEmissao).toBe(false);
      expect(erroIndevido).toBe(false);
      expect(concluidaIndevida).toBe(false);
    });
    it('unsubscribe cancela requisição pendente do download', () => {
      let proximaEmissao = false;
      let erroIndevido = false;
      let concluidaIndevida = false;
      const subscription = service.baixarPorId(14).subscribe({
        next: () => proximaEmissao = true,
        error: () => erroIndevido = true,
        complete: () => concluidaIndevida = true
      });
      const request = http.expectOne('https://example.invalid/batch/consulta/consolidado/14/download');
      subscription.unsubscribe();
      expect(request.cancelled).toBe(true);
      expect(proximaEmissao).toBe(false);
      expect(erroIndevido).toBe(false);
      expect(concluidaIndevida).toBe(false);
    });
  });

  describe('S13', () => {
    it('duas inscrições independentes de consulta produzem duas requisições concluídas', () => {
      const observableConsulta = service.consultarPorData('2026-12-15');
      observableConsulta.subscribe();
      observableConsulta.subscribe();
      const consultas = http.match(
        'https://example.invalid/batch/consulta/consolidado/2026-12-15'
      );
      expect(consultas.length).toBe(2);
      consultas.forEach(request => request.flush([]));
    });
    it('duas inscrições independentes de download produzem duas requisições concluídas', () => {
      const observableDownload = service.baixarPorId(15);
      observableDownload.subscribe();
      observableDownload.subscribe();
      const downloads = http.match(
        'https://example.invalid/batch/consulta/consolidado/15/download'
      );
      expect(downloads.length).toBe(2);
      downloads.forEach(request => request.flush(new Blob(['cnab'])));
    });
  });
});
