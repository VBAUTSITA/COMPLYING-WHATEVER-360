import { Component, ElementRef, OnDestroy, AfterViewInit, ViewChild, inject, signal } from '@angular/core';
import { RouterLink } from '@angular/router';
import { forkJoin } from 'rxjs';

import { LoggingService } from '../../../core/services/logging.service';
import { NotificationService } from '../../../core/services/notification.service';
import { Marker, Marker5G, MarkerSites, PlotConstruccion } from '../model/mapa.model';
import { MapaService } from '../services/mapa.service';
import { GoogleMapsLoaderService } from './google-maps-loader.service';

type LayerKey = 'sector4g' | 'sites' | 'sector5g' | 'construccion';

/** Centered on Lima, Peru — the legacy dataset's regions (LIMA, LIMA SUR, LIMA NORTE, CENTRO, NORTE, SUR...) are all Peru-based. */
const DEFAULT_CENTER: google.maps.LatLngLiteral = { lat: -12.0464, lng: -77.0428 };
const DEFAULT_ZOOM = 6;

const LAYER_MARKER_COLOR: Record<LayerKey, string> = {
  sector4g: 'red',
  sites: 'blue',
  sector5g: 'green',
  construccion: 'yellow',
};

/**
 * Replaces the legacy `coordenadas/mapa_coordenadas.html` + `map_sector.js`
 * pair. Only the core "render markers/plots on the map, with per-layer
 * visibility toggles and an info popup" behavior is reimplemented — the
 * filter panel (select2), KMZ/CSV export (jszip), style switcher, marker
 * search box and distance/radius calculator from the legacy page are out of
 * scope for this pass (all jQuery/select2/jszip-dependent; see the PR
 * description for the full list).
 */
@Component({
  selector: 'app-mapa-map',
  standalone: true,
  imports: [RouterLink],
  templateUrl: './mapa-map.html',
  styleUrl: './mapa-map.scss',
})
export class MapaMap implements AfterViewInit, OnDestroy {
  @ViewChild('mapContainer', { static: true }) private readonly mapContainer!: ElementRef<HTMLDivElement>;

  private readonly mapaService = inject(MapaService);
  private readonly mapsLoader = inject(GoogleMapsLoaderService);
  private readonly logging = inject(LoggingService);
  private readonly notifications = inject(NotificationService);

  protected readonly loading = signal(true);
  protected readonly layerCounts = signal<Record<LayerKey, number>>({
    sector4g: 0,
    sites: 0,
    sector5g: 0,
    construccion: 0,
  });
  protected readonly layerVisible: Record<LayerKey, boolean> = {
    sector4g: true,
    sites: false,
    sector5g: false,
    construccion: false,
  };

  private map: google.maps.Map | null = null;
  private infoWindow: google.maps.InfoWindow | null = null;
  private readonly markersByLayer: Record<LayerKey, google.maps.Marker[]> = {
    sector4g: [],
    sites: [],
    sector5g: [],
    construccion: [],
  };

  ngAfterViewInit(): void {
    this.mapsLoader
      .load()
      .then(() => this.initMap())
      .catch((error: unknown) => {
        this.logging.error('Could not initialize the map', error);
        this.notifications.show('No se pudo cargar el mapa. Intenta recargar la página.');
        this.loading.set(false);
      });
  }

  ngOnDestroy(): void {
    this.infoWindow?.close();
    (Object.keys(this.markersByLayer) as LayerKey[]).forEach((layer) => this.clearLayer(layer));
  }

  protected toggleLayer(layer: LayerKey): void {
    this.layerVisible[layer] = !this.layerVisible[layer];
    const visibleMap = this.layerVisible[layer] ? this.map : null;
    this.markersByLayer[layer].forEach((marker) => marker.setMap(visibleMap));
  }

  private initMap(): void {
    this.map = new google.maps.Map(this.mapContainer.nativeElement, {
      center: DEFAULT_CENTER,
      zoom: DEFAULT_ZOOM,
    });
    this.infoWindow = new google.maps.InfoWindow();

    forkJoin({
      markers: this.mapaService.getMarkers(),
      sites: this.mapaService.getSites(),
      markers5G: this.mapaService.getMarkers5G(),
      plotConstruccion: this.mapaService.getPlotConstruccion(),
    }).subscribe({
      next: ({ markers, sites, markers5G, plotConstruccion }) => {
        this.drawSectorMarkers(markers);
        this.drawSiteMarkers(sites);
        this.drawSector5GMarkers(markers5G);
        this.drawPlotConstruccionMarkers(plotConstruccion);
        this.loading.set(false);
      },
      error: (error: unknown) => {
        this.logging.error('Failed to load map data', error);
        this.notifications.show('No se pudieron cargar los puntos del mapa.');
        this.loading.set(false);
      },
    });
  }

  private drawSectorMarkers(markers: Marker[]): void {
    const points = markers.filter((m) => m.latitude !== null && m.longitude !== null);
    points.forEach((m) => {
      const marker = this.createMarker(m.latitude, m.longitude, 'sector4g', m.sectorName ?? m.name ?? 'Sector');
      marker.addListener('click', () =>
        this.showInfo(marker, m.sectorName ?? m.name ?? 'Sector', [
          ['Sitio', m.name],
          ['Descripción / Azimuth', m.description],
          ['Prioridad', m.prioridadSector],
          ['Región', m.region],
          ['Distrito', m.distrito],
          ['Tiene 5G', m.tiene5g],
        ]),
      );
    });
    this.setLayerCount('sector4g', points.length);
  }

  private drawSiteMarkers(sites: MarkerSites[]): void {
    const points = sites.filter((s) => s.storedYLocation !== null && s.storedXLocation !== null);
    points.forEach((s) => {
      const marker = this.createMarker(
        s.storedYLocation,
        s.storedXLocation,
        'sites',
        s.siteName ?? 'Site',
        false,
      );
      marker.addListener('click', () =>
        this.showInfo(marker, s.siteName ?? 'Site', [
          ['Dirección', s.siteAddress],
          ['Tecnologías', s.tecnologias],
          ['Altura (mts)', s.alturaMts],
          ['Departamento', s.nombdep],
          ['Distrito', s.nombdist],
        ]),
      );
    });
    this.setLayerCount('sites', points.length);
  }

  private drawSector5GMarkers(markers5G: Marker5G[]): void {
    const points = markers5G.filter((m) => m.latitude !== null && m.longitude !== null);
    points.forEach((m) => {
      const marker = this.createMarker(m.latitude, m.longitude, 'sector5g', m.sectorName ?? 'Sector 5G', false);
      marker.addListener('click', () =>
        this.showInfo(marker, m.sectorName ?? 'Sector 5G', [
          ['Azimuth', m.description],
          ['PRB DL %', m.prbDlPct],
          ['PRB UL %', m.prbUlPct],
          ['Avg CQI', m.avgCqi],
        ]),
      );
    });
    this.setLayerCount('sector5g', points.length);
  }

  private drawPlotConstruccionMarkers(plots: PlotConstruccion[]): void {
    const points = plots.filter((p) => p.latitud !== null && p.longitud !== null);
    points.forEach((p) => {
      const marker = this.createMarker(
        p.latitud,
        p.longitud,
        'construccion',
        p.nombresite ?? 'Construcción',
        false,
      );
      marker.addListener('click', () =>
        this.showInfo(marker, p.nombresite ?? 'Construcción', [
          ['OT', p.ot],
          ['Estado sitio', p.estadoSitio],
          ['Tipo estación', p.tipoEstacion],
          ['Status OT', p.statusOt],
        ]),
      );
    });
    this.setLayerCount('construccion', points.length);
  }

  private createMarker(
    lat: number | null,
    lng: number | null,
    layer: LayerKey,
    title: string,
    visible = true,
  ): google.maps.Marker {
    const marker = new google.maps.Marker({
      position: { lat: lat ?? 0, lng: lng ?? 0 },
      map: visible ? this.map : null,
      title,
      icon: `https://maps.google.com/mapfiles/ms/icons/${LAYER_MARKER_COLOR[layer]}-dot.png`,
    });
    this.markersByLayer[layer].push(marker);
    return marker;
  }

  private setLayerCount(layer: LayerKey, count: number): void {
    this.layerCounts.update((counts) => ({ ...counts, [layer]: count }));
  }

  private clearLayer(layer: LayerKey): void {
    this.markersByLayer[layer].forEach((marker) => marker.setMap(null));
    this.markersByLayer[layer] = [];
  }

  private showInfo(marker: google.maps.Marker, title: string, rows: [string, string | number | null][]): void {
    if (!this.infoWindow || !this.map) {
      return;
    }
    const content = [
      `<strong>${this.escapeHtml(title)}</strong>`,
      ...rows
        .filter(([, value]) => value !== null && value !== '')
        .map(([label, value]) => `${this.escapeHtml(label)}: ${this.escapeHtml(String(value))}`),
    ].join('<br>');
    this.infoWindow.setContent(content);
    this.infoWindow.open(this.map, marker);
  }

  private escapeHtml(value: string): string {
    return value.replace(/[&<>"']/g, (char) => {
      switch (char) {
        case '&':
          return '&amp;';
        case '<':
          return '&lt;';
        case '>':
          return '&gt;';
        case '"':
          return '&quot;';
        default:
          return '&#39;';
      }
    });
  }
}
