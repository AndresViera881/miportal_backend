package ec.gpf.adm.miportal_backend.modules.redesHospitalarias.domain.model;

import java.util.Date;

/**
 * Domain model: clasificación de redes hospitalarias (WF_CLASIFICACION_REDES).
 * PK generada por Oracle sequence WF_CRS_SEQ.
 * fechaActualizacion se setea por @PrePersist en la entidad JPA.
 */

public class WfClasificacionRedes {
    private Long   codigo;
    private String nombre;
    private String comentario;
    private String activo;
    private String usuarioActualizacion;
    private Date fechaActualizacion;

    public WfClasificacionRedes() {}

    public Long getCodigo() { return codigo; }
    public void setCodigo(Long v) { this.codigo = v; }

    public String getNombre() { return nombre; }
    public void setNombre(String v) { this.nombre = v; }

    public String getComentario() { return comentario; }
    public void setComentario(String v) { this.comentario = v; }

    public String getActivo() { return activo; }
    public void setActivo(String v) { this.activo = v; }

    public String getUsuarioActualizacion() { return usuarioActualizacion; }
    public void setUsuarioActualizacion(String v) { this.usuarioActualizacion = v; }

    public Date getFechaActualizacion() { return fechaActualizacion; }
    public void setFechaActualizacion(Date v) { this.fechaActualizacion = v; }
}
