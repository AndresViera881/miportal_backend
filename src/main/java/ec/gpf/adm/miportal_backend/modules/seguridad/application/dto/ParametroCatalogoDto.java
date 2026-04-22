package ec.gpf.adm.miportal_backend.modules.seguridad.application.dto;

/**
 * DTO: resultado paginado de búsqueda de parámetros.
 * Mapea la projection CatalogoResponse usada por
 * WfParametrosNuestroPortalRepository.buscarFiltrosBusqueda().
 * Solo se pueblan los campos relevantes para ParametroPortal.
 */

public class ParametroCatalogoDto {

    private Long   codigo;
    private Long   codigoProceso;
    private String nombreParametro;
    private String descripcion;
    private Long   valor;
    private String tipo;
    private String texto;

    public ParametroCatalogoDto() {}

    public Long getCodigo() { return codigo; }
    public void setCodigo(Long v) { this.codigo = v; }

    public Long getCodigoProceso() { return codigoProceso; }
    public void setCodigoProceso(Long v) { this.codigoProceso = v; }

    public String getNombreParametro() { return nombreParametro; }
    public void setNombreParametro(String v) { this.nombreParametro = v; }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String v) { this.descripcion = v; }

    public Long getValor() { return valor; }
    public void setValor(Long v) { this.valor = v; }

    public String getTipo() { return tipo; }
    public void setTipo(String v) { this.tipo = v; }

    public String getTexto() { return texto; }
    public void setTexto(String v) { this.texto = v; }
}
