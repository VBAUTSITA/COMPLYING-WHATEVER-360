import { Injectable, inject } from '@angular/core';

import { environment } from '../../../../environments/environment';
import { LoggingService } from '../../../core/services/logging.service';

declare global {
  interface Window {
    google?: typeof google;
  }
}

/**
 * Injects the Google Maps JavaScript API `<script>` tag once, the same way
 * the legacy template loaded it (`async defer`, with the `geometry` library
 * used by the source's distance/radius tools). Angular components must not
 * touch the DOM `<script>` tag directly, so this is centralized here instead
 * of duplicated per component.
 */
@Injectable({ providedIn: 'root' })
export class GoogleMapsLoaderService {
  private readonly logging = inject(LoggingService);
  private loadPromise: Promise<typeof google.maps> | null = null;

  load(): Promise<typeof google.maps> {
    if (window.google?.maps) {
      return Promise.resolve(window.google.maps);
    }

    if (!this.loadPromise) {
      this.loadPromise = new Promise<typeof google.maps>((resolve, reject) => {
        const script = document.createElement('script');
        script.async = true;
        script.defer = true;
        script.src =
          `https://maps.googleapis.com/maps/api/js?key=${environment.googleMapsApiKey}` +
          `&libraries=geometry&loading=async`;
        script.onload = () => {
          if (window.google?.maps) {
            resolve(window.google.maps);
          } else {
            reject(new Error('Google Maps script loaded but window.google.maps is unavailable'));
          }
        };
        script.onerror = () => reject(new Error('Failed to load the Google Maps script'));
        document.head.appendChild(script);
      }).catch((error: unknown) => {
        this.logging.error('Google Maps failed to load', error);
        throw error;
      });
    }

    return this.loadPromise;
  }
}
