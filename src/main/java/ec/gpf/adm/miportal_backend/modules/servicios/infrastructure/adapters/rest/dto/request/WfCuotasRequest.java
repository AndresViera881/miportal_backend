package ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.rest.dto.request;

import lombok.Data;

@Data
public class WfCuotasRequest {
    private Long codigo;
    private Long codigoProceso;
    private Integer numeroCuotas;
    private Double valorDesde;
    private Double valorHasta;
}
