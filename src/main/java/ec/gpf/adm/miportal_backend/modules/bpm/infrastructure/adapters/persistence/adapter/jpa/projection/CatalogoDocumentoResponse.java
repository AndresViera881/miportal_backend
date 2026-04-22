package ec.gpf.adm.miportal_backend.modules.bpm.infrastructure.adapters.persistence.adapter.jpa.projection;

/**
 * Spring Data projection — resultado de buscarCatalogoDocuemntos().
 * Devuelve solo los campos livianos: codigo, codigoProceso, descripcion.
 */

public interface CatalogoDocumentoResponse {
    Long   getCodigo();
    Long   getCodigoProceso();
    String getDescripcion();
}
