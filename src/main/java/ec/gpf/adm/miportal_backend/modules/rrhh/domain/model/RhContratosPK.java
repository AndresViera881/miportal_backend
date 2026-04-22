package ec.gpf.adm.miportal_backend.modules.rrhh.domain.model;

import java.io.Serializable;

/**
 * Value object: clave compuesta de Contrato (RH_CONTRATOS).
 * Equivale a RhContratosPK en infraestructura.
 */

public class RhContratosPK implements Serializable {

    private long empleado;
    private long empresa;

    public RhContratosPK() {}

    public RhContratosPK(long empleado, long empresa) {
        this.empleado = empleado;
        this.empresa  = empresa;
    }

    public long getEmpleado() { return empleado; }
    public void setEmpleado(long v) { this.empleado = v; }

    public long getEmpresa() { return empresa; }
    public void setEmpresa(long v) { this.empresa = v; }
}
