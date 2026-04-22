package ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.rest.dto.request;

import lombok.Data;

import java.util.Date;

@Data
public class AsignacionSupervisorRequest {
    private String supervisorActual;
    private String supervisorTemporal;
    private String motivo;
    private String activo;
    private Date   fechaAsignacion;
    private Date fechaFinalizacion;
    private String asignador;
}
