package ec.gpf.adm.miportal_backend.modules.servicios.application.dto.response;

import java.util.Date;

public interface ResponseBandejaEntrada {
    public Long getCodigo();
    public Date getFechaSolicitud();
    public Long getCodigoProceso();
    public String getDescripcionProceso();
    public String getEstadoSolicitud();
    public String getComentario();
    public String getNotificacion();
    public String getNuevoAportante();
    public Integer getCantidadArchivos();
}
