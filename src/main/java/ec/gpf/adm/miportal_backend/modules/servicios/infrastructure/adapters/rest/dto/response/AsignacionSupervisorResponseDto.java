package ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.rest.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AsignacionSupervisorResponseDto {
    private Long   codigo;
    private String supervisorActual;
    private String supervisorTemporal;
    private String motivo;
    private String activo;
    private Date   fechaAsignacion;
    private Date fechaFinalizacion;
    private String asignador;
}
