import { HttpClient, HttpResponse } from '@angular/common/http';
import { Inject, Injectable } from '@angular/core';
import { defer, Observable } from 'rxjs';
import { ErroTecnicoConsolidado } from '../../features/retorno-consolidado/domain/retorno-consolidado-error.model';
import { validarDataConsulta, validarIdConsolidado } from '../../features/retorno-consolidado/domain/retorno-consolidado.helpers';
import {
  montarUrlConsulta,
  montarUrlDownload,
  RETORNO_CONSOLIDADO_HTTP_CONFIG,
  RetornoConsolidadoHttpConfig
} from '../../features/retorno-consolidado/config/retorno-consolidado-http.config';

@Injectable({ providedIn: 'root' })
export class RetornoConsolidadoService {
  constructor(
    private readonly http: HttpClient,
    @Inject(RETORNO_CONSOLIDADO_HTTP_CONFIG)
    private readonly config: RetornoConsolidadoHttpConfig
  ) {}

  consultarPorData(data: string): Observable<unknown> {
    return defer(() => {
      if (!validarDataConsulta(data)) {
        throw new ErroTecnicoConsolidado('argument', 'Argumento invalido');
      }
      const url = montarUrlConsulta(this.config.baseUrl, data);
      return this.http.get<unknown>(url);
    });
  }

  baixarPorId(id: number): Observable<HttpResponse<Blob>> {
    return defer(() => {
      if (!validarIdConsolidado(id)) {
        throw new ErroTecnicoConsolidado('argument', 'Argumento invalido');
      }
      const url = montarUrlDownload(this.config.baseUrl, id);
      return this.http.get(url, {
        observe: 'response',
        responseType: 'blob'
      });
    });
  }
}
