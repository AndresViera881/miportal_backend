package ec.gpf.adm.miportal_backend.modules.vitalcard.domain.model;

import java.math.BigDecimal;
import java.util.Date;

/**
 * Domain model: transacción Vitalcard — tabla VC_TRANSACCIONES.
 * PK: codigo (BigDecimal).
 * CORRECCIÓN: el original declara JpaRepository<..., Long>
 * pero la PK es BigDecimal — se corrige en el JpaRepository.
 */

public class VcTransacciones {
    private BigDecimal codigo;
    private Date       campoFecha1;
    private Date       campoFecha2;
    private BigDecimal campoNum1;
    private BigDecimal campoNum2;
    private String     campoVarc1;
    private String     campoVarc2;
    private long       centroCostosVitalcard;
    private BigDecimal cuotaActual;
    private String     documento;
    private String     domicilio;
    private BigDecimal farmacia;
    private Date       fechaFactura;
    private Date       fechaTransaccion;
    private String     formaPago;
    private BigDecimal interesDocumento;
    private String     llevado;
    private String     notaAjuste;
    private String     numeroFactura;
    private BigDecimal numeroPlazos;
    private String     numeroTarjeta;
    private String     pendiente;
    private String     protestado;
    private BigDecimal saldo;
    private BigDecimal saldoInteres;
    private String     tipoCredito;
    private String     usuario;
    private BigDecimal valor;
    private BigDecimal valorCuota;
    private BigDecimal valorInteres;
    private BigDecimal valorIva;
    private BigDecimal valorProtesto;
    private String     clasificacionMovimiento;
    private String     tipoMovimiento;

    public VcTransacciones() {}

    public BigDecimal getCodigo() { return codigo; }
    public void setCodigo(BigDecimal v) { this.codigo = v; }

    public Date getCampoFecha1() { return campoFecha1; }
    public void setCampoFecha1(Date v) { this.campoFecha1 = v; }

    public Date getCampoFecha2() { return campoFecha2; }
    public void setCampoFecha2(Date v) { this.campoFecha2 = v; }

    public BigDecimal getCampoNum1() { return campoNum1; }
    public void setCampoNum1(BigDecimal v) { this.campoNum1 = v; }

    public BigDecimal getCampoNum2() { return campoNum2; }
    public void setCampoNum2(BigDecimal v) { this.campoNum2 = v; }

    public String getCampoVarc1() { return campoVarc1; }
    public void setCampoVarc1(String v) { this.campoVarc1 = v; }

    public String getCampoVarc2() { return campoVarc2; }
    public void setCampoVarc2(String v) { this.campoVarc2 = v; }

    public long getCentroCostosVitalcard() { return centroCostosVitalcard; }
    public void setCentroCostosVitalcard(long v) { this.centroCostosVitalcard = v; }

    public BigDecimal getCuotaActual() { return cuotaActual; }
    public void setCuotaActual(BigDecimal v) { this.cuotaActual = v; }

    public String getDocumento() { return documento; }
    public void setDocumento(String v) { this.documento = v; }

    public String getDomicilio() { return domicilio; }
    public void setDomicilio(String v) { this.domicilio = v; }

    public BigDecimal getFarmacia() { return farmacia; }
    public void setFarmacia(BigDecimal v) { this.farmacia = v; }

    public Date getFechaFactura() { return fechaFactura; }
    public void setFechaFactura(Date v) { this.fechaFactura = v; }

    public Date getFechaTransaccion() { return fechaTransaccion; }
    public void setFechaTransaccion(Date v) { this.fechaTransaccion = v; }

    public String getFormaPago() { return formaPago; }
    public void setFormaPago(String v) { this.formaPago = v; }

    public BigDecimal getInteresDocumento() { return interesDocumento; }
    public void setInteresDocumento(BigDecimal v) { this.interesDocumento = v; }

    public String getLlevado() { return llevado; }
    public void setLlevado(String v) { this.llevado = v; }

    public String getNotaAjuste() { return notaAjuste; }
    public void setNotaAjuste(String v) { this.notaAjuste = v; }

    public String getNumeroFactura() { return numeroFactura; }
    public void setNumeroFactura(String v) { this.numeroFactura = v; }

    public BigDecimal getNumeroPlazos() { return numeroPlazos; }
    public void setNumeroPlazos(BigDecimal v) { this.numeroPlazos = v; }

    public String getNumeroTarjeta() { return numeroTarjeta; }
    public void setNumeroTarjeta(String v) { this.numeroTarjeta = v; }

    public String getPendiente() { return pendiente; }
    public void setPendiente(String v) { this.pendiente = v; }

    public String getProtestado() { return protestado; }
    public void setProtestado(String v) { this.protestado = v; }

    public BigDecimal getSaldo() { return saldo; }
    public void setSaldo(BigDecimal v) { this.saldo = v; }

    public BigDecimal getSaldoInteres() { return saldoInteres; }
    public void setSaldoInteres(BigDecimal v) { this.saldoInteres = v; }

    public String getTipoCredito() { return tipoCredito; }
    public void setTipoCredito(String v) { this.tipoCredito = v; }

    public String getUsuario() { return usuario; }
    public void setUsuario(String v) { this.usuario = v; }

    public BigDecimal getValor() { return valor; }
    public void setValor(BigDecimal v) { this.valor = v; }

    public BigDecimal getValorCuota() { return valorCuota; }
    public void setValorCuota(BigDecimal v) { this.valorCuota = v; }

    public BigDecimal getValorInteres() { return valorInteres; }
    public void setValorInteres(BigDecimal v) { this.valorInteres = v; }

    public BigDecimal getValorIva() { return valorIva; }
    public void setValorIva(BigDecimal v) { this.valorIva = v; }

    public BigDecimal getValorProtesto() { return valorProtesto; }
    public void setValorProtesto(BigDecimal v) { this.valorProtesto = v; }

    public String getClasificacionMovimiento() { return clasificacionMovimiento; }
    public void setClasificacionMovimiento(String v) { this.clasificacionMovimiento = v; }

    public String getTipoMovimiento() { return tipoMovimiento; }
    public void setTipoMovimiento(String v) { this.tipoMovimiento = v; }
}
