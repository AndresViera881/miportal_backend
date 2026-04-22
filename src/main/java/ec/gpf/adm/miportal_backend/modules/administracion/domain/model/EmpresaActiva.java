package ec.gpf.adm.miportal_backend.modules.administracion.domain.model;

public class EmpresaActiva {
    private Long codigoEmpresa;
    private String farmacias;
    private String empresaNomina;
    private String nombreEmpresa;
    private String tipoEmpresa;
    private String razonSocial;

    public EmpresaActiva(Long codigoEmpresa, String farmacias, String empresaNomina, String nombreEmpresa, String tipoEmpresa, String razonSocial) {
        this.codigoEmpresa = codigoEmpresa;
        this.farmacias = farmacias;
        this.empresaNomina = empresaNomina;
        this.nombreEmpresa = nombreEmpresa;
        this.tipoEmpresa = tipoEmpresa;
        this.razonSocial = razonSocial;
    }

    public Long getCodigoEmpresa() {
        return codigoEmpresa;
    }

    public void setCodigoEmpresa(Long codigoEmpresa) {
        this.codigoEmpresa = codigoEmpresa;
    }

    public String getFarmacias() {
        return farmacias;
    }

    public void setFarmacias(String farmacias) {
        this.farmacias = farmacias;
    }

    public String getEmpresaNomina() {
        return empresaNomina;
    }

    public void setEmpresaNomina(String empresaNomina) {
        this.empresaNomina = empresaNomina;
    }

    public String getNombreEmpresa() {
        return nombreEmpresa;
    }

    public void setNombreEmpresa(String nombreEmpresa) {
        this.nombreEmpresa = nombreEmpresa;
    }

    public String getTipoEmpresa() {
        return tipoEmpresa;
    }

    public void setTipoEmpresa(String tipoEmpresa) {
        this.tipoEmpresa = tipoEmpresa;
    }

    public String getRazonSocial() {
        return razonSocial;
    }

    public void setRazonSocial(String razonSocial) {
        this.razonSocial = razonSocial;
    }
}
