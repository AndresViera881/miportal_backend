package ec.gpf.adm.miportal_backend.modules.servicios.application.dto;

import java.util.Date;

public class AfiliadosActivosPlanDentalDto {
    private String nombres;
    private String identificacion;
    private String nombreEmpresa;
    private String nombreCarga;
    private String ciudad;
    private String tipoPlan;
    private Double valor;
    private Date fechaInicio;
    private Date   fechaFin;
    private String terminosCondiciones;
    public String getNombres() { return nombres; }
    public void setNombres(String v) { this.nombres = v; }
    public String getIdentificacion() { return identificacion; }
    public void setIdentificacion(String v) { this.identificacion = v; }
    public String getNombreEmpresa() { return nombreEmpresa; }
    public void setNombreEmpresa(String v) { this.nombreEmpresa = v; }
    public String getNombreCarga() { return nombreCarga; }
    public void setNombreCarga(String v) { this.nombreCarga = v; }
    public String getCiudad() { return ciudad; }
    public void setCiudad(String v) { this.ciudad = v; }
    public String getTipoPlan() { return tipoPlan; }
    public void setTipoPlan(String v) { this.tipoPlan = v; }
    public Double getValor() { return valor; }
    public void setValor(Double v) { this.valor = v; }
    public Date getFechaInicio() { return fechaInicio; }
    public void setFechaInicio(Date v) { this.fechaInicio = v; }
    public Date getFechaFin() { return fechaFin; }
    public void setFechaFin(Date v) { this.fechaFin = v; }
    public String getTerminosCondiciones() { return terminosCondiciones; }
    public void setTerminosCondiciones(String v) { this.terminosCondiciones = v; }
}
