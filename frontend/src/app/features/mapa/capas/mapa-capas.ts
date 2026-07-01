import { Component, OnInit, inject, signal } from '@angular/core';
import { RouterLink } from '@angular/router';

import { LoggingService } from '../../../core/services/logging.service';
import { NotificationService } from '../../../core/services/notification.service';
import { Archivo } from '../model/archivo.model';
import { ArchivoService } from '../services/archivo.service';

const MAX_FILE_SIZE_BYTES = 50_000_000; // 50MB, same client-side cap as the legacy capas_home.html

// TODO: integrate Keycloak / OpenID Connect here — mirrors the auth stub in
// core/interceptors/auth.interceptor.ts. The legacy form pulled this from
// #request.userPrincipal.name; there is no real principal yet.
const STUB_USUARIO = 'stub-user';

/**
 * Replaces the legacy `mapas/capas_home.html` (admin) and
 * `mapas/capas_home_user.html` (read-only) pair: an upload widget (POST
 * /api/mapas/archivos as multipart/form-data — no <form> element, per
 * ARCHITECTURE.md's frontend conventions) plus the uploaded-files table
 * (GET /api/mapas/archivos). The legacy pages' jQuery DataTables
 * search/sort/export toolbar is out of scope for this pass — see the PR
 * description.
 */
@Component({
  selector: 'app-mapa-capas',
  standalone: true,
  imports: [RouterLink],
  templateUrl: './mapa-capas.html',
  styleUrl: './mapa-capas.scss',
})
export class MapaCapas implements OnInit {
  private readonly archivoService = inject(ArchivoService);
  private readonly logging = inject(LoggingService);
  private readonly notifications = inject(NotificationService);

  protected readonly archivos = signal<Archivo[]>([]);
  protected readonly uploading = signal(false);
  protected readonly selectedFile = signal<File | null>(null);
  protected readonly descripcionCapa = signal('');

  ngOnInit(): void {
    this.loadArchivos();
  }

  protected onFileSelected(event: Event): void {
    const input = event.target as HTMLInputElement;
    const file = input.files?.[0] ?? null;

    if (file && file.size > MAX_FILE_SIZE_BYTES) {
      this.notifications.show(`El tamaño máximo es ${MAX_FILE_SIZE_BYTES / 1_000_000} MB.`);
      input.value = '';
      this.selectedFile.set(null);
      return;
    }

    this.selectedFile.set(file);
  }

  protected onDescripcionInput(event: Event): void {
    this.descripcionCapa.set((event.target as HTMLInputElement).value);
  }

  protected onSubmitUpload(): void {
    const file = this.selectedFile();
    const descripcion = this.descripcionCapa().trim();

    if (!file) {
      this.notifications.show('Selecciona un archivo antes de subirlo.');
      return;
    }
    if (!descripcion) {
      this.notifications.show('Ingresa una descripción del archivo.');
      return;
    }

    this.uploading.set(true);
    this.archivoService.upload(file, descripcion, STUB_USUARIO).subscribe({
      next: () => {
        this.logging.info('Layer file uploaded', file.name);
        this.uploading.set(false);
        this.selectedFile.set(null);
        this.descripcionCapa.set('');
        this.loadArchivos();
      },
      error: (error: unknown) => {
        this.logging.error('Layer file upload failed', error);
        this.notifications.show('No se pudo subir el archivo.');
        this.uploading.set(false);
      },
    });
  }

  private loadArchivos(): void {
    this.archivoService.getArchivos().subscribe((rows) => this.archivos.set(rows));
  }
}
