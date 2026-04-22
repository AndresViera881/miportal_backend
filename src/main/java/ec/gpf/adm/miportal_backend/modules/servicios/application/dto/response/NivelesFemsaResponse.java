package ec.gpf.adm.miportal_backend.modules.servicios.application.dto.response;

import java.util.Date;

public interface NivelesFemsaResponse {
    public Long getCodigo();
    public String getDescripcion();
    public String getActivo();
    public Long getLimiteMayor();
    public Long getLimiteMenor();
    public String getUsuarioActualizacion();
    public Date getFechaActualizacion();
}
