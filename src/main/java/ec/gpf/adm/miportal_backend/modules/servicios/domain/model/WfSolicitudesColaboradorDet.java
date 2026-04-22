package ec.gpf.adm.miportal_backend.modules.servicios.domain.model;

import java.io.Serializable;
import java.math.BigDecimal;

/**
 * Domain model: WF_SOLICITUDES_COLABORADOR_DET. PK compuesta (codigoSolicitudColaborador + linea).
 * modeloEquipo es @Transient — auxiliar.
 * La relación con WfItems se mantiene en infraestructura.
 */

public class WfSolicitudesColaboradorDet implements Serializable {
    private WfSolicitudesColaboradoresDetPK id;
    private int        cantidadMaxima;
    private int        cantidadSolicitada;
    private long       codigoItem;
    private long       codigoItemBazar;
    private Long       codigoTalla;
    private Long       codigoCelular;
    private Long       codigoCabecera;
    private Long       codigoColor;
    private String     equipoIncluido;
    private String     nota;
    private BigDecimal porcentajeColaborador;
    private BigDecimal porcentajeEmpresa;
    private BigDecimal precioTotal;
    private BigDecimal precioUnitario;
    private BigDecimal subsidioTotal;
    private BigDecimal subsidioUnitario;
    private BigDecimal valorReferencial;
    private BigDecimal total;
    private String     numeroCelular;
    private String     idPadres;
    private String     nombrePadres;
    private String     modeloEquipo;   // @Transient

    public WfSolicitudesColaboradorDet() {}
    public WfSolicitudesColaboradoresDetPK getId() { return id; }
    public void setId(WfSolicitudesColaboradoresDetPK v) { this.id = v; }
    public int getCantidadMaxima() { return cantidadMaxima; }
    public void setCantidadMaxima(int v) { this.cantidadMaxima = v; }
    public int getCantidadSolicitada() { return cantidadSolicitada; }
    public void setCantidadSolicitada(int v) { this.cantidadSolicitada = v; }
    public long getCodigoItem() { return codigoItem; }
    public void setCodigoItem(long v) { this.codigoItem = v; }
    public long getCodigoItemBazar() { return codigoItemBazar; }
    public void setCodigoItemBazar(long v) { this.codigoItemBazar = v; }
    public Long getCodigoTalla() { return codigoTalla; }
    public void setCodigoTalla(Long v) { this.codigoTalla = v; }
    public Long getCodigoCelular() { return codigoCelular; }
    public void setCodigoCelular(Long v) { this.codigoCelular = v; }
    public Long getCodigoCabecera() { return codigoCabecera; }
    public void setCodigoCabecera(Long v) { this.codigoCabecera = v; }
    public Long getCodigoColor() { return codigoColor; }
    public void setCodigoColor(Long v) { this.codigoColor = v; }
    public String getEquipoIncluido() { return equipoIncluido; }
    public void setEquipoIncluido(String v) { this.equipoIncluido = v; }
    public String getNota() { return nota; }
    public void setNota(String v) { this.nota = v; }
    public BigDecimal getPorcentajeColaborador() { return porcentajeColaborador; }
    public void setPorcentajeColaborador(BigDecimal v) { this.porcentajeColaborador = v; }
    public BigDecimal getPorcentajeEmpresa() { return porcentajeEmpresa; }
    public void setPorcentajeEmpresa(BigDecimal v) { this.porcentajeEmpresa = v; }
    public BigDecimal getPrecioTotal() { return precioTotal; }
    public void setPrecioTotal(BigDecimal v) { this.precioTotal = v; }
    public BigDecimal getPrecioUnitario() { return precioUnitario; }
    public void setPrecioUnitario(BigDecimal v) { this.precioUnitario = v; }
    public BigDecimal getSubsidioTotal() { return subsidioTotal; }
    public void setSubsidioTotal(BigDecimal v) { this.subsidioTotal = v; }
    public BigDecimal getSubsidioUnitario() { return subsidioUnitario; }
    public void setSubsidioUnitario(BigDecimal v) { this.subsidioUnitario = v; }
    public BigDecimal getValorReferencial() { return valorReferencial; }
    public void setValorReferencial(BigDecimal v) { this.valorReferencial = v; }
    public BigDecimal getTotal() { return total; }
    public void setTotal(BigDecimal v) { this.total = v; }
    public String getNumeroCelular() { return numeroCelular; }
    public void setNumeroCelular(String v) { this.numeroCelular = v; }
    public String getIdPadres() { return idPadres; }
    public void setIdPadres(String v) { this.idPadres = v; }
    public String getNombrePadres() { return nombrePadres; }
    public void setNombrePadres(String v) { this.nombrePadres = v; }
    public String getModeloEquipo() { return modeloEquipo; }
    public void setModeloEquipo(String v) { this.modeloEquipo = v; }
}
