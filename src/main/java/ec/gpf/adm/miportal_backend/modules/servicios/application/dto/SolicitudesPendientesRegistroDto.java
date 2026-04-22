package ec.gpf.adm.miportal_backend.modules.servicios.application.dto;

import java.math.BigDecimal;
import java.util.Date;

public class SolicitudesPendientesRegistroDto {

    private String     nombreProceso;
    private Long       codigoProceso;
    private Date fechaSolicitud;
    private Date       fechaAtencion;
    private BigDecimal valor;
    private String     estadoSolicitud;
    private Long       codigoEstadoSolicitud;
    public String getNombreProceso() { return nombreProceso; }
    public void setNombreProceso(String v) { this.nombreProceso = v; }
    public Long getCodigoProceso() { return codigoProceso; }
    public void setCodigoProceso(Long v) { this.codigoProceso = v; }
    public Date getFechaSolicitud() { return fechaSolicitud; }
    public void setFechaSolicitud(Date v) { this.fechaSolicitud = v; }
    public Date getFechaAtencion() { return fechaAtencion; }
    public void setFechaAtencion(Date v) { this.fechaAtencion = v; }
    public BigDecimal getValor() { return valor; }
    public void setValor(BigDecimal v) { this.valor = v; }
    public String getEstadoSolicitud() { return estadoSolicitud; }
    public void setEstadoSolicitud(String v) { this.estadoSolicitud = v; }
    public Long getCodigoEstadoSolicitud() { return codigoEstadoSolicitud; }
    public void setCodigoEstadoSolicitud(Long v) { this.codigoEstadoSolicitud = v; }
}
