import { bootstrapApplication } from '@angular/platform-browser';
import { appConfig } from './app/app.config';
import { App } from './app/app';

bootstrapApplication(App, appConfig).catch((err: unknown) => {
  // Bootstrap failure happens before Angular DI (and LoggingService) exist.
  // eslint-disable-next-line no-console
  console.error('Application failed to bootstrap', err);
});
