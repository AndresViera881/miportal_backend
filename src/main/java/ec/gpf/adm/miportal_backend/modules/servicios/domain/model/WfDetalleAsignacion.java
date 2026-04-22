package ec.gpf.adm.miportal_backend.modules.servicios.domain.model;

import java.io.Serializable;

/** Domain model: WF_DETALLE_ASIGNACION. PK: codigo (Long, sequence WF_ATSD_SEQ). */
public class WfDetalleAsignacion implements Serializable {
    private Long   codigo;
    private Long   codigoAsignacion;
    private String identificacion;

    public WfDetalleAsignacion() {}
    public Long getCodigo() { return codigo; }
    public void setCodigo(Long v) { this.codigo = v; }
    public Long getCodigoAsignacion() { return codigoAsignacion; }
    public void setCodigoAsignacion(Long v) { this.codigoAsignacion = v; }
    public String getIdentificacion() { return identificacion; }
    public void setIdentificacion(String v) { this.identificacion = v; }
}
