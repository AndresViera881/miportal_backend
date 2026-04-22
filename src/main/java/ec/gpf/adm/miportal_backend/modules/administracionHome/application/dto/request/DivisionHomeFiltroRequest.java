package ec.gpf.adm.miportal_backend.modules.administracionHome.application.dto.request;

import java.util.List;

public class DivisionHomeFiltroRequest {
    // null = sin filtro por codigo (COALESCE en el query)
    private Long codigo;

    // Ej: ["S"], ["N"], ["S","N"] — viene del frontend como "S,N"
    private List<String> estadosFiltro;

    public Long getCodigo() { return codigo; }
    public void setCodigo(Long codigo) { this.codigo = codigo; }

    public List<String> getEstadosFiltro() { return estadosFiltro; }
    public void setEstadosFiltro(List<String> estadosFiltro) { this.estadosFiltro = estadosFiltro; }
}
