package ec.gpf.adm.miportal_backend.modules.redesHospitalarias.infrastructure.adapters.rest.dto.response;

import java.util.Date;

/**
 * DTO de salida para catálogos simples (ClasificacionRedes, TipoCentroSalud)
 * y para ProveedorSalud completo.
 * Incluye todos los campos comunes más los extras de ProveedorSalud.
 */
public class CatalogoResponseDto {
    private Long   codigo;
    private String nombre;
    private String comentario;
    private String activo;
    private String usuarioActualizacion;
    private Date fechaActualizacion;

    // Solo poblados para ProveedorSalud — null para los demás
    private String direccion;
    private String telefono;

    public CatalogoResponseDto() {}

    public Long getCodigo() { return codigo; }
    public void setCodigo(Long v) { this.codigo = v; }

    public String getNombre() { return nombre; }
    public void setNombre(String v) { this.nombre = v; }

    public String getComentario() { return comentario; }
    public void setComentario(String v) { this.comentario = v; }

    public String getActivo() { return activo; }
    public void setActivo(String v) { this.activo = v; }

    public String getUsuarioActualizacion() { return usuarioActualizacion; }
    public void setUsuarioActualizacion(String v) { this.usuarioActualizacion = v; }

    public Date getFechaActualizacion() { return fechaActualizacion; }
    public void setFechaActualizacion(Date v) { this.fechaActualizacion = v; }

    public String getDireccion() { return direccion; }
    public void setDireccion(String v) { this.direccion = v; }

    public String getTelefono() { return telefono; }
    public void setTelefono(String v) { this.telefono = v; }
}
