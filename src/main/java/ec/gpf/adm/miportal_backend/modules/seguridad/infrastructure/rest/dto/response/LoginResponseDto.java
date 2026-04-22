package ec.gpf.adm.miportal_backend.modules.seguridad.infrastructure.rest.dto.response;

/**
 * DTO de salida para el endpoint buscarUsuario.
 * Reemplaza la exposición directa de LoginDto (DTO de aplicación interno).
 *
 * LoginDto es un DTO de la capa de aplicación usado internamente
 * para mapear proyecciones JPA. No debe salir como respuesta HTTP
 * porque expone detalles internos del dominio.
 */
public class LoginResponseDto {
    private String nombreUsuario;
    private Long   codigoPersona;
    private String identificacion;

    public LoginResponseDto() {}

    public LoginResponseDto(String nombreUsuario, Long codigoPersona, String identificacion) {
        this.nombreUsuario  = nombreUsuario;
        this.codigoPersona  = codigoPersona;
        this.identificacion = identificacion;
    }

    public String getNombreUsuario() { return nombreUsuario; }
    public void setNombreUsuario(String v) { this.nombreUsuario = v; }

    public Long getCodigoPersona() { return codigoPersona; }
    public void setCodigoPersona(Long v) { this.codigoPersona = v; }

    public String getIdentificacion() { return identificacion; }
    public void setIdentificacion(String v) { this.identificacion = v; }
}
