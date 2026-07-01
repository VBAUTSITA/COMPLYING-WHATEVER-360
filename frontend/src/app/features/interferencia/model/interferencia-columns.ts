import { Interferencia, InterferenciaLegal } from './interferencia.model';

export interface InterferenciaColumn<T> {
  key: keyof T;
  label: string;
}

/**
 * One consistent, fully-labeled column set reused by the list, historico
 * list and historico-by-id views (they all render the same record shape).
 * The legacy Thymeleaf tables had per-view header/cell mismatches (missing
 * cells shifting columns, a couple of typo'd field bindings) — this column
 * set fixes that instead of forking the inconsistency into three places.
 */
export const INTERFERENCIA_COLUMNS: InterferenciaColumn<Interferencia>[] = [
  { key: 'nroCaso', label: 'Nro. caso' },
  { key: 'siteCode', label: 'Sitio' },
  { key: 'nameSite', label: 'Site address' },
  { key: 'bandaAfectada', label: 'Banda afectada' },
  { key: 'rutaArchivo', label: 'Ruta archivo' },
  { key: 'subRegion', label: 'Sub región' },
  { key: 'departamento', label: 'Departamento' },
  { key: 'clusterName', label: 'Cluster' },
  { key: 'distrito', label: 'Distrito' },
  { key: 'celdasAfectadas', label: 'Celdas afectadas' },
  { key: 'responsableCaza', label: 'Responsable cacería' },
  { key: 'crqNumber', label: 'Número CRQ' },
  { key: 'dateCrqEnvio', label: 'Fecha envío CRQ' },
  { key: 'weekCrqEnvio', label: 'Semana envío CRQ' },
  { key: 'prioridCeldas', label: 'Prioridad celdas' },
  { key: 'prioridNivelInterfer', label: 'Prioridad nivel interferencia' },
  { key: 'fechaRecepcionReportOym', label: 'Fecha recepción reporte OYM' },
  { key: 'weekRecepcionReportOym', label: 'Semana recepción reporte OYM' },
  { key: 'tipoFuente', label: 'Tipo de fuente' },
  { key: 'areaNotificacion', label: 'Detalle fuente de interferencia' },
  { key: 'direccionInterferencia', label: 'Dirección de interferencia' },
  { key: 'nivelInterferencia', label: 'Nivel de interferencia' },
  { key: 'coordenadasInterferencia', label: 'Coordenadas de interferencia' },
  { key: 'fechaCorrectivoHfc', label: 'Fecha correctivo HFC' },
  { key: 'dateNotification', label: 'Fecha notificación' },
  { key: 'visitOym', label: 'Fecha visita OYM' },
  { key: 'estatusArea', label: 'Estatus área' },
  { key: 'subestatus', label: 'Subestatus' },
  { key: 'responsableArea', label: 'Responsable área' },
  { key: 'cartaDenuncia', label: 'Carta denuncia' },
  { key: 'cargoMtc', label: 'Cargo MTC' },
  { key: 'fechaSolucionMtc', label: 'Fecha solución MTC' },
  { key: 'fechaDeCese', label: 'Fecha de cese' },
  { key: 'fechaRptaMtc', label: 'Fecha rpta MTC' },
  { key: 'detallesInterferencia', label: 'Detalles de interferencia' },
  { key: 'fechaInterferencia', label: 'Fecha historial' },
  { key: 'fechaRegistroSiteDate', label: 'Fecha registro site' },
  { key: 'usuarioInterferencia', label: 'Usuario' },
];

export const INTERFERENCIA_LEGAL_COLUMNS: InterferenciaColumn<InterferenciaLegal>[] = [
  { key: 'nroCaso', label: 'Nro. de caso' },
  { key: 'siteCode', label: 'Código del site' },
  { key: 'nameSite', label: 'Nombre del site' },
  { key: 'tipoFuente', label: 'Tipo de interferencia' },
  { key: 'bandaAfectada', label: 'Banda afectada' },
  { key: 'direccionInterferencia', label: 'Ubicación' },
  { key: 'nivelInterferencia', label: 'Nivel de interferencia' },
  { key: 'coordenadasInterferencia', label: 'Coordenadas' },
  { key: 'rutaArchivo', label: 'Información técnica' },
  { key: 'departamento', label: 'Departamento' },
  { key: 'cartaDenuncia', label: 'Carta DMR' },
];
