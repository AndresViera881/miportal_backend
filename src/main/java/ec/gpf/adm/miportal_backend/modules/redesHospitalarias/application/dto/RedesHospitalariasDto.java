package ec.gpf.adm.miportal_backend.modules.redesHospitalarias.application.dto;

import java.util.Date;

/**
 * DTO: resultado enriquecido de búsqueda por filtros.
 * Reemplaza RedesHospitalariasResponse usada por:
 *  - buscarFiltrosBusqueda() en los 4 repositories
 *  - reporteRedesHospitalarias()
 *  - catalogoNombresRedesHospitalarias()
 *
 * El JOIN en WfRedesHospitalariasRepository agrega los nombres
 * de proveedor, clasificación, tipo y provincia.
 * Los repos de catálogos (Clasificacion, Proveedor, TipoCentro)
 * solo pueblan los campos propios de cada entidad.
 */

public class RedesHospitalariasDto {
    private Long   codigo;
    private Long   codigoProveedor;
    private Long   codigoClasificacion;
    private Long   codigoTipo;
    private Long   codigoProvincia;
    private String nombreProveedor;
    private String nombreClasificacion;
    private String nombreTipo;
    private String nombreProvincia;
    private String ciudad;
    private String nombre;
    private String direccion;
    private String telefono;
    private String activo;
    private String comentario;
    private String usuarioActualizacion;
    private Date   fechaActualizacion;

    public RedesHospitalariasDto() {}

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

    public String getNombreProveedor() { return nombreProveedor; }
    public void setNombreProveedor(String v) { this.nombreProveedor = v; }

    public String getNombreClasificacion() { return nombreClasificacion; }
    public void setNombreClasificacion(String v) { this.nombreClasificacion = v; }

    public String getNombreTipo() { return nombreTipo; }
    public void setNombreTipo(String v) { this.nombreTipo = v; }

    public String getNombreProvincia() { return nombreProvincia; }
    public void setNombreProvincia(String v) { this.nombreProvincia = v; }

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

    public String getComentario() { return comentario; }
    public void setComentario(String v) { this.comentario = v; }

    public String getUsuarioActualizacion() { return usuarioActualizacion; }
    public void setUsuarioActualizacion(String v) { this.usuarioActualizacion = v; }

    public Date getFechaActualizacion() { return fechaActualizacion; }
    public void setFechaActualizacion(Date v) { this.fechaActualizacion = v; }
}
