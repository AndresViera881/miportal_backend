package ec.gpf.adm.miportal_backend.modules.seguridad.application.dto;

/**
 * DTO: pregunta de seguridad con su respuesta.
 * Reemplaza la projection interface PreguntasSeguridadResponse.
 * Resultado del JOIN nativo entre WF_RESPUESTAS_RESET_CLAVE
 * y WF_PREGUNTAS_RESET_CLAVE.
 */

public class PreguntaSeguridadDto {

    private Long   codigo;
    private Long   codigoPregunta;
    private String valorTexto;
    private String textoPregunta;
    private String tipoDato;

    public PreguntaSeguridadDto() {}

    public Long getCodigo() { return codigo; }
    public void setCodigo(Long v) { this.codigo = v; }

    public Long getCodigoPregunta() { return codigoPregunta; }
    public void setCodigoPregunta(Long v) { this.codigoPregunta = v; }

    public String getValorTexto() { return valorTexto; }
    public void setValorTexto(String v) { this.valorTexto = v; }

    public String getTextoPregunta() { return textoPregunta; }
    public void setTextoPregunta(String v) { this.textoPregunta = v; }

    public String getTipoDato() { return tipoDato; }
    public void setTipoDato(String v) { this.tipoDato = v; }
}
