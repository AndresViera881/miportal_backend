package ec.gpf.adm.miportal_backend.modules.servicios.application.dto;

public class DetallePlantillaDto {
    private Long   codigoItem;
    private String descripcionItem;
    private Double precioItem;
    private Double cantidadMaxima;
    private Double porcentajeColaborador;
    private Double porcentajeEmpresa;
    private Long   codigoColor;
    private Long   codigoPersona;
    private Long   codigoProveedor;
    private String razonSocial;
    private String descripcionColor;
    private Double valorReferencial;
    private String noDisponible;
    public Long getCodigoItem() { return codigoItem; }
    public void setCodigoItem(Long v) { this.codigoItem = v; }
    public String getDescripcionItem() { return descripcionItem; }
    public void setDescripcionItem(String v) { this.descripcionItem = v; }
    public Double getPrecioItem() { return precioItem; }
    public void setPrecioItem(Double v) { this.precioItem = v; }
    public Double getCantidadMaxima() { return cantidadMaxima; }
    public void setCantidadMaxima(Double v) { this.cantidadMaxima = v; }
    public Double getPorcentajeColaborador() { return porcentajeColaborador; }
    public void setPorcentajeColaborador(Double v) { this.porcentajeColaborador = v; }
    public Double getPorcentajeEmpresa() { return porcentajeEmpresa; }
    public void setPorcentajeEmpresa(Double v) { this.porcentajeEmpresa = v; }
    public Long getCodigoColor() { return codigoColor; }
    public void setCodigoColor(Long v) { this.codigoColor = v; }
    public Long getCodigoPersona() { return codigoPersona; }
    public void setCodigoPersona(Long v) { this.codigoPersona = v; }
    public Long getCodigoProveedor() { return codigoProveedor; }
    public void setCodigoProveedor(Long v) { this.codigoProveedor = v; }
    public String getRazonSocial() { return razonSocial; }
    public void setRazonSocial(String v) { this.razonSocial = v; }
    public String getDescripcionColor() { return descripcionColor; }
    public void setDescripcionColor(String v) { this.descripcionColor = v; }
    public Double getValorReferencial() { return valorReferencial; }
    public void setValorReferencial(Double v) { this.valorReferencial = v; }
    public String getNoDisponible() { return noDisponible; }
    public void setNoDisponible(String v) { this.noDisponible = v; }
}
