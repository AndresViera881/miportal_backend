package ec.gpf.adm.miportal_backend.modules.servicios.domain.model;

import java.io.Serializable;
import java.util.Date;

/** Domain model: WF_CAMBIOS_ESTADO_SOLICITUD. PK compuesta (codigoSolicitudColaborador + codigo). */
public class WfCambiosEstadosSolicitud implements Serializable {
    private WfCambiosEstadoSolicitudPK id;
    private long   codigoEstadoSolicitud;
    private String nombreUsuario;
    private Date fecha;
    private String comentario;

    public WfCambiosEstadosSolicitud() {}
    public WfCambiosEstadoSolicitudPK getId() { return id; }
    public void setId(WfCambiosEstadoSolicitudPK v) { this.id = v; }
    public long getCodigoEstadoSolicitud() { return codigoEstadoSolicitud; }
    public void setCodigoEstadoSolicitud(long v) { this.codigoEstadoSolicitud = v; }
    public String getNombreUsuario() { return nombreUsuario; }
    public void setNombreUsuario(String v) { this.nombreUsuario = v; }
    public Date getFecha() { return fecha; }
    public void setFecha(Date v) { this.fecha = v; }
    public String getComentario() { return comentario; }
    public void setComentario(String v) { this.comentario = v; }
}
