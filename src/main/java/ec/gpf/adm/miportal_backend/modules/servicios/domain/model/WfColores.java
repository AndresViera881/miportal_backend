package ec.gpf.adm.miportal_backend.modules.servicios.domain.model;

import java.io.Serializable;

/** Domain model: WF_COLORES. PK: codigo (long, sequence WF_CLR_SEQ). */

public class WfColores implements Serializable {
    private long   codigo;
    private String descripcion;
    private String activo;

    public WfColores() {}
    public long getCodigo() { return codigo; }
    public void setCodigo(long v) { this.codigo = v; }
    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String v) { this.descripcion = v; }
    public String getActivo() { return activo; }
    public void setActivo(String v) { this.activo = v; }
}
