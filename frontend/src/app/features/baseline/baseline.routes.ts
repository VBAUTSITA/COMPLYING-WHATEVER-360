import { Routes } from '@angular/router';

export const BASELINE_ROUTES: Routes = [
  {
    path: '',
    loadComponent: () =>
      import('./baseline-placeholder').then((m) => m.BaselinePlaceholder),
  },
];
