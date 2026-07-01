import { Routes } from '@angular/router';

export const INTERFERENCIA_ROUTES: Routes = [
  {
    path: '',
    loadComponent: () =>
      import('./interferencia-placeholder').then((m) => m.InterferenciaPlaceholder),
  },
];
