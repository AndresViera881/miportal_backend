package ec.gpf.adm.miportal_backend.modules.seguridad.infrastructure.rest.dto.request;

/**
 * DTO de entrada específico para la búsqueda paginada de parámetros del portal.
 * Reemplaza el FiltrosRequest genérico de 15 campos — aquí solo se necesita
 * codigoProceso para el filtro de la query buscarFiltrosBusqueda().
 */
public class ParametroFiltrosRequest {
    /** Código del proceso al que pertenecen los parámetros (obligatorio para el filtro). */
    private Long codigoProceso;

    public ParametroFiltrosRequest() {}

    public Long getCodigoProceso() { return codigoProceso; }
    public void setCodigoProceso(Long codigoProceso) { this.codigoProceso = codigoProceso; }
}
