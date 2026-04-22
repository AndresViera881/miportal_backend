package ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.rest.dto.response;


import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class WfLineaCelularResponseDto {
    private Long codigo;
    private Integer numeroLineas;
    private Double valorDesde;
    private Double valorHasta;
}
