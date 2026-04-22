package ec.gpf.adm.miportal_backend.modules.servicios.application.dto.response;

import java.util.Date;

public interface NivelesAprobacionResponse {
    public Long getCodigo();
    public Long getCodigoFid();
    public String getDescripcion();
    public String getDestinoGeneral();
    public String getActivo();
    public String getUsuarioActualizacion();
    public Date getFechaActualizacion();
}
