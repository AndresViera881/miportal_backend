package ec.gpf.adm.miportal_backend.modules.servicios.application.dto;

import java.util.Date;

public class NivelesFemsaDto {
    private Long   codigo;
    private String descripcion;
    private String activo;
    private Long   limiteMayor;
    private Long   limiteMenor;
    private String usuarioActualizacion;
    private Date fechaActualizacion;
    public Long getCodigo() { return codigo; }
    public void setCodigo(Long v) { this.codigo = v; }
    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String v) { this.descripcion = v; }
    public String getActivo() { return activo; }
    public void setActivo(String v) { this.activo = v; }
    public Long getLimiteMayor() { return limiteMayor; }
    public void setLimiteMayor(Long v) { this.limiteMayor = v; }
    public Long getLimiteMenor() { return limiteMenor; }
    public void setLimiteMenor(Long v) { this.limiteMenor = v; }
    public String getUsuarioActualizacion() { return usuarioActualizacion; }
    public void setUsuarioActualizacion(String v) { this.usuarioActualizacion = v; }
    public Date getFechaActualizacion() { return fechaActualizacion; }
    public void setFechaActualizacion(Date v) { this.fechaActualizacion = v; }
}
