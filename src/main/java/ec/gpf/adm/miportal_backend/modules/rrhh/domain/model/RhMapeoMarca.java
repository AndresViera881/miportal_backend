package ec.gpf.adm.miportal_backend.modules.rrhh.domain.model;

/**
 * Domain model: RH_MAPEO_MARCA.
 * PK: codigo (String).
 * CORRECCIÓN: el original declara JpaRepository<..., Long>
 * pero la PK es String — se corrige en infraestructura.
 */

public class RhMapeoMarca {

    private String codigo;
    private String descripcion;

    public RhMapeoMarca() {}

    public String getCodigo() { return codigo; }
    public void setCodigo(String v) { this.codigo = v; }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String v) { this.descripcion = v; }
}
