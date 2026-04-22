package ec.gpf.adm.miportal_backend.modules.administracionHome.application.dto.request;

public class DivisionHomeRequest {
    private String nombre;
    private String comentario;
    private String activo;           // "S" o "N" — viene del frontend
    private String usuarioActualizacion;

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getComentario() { return comentario; }
    public void setComentario(String comentario) { this.comentario = comentario; }

    public String getActivo() { return activo; }
    public void setActivo(String activo) { this.activo = activo; }

    public String getUsuarioActualizacion() { return usuarioActualizacion; }
    public void setUsuarioActualizacion(String u) { this.usuarioActualizacion = u; }
}
