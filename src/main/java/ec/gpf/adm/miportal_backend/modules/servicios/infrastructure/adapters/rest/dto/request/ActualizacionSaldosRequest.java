package ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.rest.dto.request;

import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;

@Data
public class ActualizacionSaldosRequest {
    private String     codigo;
    private long       linea;
    private BigDecimal ahorroSinInteres;
    private BigDecimal ahorroConInteres;
    private BigDecimal cuotaAhorroMensual;
    private String     identificacion;
    private BigDecimal interes;
    private BigDecimal saldoPrestamo;
    private Date fecha;
    private String     nombreUsuario;
    private Long       codigoPersona;
}
