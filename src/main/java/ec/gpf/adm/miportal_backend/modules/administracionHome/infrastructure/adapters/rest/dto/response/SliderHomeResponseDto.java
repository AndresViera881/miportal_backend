package ec.gpf.adm.miportal_backend.modules.administracionHome.infrastructure.adapters.rest.dto.response;

import java.util.Date;

/**
 * DTO de salida para el Slider.
 *
 * El campo base64Imagen NO existe en el dominio ni en BD —
 * se genera aquí al convertir byte[] → Base64 en el mapper.
 * Es información propia del transporte HTTP, por eso vive en infraestructura REST.
 */
public class SliderHomeResponseDto {

    private Long codigo;
    private String descripcion;
    private boolean activo;
    private String usuarioActualizacion;
    private Date fechaActualizacion;

    /**
     * Imagen en Base64 para consumo directo desde el frontend.
     * Generada por el mapper — no existe en BD ni en el dominio.
     */
    private String base64Imagen;

    public SliderHomeResponseDto() {}

    public Long getCodigo() { return codigo; }
    public void setCodigo(Long codigo) { this.codigo = codigo; }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }

    public boolean isActivo() { return activo; }
    public void setActivo(boolean activo) { this.activo = activo; }

    public String getUsuarioActualizacion() { return usuarioActualizacion; }
    public void setUsuarioActualizacion(String u) { this.usuarioActualizacion = u; }

    public Date getFechaActualizacion() { return fechaActualizacion; }
    public void setFechaActualizacion(Date f) { this.fechaActualizacion = f; }

    public String getBase64Imagen() { return base64Imagen; }
    public void setBase64Imagen(String base64Imagen) { this.base64Imagen = base64Imagen; }
}
