import { HttpClient } from '@angular/common/http';
import { Injectable, inject } from '@angular/core';
import { Observable } from 'rxjs';
import { environment } from '../../../environments/environment';
import {
  BaselineGraph01,
  BaselineGraph02,
  BaselineGraph03,
  BaselineGraph04,
  BaselineGraph05,
} from './models/baseline.models';

/** Talks to the /api/baseline/graph01..05 BFF endpoints. */
@Injectable({ providedIn: 'root' })
export class BaselineService {
  private readonly http = inject(HttpClient);
  private readonly baseUrl = `${environment.bffBaseUrl}/baseline`;

  getGraph01(): Observable<BaselineGraph01[]> {
    return this.http.get<BaselineGraph01[]>(`${this.baseUrl}/graph01`);
  }

  getGraph02(): Observable<BaselineGraph02[]> {
    return this.http.get<BaselineGraph02[]>(`${this.baseUrl}/graph02`);
  }

  getGraph03(): Observable<BaselineGraph03[]> {
    return this.http.get<BaselineGraph03[]>(`${this.baseUrl}/graph03`);
  }

  getGraph04(): Observable<BaselineGraph04[]> {
    return this.http.get<BaselineGraph04[]>(`${this.baseUrl}/graph04`);
  }

  getGraph05(): Observable<BaselineGraph05[]> {
    return this.http.get<BaselineGraph05[]>(`${this.baseUrl}/graph05`);
  }
}
