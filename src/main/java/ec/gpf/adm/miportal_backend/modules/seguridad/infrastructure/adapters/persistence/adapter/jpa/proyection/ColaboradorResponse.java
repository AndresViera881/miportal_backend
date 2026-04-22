package ec.gpf.adm.miportal_backend.modules.seguridad.infrastructure.adapters.persistence.adapter.jpa.proyection;

/**
 * Spring Data projection — resultado de obtenerColaboradorIdentificacion.
 */

public interface ColaboradorResponse {
    Long   getCodigoPersona();
    String getNombres();
    Long   getCodigoEmpresa();
    String getNombreEmpresa();
    String getEstado();
}
