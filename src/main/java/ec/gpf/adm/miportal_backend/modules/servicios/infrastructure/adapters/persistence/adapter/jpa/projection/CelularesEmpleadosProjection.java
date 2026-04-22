package ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.adapter.jpa.projection;

import java.util.Date;

public interface CelularesEmpleadosProjection {
    String getNumeroCelular();
    Long getCodigoPersona();
    String getAceptacion();
    Date getFechaAceptacion();
    Date getFechaRenovacion();
    String getModeloEquipo();
    Long getCodigoEstadoCelular();
    String getDescripcionEstadoCelular();
    Long getCodigoProveedor();
    String getRazonSocialProveedor();
    String getActivo();
    String getUsuarioModificacion();
    Date getFechaModificacion();
    Long getUltimoEstadoCelular();
    String getComentario();
    String getdescripcionUltimoEstado();
    Long getCodigoUltimoEstadoCelular();
    Long getCodigoSolicitud();
}
