package ec.gpf.adm.miportal_backend.modules.bpm.application.dto;

/**
 * DTO: catálogo ligero de documentos por proceso.
 * Reemplaza la projection CatalogoResponse usada por
 * buscarCatalogoDocuemntos() — devuelve solo codigo, codigoProceso y descripcion.
 */

public class DocumentoCatalogoDto {
    private Long   codigo;
    private Long   codigoProceso;
    private String descripcion;

    public DocumentoCatalogoDto() {}

    public Long getCodigo() { return codigo; }
    public void setCodigo(Long v) { this.codigo = v; }

    public Long getCodigoProceso() { return codigoProceso; }
    public void setCodigoProceso(Long v) { this.codigoProceso = v; }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String v) { this.descripcion = v; }
}
