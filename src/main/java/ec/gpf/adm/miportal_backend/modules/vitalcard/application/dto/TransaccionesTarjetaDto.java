package ec.gpf.adm.miportal_backend.modules.vitalcard.application.dto;

/**
 * DTO: resultado de consultas de transacciones y cupos.
 * Reemplaza TransaccionesTarjetaResponse (projection global).
 * Usado por:
 *  - obtenerTransaccionesTarjetaEmpleado()
 *  - obtenerCuposTarjetasEmpleado()
 * No todos los campos se pueblan en ambas queries —
 * los no aplican quedan null.
 */

public class TransaccionesTarjetaDto {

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

    public TransaccionesTarjetaDto() {}

    public String getNumeroTarjeta() { return numeroTarjeta; }
    public void setNumeroTarjeta(String v) { this.numeroTarjeta = v; }

    public Double getCupo() { return cupo; }
    public void setCupo(Double v) { this.cupo = v; }

    public String getFechaTransaccion() { return fechaTransaccion; }
    public void setFechaTransaccion(String v) { this.fechaTransaccion = v; }

    public String getDocumento() { return documento; }
    public void setDocumento(String v) { this.documento = v; }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String v) { this.descripcion = v; }

    public Double getValor() { return valor; }
    public void setValor(Double v) { this.valor = v; }

    public String getMesConsulta() { return mesConsulta; }
    public void setMesConsulta(String v) { this.mesConsulta = v; }

    public String getAnioConsulta() { return anioConsulta; }
    public void setAnioConsulta(String v) { this.anioConsulta = v; }

    public Double getCupoUtilizado() { return cupoUtilizado; }
    public void setCupoUtilizado(Double v) { this.cupoUtilizado = v; }

    public String getTipoMovimiento() { return tipoMovimiento; }
    public void setTipoMovimiento(String v) { this.tipoMovimiento = v; }
}
