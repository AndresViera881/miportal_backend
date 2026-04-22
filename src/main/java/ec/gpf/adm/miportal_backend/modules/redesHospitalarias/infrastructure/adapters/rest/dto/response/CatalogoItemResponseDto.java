package ec.gpf.adm.miportal_backend.modules.redesHospitalarias.infrastructure.adapters.rest.dto.response;

/**
 * DTO de salida ligero para dropdowns/combos.
 * Solo expone codigo y nombre — usado por listarCatalogo() de los 3 catálogos.
 */
public class CatalogoItemResponseDto {
    private Long   codigo;
    private String nombre;

    public CatalogoItemResponseDto() {}

    public CatalogoItemResponseDto(Long codigo, String nombre) {
        this.codigo = codigo;
        this.nombre = nombre;
    }

    public Long getCodigo() { return codigo; }
    public void setCodigo(Long v) { this.codigo = v; }

    public String getNombre() { return nombre; }
    public void setNombre(String v) { this.nombre = v; }
}
