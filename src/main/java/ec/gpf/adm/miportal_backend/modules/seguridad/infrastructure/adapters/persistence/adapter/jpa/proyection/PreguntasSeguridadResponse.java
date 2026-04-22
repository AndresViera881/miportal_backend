package ec.gpf.adm.miportal_backend.modules.seguridad.infrastructure.adapters.persistence.adapter.jpa.proyection;

/**
 * Spring Data projection — resultado del JOIN nativo entre
 * WF_RESPUESTAS_RESET_CLAVE y WF_PREGUNTAS_RESET_CLAVE.
 */

public interface PreguntasSeguridadResponse {
    public Long getCodigo();
    public Long getCodigoPregunta();
    public String getValorTexto();
    public String getTextoPregunta();
    public String getTipoDato();
}
