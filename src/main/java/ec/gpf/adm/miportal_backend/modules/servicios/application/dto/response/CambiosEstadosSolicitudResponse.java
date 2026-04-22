package ec.gpf.adm.miportal_backend.modules.servicios.application.dto.response;

import java.util.Date;

public interface CambiosEstadosSolicitudResponse {
    public Long getCodigo();
    public Long getCodigoSolicitudColaborador();
    public Long getCodigoEstadoSolicitud();
    public String getNombreUsuario();
    public String getDescripcionEstado();
    public Date getFecha();
    public String getComentario();

}
