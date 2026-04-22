package ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.rest.dto.request;

import lombok.Data;

@Data
public class ActualizarColorRequest {
    private long   codigo;
    private String descripcion;
    private String activo;
}
