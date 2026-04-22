package ec.gpf.adm.miportal_backend.modules.rrhh.domain.model;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

/**
 * Domain model: contrato de empleado (RH_CONTRATOS).
 * PK compuesta: (empleado, empresa).
 * No tiene service propio — existe en dominio porque es
 * referenciado por JOINs en queries de otros módulos.
 */

public class RhContratos implements Serializable {

    private RhContratosPK id;
    private BigDecimal banco;
    private long       cargo;
    private long       centroCosto;
    private long       centroCostoNomina;
    private long       clase;
    private String     credito;
    private BigDecimal cuenta;
    private String     estado;
    private Date       fechaIngreso;
    private Date       fechaSalida;
    private String     horario;
    private String     motivoSalida;
    private long       subcargo;
    private Long       sueldo;
    private String     tipoSalida;
    private Long       transporte;
    private long       ubicacion;
    private long       vales;

    public RhContratos() {}

    public RhContratosPK getId() { return id; }
    public void setId(RhContratosPK v) { this.id = v; }

    public BigDecimal getBanco() { return banco; }
    public void setBanco(BigDecimal v) { this.banco = v; }

    public long getCargo() { return cargo; }
    public void setCargo(long v) { this.cargo = v; }

    public long getCentroCosto() { return centroCosto; }
    public void setCentroCosto(long v) { this.centroCosto = v; }

    public long getCentroCostoNomina() { return centroCostoNomina; }
    public void setCentroCostoNomina(long v) { this.centroCostoNomina = v; }

    public long getClase() { return clase; }
    public void setClase(long v) { this.clase = v; }

    public String getCredito() { return credito; }
    public void setCredito(String v) { this.credito = v; }

    public BigDecimal getCuenta() { return cuenta; }
    public void setCuenta(BigDecimal v) { this.cuenta = v; }

    public String getEstado() { return estado; }
    public void setEstado(String v) { this.estado = v; }

    public Date getFechaIngreso() { return fechaIngreso; }
    public void setFechaIngreso(Date v) { this.fechaIngreso = v; }

    public Date getFechaSalida() { return fechaSalida; }
    public void setFechaSalida(Date v) { this.fechaSalida = v; }

    public String getHorario() { return horario; }
    public void setHorario(String v) { this.horario = v; }

    public String getMotivoSalida() { return motivoSalida; }
    public void setMotivoSalida(String v) { this.motivoSalida = v; }

    public long getSubcargo() { return subcargo; }
    public void setSubcargo(long v) { this.subcargo = v; }

    public Long getSueldo() { return sueldo; }
    public void setSueldo(Long v) { this.sueldo = v; }

    public String getTipoSalida() { return tipoSalida; }
    public void setTipoSalida(String v) { this.tipoSalida = v; }

    public Long getTransporte() { return transporte; }
    public void setTransporte(Long v) { this.transporte = v; }

    public long getUbicacion() { return ubicacion; }
    public void setUbicacion(long v) { this.ubicacion = v; }

    public long getVales() { return vales; }
    public void setVales(long v) { this.vales = v; }
}
