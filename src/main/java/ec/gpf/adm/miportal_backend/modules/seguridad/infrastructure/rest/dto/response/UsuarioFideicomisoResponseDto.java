package ec.gpf.adm.miportal_backend.modules.seguridad.infrastructure.rest.dto.response;

/**
 * DTO de salida para datos de fideicomiso del colaborador.
 * Reemplaza la exposición directa de UsuarioFideicomisoDto (DTO de aplicación).
 */
public class UsuarioFideicomisoResponseDto {
    private Long   codigo;
    private String nombres;
    private String identificacion;
    private Double monto;
    private Double plazo;
    private Double cuota;
    private Double interes;
    private Double codigoMotivoPrestamo;

    public UsuarioFideicomisoResponseDto() {}

    public Long getCodigo() { return codigo; }
    public void setCodigo(Long v) { this.codigo = v; }

    public String getNombres() { return nombres; }
    public void setNombres(String v) { this.nombres = v; }

    public String getIdentificacion() { return identificacion; }
    public void setIdentificacion(String v) { this.identificacion = v; }

    public Double getMonto() { return monto; }
    public void setMonto(Double v) { this.monto = v; }

    public Double getPlazo() { return plazo; }
    public void setPlazo(Double v) { this.plazo = v; }

    public Double getCuota() { return cuota; }
    public void setCuota(Double v) { this.cuota = v; }

    public Double getInteres() { return interes; }
    public void setInteres(Double v) { this.interes = v; }

    public Double getCodigoMotivoPrestamo() { return codigoMotivoPrestamo; }
    public void setCodigoMotivoPrestamo(Double v) { this.codigoMotivoPrestamo = v; }
}
