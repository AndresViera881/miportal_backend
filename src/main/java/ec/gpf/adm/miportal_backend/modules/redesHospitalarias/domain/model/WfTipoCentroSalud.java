package ec.gpf.adm.miportal_backend.modules.redesHospitalarias.domain.model;

import java.util.Date;

/**
 * Domain model: tipo de centro de salud (WF_TIPOS_CENTROS_SALUD).
 * PK generada por Oracle sequence WF_TCS_SEQ.
 */

public class WfTipoCentroSalud {
    private Long   codigo;
    private String nombre;
    private String comentario;
    private String activo;
    private String usuarioActualizacion;
    private Date fechaActualizacion;

    public WfTipoCentroSalud() {}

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
