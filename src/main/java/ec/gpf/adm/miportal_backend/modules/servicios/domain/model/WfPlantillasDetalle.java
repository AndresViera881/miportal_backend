package ec.gpf.adm.miportal_backend.modules.servicios.domain.model;

import java.io.Serializable;
import java.math.BigDecimal;

/**
 * Domain model: WF_PLANTILLAS_DETALLE. PK compuesta: (codigoPlantilla, linea).
 * La relación con WfItems se mantiene en infraestructura como @ManyToOne read-only.
 */
public class WfPlantillasDetalle implements Serializable {
    private WfPlantillasDetallePK id;
    private int        cantidadMaxima;
    private long       codigoItem;
    private long       codigoItemBazar;
    private Long       codigoColor;
    private BigDecimal porcentajeColaborador;
    private BigDecimal porcentajeEmpresa;
    private BigDecimal valorReferencial;

    public WfPlantillasDetalle() {}
    public WfPlantillasDetallePK getId() { return id; }
    public void setId(WfPlantillasDetallePK v) { this.id = v; }
    public int getCantidadMaxima() { return cantidadMaxima; }
    public void setCantidadMaxima(int v) { this.cantidadMaxima = v; }
    public long getCodigoItem() { return codigoItem; }
    public void setCodigoItem(long v) { this.codigoItem = v; }
    public long getCodigoItemBazar() { return codigoItemBazar; }
    public void setCodigoItemBazar(long v) { this.codigoItemBazar = v; }
    public Long getCodigoColor() { return codigoColor; }
    public void setCodigoColor(Long v) { this.codigoColor = v; }
    public BigDecimal getPorcentajeColaborador() { return porcentajeColaborador; }
    public void setPorcentajeColaborador(BigDecimal v) { this.porcentajeColaborador = v; }
    public BigDecimal getPorcentajeEmpresa() { return porcentajeEmpresa; }
    public void setPorcentajeEmpresa(BigDecimal v) { this.porcentajeEmpresa = v; }
    public BigDecimal getValorReferencial() { return valorReferencial; }
    public void setValorReferencial(BigDecimal v) { this.valorReferencial = v; }
}
