package ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.adapter.jpa.projection;

import java.util.Date;

public interface ResponseBandejaEntradaProjection {
    Long getCodigo();
    Date getFechaSolicitud();
    Long getCodigoProceso();
    String getDescripcionProceso();
    String getEstadoSolicitud();
    String getComentario();
    String getNotificacion();
    String getNuevoAportante();
    Integer getCantidadArchivos();
}
