package ec.gpf.adm.miportal_backend.modules.servicios.application.dto.response;

import java.util.Date;

public interface ProductoFidResponse {
    public Long getCodigo();
    public String getCodigoFid();
    public String getDescripcion();
    public String getDestinoGeneral();
    public String getActivo();
    public String getUsuarioActualizacion();
    public Date getFechaActualizacion();
}
