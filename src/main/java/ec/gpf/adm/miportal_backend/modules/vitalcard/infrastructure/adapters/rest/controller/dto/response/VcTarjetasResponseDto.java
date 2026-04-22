package ec.gpf.adm.miportal_backend.modules.vitalcard.infrastructure.adapters.rest.controller.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.Date;

/**
 * Response DTO para VcTarjetas.
 * Expone solo los campos relevantes para el frontend —
 * omite campos internos de auditoría, campos de mora, causalidades, etc.
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class VcTarjetasResponseDto {
    private BigDecimal cupoFarmacia;
    private BigDecimal saldoCupo;
    private String     estadoCuenta;
    private Integer    estadoTarjeta;
    private String     productoVitalcard;
    private Long       codigoPersona;
    private Date fechaEmision;
    private Date       fechaCaducidad;
    private Date       fechaCorte;
    private Date       fechaProximoCorte;
    private Date       fechaPago;
    private Date       fechaVencimiento;
    private String     tipoCliente;
    private String     tarjetaPrincipal;
    private String     corte;
    private String     debitoAutomatico;
    private String     numeroCuenta;
    private String     tipoCuenta;
    private String     banco;
    private String     calificacionCliente;
    private String     calificacionTarjeta;
    private String     imprimeEstCta;
    private String     convenio;
    private String     contrato;
    private String     documento;
    private String     activoFacturaCuenta;
}
