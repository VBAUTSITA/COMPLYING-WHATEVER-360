import { HttpClient } from '@angular/common/http';
import { Injectable, inject } from '@angular/core';
import { Observable } from 'rxjs';
import { tap } from 'rxjs/operators';

import { environment } from '../../../../environments/environment';
import { LoggingService } from '../../../core/services/logging.service';
import { Marker, Marker5G, MarkerSites, PlotConstruccion } from '../model/mapa.model';

/**
 * Typed HTTP client over /api/mapa/**, replacing the legacy
 * MapController#showMap, which pre-serialized all four lists into the
 * Thymeleaf model as JSON strings for inline `<script>` injection.
 */
@Injectable({ providedIn: 'root' })
export class MapaService {
  private readonly http = inject(HttpClient);
  private readonly logging = inject(LoggingService);
  private readonly baseUrl = `${environment.bffBaseUrl}/mapa`;

  getMarkers(): Observable<Marker[]> {
    return this.http
      .get<Marker[]>(`${this.baseUrl}/markers`)
      .pipe(tap((rows) => this.logging.debug('Loaded 4G sector markers', rows.length)));
  }

  getSites(): Observable<MarkerSites[]> {
    return this.http
      .get<MarkerSites[]>(`${this.baseUrl}/sites`)
      .pipe(tap((rows) => this.logging.debug('Loaded site markers', rows.length)));
  }

  getMarkers5G(): Observable<Marker5G[]> {
    return this.http
      .get<Marker5G[]>(`${this.baseUrl}/markers-5g`)
      .pipe(tap((rows) => this.logging.debug('Loaded 5G sector markers', rows.length)));
  }

  getPlotConstruccion(): Observable<PlotConstruccion[]> {
    return this.http
      .get<PlotConstruccion[]>(`${this.baseUrl}/plot-construccion`)
      .pipe(tap((rows) => this.logging.debug('Loaded construction plot points', rows.length)));
  }
}
