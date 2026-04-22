package ec.gpf.adm.miportal_backend.modules.bpm.infrastructure.adapters.rest.dto.request;


/**
 * DTO de entrada para búsqueda paginada de documentos por filtros.
 *
 * Reemplaza el FiltrosRequest genérico del módulo seguridad que se usaba
 * incorrectamente en DocumentosController. Este DTO es específico del módulo
 * bpm y solo contiene los campos que la query buscarDocumentosPorFiltros necesita.
 *
 * El campo estados viene como String "S,N" del frontend y se convierte
 * a List<String> en el DocumentoDtoMapper antes de pasarlo al use case.
 */
public class DocumentoFiltrosRequest {
    /** Código del proceso BPM — campo obligatorio para el filtro. */
    private Long codigoProceso;

    /** Código exacto del documento (opcional, COALESCE en SQL). */
    private Long codigo;

    /** Descripción parcial o exacta (opcional, COALESCE en SQL). */
    private String descripcion;

    /**
     * Estados separados por coma: "S", "N" o "S,N".
     * El mapper convierte esto a List antes de llamar al use case.
     */
    private String estados;

    public DocumentoFiltrosRequest() {}

    public Long getCodigoProceso() { return codigoProceso; }
    public void setCodigoProceso(Long codigoProceso) { this.codigoProceso = codigoProceso; }

    public Long getCodigo() { return codigo; }
    public void setCodigo(Long codigo) { this.codigo = codigo; }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }

    public String getEstados() { return estados; }
    public void setEstados(String estados) { this.estados = estados; }
}
