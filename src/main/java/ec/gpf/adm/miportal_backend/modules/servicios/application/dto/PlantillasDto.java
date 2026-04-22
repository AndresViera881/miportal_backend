package ec.gpf.adm.miportal_backend.modules.servicios.application.dto;

import java.util.Date;

public class PlantillasDto {
    private Long   codigo;
    private String codigoMarca;
    private String descripcion;
    private Date   fechaInicial;
    private Date   fechaFinal;
    private Long   codigoRegional;
    private Date   fechaEntrega;
    private Long   porcentajeEmpresa;
    private Long   porcentajeColaborador;
    private String genero;
    private String pagoCuotas;
    private String entrega;
    private String porcentajeTiempo;
    private String codigoEmpresa;
    private Long   codigoSucursal;
    private String nombreSucursal;
    private String descripcionEmpresa;
    private Long   codigoEstadoPlantilla;
    private String descripcionEstado;
    private String plantillaExtraordinaria;
    private String nombreUsuario;
    private String descripcionMarca;
    public Long getCodigo() { return codigo; }
    public void setCodigo(Long v) { this.codigo = v; }
    public String getCodigoMarca() { return codigoMarca; }
    public void setCodigoMarca(String v) { this.codigoMarca = v; }
    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String v) { this.descripcion = v; }
    public Date getFechaInicial() { return fechaInicial; }
    public void setFechaInicial(Date v) { this.fechaInicial = v; }
    public Date getFechaFinal() { return fechaFinal; }
    public void setFechaFinal(Date v) { this.fechaFinal = v; }
    public Long getCodigoRegional() { return codigoRegional; }
    public void setCodigoRegional(Long v) { this.codigoRegional = v; }
    public Date getFechaEntrega() { return fechaEntrega; }
    public void setFechaEntrega(Date v) { this.fechaEntrega = v; }
    public Long getPorcentajeEmpresa() { return porcentajeEmpresa; }
    public void setPorcentajeEmpresa(Long v) { this.porcentajeEmpresa = v; }
    public Long getPorcentajeColaborador() { return porcentajeColaborador; }
    public void setPorcentajeColaborador(Long v) { this.porcentajeColaborador = v; }
    public String getGenero() { return genero; }
    public void setGenero(String v) { this.genero = v; }
    public String getPagoCuotas() { return pagoCuotas; }
    public void setPagoCuotas(String v) { this.pagoCuotas = v; }
    public String getEntrega() { return entrega; }
    public void setEntrega(String v) { this.entrega = v; }
    public String getPorcentajeTiempo() { return porcentajeTiempo; }
    public void setPorcentajeTiempo(String v) { this.porcentajeTiempo = v; }
    public String getCodigoEmpresa() { return codigoEmpresa; }
    public void setCodigoEmpresa(String v) { this.codigoEmpresa = v; }
    public Long getCodigoSucursal() { return codigoSucursal; }
    public void setCodigoSucursal(Long v) { this.codigoSucursal = v; }
    public String getNombreSucursal() { return nombreSucursal; }
    public void setNombreSucursal(String v) { this.nombreSucursal = v; }
    public String getDescripcionEmpresa() { return descripcionEmpresa; }
    public void setDescripcionEmpresa(String v) { this.descripcionEmpresa = v; }
    public Long getCodigoEstadoPlantilla() { return codigoEstadoPlantilla; }
    public void setCodigoEstadoPlantilla(Long v) { this.codigoEstadoPlantilla = v; }
    public String getDescripcionEstado() { return descripcionEstado; }
    public void setDescripcionEstado(String v) { this.descripcionEstado = v; }
    public String getPlantillaExtraordinaria() { return plantillaExtraordinaria; }
    public void setPlantillaExtraordinaria(String v) { this.plantillaExtraordinaria = v; }
    public String getNombreUsuario() { return nombreUsuario; }
    public void setNombreUsuario(String v) { this.nombreUsuario = v; }
    public String getDescripcionMarca() { return descripcionMarca; }
    public void setDescripcionMarca(String v) { this.descripcionMarca = v; }
}
