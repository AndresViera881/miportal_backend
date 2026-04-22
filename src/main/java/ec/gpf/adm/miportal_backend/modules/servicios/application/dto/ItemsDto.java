package ec.gpf.adm.miportal_backend.modules.servicios.application.dto;

/** DTO para ItemsResponse (JOIN wf_items + ab_personas proveedor). */
public class ItemsDto {
    private Long   codigo;
    private String descripcion;
    private String genero;
    private Long   codigoProceso;
    private Long   codigoProveedor;
    private String nombresProveedor;
    private String razonSocial;
    private Double precio;
    private String noDisponible;
    private String tipo;
    private String activo;
    public Long getCodigo() { return codigo; }
    public void setCodigo(Long v) { this.codigo = v; }
    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String v) { this.descripcion = v; }
    public String getGenero() { return genero; }
    public void setGenero(String v) { this.genero = v; }
    public Long getCodigoProceso() { return codigoProceso; }
    public void setCodigoProceso(Long v) { this.codigoProceso = v; }
    public Long getCodigoProveedor() { return codigoProveedor; }
    public void setCodigoProveedor(Long v) { this.codigoProveedor = v; }
    public String getNombresProveedor() { return nombresProveedor; }
    public void setNombresProveedor(String v) { this.nombresProveedor = v; }
    public String getRazonSocial() { return razonSocial; }
    public void setRazonSocial(String v) { this.razonSocial = v; }
    public Double getPrecio() { return precio; }
    public void setPrecio(Double v) { this.precio = v; }
    public String getNoDisponible() { return noDisponible; }
    public void setNoDisponible(String v) { this.noDisponible = v; }
    public String getTipo() { return tipo; }
    public void setTipo(String v) { this.tipo = v; }
    public String getActivo() { return activo; }
    public void setActivo(String v) { this.activo = v; }
}
