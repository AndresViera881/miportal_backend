package ec.gpf.adm.miportal_backend.modules.seguridad.domain.model;

/**
 * Domain model: Configurable parameter per process (WF_PARAMETROS_NUESTRO_PORTAL).
 * PK generado por Oracle sequence WF_PNP_SEQ.
 */

public class ParametroPortal {

    private long   codigo;
    private long   codigoProceso;
    private String nombre;
    private String descripcion;
    private int    valor;
    private String tipo;
    private String texto;

    public ParametroPortal() {}

    public long getCodigo() { return codigo; }
    public void setCodigo(long v) { this.codigo = v; }

    public long getCodigoProceso() { return codigoProceso; }
    public void setCodigoProceso(long v) { this.codigoProceso = v; }

    public String getNombre() { return nombre; }
    public void setNombre(String v) { this.nombre = v; }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String v) { this.descripcion = v; }

    public int getValor() { return valor; }
    public void setValor(int v) { this.valor = v; }

    public String getTipo() { return tipo; }
    public void setTipo(String v) { this.tipo = v; }

    public String getTexto() { return texto; }
    public void setTexto(String v) { this.texto = v; }
}

