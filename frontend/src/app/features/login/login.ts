import { Component, inject, signal } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { Router } from '@angular/router';
import { LoggingService } from '../../core/services/logging.service';

@Component({
  selector: 'app-login',
  standalone: true,
  imports: [FormsModule],
  templateUrl: './login.html',
  styleUrl: './login.scss',
})
export class Login {
  private readonly router = inject(Router);
  private readonly logging = inject(LoggingService);

  protected username = '';
  protected password = '';
  protected readonly error = signal<string | null>(null);

  protected submit(): void {
    if (!this.username || !this.password) {
      this.error.set('Código y contraseña son requeridos.');
      return;
    }

    // TODO: integrate Keycloak / OpenID Connect here
    this.logging.info('Stub login submitted', { username: this.username });
    this.error.set(null);
    void this.router.navigateByUrl('/home');
  }
}
