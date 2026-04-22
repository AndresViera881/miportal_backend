package ec.gpf.adm.miportal_backend.modules.administracion.domain.model;

import java.io.Serializable;
import java.util.List;

public class AdEmpresa implements Serializable {

    private static final long serialVersionUID = 1L;
    private long codigo;
    private String campo3;
    private String campo4;
    private String tipoEmpresa;
    private List<AdSucursal> sucursales;

    public AdEmpresa(){}

    public AdEmpresa(long codigo, String campo3, String campo4, String tipoEmpresa, List<AdSucursal> sucursales) {
        this.codigo = codigo;
        this.campo3 = campo3;
        this.campo4 = campo4;
        this.tipoEmpresa = tipoEmpresa;
        this.sucursales = sucursales;
    }

    public long getCodigo() {
        return codigo;
    }

    public void setCodigo(long codigo) {
        this.codigo = codigo;
    }

    public String getCampo3() {
        return campo3;
    }

    public void setCampo3(String campo3) {
        this.campo3 = campo3;
    }

    public String getCampo4() {
        return campo4;
    }

    public void setCampo4(String campo4) {
        this.campo4 = campo4;
    }

    public String getTipoEmpresa() {
        return tipoEmpresa;
    }

    public void setTipoEmpresa(String tipoEmpresa) {
        this.tipoEmpresa = tipoEmpresa;
    }

    public List<AdSucursal> getSucursales() {
        return sucursales;
    }

    public void setSucursales(List<AdSucursal> sucursales) {
        this.sucursales = sucursales;
    }
}
