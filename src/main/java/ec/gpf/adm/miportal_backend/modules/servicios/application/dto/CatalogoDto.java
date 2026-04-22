package ec.gpf.adm.miportal_backend.modules.servicios.application.dto;

/** DTO genérico para catálogos (CatalogoResponse → DTO). */
public class CatalogoDto {
    private Long   codigo;
    private Long   codigoProceso;
    private Long   codigoSucursal;
    private String nombreSucursal;
    private String descripcion;
    private Double precio;
    private String genero;
    private String noDisponible;
    private Long   codigoProveedor;
    private String tipo;
    private String activo;
    private String razonSocial;
    private Long   valor;
    private String nombreParametro;
    private String nombre;
    private String direccion;
    private String telefono;
    private String comentario;
    private String texto;
    // getters/setters
    public Long getCodigo() { return codigo; }
    public void setCodigo(Long v) { this.codigo = v; }
    public Long getCodigoProceso() { return codigoProceso; }
    public void setCodigoProceso(Long v) { this.codigoProceso = v; }
    public Long getCodigoSucursal() { return codigoSucursal; }
    public void setCodigoSucursal(Long v) { this.codigoSucursal = v; }
    public String getNombreSucursal() { return nombreSucursal; }
    public void setNombreSucursal(String v) { this.nombreSucursal = v; }
    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String v) { this.descripcion = v; }
    public Double getPrecio() { return precio; }
    public void setPrecio(Double v) { this.precio = v; }
    public String getGenero() { return genero; }
    public void setGenero(String v) { this.genero = v; }
    public String getNoDisponible() { return noDisponible; }
    public void setNoDisponible(String v) { this.noDisponible = v; }
    public Long getCodigoProveedor() { return codigoProveedor; }
    public void setCodigoProveedor(Long v) { this.codigoProveedor = v; }
    public String getTipo() { return tipo; }
    public void setTipo(String v) { this.tipo = v; }
    public String getActivo() { return activo; }
    public void setActivo(String v) { this.activo = v; }
    public String getRazonSocial() { return razonSocial; }
    public void setRazonSocial(String v) { this.razonSocial = v; }
    public Long getValor() { return valor; }
    public void setValor(Long v) { this.valor = v; }
    public String getNombreParametro() { return nombreParametro; }
    public void setNombreParametro(String v) { this.nombreParametro = v; }
    public String getNombre() { return nombre; }
    public void setNombre(String v) { this.nombre = v; }
    public String getDireccion() { return direccion; }
    public void setDireccion(String v) { this.direccion = v; }
    public String getTelefono() { return telefono; }
    public void setTelefono(String v) { this.telefono = v; }
    public String getComentario() { return comentario; }
    public void setComentario(String v) { this.comentario = v; }
    public String getTexto() { return texto; }
    public void setTexto(String v) { this.texto = v; }
}
