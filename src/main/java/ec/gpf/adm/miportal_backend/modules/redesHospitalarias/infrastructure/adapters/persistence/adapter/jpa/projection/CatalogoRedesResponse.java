package ec.gpf.adm.miportal_backend.modules.redesHospitalarias.infrastructure.adapters.persistence.adapter.jpa.projection;

/**
 * Spring Data projection — catálogo ligero para dropdowns.
 * Usada por listarClasificacionRedes(), listarProveedoresSalud()
 * y listarTiposCentrosSalud().
 * Las queries retornan los campos: codigo y nombre.
 */

public interface CatalogoRedesResponse {
    Long   getCodigo();
    String getNombre();
}
