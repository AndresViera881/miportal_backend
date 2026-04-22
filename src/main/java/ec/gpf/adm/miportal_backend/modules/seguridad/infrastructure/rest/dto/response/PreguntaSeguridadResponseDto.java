package ec.gpf.adm.miportal_backend.modules.seguridad.infrastructure.rest.dto.response;

/**
 * DTO de salida para preguntas de seguridad del usuario.
 * Reemplaza la exposición directa de PreguntaSeguridadDto (DTO de aplicación).
 *
 * NOTA: el campo valorTexto se OMITE intencionalmente en la respuesta
 * del endpoint listarPreguntasUsuario — no se debe exponer la respuesta
 * del usuario al frontend. Solo se incluye en validarRespuestas (interno).
 */
public class PreguntaSeguridadResponseDto {
    private Long   codigo;
    private Long   codigoPregunta;
    private String textoPregunta;
    private String tipoDato;

    public PreguntaSeguridadResponseDto() {}

    public Long getCodigo() { return codigo; }
    public void setCodigo(Long v) { this.codigo = v; }

    public Long getCodigoPregunta() { return codigoPregunta; }
    public void setCodigoPregunta(Long v) { this.codigoPregunta = v; }

    public String getTextoPregunta() { return textoPregunta; }
    public void setTextoPregunta(String v) { this.textoPregunta = v; }

    public String getTipoDato() { return tipoDato; }
    public void setTipoDato(String v) { this.tipoDato = v; }
}
