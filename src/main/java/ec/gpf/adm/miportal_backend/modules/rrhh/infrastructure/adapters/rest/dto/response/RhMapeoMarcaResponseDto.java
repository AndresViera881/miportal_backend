package ec.gpf.adm.miportal_backend.modules.rrhh.infrastructure.adapters.rest.dto.response;

/**
 * DTO de salida para una marca del mapeo RH_MAPEO_MARCA.
 * Refleja los dos campos del dominio RhMapeoMarca.
 */
public class RhMapeoMarcaResponseDto {
    /** Código de la marca (PK, String). */
    private String codigo;

    /** Descripción de la marca. */
    private String descripcion;

    public RhMapeoMarcaResponseDto() {}

    public RhMapeoMarcaResponseDto(String codigo, String descripcion) {
        this.codigo = codigo;
        this.descripcion = descripcion;
    }

    public String getCodigo() { return codigo; }
    public void setCodigo(String v) { this.codigo = v; }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String v) { this.descripcion = v; }
}
