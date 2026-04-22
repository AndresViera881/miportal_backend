package ec.gpf.adm.miportal_backend.modules.servicios.application.dto.response;

import java.util.Date;

public interface CelularesItemsResponse {
    public Long getCodigoCabecera();
    public Long getCodigoItem();
    public Double getPrecioCabecera();
    public String getNoDisponibleCelularItem();
    public Long getCodigoCelular();
    public String getDescripcionCelular();
    public String getNombreUsuario();
    public Date getFechaIngreso();
    public Long getAnio();
    public Long getMes();
    public String getNoDisponibleCabecera();
    public Long getCodigoProveedor();
    public String getEquipoActivo();
}
