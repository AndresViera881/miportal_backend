package ec.gpf.adm.miportal_backend.modules.seguridad.application.dto;

/**
 * DTO: resultado del login lookup.
 * Reemplaza la projection interface LoginResponse del paquete response original.
 */

public class LoginDto {

    private String nombreUsuario;
    private Long   codigoPersona;
    private String identificacion;

    public LoginDto() {}

    public LoginDto(String nombreUsuario, Long codigoPersona, String identificacion) {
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
