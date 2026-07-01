import { Injectable } from '@angular/core';
import { environment } from '../../../environments/environment';

export type LogLevel = 'debug' | 'info' | 'warn' | 'error';

/**
 * Single point of logging for the whole app. Do not call console.* directly
 * anywhere else — this is the only file allowed to (enforced by the
 * `no-console` ESLint rule).
 */
@Injectable({ providedIn: 'root' })
export class LoggingService {
  debug(message: string, ...context: unknown[]): void {
    this.write('debug', message, context);
  }

  info(message: string, ...context: unknown[]): void {
    this.write('info', message, context);
  }

  warn(message: string, ...context: unknown[]): void {
    this.write('warn', message, context);
  }

  error(message: string, ...context: unknown[]): void {
    this.write('error', message, context);
  }

  private write(level: LogLevel, message: string, context: unknown[]): void {
    if (level === 'debug' && environment.production) {
      return;
    }

    const entry = `[${new Date().toISOString()}] [${level.toUpperCase()}] ${message}`;

    // eslint-disable-next-line no-console
    console[level](entry, ...context);
  }
}
