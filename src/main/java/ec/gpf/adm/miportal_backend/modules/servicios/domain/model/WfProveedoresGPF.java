package ec.gpf.adm.miportal_backend.modules.servicios.domain.model;

/**
 * Domain model: WF_PROVEEDORES_GPFSERV. PK: codigoPersona (long).
 * La relación con AbPersonaEntity se mantiene en infraestructura.
 */
public class WfProveedoresGPF {
    private long   codigoPersona;
    private String usuarioBancoDepositoCelular;
    private String bancoDepositoCelulares;
    private String clienteDepositoCelular;
    private String urlTelefonos;
    private String urlLogo;
    private String urlPlantillaArchivo;
    private Long   tiempoRenovacion;
    private Long   salarioInternetMovil;
    private String tipoItemPlanLaptopExtra;
    private String salarioLaptop;
    private Long   tiempoRenovacionPlanLaptop;

    public WfProveedoresGPF() {}
    public long getCodigoPersona() { return codigoPersona; }
    public void setCodigoPersona(long v) { this.codigoPersona = v; }
    public String getUsuarioBancoDepositoCelular() { return usuarioBancoDepositoCelular; }
    public void setUsuarioBancoDepositoCelular(String v) { this.usuarioBancoDepositoCelular = v; }
    public String getBancoDepositoCelulares() { return bancoDepositoCelulares; }
    public void setBancoDepositoCelulares(String v) { this.bancoDepositoCelulares = v; }
    public String getClienteDepositoCelular() { return clienteDepositoCelular; }
    public void setClienteDepositoCelular(String v) { this.clienteDepositoCelular = v; }
    public String getUrlTelefonos() { return urlTelefonos; }
    public void setUrlTelefonos(String v) { this.urlTelefonos = v; }
    public String getUrlLogo() { return urlLogo; }
    public void setUrlLogo(String v) { this.urlLogo = v; }
    public String getUrlPlantillaArchivo() { return urlPlantillaArchivo; }
    public void setUrlPlantillaArchivo(String v) { this.urlPlantillaArchivo = v; }
    public Long getTiempoRenovacion() { return tiempoRenovacion; }
    public void setTiempoRenovacion(Long v) { this.tiempoRenovacion = v; }
    public Long getSalarioInternetMovil() { return salarioInternetMovil; }
    public void setSalarioInternetMovil(Long v) { this.salarioInternetMovil = v; }
    public String getTipoItemPlanLaptopExtra() { return tipoItemPlanLaptopExtra; }
    public void setTipoItemPlanLaptopExtra(String v) { this.tipoItemPlanLaptopExtra = v; }
    public String getSalarioLaptop() { return salarioLaptop; }
    public void setSalarioLaptop(String v) { this.salarioLaptop = v; }
    public Long getTiempoRenovacionPlanLaptop() { return tiempoRenovacionPlanLaptop; }
    public void setTiempoRenovacionPlanLaptop(Long v) { this.tiempoRenovacionPlanLaptop = v; }
}
