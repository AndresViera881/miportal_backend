package ec.gpf.adm.miportal_backend.modules.vitalcard.domain.model;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;


/**
 * Domain model: tarjeta Vitalcard — tabla VC_TARJETAS.
 * PK: numeroTarjeta (String).
 */

public class VcTarjetas  implements Serializable {

    private String     numeroTarjeta;
    private BigDecimal saldoCupo;
    private BigDecimal porcentajeSobregiro;
    private Date       fechaCaducidadPlastico;
    private BigDecimal pagos;
    private Long       saldoConsumos;
    private Double     cupo;
    private Date       fechaRetiro;
    private Date       fechaRenovacion;
    private String     estadoCuenta;
    private Date       fechaPerdida;
    private Long       saldoFavor;
    private Date       fechaCaducidad;
    private Double     debitos;
    private Long       saldoTarjeta;
    private Date       fechaIngreso;
    private Long       moraAcumulada;
    private Date       fechaCorte;
    private Date       fechaCancelacion;
    private Date       fechaEmision;
    private Long       interesMora;
    private Long       creditos;
    private Date       fechaProximoCorte;
    private Long       saldoCuenta;
    private Date       fechaPago;
    private Integer    duplicados;
    private String     tipoCliente;
    private Date       fechaVencimiento;
    private Date       fechaActualizacion;
    private BigDecimal cupoFarmacia;
    private Integer    renovaciones;
    private Date       fechaEnvio;
    private Integer    estadoTarjeta;
    private String     tarjetaPrincipal;
    private BigDecimal radicacionAdicional;
    private Long       numeroRadicacion;
    private String     tarjetaPerdida;
    private String     productoVitalcard;
    private Long       codigoPersona;
    private String     causalCancelacion;
    private String     corte;
    private Date       fechaAnulacion;
    private Date       fechaDuplicado;
    private String     debitoAutomatico;
    private String     numeroCuenta;
    private String     tipoCuenta;
    private Date       fechaReactivacion;
    private String     banco;
    private String     convenio;
    private String     causalAnulacion;
    private String     causalModificacionCupo;
    private String     causalReactivacion;
    private Long       centroCostosVitalcard;
    private String     tarjetaOrigen;
    private String     tarjetaCanjeada;
    private String     documento;
    private String     contrato;
    private String     codigoEmpleadoEmpresa;
    private String     activoFacturaCuenta;
    private String     traCorte;
    private String     calificacionCliente;
    private BigDecimal costoTarjeta;
    private BigDecimal costoEstadoTarjeta;
    private String     imprimeEstCta;
    private Double     cupoRotativo;
    private BigDecimal cupoAcumulado;
    private String     calificacionTarjeta;
    private Long       campoNum1;
    private Double     campoNum2;
    private Date       campoFecha1;
    private Date       campoFecha2;
    private String     campoVarc1;
    private String     campoVarc2;

    public VcTarjetas() {}

    public String getNumeroTarjeta() { return numeroTarjeta; }
    public void setNumeroTarjeta(String v) { this.numeroTarjeta = v; }

    public BigDecimal getSaldoCupo() { return saldoCupo; }
    public void setSaldoCupo(BigDecimal v) { this.saldoCupo = v; }

    public BigDecimal getPorcentajeSobregiro() { return porcentajeSobregiro; }
    public void setPorcentajeSobregiro(BigDecimal v) { this.porcentajeSobregiro = v; }

    public Date getFechaCaducidadPlastico() { return fechaCaducidadPlastico; }
    public void setFechaCaducidadPlastico(Date v) { this.fechaCaducidadPlastico = v; }

    public BigDecimal getPagos() { return pagos; }
    public void setPagos(BigDecimal v) { this.pagos = v; }

    public Long getSaldoConsumos() { return saldoConsumos; }
    public void setSaldoConsumos(Long v) { this.saldoConsumos = v; }

    public Double getCupo() { return cupo; }
    public void setCupo(Double v) { this.cupo = v; }

    public Date getFechaRetiro() { return fechaRetiro; }
    public void setFechaRetiro(Date v) { this.fechaRetiro = v; }

    public Date getFechaRenovacion() { return fechaRenovacion; }
    public void setFechaRenovacion(Date v) { this.fechaRenovacion = v; }

    public String getEstadoCuenta() { return estadoCuenta; }
    public void setEstadoCuenta(String v) { this.estadoCuenta = v; }

    public Date getFechaPerdida() { return fechaPerdida; }
    public void setFechaPerdida(Date v) { this.fechaPerdida = v; }

    public Long getSaldoFavor() { return saldoFavor; }
    public void setSaldoFavor(Long v) { this.saldoFavor = v; }

    public Date getFechaCaducidad() { return fechaCaducidad; }
    public void setFechaCaducidad(Date v) { this.fechaCaducidad = v; }

    public Double getDebitos() { return debitos; }
    public void setDebitos(Double v) { this.debitos = v; }

    public Long getSaldoTarjeta() { return saldoTarjeta; }
    public void setSaldoTarjeta(Long v) { this.saldoTarjeta = v; }

    public Date getFechaIngreso() { return fechaIngreso; }
    public void setFechaIngreso(Date v) { this.fechaIngreso = v; }

    public Long getMoraAcumulada() { return moraAcumulada; }
    public void setMoraAcumulada(Long v) { this.moraAcumulada = v; }

    public Date getFechaCorte() { return fechaCorte; }
    public void setFechaCorte(Date v) { this.fechaCorte = v; }

    public Date getFechaCancelacion() { return fechaCancelacion; }
    public void setFechaCancelacion(Date v) { this.fechaCancelacion = v; }

    public Date getFechaEmision() { return fechaEmision; }
    public void setFechaEmision(Date v) { this.fechaEmision = v; }

    public Long getInteresMora() { return interesMora; }
    public void setInteresMora(Long v) { this.interesMora = v; }

    public Long getCreditos() { return creditos; }
    public void setCreditos(Long v) { this.creditos = v; }

    public Date getFechaProximoCorte() { return fechaProximoCorte; }
    public void setFechaProximoCorte(Date v) { this.fechaProximoCorte = v; }

    public Long getSaldoCuenta() { return saldoCuenta; }
    public void setSaldoCuenta(Long v) { this.saldoCuenta = v; }

    public Date getFechaPago() { return fechaPago; }
    public void setFechaPago(Date v) { this.fechaPago = v; }

    public Integer getDuplicados() { return duplicados; }
    public void setDuplicados(Integer v) { this.duplicados = v; }

    public String getTipoCliente() { return tipoCliente; }
    public void setTipoCliente(String v) { this.tipoCliente = v; }

    public Date getFechaVencimiento() { return fechaVencimiento; }
    public void setFechaVencimiento(Date v) { this.fechaVencimiento = v; }

    public Date getFechaActualizacion() { return fechaActualizacion; }
    public void setFechaActualizacion(Date v) { this.fechaActualizacion = v; }

    public BigDecimal getCupoFarmacia() { return cupoFarmacia; }
    public void setCupoFarmacia(BigDecimal v) { this.cupoFarmacia = v; }

    public Integer getRenovaciones() { return renovaciones; }
    public void setRenovaciones(Integer v) { this.renovaciones = v; }

    public Date getFechaEnvio() { return fechaEnvio; }
    public void setFechaEnvio(Date v) { this.fechaEnvio = v; }

    public Integer getEstadoTarjeta() { return estadoTarjeta; }
    public void setEstadoTarjeta(Integer v) { this.estadoTarjeta = v; }

    public String getTarjetaPrincipal() { return tarjetaPrincipal; }
    public void setTarjetaPrincipal(String v) { this.tarjetaPrincipal = v; }

    public BigDecimal getRadicacionAdicional() { return radicacionAdicional; }
    public void setRadicacionAdicional(BigDecimal v) { this.radicacionAdicional = v; }

    public Long getNumeroRadicacion() { return numeroRadicacion; }
    public void setNumeroRadicacion(Long v) { this.numeroRadicacion = v; }

    public String getTarjetaPerdida() { return tarjetaPerdida; }
    public void setTarjetaPerdida(String v) { this.tarjetaPerdida = v; }

    public String getProductoVitalcard() { return productoVitalcard; }
    public void setProductoVitalcard(String v) { this.productoVitalcard = v; }

    public Long getCodigoPersona() { return codigoPersona; }
    public void setCodigoPersona(Long v) { this.codigoPersona = v; }

    public String getCausalCancelacion() { return causalCancelacion; }
    public void setCausalCancelacion(String v) { this.causalCancelacion = v; }

    public String getCorte() { return corte; }
    public void setCorte(String v) { this.corte = v; }

    public Date getFechaAnulacion() { return fechaAnulacion; }
    public void setFechaAnulacion(Date v) { this.fechaAnulacion = v; }

    public Date getFechaDuplicado() { return fechaDuplicado; }
    public void setFechaDuplicado(Date v) { this.fechaDuplicado = v; }

    public String getDebitoAutomatico() { return debitoAutomatico; }
    public void setDebitoAutomatico(String v) { this.debitoAutomatico = v; }

    public String getNumeroCuenta() { return numeroCuenta; }
    public void setNumeroCuenta(String v) { this.numeroCuenta = v; }

    public String getTipoCuenta() { return tipoCuenta; }
    public void setTipoCuenta(String v) { this.tipoCuenta = v; }

    public Date getFechaReactivacion() { return fechaReactivacion; }
    public void setFechaReactivacion(Date v) { this.fechaReactivacion = v; }

    public String getBanco() { return banco; }
    public void setBanco(String v) { this.banco = v; }

    public String getConvenio() { return convenio; }
    public void setConvenio(String v) { this.convenio = v; }

    public String getCausalAnulacion() { return causalAnulacion; }
    public void setCausalAnulacion(String v) { this.causalAnulacion = v; }

    public String getCausalModificacionCupo() { return causalModificacionCupo; }
    public void setCausalModificacionCupo(String v) { this.causalModificacionCupo = v; }

    public String getCausalReactivacion() { return causalReactivacion; }
    public void setCausalReactivacion(String v) { this.causalReactivacion = v; }

    public Long getCentroCostosVitalcard() { return centroCostosVitalcard; }
    public void setCentroCostosVitalcard(Long v) { this.centroCostosVitalcard = v; }

    public String getTarjetaOrigen() { return tarjetaOrigen; }
    public void setTarjetaOrigen(String v) { this.tarjetaOrigen = v; }

    public String getTarjetaCanjeada() { return tarjetaCanjeada; }
    public void setTarjetaCanjeada(String v) { this.tarjetaCanjeada = v; }

    public String getDocumento() { return documento; }
    public void setDocumento(String v) { this.documento = v; }

    public String getContrato() { return contrato; }
    public void setContrato(String v) { this.contrato = v; }

    public String getCodigoEmpleadoEmpresa() { return codigoEmpleadoEmpresa; }
    public void setCodigoEmpleadoEmpresa(String v) { this.codigoEmpleadoEmpresa = v; }

    public String getActivoFacturaCuenta() { return activoFacturaCuenta; }
    public void setActivoFacturaCuenta(String v) { this.activoFacturaCuenta = v; }

    public String getTraCorte() { return traCorte; }
    public void setTraCorte(String v) { this.traCorte = v; }

    public String getCalificacionCliente() { return calificacionCliente; }
    public void setCalificacionCliente(String v) { this.calificacionCliente = v; }

    public BigDecimal getCostoTarjeta() { return costoTarjeta; }
    public void setCostoTarjeta(BigDecimal v) { this.costoTarjeta = v; }

    public BigDecimal getCostoEstadoTarjeta() { return costoEstadoTarjeta; }
    public void setCostoEstadoTarjeta(BigDecimal v) { this.costoEstadoTarjeta = v; }

    public String getImprimeEstCta() { return imprimeEstCta; }
    public void setImprimeEstCta(String v) { this.imprimeEstCta = v; }

    public Double getCupoRotativo() { return cupoRotativo; }
    public void setCupoRotativo(Double v) { this.cupoRotativo = v; }

    public BigDecimal getCupoAcumulado() { return cupoAcumulado; }
    public void setCupoAcumulado(BigDecimal v) { this.cupoAcumulado = v; }

    public String getCalificacionTarjeta() { return calificacionTarjeta; }
    public void setCalificacionTarjeta(String v) { this.calificacionTarjeta = v; }

    public Long getCampoNum1() { return campoNum1; }
    public void setCampoNum1(Long v) { this.campoNum1 = v; }

    public Double getCampoNum2() { return campoNum2; }
    public void setCampoNum2(Double v) { this.campoNum2 = v; }

    public Date getCampoFecha1() { return campoFecha1; }
    public void setCampoFecha1(Date v) { this.campoFecha1 = v; }

    public Date getCampoFecha2() { return campoFecha2; }
    public void setCampoFecha2(Date v) { this.campoFecha2 = v; }

    public String getCampoVarc1() { return campoVarc1; }
    public void setCampoVarc1(String v) { this.campoVarc1 = v; }

    public String getCampoVarc2() { return campoVarc2; }
    public void setCampoVarc2(String v) { this.campoVarc2 = v; }
}
