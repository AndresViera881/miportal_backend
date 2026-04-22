package ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.rest.dto.request;

import lombok.Data;

@Data
public class PlantillaExtraordinariaRequest {
    private long   codigoPersona;
    private Double cuota;
    private Double monto;
    private int    plazo;
    private Double interes;
    private Long   codigoMotivoPrestamo;
}
