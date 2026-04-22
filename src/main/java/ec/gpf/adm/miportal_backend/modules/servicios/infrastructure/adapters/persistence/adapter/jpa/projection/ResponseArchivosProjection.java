package ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.adapter.jpa.projection;

import java.util.Date;

public interface ResponseArchivosProjection {
    String getarchivoEmergente();
    Long getCodigo();
    Long getCodigoProceso();
    Long getCodigoDocumento();
    Long getCodigoSolicitudColaborador();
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
    String getvalidacionSolicitud();
    String getUsuarioValidacion();
    String getActivo();
    String getObligatorio();
    byte[] getContenido();
}
