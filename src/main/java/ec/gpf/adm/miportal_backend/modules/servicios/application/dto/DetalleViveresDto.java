package ec.gpf.adm.miportal_backend.modules.servicios.application.dto;

public class DetalleViveresDto {
    private Long   codigo;
    private String identificacion;
    private String nombreEmpleado;
    private String nombreEmpresa;
    private String lugarEntrega;
    private String centroCosto;
    private Long   codigoItem;
    private String item;
    private String cantidadSolicitada;
    public Long getCodigo() { return codigo; }
    public void setCodigo(Long v) { this.codigo = v; }
    public String getIdentificacion() { return identificacion; }
    public void setIdentificacion(String v) { this.identificacion = v; }
    public String getNombreEmpleado() { return nombreEmpleado; }
    public void setNombreEmpleado(String v) { this.nombreEmpleado = v; }
    public String getNombreEmpresa() { return nombreEmpresa; }
    public void setNombreEmpresa(String v) { this.nombreEmpresa = v; }
    public String getLugarEntrega() { return lugarEntrega; }
    public void setLugarEntrega(String v) { this.lugarEntrega = v; }
    public String getCentroCosto() { return centroCosto; }
    public void setCentroCosto(String v) { this.centroCosto = v; }
    public Long getCodigoItem() { return codigoItem; }
    public void setCodigoItem(Long v) { this.codigoItem = v; }
    public String getItem() { return item; }
    public void setItem(String v) { this.item = v; }
    public String getCantidadSolicitada() { return cantidadSolicitada; }
    public void setCantidadSolicitada(String v) { this.cantidadSolicitada = v; }
}
