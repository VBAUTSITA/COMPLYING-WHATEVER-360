import { ErrorHandler, Injectable, inject } from '@angular/core';
import { HttpErrorResponse } from '@angular/common/http';
import { LoggingService } from '../services/logging.service';
import { NotificationService } from '../services/notification.service';

const GENERIC_MESSAGE = 'Algo salió mal. Intenta nuevamente en unos minutos.';

/**
 * Catches every uncaught error (template, RxJS, HTTP) app-wide. Technical
 * detail always goes to LoggingService; the user only ever sees a generic,
 * non-leaky message via NotificationService.
 */
@Injectable()
export class GlobalErrorHandler implements ErrorHandler {
  private readonly logging = inject(LoggingService);
  private readonly notifications = inject(NotificationService);

  handleError(error: unknown): void {
    const safeMessage = this.toSafeMessage(error);

    this.logging.error('Unhandled application error', error);
    this.notifications.show(safeMessage);
  }

  private toSafeMessage(error: unknown): string {
    if (error instanceof HttpErrorResponse) {
      if (error.status === 0) {
        return 'No se pudo conectar con el servidor. Verifica tu conexión.';
      }
      if (error.status === 401 || error.status === 403) {
        return 'No tienes permisos para realizar esta acción.';
      }
      if (error.status === 404) {
        return 'El recurso solicitado no existe.';
      }
    }

    return GENERIC_MESSAGE;
  }
}
