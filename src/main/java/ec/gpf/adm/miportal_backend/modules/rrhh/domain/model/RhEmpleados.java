package ec.gpf.adm.miportal_backend.modules.rrhh.domain.model;

import java.io.Serializable;

/**
 * Domain model: RH_EMPLEADOS.
 * PK: persona (long) — mismo código que AB_PERSONAS.CODIGO.
 * No tiene repository propio.
 * La relación con AbPersonaEntity se mantiene solo en infraestructura.
 */

public class RhEmpleados implements Serializable {

    private long persona;

    public RhEmpleados() {}

    public RhEmpleados(long persona) {
        this.persona = persona;
    }

    public long getPersona() { return persona; }
    public void setPersona(long v) { this.persona = v; }
}
