package ec.gpf.adm.miportal_backend.modules.servicios.domain.model;


import java.io.Serializable;

/** Domain model: WF_ESTADOS_CELULAR. PK: codigo (long, sequence WF_ECR_SEQ). */
public class WfEstadosCelular implements Serializable {

    private long   codigo;
    private String descripcion;
    private String estado;

    public WfEstadosCelular() {}
    public long getCodigo() { return codigo; }
    public void setCodigo(long v) { this.codigo = v; }
    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String v) { this.descripcion = v; }
    public String getEstado() { return estado; }
    public void setEstado(String v) { this.estado = v; }
}
