package ec.gpf.adm.miportal_backend.modules.seguridad.infrastructure.rest.dto.request;

/**
 * DTO de entrada para guardar la fotografía del colaborador.
 *
 * Reemplaza el uso directo de AbImagen (dominio del módulo ab) como @RequestBody.
 * Un controller del módulo seguridad no debe acoplar su contrato HTTP
 * al modelo de dominio de otro módulo.
 *
 * La decodificación base64 → byte[] ocurre en el UsuarioDtoMapper.
 */
public class FotografiaRequest {
    /** Código numérico de la persona (FK → AB_PERSONAS.CODIGO). Parte del PK compuesto. */
    private long codigoPersona;

    /** Código de la imagen. Parte del PK compuesto. */
    private long codigo;

    /**
     * Imagen en Base64 (data URI o Base64 puro).
     * Formato: "data:image/jpeg;base64,/9j/4AAQ..." o "/9j/4AAQ..."
     */
    private String base64;

    /** Tipo de imagen según catálogo. */
    private Long tipoImagen;

    /** Usuario que sube la imagen. */
    private String usuarioCreacion;

    public FotografiaRequest() {}

    public long getCodigoPersona() { return codigoPersona; }
    public void setCodigoPersona(long codigoPersona) { this.codigoPersona = codigoPersona; }

    public long getCodigo() { return codigo; }
    public void setCodigo(long codigo) { this.codigo = codigo; }

    public String getBase64() { return base64; }
    public void setBase64(String base64) { this.base64 = base64; }

    public Long getTipoImagen() { return tipoImagen; }
    public void setTipoImagen(Long tipoImagen) { this.tipoImagen = tipoImagen; }

    public String getUsuarioCreacion() { return usuarioCreacion; }
    public void setUsuarioCreacion(String usuarioCreacion) { this.usuarioCreacion = usuarioCreacion; }
}
