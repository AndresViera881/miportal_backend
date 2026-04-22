package ec.gpf.adm.miportal_backend.modules.servicios.domain.model.gestionMatrizPrestamos;

import java.io.Serializable;
import java.util.Date;

/** Domain model: WF_NIVELES_APROBACION. PK: codigo (Long, sequence WF_NA_SEQ). */
public class WfNivelAprobacion implements Serializable {
    private Long   codigo;
    private String descripcion;
    private String activo;
    private String usuarioActualizacion;
    private Date fechaActualizacion;  // se setea por @PrePersist

    public WfNivelAprobacion() {}
    public Long getCodigo() { return codigo; }
    public void setCodigo(Long v) { this.codigo = v; }
    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String v) { this.descripcion = v; }
    public String getActivo() { return activo; }
    public void setActivo(String v) { this.activo = v; }
    public String getUsuarioActualizacion() { return usuarioActualizacion; }
    public void setUsuarioActualizacion(String v) { this.usuarioActualizacion = v; }
    public Date getFechaActualizacion() { return fechaActualizacion; }
    public void setFechaActualizacion(Date v) { this.fechaActualizacion = v; }
}
