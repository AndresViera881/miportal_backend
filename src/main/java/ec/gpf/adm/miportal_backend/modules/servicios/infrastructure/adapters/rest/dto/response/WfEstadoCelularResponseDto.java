package ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.rest.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class WfEstadoCelularResponseDto {
    private Long codigo;
    private String descripcion;
    private String estado;
}
