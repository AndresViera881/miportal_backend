package ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.rest.dto.request;

import lombok.Data;

@Data
public class LineasCelularesRequest {
    private long   codigo;
    private int    numeroLineas;
    private Double valorDesde;
    private Double valorHasta;
}
