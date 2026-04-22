package ec.gpf.adm.miportal_backend.modules.seguridad.infrastructure.adapters.persistence.adapter.jpa.proyection;

/**
 * Spring Data projection compartida por varios módulos.
 * Para ParametroPortal solo se usan: codigo, codigoProceso,
 * nombreParametro, descripcion, valor, tipo, texto.
 * El resto de campos retorna null en esa query.
 */

public interface CatalogoResponse {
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
