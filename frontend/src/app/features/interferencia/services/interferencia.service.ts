import { HttpClient } from '@angular/common/http';
import { Injectable, inject } from '@angular/core';
import { Observable } from 'rxjs';
import { tap } from 'rxjs/operators';

import { environment } from '../../../../environments/environment';
import { LoggingService } from '../../../core/services/logging.service';
import { Interferencia, InterferenciaLegal } from '../model/interferencia.model';

@Injectable({ providedIn: 'root' })
export class InterferenciaService {
  private readonly http = inject(HttpClient);
  private readonly logging = inject(LoggingService);
  private readonly baseUrl = `${environment.bffBaseUrl}/interferencia`;

  getAll(): Observable<Interferencia[]> {
    return this.http
      .get<Interferencia[]>(`${this.baseUrl}/list`)
      .pipe(tap((rows) => this.logging.debug('Loaded interferencia list', rows.length)));
  }

  getAllHistorico(): Observable<Interferencia[]> {
    return this.http
      .get<Interferencia[]>(`${this.baseUrl}/list/hist`)
      .pipe(tap((rows) => this.logging.debug('Loaded interferencia historico list', rows.length)));
  }

  getHistoricoByInterId(interId: number): Observable<Interferencia[]> {
    return this.http
      .get<Interferencia[]>(`${this.baseUrl}/hist/${interId}`)
      .pipe(tap((rows) => this.logging.debug('Loaded historico for caso', interId, rows.length)));
  }

  getByInterIdHist(interIdHist: number): Observable<Interferencia> {
    return this.http
      .get<Interferencia>(`${this.baseUrl}/hist/id/${interIdHist}`)
      .pipe(tap(() => this.logging.debug('Loaded historico detail', interIdHist)));
  }

  getLegal(): Observable<InterferenciaLegal[]> {
    return this.http
      .get<InterferenciaLegal[]>(`${this.baseUrl}/legal`)
      .pipe(tap((rows) => this.logging.debug('Loaded interferencia legal list', rows.length)));
  }
}
