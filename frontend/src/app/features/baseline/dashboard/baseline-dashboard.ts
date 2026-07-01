import { Component, OnInit, inject, signal } from '@angular/core';
import { ApexAxisChartSeries, ApexNonAxisChartSeries, ChartComponent } from 'ng-apexcharts';
import { forkJoin } from 'rxjs';
import { LoggingService } from '../../../core/services/logging.service';
import { BaselineGraph04, BaselineGraph05 } from '../models/baseline.models';
import { BaselineService } from '../baseline.service';

interface BarChartData {
  series: ApexAxisChartSeries;
  categories: string[];
  title: string;
}

interface PieChartData {
  series: ApexNonAxisChartSeries;
  labels: string[];
  title: string;
}

const BASELINE_COLOR = '#c3393d';
const PIE_COLORS = ['#b2a4c4', '#c3393d', '#000000', '#da272c'];

@Component({
  selector: 'app-baseline-dashboard',
  standalone: true,
  imports: [ChartComponent],
  templateUrl: './baseline-dashboard.html',
  styleUrl: './baseline-dashboard.scss',
})
export class BaselineDashboard implements OnInit {
  private readonly baselineService = inject(BaselineService);
  private readonly logging = inject(LoggingService);

  protected readonly loading = signal(true);
  protected readonly loadError = signal(false);

  protected readonly claseChart = signal<BarChartData | null>(null);
  protected readonly parametroChart = signal<BarChartData | null>(null);
  protected readonly estadoChart = signal<PieChartData | null>(null);
  protected readonly regionChart = signal<BarChartData | null>(null);
  protected readonly totals = signal<BaselineGraph04 | null>(null);

  protected readonly baselineColor = BASELINE_COLOR;
  protected readonly pieColors = PIE_COLORS;

  protected readonly formatPercent = (value: string | number | number[]): string => `${value} %`;

  ngOnInit(): void {
    forkJoin({
      graph01: this.baselineService.getGraph01(),
      graph02: this.baselineService.getGraph02(),
      graph03: this.baselineService.getGraph03(),
      graph04: this.baselineService.getGraph04(),
      graph05: this.baselineService.getGraph05(),
    }).subscribe({
      next: ({ graph01, graph02, graph03, graph04, graph05 }) => {
        this.claseChart.set({
          categories: graph01.map((row) => row.clase),
          series: [{ name: 'Cantidad', data: graph01.map((row) => row.cantidad) }],
          title: 'Clases (MO) en el Baseline',
        });

        this.parametroChart.set({
          categories: graph02.map((row) => row.parametro),
          series: [{ name: 'Cantidad', data: graph02.map((row) => row.cantidad) }],
          title: 'Parámetros en el Baseline',
        });

        this.estadoChart.set({
          labels: graph03.map((row) => row.estado),
          series: graph03.map((row) => row.cantidad),
          title: 'Distribución de Parámetros por Estado',
        });

        this.totals.set(graph04[0] ?? { cantidadMbts: 0, cantidadParametros: 0 });

        this.regionChart.set(this.buildRegionChart(graph05));

        this.loading.set(false);
      },
      error: (err: unknown) => {
        this.logging.error('Failed to load baseline dashboard data', err);
        this.loadError.set(true);
        this.loading.set(false);
      },
    });
  }

  private buildRegionChart(rows: BaselineGraph05[]): BarChartData {
    const regions = [...new Set(rows.map((row) => row.region))];
    const estados = [...new Set(rows.map((row) => row.estado))];

    const series = estados.map((estado) => ({
      name: estado,
      data: regions.map((region) =>
        rows
          .filter((row) => row.region === region && row.estado === estado)
          .reduce((sum, row) => sum + row.cantidad, 0),
      ),
    }));

    return {
      categories: regions,
      series,
      title: 'Cumplimiento del Baseline por Región',
    };
  }
}
