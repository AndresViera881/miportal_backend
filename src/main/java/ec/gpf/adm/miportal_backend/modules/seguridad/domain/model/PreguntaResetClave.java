package ec.gpf.adm.miportal_backend.modules.seguridad.domain.model;

/**
 * Domain model: Security question for password reset (WF_PREGUNTAS_RESET_CLAVE).
 * PK generado por Oracle sequence WF_PRV_SEQ.
 */

public class PreguntaResetClave {
    private Long   codigo;
    private String textoPregunta;
    private String tipoDato;
    private long   numeroPregunta;

    public PreguntaResetClave() {}

    public Long getCodigo() { return codigo; }
    public void setCodigo(Long v) { this.codigo = v; }

    public String getTextoPregunta() { return textoPregunta; }
    public void setTextoPregunta(String v) { this.textoPregunta = v; }

    public String getTipoDato() { return tipoDato; }
    public void setTipoDato(String v) { this.tipoDato = v; }

    public long getNumeroPregunta() { return numeroPregunta; }
    public void setNumeroPregunta(long v) { this.numeroPregunta = v; }
}
