package ec.gpf.adm.miportal_backend.modules.servicios.domain.model;

import java.io.Serializable;
import java.util.Date;

/** Domain model: WF_MOVIMIENTOS_FIDEICOMISO. PK compuesta (codigoPersona + codigo). */
public class WfMovimientosFideicomiso implements Serializable {
    private WfMovimientosFideicomisoPK id;
    private String tipoMovimiento;
    private Double valor;
    private Double interes;
    private Double saldo;
    private Double prestamo;
    private Date fechaMovimiento;
    private String nombreUsuario;

    public WfMovimientosFideicomiso() {}
    public WfMovimientosFideicomisoPK getId() { return id; }
    public void setId(WfMovimientosFideicomisoPK v) { this.id = v; }
    public String getTipoMovimiento() { return tipoMovimiento; }
    public void setTipoMovimiento(String v) { this.tipoMovimiento = v; }
    public Double getValor() { return valor; }
    public void setValor(Double v) { this.valor = v; }
    public Double getInteres() { return interes; }
    public void setInteres(Double v) { this.interes = v; }
    public Double getSaldo() { return saldo; }
    public void setSaldo(Double v) { this.saldo = v; }
    public Double getPrestamo() { return prestamo; }
    public void setPrestamo(Double v) { this.prestamo = v; }
    public Date getFechaMovimiento() { return fechaMovimiento; }
    public void setFechaMovimiento(Date v) { this.fechaMovimiento = v; }
    public String getNombreUsuario() { return nombreUsuario; }
    public void setNombreUsuario(String v) { this.nombreUsuario = v; }
}
