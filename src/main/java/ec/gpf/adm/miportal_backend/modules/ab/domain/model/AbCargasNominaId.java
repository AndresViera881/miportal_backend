package ec.gpf.adm.miportal_backend.modules.ab.domain.model;

/**
 * Value object: clave compuesta de CargaNomina (AB_CARGAS_NOMINA).
 * Equivale a AbCargasNominaPK en infraestructura.
 */

public class AbCargasNominaId {
    private Long codigo;
    private Long persona;

    public AbCargasNominaId() {
    }

    public AbCargasNominaId(Long codigo, Long persona) {
        this.codigo = codigo;
        this.persona = persona;
    }

    public Long getCodigo() {
        return codigo;
    }

    public void setCodigo(Long codigo) {
        this.codigo = codigo;
    }

    public Long getPersona() {
        return persona;
    }

    public void setPersona(Long persona) {
        this.persona = persona;
    }
}
