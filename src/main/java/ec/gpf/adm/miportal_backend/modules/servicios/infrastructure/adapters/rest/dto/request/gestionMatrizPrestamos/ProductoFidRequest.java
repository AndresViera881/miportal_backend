package ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.rest.dto.request.gestionMatrizPrestamos;

import lombok.Data;

@Data
public class ProductoFidRequest {
    private String codigoFid;
    private String descripcion;
    private String destinoGeneral;
    private String activo;
    private String usuarioActualizacion;
}
