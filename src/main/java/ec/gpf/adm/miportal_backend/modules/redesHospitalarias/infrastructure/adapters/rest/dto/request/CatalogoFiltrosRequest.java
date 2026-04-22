package ec.gpf.adm.miportal_backend.modules.redesHospitalarias.infrastructure.adapters.rest.dto.request;

/**
 * DTO de entrada para búsqueda paginada de catálogos simples:
 * ClasificacionRedes, ProveedorSalud y TipoCentroSalud.
 * Los tres comparten el mismo patrón de filtros: codigo, nombre, estados.
 */

public class CatalogoFiltrosRequest {
    /** Código exacto (opcional, COALESCE en SQL). */
    private Long codigo;

    /** Nombre parcial o exacto (opcional, COALESCE en SQL). */
    private String nombre;

    /** Estados separados por coma: "S", "N" o "S,N". */
    private String estados;

    public CatalogoFiltrosRequest() {}

    public Long getCodigo() { return codigo; }
    public void setCodigo(Long codigo) { this.codigo = codigo; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getEstados() { return estados; }
    public void setEstados(String estados) { this.estados = estados; }
}
