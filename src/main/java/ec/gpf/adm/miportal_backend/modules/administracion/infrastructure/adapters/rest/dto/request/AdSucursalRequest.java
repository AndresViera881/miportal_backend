package ec.gpf.adm.miportal_backend.modules.administracion.infrastructure.adapters.rest.dto.request;

/**
 * DTO de entrada para filtrar sucursales por empresa.
 */

public class AdSucursalRequest {
    /** Código de la empresa cuyas sucursales se desean consultar. */
    private Long codigoEmpresa;

    public AdSucursalRequest() {}

    public AdSucursalRequest(Long codigoEmpresa) {
        this.codigoEmpresa = codigoEmpresa;
    }

    public Long getCodigoEmpresa() { return codigoEmpresa; }
    public void setCodigoEmpresa(Long codigoEmpresa) { this.codigoEmpresa = codigoEmpresa; }
}
