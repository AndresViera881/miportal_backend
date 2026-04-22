package ec.gpf.adm.miportal_backend.modules.vitalcard.infrastructure.adapters.rest.controller.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class TransaccionesTarjetaResponseDto {
    private String numeroTarjeta;
    private Double cupo;
    private String fechaTransaccion;
    private String documento;
    private String descripcion;
    private Double valor;
    private String mesConsulta;
    private String anioConsulta;
    private Double cupoUtilizado;
    private String tipoMovimiento;
}
