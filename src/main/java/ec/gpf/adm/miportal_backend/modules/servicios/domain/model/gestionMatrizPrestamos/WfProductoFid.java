package ec.gpf.adm.miportal_backend.modules.servicios.domain.model.gestionMatrizPrestamos;

import java.io.Serializable;
import java.util.Date;

/** Domain model: WF_PRODUCTOS_FID. PK: codigo (Long, sequence WF_PTF_SEQ). */
public class WfProductoFid implements Serializable {
    private Long   codigo;
    private String codigoFid;
    private String descripcion;
    private String destinoGeneral;
    private String activo;
    private String usuarioActualizacion;
    private Date fechaActualizacion;  // @PrePersist

    public WfProductoFid() {}
    public Long getCodigo() { return codigo; }
    public void setCodigo(Long v) { this.codigo = v; }
    public String getCodigoFid() { return codigoFid; }
    public void setCodigoFid(String v) { this.codigoFid = v; }
    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String v) { this.descripcion = v; }
    public String getDestinoGeneral() { return destinoGeneral; }
    public void setDestinoGeneral(String v) { this.destinoGeneral = v; }
    public String getActivo() { return activo; }
    public void setActivo(String v) { this.activo = v; }
    public String getUsuarioActualizacion() { return usuarioActualizacion; }
    public void setUsuarioActualizacion(String v) { this.usuarioActualizacion = v; }
    public Date getFechaActualizacion() { return fechaActualizacion; }
    public void setFechaActualizacion(Date v) { this.fechaActualizacion = v; }
}
