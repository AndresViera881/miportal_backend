package ec.gpf.adm.miportal_backend.modules.bpm.infrastructure.adapters.persistence.adapter.jpa.projection;

import java.util.Date;

/**
 * Spring Data projection — resultado de buscarDocumentosPorFiltros().
 * Incluye todos los campos del JOIN con solicitudes y validaciones.
 */

public interface ArchivoResponse {
    String getArchivoEmergente();
    Long   getCodigo();
    Long   getCodigoProceso();
    Long   getCodigoDocumento();
    Long   getCodigoSolicitudColaborador();
    String getDescripcion();
    String getComentario();
    String getDirigidoA();
    String getDescripcionDocumento();
    Date getFechaCreacion();
    String getFileName();
    String getFullFileName();
    String getMimeType();
    String getTipoDocumento();
    String getNombreUsuario();
    String getUsuarioCreacion();
    String getExtensionesPermitidas();
    String getValidacionSolicitud();
    String getUsuarioValidacion();
    String getActivo();
    String getObligatorio();
    byte[] getContenido();
}
