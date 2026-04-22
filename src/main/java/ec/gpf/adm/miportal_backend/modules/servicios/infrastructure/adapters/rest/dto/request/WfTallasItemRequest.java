package ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.rest.dto.request;

import lombok.Data;

@Data
public class WfTallasItemRequest {
    private Long codigoItem;
    private Long codigoTalla;
    private Double precio;
    private String noDisponible;
    private String codigoJde;
}
