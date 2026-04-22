package ec.gpf.adm.miportal_backend.modules.redesHospitalarias.application.dto;

/**
 * DTO: catálogo ligero para dropdowns/selects.
 * Reemplaza CatalogoResponse usada por:
 *  - listarClasificacionRedes()
 *  - listarProveedoresSalud()
 *  - listarTiposCentrosSalud()
 * Devuelve solo codigo y nombre (descripcion en CatalogoResponse
 * se mapea como nombre aquí — la query retorna el campo 'nombre').
 */

public class CatalogoRedesDto {
    private Long   codigo;
    private String nombre;

    public CatalogoRedesDto() {}

    public Long getCodigo() { return codigo; }
    public void setCodigo(Long v) { this.codigo = v; }

    public String getNombre() { return nombre; }
    public void setNombre(String v) { this.nombre = v; }
}
