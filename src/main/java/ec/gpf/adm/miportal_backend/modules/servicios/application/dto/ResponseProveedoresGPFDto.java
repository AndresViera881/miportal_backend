package ec.gpf.adm.miportal_backend.modules.servicios.application.dto;

public class ResponseProveedoresGPFDto {
    private String codigoProveedor;
    private String nombres;
    private String razonSocial;
    private String usuarioBancoDepositoCelular;
    private String bancoDepositoCelulares;
    private String clienteDepositoCelular;
    public String getCodigoProveedor() { return codigoProveedor; }
    public void setCodigoProveedor(String v) { this.codigoProveedor = v; }
    public String getNombres() { return nombres; }
    public void setNombres(String v) { this.nombres = v; }
    public String getRazonSocial() { return razonSocial; }
    public void setRazonSocial(String v) { this.razonSocial = v; }
    public String getUsuarioBancoDepositoCelular() { return usuarioBancoDepositoCelular; }
    public void setUsuarioBancoDepositoCelular(String v) { this.usuarioBancoDepositoCelular = v; }
    public String getBancoDepositoCelulares() { return bancoDepositoCelulares; }
    public void setBancoDepositoCelulares(String v) { this.bancoDepositoCelulares = v; }
    public String getClienteDepositoCelular() { return clienteDepositoCelular; }
    public void setClienteDepositoCelular(String v) { this.clienteDepositoCelular = v; }
}
