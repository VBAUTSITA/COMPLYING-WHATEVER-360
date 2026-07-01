import { Component, OnInit, inject, signal } from '@angular/core';
import { ActivatedRoute, RouterLink } from '@angular/router';

import { FieldValuePipe } from '../model/field-value.pipe';
import { INTERFERENCIA_COLUMNS } from '../model/interferencia-columns';
import { Interferencia } from '../model/interferencia.model';
import { InterferenciaService } from '../services/interferencia.service';

@Component({
  selector: 'app-interferencia-detail',
  standalone: true,
  imports: [RouterLink, FieldValuePipe],
  templateUrl: './interferencia-detail.html',
  styleUrl: './interferencia-detail.scss',
})
export class InterferenciaDetail implements OnInit {
  private readonly route = inject(ActivatedRoute);
  private readonly interferenciaService = inject(InterferenciaService);

  protected readonly fields = INTERFERENCIA_COLUMNS;
  protected readonly interferencia = signal<Interferencia | null>(null);

  ngOnInit(): void {
    const id = Number(this.route.snapshot.paramMap.get('id'));
    this.interferenciaService.getByInterIdHist(id).subscribe((row) => this.interferencia.set(row));
  }
}
