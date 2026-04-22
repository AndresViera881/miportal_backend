package ec.gpf.adm.miportal_backend.modules.seguridad.application.dto;


import java.util.Date;

/**
 * DTO: perfil enriquecido devuelto por GET /api/colaborador/dataUsuarioByUserName.
 * Agrega cantidadMaximaCelulares, que el controller calcula cruzando
 * netoRecibir contra WF_LINEAS_CELULARES.
 * Refleja el UsuariosResponse original del paquete request.
 */

public class UsuarioDetalleConCelularesDto {

    private Long   codigo;
    private String identificacion;
    private String nombres;
    private String sexo;
    private String estadoCivil;
    private String nombreUsuario;
    private Long   codigoCentroCosto;
    private String descripcionCentroCosto;
    private Long   codigoEmpresa;
    private String nombreEmpresa;
    private String codigoMarca;
    private String descripcionMarca;
    private Date   fechaIngreso;
    private String descripcionCargo;
    private Date   fechaAntiguedad;
    private String nivelFemsa;
    private String supervisorRh;
    private int    cantidadMaximaCelulares;
    private Long   codigoSucursal;
    private String nombreSucursal;
    private String nombreCiudad;
    private String razonSocial;
    private String idEmpresa;
    private Long   codigoRegionalSap;
    private String descripcionRegional;
    private Long   regional;

    public UsuarioDetalleConCelularesDto() {}

    public Long getCodigo() { return codigo; }
    public void setCodigo(Long v) { this.codigo = v; }

    public String getIdentificacion() { return identificacion; }
    public void setIdentificacion(String v) { this.identificacion = v; }

    public String getNombres() { return nombres; }
    public void setNombres(String v) { this.nombres = v; }

    public String getSexo() { return sexo; }
    public void setSexo(String v) { this.sexo = v; }

    public String getEstadoCivil() { return estadoCivil; }
    public void setEstadoCivil(String v) { this.estadoCivil = v; }

    public String getNombreUsuario() { return nombreUsuario; }
    public void setNombreUsuario(String v) { this.nombreUsuario = v; }

    public Long getCodigoCentroCosto() { return codigoCentroCosto; }
    public void setCodigoCentroCosto(Long v) { this.codigoCentroCosto = v; }

    public String getDescripcionCentroCosto() { return descripcionCentroCosto; }
    public void setDescripcionCentroCosto(String v) { this.descripcionCentroCosto = v; }

    public Long getCodigoEmpresa() { return codigoEmpresa; }
    public void setCodigoEmpresa(Long v) { this.codigoEmpresa = v; }

    public String getNombreEmpresa() { return nombreEmpresa; }
    public void setNombreEmpresa(String v) { this.nombreEmpresa = v; }

    public String getCodigoMarca() { return codigoMarca; }
    public void setCodigoMarca(String v) { this.codigoMarca = v; }

    public String getDescripcionMarca() { return descripcionMarca; }
    public void setDescripcionMarca(String v) { this.descripcionMarca = v; }

    public Date getFechaIngreso() { return fechaIngreso; }
    public void setFechaIngreso(Date v) { this.fechaIngreso = v; }

    public String getDescripcionCargo() { return descripcionCargo; }
    public void setDescripcionCargo(String v) { this.descripcionCargo = v; }

    public Date getFechaAntiguedad() { return fechaAntiguedad; }
    public void setFechaAntiguedad(Date v) { this.fechaAntiguedad = v; }

    public String getNivelFemsa() { return nivelFemsa; }
    public void setNivelFemsa(String v) { this.nivelFemsa = v; }

    public String getSupervisorRh() { return supervisorRh; }
    public void setSupervisorRh(String v) { this.supervisorRh = v; }

    public int getCantidadMaximaCelulares() { return cantidadMaximaCelulares; }
    public void setCantidadMaximaCelulares(int v) { this.cantidadMaximaCelulares = v; }

    public Long getCodigoSucursal() { return codigoSucursal; }
    public void setCodigoSucursal(Long v) { this.codigoSucursal = v; }

    public String getNombreSucursal() { return nombreSucursal; }
    public void setNombreSucursal(String v) { this.nombreSucursal = v; }

    public String getNombreCiudad() { return nombreCiudad; }
    public void setNombreCiudad(String v) { this.nombreCiudad = v; }

    public String getRazonSocial() { return razonSocial; }
    public void setRazonSocial(String v) { this.razonSocial = v; }

    public String getIdEmpresa() { return idEmpresa; }
    public void setIdEmpresa(String v) { this.idEmpresa = v; }

    public Long getCodigoRegionalSap() { return codigoRegionalSap; }
    public void setCodigoRegionalSap(Long v) { this.codigoRegionalSap = v; }

    public String getDescripcionRegional() { return descripcionRegional; }
    public void setDescripcionRegional(String v) { this.descripcionRegional = v; }

    public Long getRegional() { return regional; }
    public void setRegional(Long v) { this.regional = v; }
}
