package ec.gpf.adm.miportal_backend.modules.rrhh.domain.model;


/**
 * Domain model: RH_MAPEO_GESTORES.
 * PK: identificacion (String).
 */

public class RhMapeoGestores {

    private String identificacion;
    private String nombresApellido;

    public RhMapeoGestores() {}

    public String getIdentificacion() { return identificacion; }
    public void setIdentificacion(String v) { this.identificacion = v; }

    public String getNombresApellido() { return nombresApellido; }
    public void setNombresApellido(String v) { this.nombresApellido = v; }
}
