package ec.gpf.adm.miportal_backend.modules.administracionHome.application.dto.response;

import java.util.Date;

public class DivisionHomeResponseDto {
    private Long codigo;
    private String nombre;
    private String comentario;
    private boolean activo;
    private String usuarioActualizacion;
    private Date fechaActualizacion;

    public Long getCodigo() { return codigo; }
    public void setCodigo(Long codigo) { this.codigo = codigo; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getComentario() { return comentario; }
    public void setComentario(String comentario) { this.comentario = comentario; }

    public boolean isActivo() { return activo; }
    public void setActivo(boolean activo) { this.activo = activo; }

    public String getUsuarioActualizacion() { return usuarioActualizacion; }
    public void setUsuarioActualizacion(String u) { this.usuarioActualizacion = u; }

    public Date getFechaActualizacion() { return fechaActualizacion; }
    public void setFechaActualizacion(Date f) { this.fechaActualizacion = f; }
}
