package ec.gpf.adm.miportal_backend.modules.servicios.domain.model.gestionMatrizPrestamos;

import java.io.Serializable;
import java.util.Date;

/** Domain model: WF_TIPOS_PRESTAMOS. PK: codigo (Long, sequence WF_TPF_SEQ). */
public class WfTipoPrestamos implements Serializable {
    private Long   codigo;
    private Long   codigoProducto;
    private Long   codigoNivelFemsa;
    private String codigosNivelAprobacion;
    private Double encaje;
    private Double montoMax;
    private Double montoMin;
    private Double plazoMax;
    private Double plazoMin;
    private Double tasaNominal;
    private String activo;
    private String usuarioActualizacion;
    private Date   fechaActualizacion;  // @PrePersist

    public WfTipoPrestamos() {}
    public Long getCodigo() { return codigo; }
    public void setCodigo(Long v) { this.codigo = v; }
    public Long getCodigoProducto() { return codigoProducto; }
    public void setCodigoProducto(Long v) { this.codigoProducto = v; }
    public Long getCodigoNivelFemsa() { return codigoNivelFemsa; }
    public void setCodigoNivelFemsa(Long v) { this.codigoNivelFemsa = v; }
    public String getCodigosNivelAprobacion() { return codigosNivelAprobacion; }
    public void setCodigosNivelAprobacion(String v) { this.codigosNivelAprobacion = v; }
    public Double getEncaje() { return encaje; }
    public void setEncaje(Double v) { this.encaje = v; }
    public Double getMontoMax() { return montoMax; }
    public void setMontoMax(Double v) { this.montoMax = v; }
    public Double getMontoMin() { return montoMin; }
    public void setMontoMin(Double v) { this.montoMin = v; }
    public Double getPlazoMax() { return plazoMax; }
    public void setPlazoMax(Double v) { this.plazoMax = v; }
    public Double getPlazoMin() { return plazoMin; }
    public void setPlazoMin(Double v) { this.plazoMin = v; }
    public Double getTasaNominal() { return tasaNominal; }
    public void setTasaNominal(Double v) { this.tasaNominal = v; }
    public String getActivo() { return activo; }
    public void setActivo(String v) { this.activo = v; }
    public String getUsuarioActualizacion() { return usuarioActualizacion; }
    public void setUsuarioActualizacion(String v) { this.usuarioActualizacion = v; }
    public Date getFechaActualizacion() { return fechaActualizacion; }
    public void setFechaActualizacion(Date v) { this.fechaActualizacion = v; }
}
