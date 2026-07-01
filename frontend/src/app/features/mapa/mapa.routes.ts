import { Routes } from '@angular/router';

export const MAPA_ROUTES: Routes = [
  {
    path: '',
    loadComponent: () => import('./map/mapa-map').then((m) => m.MapaMap),
  },
  {
    path: 'capas',
    loadComponent: () => import('./capas/mapa-capas').then((m) => m.MapaCapas),
  },
];
