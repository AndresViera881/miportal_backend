package ec.gpf.adm.miportal_backend.modules.rrhh.infrastructure.adapters.rest.dto.response;

import java.util.List;

/**
 * DTO de salida para la consulta de colaboradores por supervisor.
 * Agrupa el total y la lista de identificaciones en un único objeto,
 * reemplazando el retorno directo de int o List<String> como dato del response.
 *
 * Separar el total de la lista permite que cada endpoint retorne
 * solo lo que necesita (el controller de total no carga la lista).
 */
public class RhColaboradoresTotalResponseDto {
    /** Cantidad total de colaboradores del supervisor. */
    private int total;

    /**
     * Lista de identificaciones de los colaboradores.
     * Null cuando solo se consulta el total.
     */
    private List<String> identificaciones;

    public RhColaboradoresTotalResponseDto() {}

    public RhColaboradoresTotalResponseDto(int total) {
        this.total = total;
    }

    public RhColaboradoresTotalResponseDto(int total, List<String> identificaciones) {
        this.total = total;
        this.identificaciones = identificaciones;
    }

    public int getTotal() { return total; }
    public void setTotal(int total) { this.total = total; }

    public List<String> getIdentificaciones() { return identificaciones; }
    public void setIdentificaciones(List<String> identificaciones) { this.identificaciones = identificaciones; }
}
