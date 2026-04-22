package ec.gpf.adm.miportal_backend.modules.servicios.domain.model;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

/** Domain model: WF_ACTUALIZACION_SALDOS. PK compuesta (codigo:String + linea:long). */
public class WfActualizacionSaldos implements Serializable {
    private WfActualizacionSaldosPK id;
    private BigDecimal ahorroSinInteres;
    private BigDecimal ahorroConInteres;
    private BigDecimal cuotaAhorroMensual;
    private String     identificacion;
    private BigDecimal interes;
    private BigDecimal saldoPrestamo;
    private Date       fecha;
    private String     nombreUsuario;
    private Long       codigoPersona;

    public WfActualizacionSaldos() {}
    public WfActualizacionSaldosPK getId() { return id; }
    public void setId(WfActualizacionSaldosPK v) { this.id = v; }
    public BigDecimal getAhorroSinInteres() { return ahorroSinInteres; }
    public void setAhorroSinInteres(BigDecimal v) { this.ahorroSinInteres = v; }
    public BigDecimal getAhorroConInteres() { return ahorroConInteres; }
    public void setAhorroConInteres(BigDecimal v) { this.ahorroConInteres = v; }
    public BigDecimal getCuotaAhorroMensual() { return cuotaAhorroMensual; }
    public void setCuotaAhorroMensual(BigDecimal v) { this.cuotaAhorroMensual = v; }
    public String getIdentificacion() { return identificacion; }
    public void setIdentificacion(String v) { this.identificacion = v; }
    public BigDecimal getInteres() { return interes; }
    public void setInteres(BigDecimal v) { this.interes = v; }
    public BigDecimal getSaldoPrestamo() { return saldoPrestamo; }
    public void setSaldoPrestamo(BigDecimal v) { this.saldoPrestamo = v; }
    public Date getFecha() { return fecha; }
    public void setFecha(Date v) { this.fecha = v; }
    public String getNombreUsuario() { return nombreUsuario; }
    public void setNombreUsuario(String v) { this.nombreUsuario = v; }
    public Long getCodigoPersona() { return codigoPersona; }
    public void setCodigoPersona(Long v) { this.codigoPersona = v; }
}
