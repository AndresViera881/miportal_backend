package ec.gpf.adm.miportal_backend.modules.redesHospitalarias.infrastructure.adapters.rest.dto.request;

/**
 * DTO de entrada para guardar/actualizar registros de catálogos simples:
 * ClasificacionRedes, ProveedorSalud y TipoCentroSalud.
 *
 * ProveedorSalud tiene campos adicionales (direccion, telefono) que se
 * incluyen aquí. Para los otros catálogos esos campos llegan null y son ignorados.
 */
public class CatalogoRequest {
    private String nombre;
    private String comentario;
    private String activo;
    private String usuarioActualizacion;

    // Solo para ProveedorSalud — null en ClasificacionRedes y TipoCentroSalud
    private String direccion;
    private String telefono;

    public CatalogoRequest() {}

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getComentario() { return comentario; }
    public void setComentario(String comentario) { this.comentario = comentario; }

    public String getActivo() { return activo; }
    public void setActivo(String activo) { this.activo = activo; }

    public String getUsuarioActualizacion() { return usuarioActualizacion; }
    public void setUsuarioActualizacion(String usuarioActualizacion) { this.usuarioActualizacion = usuarioActualizacion; }

    public String getDireccion() { return direccion; }
    public void setDireccion(String direccion) { this.direccion = direccion; }

    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }
}
