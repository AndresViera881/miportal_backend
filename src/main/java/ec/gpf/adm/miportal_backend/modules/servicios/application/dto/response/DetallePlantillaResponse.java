package ec.gpf.adm.miportal_backend.modules.servicios.application.dto.response;

public interface DetallePlantillaResponse {
    public Long getCodigoItem();
    public String getDescripcionItem();
    public Double getPrecioItem();
    public Double getCantidadMaxima();
    public Double getPorcentajeColaborador();
    public Double getPorcentajeEmpresa();
    public Long getCodigoColor();
    public Long getCodigoPersona();
    public Long getCodigoProveedor();
    public String getRazonSocial();
    public String getDescripcionColor();
    public Double getValorReferencial();
    public String getNoDisponible();
}
