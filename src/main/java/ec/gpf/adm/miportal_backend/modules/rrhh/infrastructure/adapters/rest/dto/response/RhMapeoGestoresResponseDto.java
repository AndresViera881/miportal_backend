package ec.gpf.adm.miportal_backend.modules.rrhh.infrastructure.adapters.rest.dto.response;

/**
 * DTO de salida para un gestor del mapeo RH_MAPEO_GESTORES.
 * Refleja los dos campos del dominio RhMapeoGestores.
 */
public class RhMapeoGestoresResponseDto {
    /** Cédula o identificación del gestor (PK). */
    private String identificacion;

    /** Nombres y apellido concatenados. */
    private String nombresApellido;

    public RhMapeoGestoresResponseDto() {}

    public RhMapeoGestoresResponseDto(String identificacion, String nombresApellido) {
        this.identificacion = identificacion;
        this.nombresApellido = nombresApellido;
    }

    public String getIdentificacion() { return identificacion; }
    public void setIdentificacion(String v) { this.identificacion = v; }

    public String getNombresApellido() { return nombresApellido; }
    public void setNombresApellido(String v) { this.nombresApellido = v; }
}
