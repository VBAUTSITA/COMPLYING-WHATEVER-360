import { Routes } from '@angular/router';
import { authGuard } from './core/guards/auth.guard';
import { Shell } from './core/layout/shell/shell';

export const routes: Routes = [
  {
    path: 'login',
    loadComponent: () => import('./features/login/login').then((m) => m.Login),
  },
  {
    path: '',
    component: Shell,
    canActivate: [authGuard],
    children: [
      { path: '', pathMatch: 'full', redirectTo: 'home' },
      {
        path: 'home',
        loadComponent: () => import('./features/home/home').then((m) => m.Home),
      },
      {
        path: 'baseline',
        loadChildren: () =>
          import('./features/baseline/baseline.routes').then((m) => m.BASELINE_ROUTES),
      },
      {
        path: 'interferencia',
        loadChildren: () =>
          import('./features/interferencia/interferencia.routes').then(
            (m) => m.INTERFERENCIA_ROUTES,
          ),
      },
      {
        path: 'mapa',
        loadChildren: () => import('./features/mapa/mapa.routes').then((m) => m.MAPA_ROUTES),
      },
      {
        path: 'datafill',
        loadChildren: () =>
          import('./features/datafill/datafill.routes').then((m) => m.DATAFILL_ROUTES),
      },
    ],
  },
  { path: '**', redirectTo: 'home' },
];
