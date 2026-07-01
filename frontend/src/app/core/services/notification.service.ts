import { Injectable, signal } from '@angular/core';

/**
 * Holds the current user-facing banner message, if any. GlobalErrorHandler
 * pushes safe messages here; the shell layout renders them.
 */
@Injectable({ providedIn: 'root' })
export class NotificationService {
  readonly message = signal<string | null>(null);

  show(message: string): void {
    this.message.set(message);
  }

  clear(): void {
    this.message.set(null);
  }
}
