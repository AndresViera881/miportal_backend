package ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.rest.dto.request;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class PlantillaDetalleRequest {
    private long       codigoItem;
    private int        cantidadMaxima;
    private BigDecimal valorReferencial;
    private BigDecimal porcentajeColaborador;
    private BigDecimal porcentajeEmpresa;
    private Long       codigoColor;
}
