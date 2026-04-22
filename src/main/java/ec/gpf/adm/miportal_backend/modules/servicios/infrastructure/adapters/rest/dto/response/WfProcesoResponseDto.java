package ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.rest.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class WfProcesoResponseDto {
    private long   codigo;
    private String descripcion;
    private String pagoCuotas;
    private String nombreInternoProceso;
    private String nombreServicio;
    private String parametros;
}
