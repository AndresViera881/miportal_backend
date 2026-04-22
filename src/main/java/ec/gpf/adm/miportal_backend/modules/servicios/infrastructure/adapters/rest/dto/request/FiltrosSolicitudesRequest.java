package ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.rest.dto.request;

import lombok.Data;

@Data
public class FiltrosSolicitudesRequest {

    private Long    codigoPlantilla;
    private String  nombres;
    private String  identificacion;
    private Long    codigoEmpresa;
    private String  estadosSolicitud;
    private String  nuevoAportante;
    private String  fechaDesde;
    private String  fechaHasta;
    private Boolean filtrarFechaAtencion;
    private String  supervisorRh;
    private Long    codigoOperadora;
    private Long    codigoSolicitud;
    private Long    codigoProceso;

}
