package ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.adapter.jpa.projection;

import java.util.Date;

public interface CambiosEstadosSolicitudProjection {
    Long getCodigo();
    Long getCodigoSolicitudColaborador();
    Long getCodigoEstadoSolicitud();
    String getNombreUsuario();
    String getDescripcionEstado();
    Date getFecha();
    String getComentario();
}
