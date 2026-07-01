import { HttpClient } from '@angular/common/http';
import { Injectable, inject } from '@angular/core';
import { Observable } from 'rxjs';
import { tap } from 'rxjs/operators';

import { environment } from '../../../../environments/environment';
import { LoggingService } from '../../../core/services/logging.service';
import { Archivo } from '../model/archivo.model';

/**
 * Typed HTTP client over /api/mapas/**, replacing the legacy
 * MapasController's listar/listar-admin views and its
 * POST /mapas/subir multipart form.
 */
@Injectable({ providedIn: 'root' })
export class ArchivoService {
  private readonly http = inject(HttpClient);
  private readonly logging = inject(LoggingService);
  private readonly baseUrl = `${environment.bffBaseUrl}/mapas`;

  getArchivos(): Observable<Archivo[]> {
    return this.http
      .get<Archivo[]>(`${this.baseUrl}/archivos`)
      .pipe(tap((rows) => this.logging.debug('Loaded uploaded layer files', rows.length)));
  }

  upload(archivo: File, descripcionCapa: string, usuarioArchivo: string): Observable<Archivo> {
    const formData = new FormData();
    formData.append('archivo', archivo, archivo.name);
    formData.append('descripcionCapa', descripcionCapa);
    formData.append('usuarioArchivo', usuarioArchivo);

    return this.http
      .post<Archivo>(`${this.baseUrl}/archivos`, formData)
      .pipe(tap(() => this.logging.info('Uploaded layer file', archivo.name)));
  }
}
