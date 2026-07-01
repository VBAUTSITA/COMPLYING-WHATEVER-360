import { Component } from '@angular/core';
import { RouterLink } from '@angular/router';

interface PortalTile {
  path: string;
  label: string;
  description: string;
}

@Component({
  selector: 'app-home',
  standalone: true,
  imports: [RouterLink],
  templateUrl: './home.html',
  styleUrl: './home.scss',
})
export class Home {
  protected readonly tiles: PortalTile[] = [
    { path: '/baseline', label: 'Baseline', description: 'Comparador y dashboard de baseline.' },
    { path: '/interferencia', label: 'Interferencia', description: 'Panel de casos de interferencia.' },
    { path: '/mapa', label: 'Mapa', description: 'Capas y archivos de planificación.' },
    { path: '/datafill', label: 'Datafill', description: 'Book RRU y datafill de sitios.' },
  ];
}
