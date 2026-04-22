package ec.gpf.adm.miportal_backend.modules.servicios.application.dto;

import java.util.Date;

public class ResponseBandejaEntradaDto {
    private Long    codigo;
    private Date    fechaSolicitud;
    private Long    codigoProceso;
    private String  descripcionProceso;
    private String  estadoSolicitud;
    private String  comentario;
    private String  notificacion;
    private String  nuevoAportante;
    private Integer cantidadArchivos;
    public Long getCodigo() { return codigo; }
    public void setCodigo(Long v) { this.codigo = v; }
    public Date getFechaSolicitud() { return fechaSolicitud; }
    public void setFechaSolicitud(Date v) { this.fechaSolicitud = v; }
    public Long getCodigoProceso() { return codigoProceso; }
    public void setCodigoProceso(Long v) { this.codigoProceso = v; }
    public String getDescripcionProceso() { return descripcionProceso; }
    public void setDescripcionProceso(String v) { this.descripcionProceso = v; }
    public String getEstadoSolicitud() { return estadoSolicitud; }
    public void setEstadoSolicitud(String v) { this.estadoSolicitud = v; }
    public String getComentario() { return comentario; }
    public void setComentario(String v) { this.comentario = v; }
    public String getNotificacion() { return notificacion; }
    public void setNotificacion(String v) { this.notificacion = v; }
    public String getNuevoAportante() { return nuevoAportante; }
    public void setNuevoAportante(String v) { this.nuevoAportante = v; }
    public Integer getCantidadArchivos() { return cantidadArchivos; }
    public void setCantidadArchivos(Integer v) { this.cantidadArchivos = v; }
}
