import { Component, inject } from '@angular/core';
import { RouterLink, RouterLinkActive, RouterOutlet } from '@angular/router';
import { NotificationService } from '../../services/notification.service';

interface NavLink {
  path: string;
  label: string;
}

@Component({
  selector: 'app-shell',
  standalone: true,
  imports: [RouterOutlet, RouterLink, RouterLinkActive],
  templateUrl: './shell.html',
  styleUrl: './shell.scss',
})
export class Shell {
  protected readonly notifications = inject(NotificationService);

  protected readonly title = 'RAN 360';

  protected readonly navLinks: NavLink[] = [
    { path: 'home', label: 'Home' },
    { path: 'baseline', label: 'Baseline' },
    { path: 'interferencia', label: 'Interferencia' },
    { path: 'mapa', label: 'Mapa' },
    { path: 'datafill', label: 'Datafill' },
  ];

  protected dismissNotification(): void {
    this.notifications.clear();
  }
}
