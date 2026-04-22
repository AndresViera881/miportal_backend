package ec.gpf.adm.miportal_backend.modules.servicios.domain.model;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

/**
 * Domain model: WF_PLANTILLAS. PK: codigo (long, sequence WF_PNA_SEQ).
 * cuota, listaBeneficiarios y detallePlantillas son @Transient.
 * Las relaciones con WfProcesos, WfEstadosPlantilla, AdEmpresas
 * se mantienen en infraestructura como FKs simples.
 */
public class WfPlantillas implements Serializable {
    private long       codigo;
    private Long       codigoPadre;
    private long       codigoProceso;
    private Long       codigoEmpresa;
    private Long       codigoSucursal;
    private long       codigoEstadoPlantilla;
    private String     codigoMarca;
    private String     descripcion;
    private String     entrega;
    private Date       fechaEntrega;
    private Date fechaFinal;
    private Date       fechaInicial;
    private Date       fechaAnulacion;
    private String     nombreUsuario;
    private String     pagoCuotas;
    private BigDecimal porcentajeColaborador;
    private BigDecimal porcentajeEmpresa;
    private String     porcentajeTiempo;
    private String     plantillaExtraordinaria;
    private String     genero;
    private Long       codigoRegional;
    private String     cuota;                  // @Transient
    private List<WfPlantillasDetalle> detallePlantillas; // @Transient

    public WfPlantillas() {}
    public long getCodigo() { return codigo; }
    public void setCodigo(long v) { this.codigo = v; }
    public Long getCodigoPadre() { return codigoPadre; }
    public void setCodigoPadre(Long v) { this.codigoPadre = v; }
    public long getCodigoProceso() { return codigoProceso; }
    public void setCodigoProceso(long v) { this.codigoProceso = v; }
    public Long getCodigoEmpresa() { return codigoEmpresa; }
    public void setCodigoEmpresa(Long v) { this.codigoEmpresa = v; }
    public Long getCodigoSucursal() { return codigoSucursal; }
    public void setCodigoSucursal(Long v) { this.codigoSucursal = v; }
    public long getCodigoEstadoPlantilla() { return codigoEstadoPlantilla; }
    public void setCodigoEstadoPlantilla(long v) { this.codigoEstadoPlantilla = v; }
    public String getCodigoMarca() { return codigoMarca; }
    public void setCodigoMarca(String v) { this.codigoMarca = v; }
    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String v) { this.descripcion = v; }
    public String getEntrega() { return entrega; }
    public void setEntrega(String v) { this.entrega = v; }
    public Date getFechaEntrega() { return fechaEntrega; }
    public void setFechaEntrega(Date v) { this.fechaEntrega = v; }
    public Date getFechaFinal() { return fechaFinal; }
    public void setFechaFinal(Date v) { this.fechaFinal = v; }
    public Date getFechaInicial() { return fechaInicial; }
    public void setFechaInicial(Date v) { this.fechaInicial = v; }
    public Date getFechaAnulacion() { return fechaAnulacion; }
    public void setFechaAnulacion(Date v) { this.fechaAnulacion = v; }
    public String getNombreUsuario() { return nombreUsuario; }
    public void setNombreUsuario(String v) { this.nombreUsuario = v; }
    public String getPagoCuotas() { return pagoCuotas; }
    public void setPagoCuotas(String v) { this.pagoCuotas = v; }
    public BigDecimal getPorcentajeColaborador() { return porcentajeColaborador; }
    public void setPorcentajeColaborador(BigDecimal v) { this.porcentajeColaborador = v; }
    public BigDecimal getPorcentajeEmpresa() { return porcentajeEmpresa; }
    public void setPorcentajeEmpresa(BigDecimal v) { this.porcentajeEmpresa = v; }
    public String getPorcentajeTiempo() { return porcentajeTiempo; }
    public void setPorcentajeTiempo(String v) { this.porcentajeTiempo = v; }
    public String getPlantillaExtraordinaria() { return plantillaExtraordinaria; }
    public void setPlantillaExtraordinaria(String v) { this.plantillaExtraordinaria = v; }
    public String getGenero() { return genero; }
    public void setGenero(String v) { this.genero = v; }
    public Long getCodigoRegional() { return codigoRegional; }
    public void setCodigoRegional(Long v) { this.codigoRegional = v; }
    public String getCuota() { return cuota; }
    public void setCuota(String v) { this.cuota = v; }
    public List<WfPlantillasDetalle> getDetallePlantillas() { return detallePlantillas; }
    public void setDetallePlantillas(List<WfPlantillasDetalle> v) { this.detallePlantillas = v; }
}
