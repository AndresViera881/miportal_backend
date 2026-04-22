package ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.rest.dto.request;

import lombok.Data;

import java.util.Date;

@Data
public class RegistrosPlanDentalRequest {
    private Long   codigoTipoPlan;
    private Date fechaInicio;
    private Date   fechaFin;
    private Date   fechaActualizacion;
    private Double valorActual;
    private String estado;
}
