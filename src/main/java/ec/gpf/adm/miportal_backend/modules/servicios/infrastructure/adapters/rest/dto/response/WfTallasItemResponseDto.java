package ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.rest.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class WfTallasItemResponseDto {
    private Long codigoItem;
    private Long codigoTalla;
    private Double precio;
    private String noDisponible;
    private String codigoJde;
}
