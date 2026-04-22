package ec.gpf.adm.miportal_backend.modules.servicios.domain.model;

import java.io.Serializable;
import java.util.Date;

/**
 * Domain model: WF_REGISTROS_FIDEICOMISO. PK: codigoPersona (long).
 * totalAhorrado es @Formula en JPA — campo calculado (capital + interes).
 * La relación con AbPersonaEntity se mantiene en infraestructura.
 */

public class WfRegistrosFideicomiso implements Serializable {
    private long   codigoPersona;
    private String activo;
    private Date   fechaIngreso;
    private Date   fechaSalida;
    private Double valorActualAhorro;
    private Double saldoInicial;
    private String transfiereFondos;
    private Double capitalAhorrado;
    private Double interesAhorrado;
    private Double totalAhorrado;        // @Formula calculado en DB
    private Date   fechaActualizacionAhorro;
    private Double saldoPrestamoActual;
    private Date   fechaActualizacionPrestamo;
    private String calificacionRiesgo;
    private String observacionCalificacion;

    public WfRegistrosFideicomiso() {}
    public long getCodigoPersona() { return codigoPersona; }
    public void setCodigoPersona(long v) { this.codigoPersona = v; }
    public String getActivo() { return activo; }
    public void setActivo(String v) { this.activo = v; }
    public Date getFechaIngreso() { return fechaIngreso; }
    public void setFechaIngreso(Date v) { this.fechaIngreso = v; }
    public Date getFechaSalida() { return fechaSalida; }
    public void setFechaSalida(Date v) { this.fechaSalida = v; }
    public Double getValorActualAhorro() { return valorActualAhorro; }
    public void setValorActualAhorro(Double v) { this.valorActualAhorro = v; }
    public Double getSaldoInicial() { return saldoInicial; }
    public void setSaldoInicial(Double v) { this.saldoInicial = v; }
    public String getTransfiereFondos() { return transfiereFondos; }
    public void setTransfiereFondos(String v) { this.transfiereFondos = v; }
    public Double getCapitalAhorrado() { return capitalAhorrado; }
    public void setCapitalAhorrado(Double v) { this.capitalAhorrado = v; }
    public Double getInteresAhorrado() { return interesAhorrado; }
    public void setInteresAhorrado(Double v) { this.interesAhorrado = v; }
    public Double getTotalAhorrado() { return totalAhorrado; }
    public void setTotalAhorrado(Double v) { this.totalAhorrado = v; }
    public Date getFechaActualizacionAhorro() { return fechaActualizacionAhorro; }
    public void setFechaActualizacionAhorro(Date v) { this.fechaActualizacionAhorro = v; }
    public Double getSaldoPrestamoActual() { return saldoPrestamoActual; }
    public void setSaldoPrestamoActual(Double v) { this.saldoPrestamoActual = v; }
    public Date getFechaActualizacionPrestamo() { return fechaActualizacionPrestamo; }
    public void setFechaActualizacionPrestamo(Date v) { this.fechaActualizacionPrestamo = v; }
    public String getCalificacionRiesgo() { return calificacionRiesgo; }
    public void setCalificacionRiesgo(String v) { this.calificacionRiesgo = v; }
    public String getObservacionCalificacion() { return observacionCalificacion; }
    public void setObservacionCalificacion(String v) { this.observacionCalificacion = v; }
}
