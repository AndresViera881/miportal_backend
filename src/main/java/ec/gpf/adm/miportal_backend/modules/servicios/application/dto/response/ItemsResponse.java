package ec.gpf.adm.miportal_backend.modules.servicios.application.dto.response;

public interface ItemsResponse {
    public Long getCodigo();
    public String getDescripcion();
    public String getGenero();
    public Long getCodigoProceso();
    public Long getCodigoProveedor();
    public String getNombresProveedor();
    public String getRazonSocial();
    public Double getPrecio();
    public String getNoDisponible();
    public String getTipo();
    public String getActivo();
}
