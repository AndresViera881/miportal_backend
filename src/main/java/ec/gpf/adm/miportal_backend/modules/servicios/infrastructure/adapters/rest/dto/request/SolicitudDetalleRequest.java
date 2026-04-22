package ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.rest.dto.request;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class SolicitudDetalleRequest {

    private long       codigoItem;
    private int        cantidadMaxima;
    private int        cantidadSolicitada;
    private Long       codigoTalla;
    private Long       codigoCelular;
    private Long       codigoCabecera;
    private Long       codigoColor;
    private String     equipoIncluido;
    private String     nota;
    private BigDecimal porcentajeColaborador;
    private BigDecimal porcentajeEmpresa;
    private BigDecimal precioTotal;
    private BigDecimal precioUnitario;
    private BigDecimal subsidioTotal;
    private BigDecimal subsidioUnitario;
    private BigDecimal valorReferencial;
    private BigDecimal total;
    private String     numeroCelular;
    private String     idPadres;
    private String     nombrePadres;
    private String     modeloEquipo;
}
