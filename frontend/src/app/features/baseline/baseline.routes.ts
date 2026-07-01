import { Routes } from '@angular/router';

export const BASELINE_ROUTES: Routes = [
  {
    path: '',
    loadComponent: () =>
      import('./dashboard/baseline-dashboard').then((m) => m.BaselineDashboard),
  },
];
