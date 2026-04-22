package ec.gpf.adm.miportal_backend.modules.servicios.application.dto;

public class PlantillaExtraordinariaDto {
    private Long   codigo;
    private Long   codigoEstadoPlantilla;
    private Long   codigoProceso;
    private String descripcion;
    private String plantillaExtraordinaria;
    private Long   codigoPersona;
    private Long   codigoPlantilla;
    private Double monto;
    private Double plazo;
    private Double cuota;
    private Long   codigoMotivoPrestamo;
    public Long getCodigo() { return codigo; }
    public void setCodigo(Long v) { this.codigo = v; }
    public Long getCodigoEstadoPlantilla() { return codigoEstadoPlantilla; }
    public void setCodigoEstadoPlantilla(Long v) { this.codigoEstadoPlantilla = v; }
    public Long getCodigoProceso() { return codigoProceso; }
    public void setCodigoProceso(Long v) { this.codigoProceso = v; }
    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String v) { this.descripcion = v; }
    public String getPlantillaExtraordinaria() { return plantillaExtraordinaria; }
    public void setPlantillaExtraordinaria(String v) { this.plantillaExtraordinaria = v; }
    public Long getCodigoPersona() { return codigoPersona; }
    public void setCodigoPersona(Long v) { this.codigoPersona = v; }
    public Long getCodigoPlantilla() { return codigoPlantilla; }
    public void setCodigoPlantilla(Long v) { this.codigoPlantilla = v; }
    public Double getMonto() { return monto; }
    public void setMonto(Double v) { this.monto = v; }
    public Double getPlazo() { return plazo; }
    public void setPlazo(Double v) { this.plazo = v; }
    public Double getCuota() { return cuota; }
    public void setCuota(Double v) { this.cuota = v; }
    public Long getCodigoMotivoPrestamo() { return codigoMotivoPrestamo; }
    public void setCodigoMotivoPrestamo(Long v) { this.codigoMotivoPrestamo = v; }
}
