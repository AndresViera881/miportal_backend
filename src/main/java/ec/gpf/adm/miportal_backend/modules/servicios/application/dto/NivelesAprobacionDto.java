package ec.gpf.adm.miportal_backend.modules.servicios.application.dto;

import java.util.Date;

public class NivelesAprobacionDto {
    private Long   codigo;
    private Long   codigoFid;
    private String descripcion;
    private String destinoGeneral;
    private String activo;
    private String usuarioActualizacion;
    private Date fechaActualizacion;
    public Long getCodigo() { return codigo; }
    public void setCodigo(Long v) { this.codigo = v; }
    public Long getCodigoFid() { return codigoFid; }
    public void setCodigoFid(Long v) { this.codigoFid = v; }
    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String v) { this.descripcion = v; }
    public String getDestinoGeneral() { return destinoGeneral; }
    public void setDestinoGeneral(String v) { this.destinoGeneral = v; }
    public String getActivo() { return activo; }
    public void setActivo(String v) { this.activo = v; }
    public String getUsuarioActualizacion() { return usuarioActualizacion; }
    public void setUsuarioActualizacion(String v) { this.usuarioActualizacion = v; }
    public Date getFechaActualizacion() { return fechaActualizacion; }
    public void setFechaActualizacion(Date v) { this.fechaActualizacion = v; }
}
