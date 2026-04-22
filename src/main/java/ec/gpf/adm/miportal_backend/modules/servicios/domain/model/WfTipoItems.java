package ec.gpf.adm.miportal_backend.modules.servicios.domain.model;

/** Domain model: WF_TIPO_ITEMS. PK: codigo (long, sin sequence — valor manual). */
public class WfTipoItems {
    private long   codigo;
    private String descripcion;

    public WfTipoItems() {}
    public long getCodigo() { return codigo; }
    public void setCodigo(long v) { this.codigo = v; }
    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String v) { this.descripcion = v; }
}
