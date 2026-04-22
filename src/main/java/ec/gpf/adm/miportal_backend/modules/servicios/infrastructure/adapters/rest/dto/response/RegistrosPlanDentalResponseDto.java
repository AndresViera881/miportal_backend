package ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.rest.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class RegistrosPlanDentalResponseDto {
    private Long   codigoPersona;
    private Long   codigoTipoPlan;
    private Date fechaInicio;
    private Date   fechaFin;
    private Date   fechaActualizacion;
    private Double valorActual;
    private String estado;
}
