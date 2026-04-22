package ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.rest.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class LugaresEntregaResponseDto {
    private long codigo;
    private long codigoProceso;
    private String descripcion;
    private long codigoSucursal;
    private String direccion;
    private String referencia;
    private String telefono;
    private String activo;
}
