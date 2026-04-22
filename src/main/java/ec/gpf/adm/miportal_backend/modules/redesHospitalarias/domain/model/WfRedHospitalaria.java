package ec.gpf.adm.miportal_backend.modules.redesHospitalarias.domain.model;

import java.util.Date;

/**
 * Domain model: red hospitalaria (WF_REDES_HOSPITALARIAS).
 * PK generada por Oracle sequence WF_RH_SEQ.
 * Referencia a WF_PROVEEDORES_SALUD, WF_CLASIFICACION_REDES,
 * WF_TIPOS_CENTROS_SALUD y AD_PROVINCIAS mediante FKs simples (Long/String).
 */

public class WfRedHospitalaria {
    private Long   codigo;
    private Long   codigoProveedor;
    private Long   codigoClasificacion;
    private Long   codigoTipo;
    private Long   codigoProvincia;
    private String ciudad;
    private String nombre;
    private String direccion;
    private String telefono;
    private String activo;
    private String usuarioActualizacion;
    private Date fechaActualizacion;

    public WfRedHospitalaria() {}

    public Long getCodigo() { return codigo; }
    public void setCodigo(Long v) { this.codigo = v; }

    public Long getCodigoProveedor() { return codigoProveedor; }
    public void setCodigoProveedor(Long v) { this.codigoProveedor = v; }

    public Long getCodigoClasificacion() { return codigoClasificacion; }
    public void setCodigoClasificacion(Long v) { this.codigoClasificacion = v; }

    public Long getCodigoTipo() { return codigoTipo; }
    public void setCodigoTipo(Long v) { this.codigoTipo = v; }

    public Long getCodigoProvincia() { return codigoProvincia; }
    public void setCodigoProvincia(Long v) { this.codigoProvincia = v; }

    public String getCiudad() { return ciudad; }
    public void setCiudad(String v) { this.ciudad = v; }

    public String getNombre() { return nombre; }
    public void setNombre(String v) { this.nombre = v; }

    public String getDireccion() { return direccion; }
    public void setDireccion(String v) { this.direccion = v; }

    public String getTelefono() { return telefono; }
    public void setTelefono(String v) { this.telefono = v; }

    public String getActivo() { return activo; }
    public void setActivo(String v) { this.activo = v; }

    public String getUsuarioActualizacion() { return usuarioActualizacion; }
    public void setUsuarioActualizacion(String v) { this.usuarioActualizacion = v; }

    public Date getFechaActualizacion() { return fechaActualizacion; }
    public void setFechaActualizacion(Date v) { this.fechaActualizacion = v; }
}
