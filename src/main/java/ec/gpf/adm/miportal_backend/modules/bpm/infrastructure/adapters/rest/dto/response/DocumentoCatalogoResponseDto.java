package ec.gpf.adm.miportal_backend.modules.bpm.infrastructure.adapters.rest.dto.response;

/**
 * DTO de salida ligero para el catálogo de documentos por proceso.
 * Usado en combos/selects del frontend — solo expone codigo, codigoProceso y descripcion.
 */
public class DocumentoCatalogoResponseDto {
    private Long   codigo;
    private Long   codigoProceso;
    private String descripcion;

    public DocumentoCatalogoResponseDto() {}

    public DocumentoCatalogoResponseDto(Long codigo, Long codigoProceso, String descripcion) {
        this.codigo = codigo;
        this.codigoProceso = codigoProceso;
        this.descripcion = descripcion;
    }

    public Long getCodigo() { return codigo; }
    public void setCodigo(Long codigo) { this.codigo = codigo; }

    public Long getCodigoProceso() { return codigoProceso; }
    public void setCodigoProceso(Long codigoProceso) { this.codigoProceso = codigoProceso; }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }
}
