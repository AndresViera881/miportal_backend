package ec.gpf.adm.miportal_backend.modules.servicios.application.dto.reporte;

import java.util.Date;

public class ReportePlanDentalDto {
    private String descripcion;
    private Long   codigoSolicitud;
    private Double monto;
    private Date   fechaAtencion;
    private Date   fechaSolicitud;
    private String nombres;
    private String tipoPersona;
    private String identificacion;
    private String tipoIdentificacion;
    private String nombreCarga;
    private String empresa;
    private String terminosCondiciones;
    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String v) { this.descripcion = v; }
    public Long getCodigoSolicitud() { return codigoSolicitud; }
    public void setCodigoSolicitud(Long v) { this.codigoSolicitud = v; }
    public Double getMonto() { return monto; }
    public void setMonto(Double v) { this.monto = v; }
    public Date getFechaAtencion() { return fechaAtencion; }
    public void setFechaAtencion(Date v) { this.fechaAtencion = v; }
    public Date getFechaSolicitud() { return fechaSolicitud; }
    public void setFechaSolicitud(Date v) { this.fechaSolicitud = v; }
    public String getNombres() { return nombres; }
    public void setNombres(String v) { this.nombres = v; }
    public String getTipoPersona() { return tipoPersona; }
    public void setTipoPersona(String v) { this.tipoPersona = v; }
    public String getIdentificacion() { return identificacion; }
    public void setIdentificacion(String v) { this.identificacion = v; }
    public String getTipoIdentificacion() { return tipoIdentificacion; }
    public void setTipoIdentificacion(String v) { this.tipoIdentificacion = v; }
    public String getNombreCarga() { return nombreCarga; }
    public void setNombreCarga(String v) { this.nombreCarga = v; }
    public String getEmpresa() { return empresa; }
    public void setEmpresa(String v) { this.empresa = v; }
    public String getTerminosCondiciones() { return terminosCondiciones; }
    public void setTerminosCondiciones(String v) { this.terminosCondiciones = v; }
}
