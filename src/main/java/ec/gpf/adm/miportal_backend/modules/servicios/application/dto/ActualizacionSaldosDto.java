package ec.gpf.adm.miportal_backend.modules.servicios.application.dto;

/** DTO para ActualizacionSaldosResponse. */
public class ActualizacionSaldosDto {
    private Long   codigoPersona;
    private String identificacion;
    public Long getCodigoPersona() { return codigoPersona; }
    public void setCodigoPersona(Long v) { this.codigoPersona = v; }
    public String getIdentificacion() { return identificacion; }
    public void setIdentificacion(String v) { this.identificacion = v; }
}
