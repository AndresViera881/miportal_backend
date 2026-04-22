package ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.rest.dto.request;

import lombok.Data;

@Data
public class EstadoCelularRequest {
    private long   codigo;
    private String descripcion;
    private String estado;
}
