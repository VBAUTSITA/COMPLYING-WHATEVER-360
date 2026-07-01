import { Component, OnInit, inject, signal } from '@angular/core';
import { RouterLink } from '@angular/router';

import { FieldValuePipe } from '../model/field-value.pipe';
import { INTERFERENCIA_COLUMNS } from '../model/interferencia-columns';
import { Interferencia } from '../model/interferencia.model';
import { InterferenciaService } from '../services/interferencia.service';

@Component({
  selector: 'app-interferencia-historico-list',
  standalone: true,
  imports: [RouterLink, FieldValuePipe],
  templateUrl: './interferencia-historico-list.html',
  styleUrl: './interferencia-historico-list.scss',
})
export class InterferenciaHistoricoList implements OnInit {
  private readonly interferenciaService = inject(InterferenciaService);

  protected readonly columns = INTERFERENCIA_COLUMNS;
  protected readonly rows = signal<Interferencia[]>([]);

  ngOnInit(): void {
    this.interferenciaService.getAllHistorico().subscribe((rows) => this.rows.set(rows));
  }
}
