import { Component, OnInit, inject, signal } from '@angular/core';
import { RouterLink } from '@angular/router';

import { FieldValuePipe } from '../model/field-value.pipe';
import { INTERFERENCIA_LEGAL_COLUMNS } from '../model/interferencia-columns';
import { InterferenciaLegal } from '../model/interferencia.model';
import { InterferenciaService } from '../services/interferencia.service';

@Component({
  selector: 'app-interferencia-legal-list',
  standalone: true,
  imports: [RouterLink, FieldValuePipe],
  templateUrl: './interferencia-legal.html',
  styleUrl: './interferencia-legal.scss',
})
export class InterferenciaLegalList implements OnInit {
  private readonly interferenciaService = inject(InterferenciaService);

  protected readonly columns = INTERFERENCIA_LEGAL_COLUMNS;
  protected readonly rows = signal<InterferenciaLegal[]>([]);

  ngOnInit(): void {
    this.interferenciaService.getLegal().subscribe((rows) => this.rows.set(rows));
  }
}
