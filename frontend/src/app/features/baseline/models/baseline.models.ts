/** Row of vw_plani_baseline_dash01: MO class homologation counts by state. */
export interface BaselineGraph01 {
  clase: string;
  estado: string;
  cantidad: number;
}

/** Row of vw_plani_baseline_dash02: parameter homologation counts by state. */
export interface BaselineGraph02 {
  parametro: string;
  estado: string;
  cantidad: number;
}

/** Row of vw_plani_baseline_dash03: overall parameter state distribution. */
export interface BaselineGraph03 {
  estado: string;
  cantidad: number;
}

/** Row of vw_plani_baseline_dash04: baseline totals for the KPI cards. */
export interface BaselineGraph04 {
  cantidadMbts: number;
  cantidadParametros: number;
}

/** Row of vw_plani_baseline_dash05: parameter compliance by region and MO class. */
export interface BaselineGraph05 {
  region: string;
  clase: string;
  estado: string;
  cantidad: number;
}
