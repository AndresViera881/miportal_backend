package ec.gpf.adm.miportal_backend.modules.servicios.application.dto;

import java.math.BigDecimal;
import java.util.Date;

public class SolicitudesColaboradorDto {
    private Long       codigo;
    private Long       codigoPlantilla;
    private Long       codigoEmpresa;
    private Long       codigoProceso;
    private String     identificacion;
    private String     descripcionProceso;
    private String     descripcionEmpresa;
    private Long       codigoEstadoCelular;
    private String     descripcionEstadoCelular;
    private String     descripcionPlantilla;
    private Long       codigoEmpleado;
    private Date       fechaSolicitud;
    private Date       fechaAtencion;
    private Long       codigoLugarEntrega;
    private String     descripcionLugarEntrega;
    private Date       fechaEntrega;
    private Date       fechaAnulacion;
    private BigDecimal total;
    private BigDecimal cuotaSolicitada;
    private BigDecimal valorCuota;
    private BigDecimal tasaInteres;
    private BigDecimal valorEncaje;
    private Long       codigoEstadoSolicitud;
    private String     estadoSolicitud;
    private String     nuevoAportante;
    private String     comentario;
    private String     notificacion;
    private String     nombreUsuario;
    private String     descripcionMotivoPrestamo;
    private String     terminosCondiciones;
    private String     fechaInicialPlantilla;
    private String     fechaFinalPlantilla;
    private Long       codigoEstadoPlantilla;
    private String     descripcionCentroCostos;
    public Long getCodigo() { return codigo; }
    public void setCodigo(Long v) { this.codigo = v; }
    public Long getCodigoPlantilla() { return codigoPlantilla; }
    public void setCodigoPlantilla(Long v) { this.codigoPlantilla = v; }
    public Long getCodigoEmpresa() { return codigoEmpresa; }
    public void setCodigoEmpresa(Long v) { this.codigoEmpresa = v; }
    public Long getCodigoProceso() { return codigoProceso; }
    public void setCodigoProceso(Long v) { this.codigoProceso = v; }
    public String getIdentificacion() { return identificacion; }
    public void setIdentificacion(String v) { this.identificacion = v; }
    public String getDescripcionProceso() { return descripcionProceso; }
    public void setDescripcionProceso(String v) { this.descripcionProceso = v; }
    public String getDescripcionEmpresa() { return descripcionEmpresa; }
    public void setDescripcionEmpresa(String v) { this.descripcionEmpresa = v; }
    public Long getCodigoEstadoCelular() { return codigoEstadoCelular; }
    public void setCodigoEstadoCelular(Long v) { this.codigoEstadoCelular = v; }
    public String getDescripcionEstadoCelular() { return descripcionEstadoCelular; }
    public void setDescripcionEstadoCelular(String v) { this.descripcionEstadoCelular = v; }
    public String getDescripcionPlantilla() { return descripcionPlantilla; }
    public void setDescripcionPlantilla(String v) { this.descripcionPlantilla = v; }
    public Long getCodigoEmpleado() { return codigoEmpleado; }
    public void setCodigoEmpleado(Long v) { this.codigoEmpleado = v; }
    public Date getFechaSolicitud() { return fechaSolicitud; }
    public void setFechaSolicitud(Date v) { this.fechaSolicitud = v; }
    public Date getFechaAtencion() { return fechaAtencion; }
    public void setFechaAtencion(Date v) { this.fechaAtencion = v; }
    public Long getCodigoLugarEntrega() { return codigoLugarEntrega; }
    public void setCodigoLugarEntrega(Long v) { this.codigoLugarEntrega = v; }
    public String getDescripcionLugarEntrega() { return descripcionLugarEntrega; }
    public void setDescripcionLugarEntrega(String v) { this.descripcionLugarEntrega = v; }
    public Date getFechaEntrega() { return fechaEntrega; }
    public void setFechaEntrega(Date v) { this.fechaEntrega = v; }
    public Date getFechaAnulacion() { return fechaAnulacion; }
    public void setFechaAnulacion(Date v) { this.fechaAnulacion = v; }
    public BigDecimal getTotal() { return total; }
    public void setTotal(BigDecimal v) { this.total = v; }
    public BigDecimal getCuotaSolicitada() { return cuotaSolicitada; }
    public void setCuotaSolicitada(BigDecimal v) { this.cuotaSolicitada = v; }
    public BigDecimal getValorCuota() { return valorCuota; }
    public void setValorCuota(BigDecimal v) { this.valorCuota = v; }
    public BigDecimal getTasaInteres() { return tasaInteres; }
    public void setTasaInteres(BigDecimal v) { this.tasaInteres = v; }
    public BigDecimal getValorEncaje() { return valorEncaje; }
    public void setValorEncaje(BigDecimal v) { this.valorEncaje = v; }
    public Long getCodigoEstadoSolicitud() { return codigoEstadoSolicitud; }
    public void setCodigoEstadoSolicitud(Long v) { this.codigoEstadoSolicitud = v; }
    public String getEstadoSolicitud() { return estadoSolicitud; }
    public void setEstadoSolicitud(String v) { this.estadoSolicitud = v; }
    public String getNuevoAportante() { return nuevoAportante; }
    public void setNuevoAportante(String v) { this.nuevoAportante = v; }
    public String getComentario() { return comentario; }
    public void setComentario(String v) { this.comentario = v; }
    public String getNotificacion() { return notificacion; }
    public void setNotificacion(String v) { this.notificacion = v; }
    public String getNombreUsuario() { return nombreUsuario; }
    public void setNombreUsuario(String v) { this.nombreUsuario = v; }
    public String getDescripcionMotivoPrestamo() { return descripcionMotivoPrestamo; }
    public void setDescripcionMotivoPrestamo(String v) { this.descripcionMotivoPrestamo = v; }
    public String getTerminosCondiciones() { return terminosCondiciones; }
    public void setTerminosCondiciones(String v) { this.terminosCondiciones = v; }
    public String getFechaInicialPlantilla() { return fechaInicialPlantilla; }
    public void setFechaInicialPlantilla(String v) { this.fechaInicialPlantilla = v; }
    public String getFechaFinalPlantilla() { return fechaFinalPlantilla; }
    public void setFechaFinalPlantilla(String v) { this.fechaFinalPlantilla = v; }
    public Long getCodigoEstadoPlantilla() { return codigoEstadoPlantilla; }
    public void setCodigoEstadoPlantilla(Long v) { this.codigoEstadoPlantilla = v; }
    public String getDescripcionCentroCostos() { return descripcionCentroCostos; }
    public void setDescripcionCentroCostos(String v) { this.descripcionCentroCostos = v; }
}
