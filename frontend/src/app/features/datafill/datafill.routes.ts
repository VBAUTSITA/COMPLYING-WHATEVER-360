import { Routes } from '@angular/router';

export const DATAFILL_ROUTES: Routes = [
  {
    path: '',
    loadComponent: () =>
      import('./datafill-placeholder').then((m) => m.DatafillPlaceholder),
  },
];
