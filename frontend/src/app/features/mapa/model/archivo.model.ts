/** Mirrors com.claro.ran360.bff.mapas.dto.ArchivoDto. Uploaded map layer file. */
export interface Archivo {
  id: number | null;
  nombreArchivoCapa: string | null;
  archivoCapa: string | null;
  descripcionCapa: string | null;
  usuarioArchivo: string | null;
  fechaCarga: string | null;
}
