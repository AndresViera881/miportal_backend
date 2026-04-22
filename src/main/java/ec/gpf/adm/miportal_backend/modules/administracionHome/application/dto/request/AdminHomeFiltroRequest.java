package ec.gpf.adm.miportal_backend.modules.administracionHome.application.dto.request;

import java.util.List;

/**
 * DTO de entrada para la búsqueda paginada con filtros.
 * Encapsula los parámetros del query buscarFiltrosBusqueda.
 */
public class AdminHomeFiltroRequest {
    // null = sin filtro (COALESCE en el query original)
    private String tipo;

    // Ej: ["S"], ["N"], ["S","N"] — reemplaza el boolean por los valores reales de BD
    private List<String> estadosFiltro;

    public AdminHomeFiltroRequest() {}

    public AdminHomeFiltroRequest(String tipo, List<String> estadosFiltro) {
        this.tipo = tipo;
        this.estadosFiltro = estadosFiltro;
    }

    public String getTipo() { return tipo; }
    public void setTipo(String tipo) { this.tipo = tipo; }

    public List<String> getEstadosFiltro() { return estadosFiltro; }
    public void setEstadosFiltro(List<String> estadosFiltro) { this.estadosFiltro = estadosFiltro; }
}
