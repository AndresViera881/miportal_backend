package ec.gpf.adm.miportal_backend.modules.seguridad.domain.model;

/**
 * Domain model: User's answer to a security question (WF_RESPUESTAS_RESET_CLAVE).
 * PK compuesta: (nombreUsuario, codigo).
 */

public class RespuestaResetClave {

    private String nombreUsuario;  // parte del PK compuesto
    private Long   codigo;         // parte del PK compuesto
    private long   codigoPregunta;
    private String valorTexto;

    public RespuestaResetClave() {}

    public String getNombreUsuario() { return nombreUsuario; }
    public void setNombreUsuario(String v) { this.nombreUsuario = v; }

    public Long getCodigo() { return codigo; }
    public void setCodigo(Long v) { this.codigo = v; }

    public long getCodigoPregunta() { return codigoPregunta; }
    public void setCodigoPregunta(long v) { this.codigoPregunta = v; }

    public String getValorTexto() { return valorTexto; }
    public void setValorTexto(String v) { this.valorTexto = v; }
}
