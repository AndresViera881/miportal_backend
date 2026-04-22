package ec.gpf.adm.miportal_backend.modules.servicios.application.dto.response;

import java.util.Date;

public interface PlantillasResponse {
    public Long getCodigo();
    public String getCodigoMarca();
    public String getDescripcion();
    public Date getFechaInicial();
    public Date getFechaFinal();
    public Long getCodigoRegional();
    public Date getFechaEntrega();
    public Long getPorcentajeEmpresa();
    public Long getPorcentajeColaborador();
    public String getGenero();
    public String getPagoCuotas();
    public String getEntrega();
    public String getPorcentajeTiempo();
    public String getCodigoEmpresa();
    public Long getCodigoSucursal();
    public String getNombreSucursal();
    public String getDescripcionEmpresa();
    public Long getCodigoEstadoPlantilla();
    public String getDescripcionEstado();
    public String getPlantillaExtraordinaria();
    public String getNombreUsuario();
    public String getDescripcionMarca();
}
