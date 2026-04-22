package ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.adapter.jpa.projection;

import java.util.Date;

public interface CelularesItemsProjection {
    Long getCodigoCabecera();
    Long getCodigoItem();
    Double getPrecioCabecera();
    String getNoDisponibleCelularItem();
    Long getCodigoCelular();
    String getDescripcionCelular();
    String getNombreUsuario();
    Date getFechaIngreso();
    Long getAnio();
    Long getMes();
    String getNoDisponibleCabecera();
    Long getCodigoProveedor();
    String getEquipoActivo();
}
