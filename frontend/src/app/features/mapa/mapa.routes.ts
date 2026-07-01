import { Routes } from '@angular/router';

export const MAPA_ROUTES: Routes = [
  {
    path: '',
    loadComponent: () => import('./mapa-placeholder').then((m) => m.MapaPlaceholder),
  },
];
