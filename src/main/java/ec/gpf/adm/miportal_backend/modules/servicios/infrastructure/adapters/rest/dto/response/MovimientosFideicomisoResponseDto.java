package ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.rest.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class MovimientosFideicomisoResponseDto {
    private long   codigoPersona;
    private long   codigo;
    private String tipoMovimiento;
    private Double valor;
    private Double interes;
    private Double saldo;
    private Double prestamo;
    private Date fechaMovimiento;
    private String nombreUsuario;
}
