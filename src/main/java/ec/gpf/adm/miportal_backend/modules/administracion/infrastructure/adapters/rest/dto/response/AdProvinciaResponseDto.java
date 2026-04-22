package ec.gpf.adm.miportal_backend.modules.administracion.infrastructure.adapters.rest.dto.response;

/**
 * DTO de salida para provincia.
 * Mapea los dos campos del dominio AdProvincia: codigo y nombre.
 */

public class AdProvinciaResponseDto {
    /** Código único VARCHAR(3), ej: "17" para Pichincha. */
    private String codigo;

    /** Nombre de la provincia, ej: "PICHINCHA". */
    private String nombre;

    public AdProvinciaResponseDto() {}

    public AdProvinciaResponseDto(String codigo, String nombre) {
        this.codigo = codigo;
        this.nombre = nombre;
    }

    public String getCodigo() { return codigo; }
    public void setCodigo(String codigo) { this.codigo = codigo; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
}
