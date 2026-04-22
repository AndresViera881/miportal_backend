package ec.gpf.adm.miportal_backend.modules.servicios.domain.model;

/** Domain model: WF_ESTADOS_SOLICITUD. PK: codigo (long, sequence WF_ESD_SEQ). */
public class WfEstadosSolicitud {
    private long   codigo;
    private String descripcion;

    public WfEstadosSolicitud() {}
    public long getCodigo() { return codigo; }
    public void setCodigo(long v) { this.codigo = v; }
    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String v) { this.descripcion = v; }
}
