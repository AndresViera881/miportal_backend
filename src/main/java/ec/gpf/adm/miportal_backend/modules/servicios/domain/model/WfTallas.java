package ec.gpf.adm.miportal_backend.modules.servicios.domain.model;

import java.io.Serializable;

/** Domain model: WF_TALLAS. PK: codigo (long, sequence WF_TLA_SEQ). */

public class WfTallas implements Serializable {
    private long   codigo;
    private String descripcion;
    private String activo;

    public WfTallas() {}
    public long getCodigo() { return codigo; }
    public void setCodigo(long v) { this.codigo = v; }
    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String v) { this.descripcion = v; }
    public String getActivo() { return activo; }
    public void setActivo(String v) { this.activo = v; }
}
