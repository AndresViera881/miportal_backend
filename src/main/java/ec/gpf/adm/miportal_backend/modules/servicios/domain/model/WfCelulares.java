package ec.gpf.adm.miportal_backend.modules.servicios.domain.model;

import java.io.Serializable;

/** Domain model: WF_CELULARES. PK: codigo (Long, sequence WF_CER_SEQ). */
public class WfCelulares implements Serializable {
    private Long   codigo;
    private String descripcion;
    private String activo;
    private byte[] imagen;   // @Lob

    public WfCelulares() {}
    public Long getCodigo() { return codigo; }
    public void setCodigo(Long v) { this.codigo = v; }
    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String v) { this.descripcion = v; }
    public String getActivo() { return activo; }
    public void setActivo(String v) { this.activo = v; }
    public byte[] getImagen() { return imagen; }
    public void setImagen(byte[] v) { this.imagen = v; }
}
