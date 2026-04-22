package ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.rest.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class WfTablaPrestamoResponseDto {
    private long   codigo;
    private double mesesTrabajoDesde;
    private double mesesTrabajoHasta;
    private double montoMaximo;
    private String tipo;
}
