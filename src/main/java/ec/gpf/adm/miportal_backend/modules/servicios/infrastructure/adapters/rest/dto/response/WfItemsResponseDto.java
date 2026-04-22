package ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.rest.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class WfItemsResponseDto {
    private Long codigo;
    private String descripcion;
    private String genero;
    private Long codigoProceso;
    private Long codigoProveedor;
    private Double precio;
    private String noDisponible;
    private Long tipo;
    private String activo;
    private String imagenBase64;
}
