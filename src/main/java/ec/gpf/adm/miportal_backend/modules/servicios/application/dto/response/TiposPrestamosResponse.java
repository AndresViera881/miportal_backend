package ec.gpf.adm.miportal_backend.modules.servicios.application.dto.response;

import java.util.Date;

public interface TiposPrestamosResponse {
    public Long getCodigo();
    public Long getCodigoProducto();
    public String getDescripcionProducto();
    public String getDestinoGeneral();
    public String getCodigoFid();
    public String getDescripcionNivelFemsa();
    public int getLimiteMenor();
    public int getLimiteMayor();
    public Long getCodigoNivelFemsa();
    public String getCodigosNivelAprobacion();
    public Double getEncaje();
    public Double getTasaNominal();
    public Double getMontoMax();
    public Double getMontoMin();
    public int getPlazoMax();
    public int getPlazoMin();
    public String getActivo();
    public String getUsuarioActualizacion();
    public Date getFechaActualizacion();
}
