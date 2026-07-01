import { Routes } from '@angular/router';

export const INTERFERENCIA_ROUTES: Routes = [
  {
    path: '',
    loadComponent: () => import('./list/interferencia-list').then((m) => m.InterferenciaList),
  },
  {
    path: 'legal',
    loadComponent: () => import('./legal/interferencia-legal').then((m) => m.InterferenciaLegalList),
  },
  {
    path: 'historico',
    loadComponent: () =>
      import('./historico-list/interferencia-historico-list').then((m) => m.InterferenciaHistoricoList),
  },
  {
    path: 'historico/:id',
    loadComponent: () =>
      import('./historico-by-id/interferencia-historico-by-id').then((m) => m.InterferenciaHistoricoById),
  },
  {
    path: 'hist/:id',
    loadComponent: () => import('./detail/interferencia-detail').then((m) => m.InterferenciaDetail),
  },
];
