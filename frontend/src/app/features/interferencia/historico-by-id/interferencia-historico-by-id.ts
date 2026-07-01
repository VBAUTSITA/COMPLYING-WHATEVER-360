import { Component, OnInit, inject, signal } from '@angular/core';
import { ActivatedRoute, RouterLink } from '@angular/router';

import { FieldValuePipe } from '../model/field-value.pipe';
import { INTERFERENCIA_COLUMNS } from '../model/interferencia-columns';
import { Interferencia } from '../model/interferencia.model';
import { InterferenciaService } from '../services/interferencia.service';

@Component({
  selector: 'app-interferencia-historico-by-id',
  standalone: true,
  imports: [RouterLink, FieldValuePipe],
  templateUrl: './interferencia-historico-by-id.html',
  styleUrl: './interferencia-historico-by-id.scss',
})
export class InterferenciaHistoricoById implements OnInit {
  private readonly route = inject(ActivatedRoute);
  private readonly interferenciaService = inject(InterferenciaService);

  protected readonly columns = INTERFERENCIA_COLUMNS;
  protected readonly rows = signal<Interferencia[]>([]);
  protected readonly interId = signal<number | null>(null);

  ngOnInit(): void {
    const id = Number(this.route.snapshot.paramMap.get('id'));
    this.interId.set(id);
    this.interferenciaService.getHistoricoByInterId(id).subscribe((rows) => this.rows.set(rows));
  }
}
