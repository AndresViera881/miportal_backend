package ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.rest.dto.request;

import lombok.Data;

@Data
public class CelularesItemRequest {
    private Long   codigoCabecera;
    private Long   codigoItem;
    private Long   codigoCelular;
    private String noDisponible;
}
