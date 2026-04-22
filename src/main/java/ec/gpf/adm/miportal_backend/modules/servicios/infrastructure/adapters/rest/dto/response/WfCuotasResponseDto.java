package ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.rest.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class WfCuotasResponseDto {
    private Long codigo;
    private Long codigoProceso;
    private Integer numeroCuotas;
    private Double valorDesde;
    private Double valorHasta;
}
