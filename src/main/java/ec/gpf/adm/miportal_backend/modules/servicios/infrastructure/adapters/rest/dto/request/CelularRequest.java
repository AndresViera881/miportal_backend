package ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.rest.dto.request;

import lombok.Data;

@Data
public class CelularRequest {
    private String descripcion;
    private String activo;
    private String base64;
}
