package ec.gpf.adm.miportal_backend.modules.seguridad.infrastructure.adapters.persistence.adapter.jpa.proyection;

/**
 * Spring Data projection — resultado del native query buscarUsuario.
 */

public interface LoginResponse {
    String getNombreUsuario();
    Long   getCodigoPersona();
    String getIdentificacion();
}
