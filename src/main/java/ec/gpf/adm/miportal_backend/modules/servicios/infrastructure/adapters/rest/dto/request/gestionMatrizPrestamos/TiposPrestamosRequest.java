package ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.rest.dto.request.gestionMatrizPrestamos;

import lombok.Data;

@Data
public class TiposPrestamosRequest {
    private Double encaje;
    private Double montoMax;
    private Double montoMin;
    private Double plazoMax;
    private Double plazoMin;
    private Double tasaNominal;
    private String codigosNivelAprobacion;
    private String activo;
    private String usuarioActualizacion;
}
