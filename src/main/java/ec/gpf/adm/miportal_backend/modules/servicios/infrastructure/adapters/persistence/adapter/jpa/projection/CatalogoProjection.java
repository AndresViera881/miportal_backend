package ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.adapter.jpa.projection;

/** Spring Data projection para consultas tipo catálogo (CatalogoResponse original). */
public interface CatalogoProjection {
    public Long getCodigo();
    public Long getCodigoProceso();
    public Long getCodigoSucursal();
    public String getNombreSucursal();
    public String getDescripcion();
    public Double getPrecio();
    public String getGenero();
    public String getNoDisponible();
    public Long getCodigoProveedor();
    public String getTipo();
    public String getActivo();
    public String getRazonSocial();
    public Long getValor();
    public String getNombreParametro();
    public String getNombre();
    public String getDireccion();
    public String getTelefono();
    public String getComentario();
    public String getTexto();
}
