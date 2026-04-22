package ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.rest.dto.request;

import lombok.Data;

@Data
public class CrearColorRequest {
    private long   codigo;
    private String descripcion;
    private String activo;
}
