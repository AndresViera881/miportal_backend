package ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.rest.dto.request;

import lombok.Data;

@Data
public class WfItemsRequest {
    private Long codigo;
    private String descripcion;
    private String genero;
    private Long codigoProceso;
    private Long codigoProveedor;
    private Double precio;
    private String noDisponible;
    private Long tipo;
    private String activo;
    private String base64;
}
