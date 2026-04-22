package ec.gpf.adm.miportal_backend.modules.servicios.domain.model;

import java.io.Serializable;

/** Domain model: WF_ESTADOS_PLANTILLA. PK: codigo (long, sequence WF_EPL_SEQ). */
public class WfEstadosPlantilla implements Serializable {
    private long   codigo;
    private String descripcion;

    public WfEstadosPlantilla() {}
    public long getCodigo() { return codigo; }
    public void setCodigo(long v) { this.codigo = v; }
    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String v) { this.descripcion = v; }
}
