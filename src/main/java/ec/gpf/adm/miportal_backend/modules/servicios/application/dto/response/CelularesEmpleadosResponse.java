package ec.gpf.adm.miportal_backend.modules.servicios.application.dto.response;

import java.util.Date;

public interface CelularesEmpleadosResponse {
    public String getNumeroCelular();
    public Long getCodigoPersona();
    public String getAceptacion();
    public Date getFechaAceptacion();
    public Date getFechaRenovacion();
    public String getModeloEquipo();
    public Long getCodigoEstadoCelular();
    public String getDescripcionEstadoCelular();
    public Long getCodigoProveedor();
    public String getRazonSocialProveedor();
    public String getActivo();
    public String getUsuarioModificacion();
    public Date getFechaModificacion();
    public Long getUltimoEstadoCelular();
    public String getComentario();
    public String getdescripcionUltimoEstado();
    public Long getCodigoUltimoEstadoCelular();
    public Long getCodigoSolicitud();
}
