package ec.gpf.adm.miportal_backend.modules.seguridad.application.dto;

/**
 * DTO: resumen de colaborador.
 * Reemplaza la projection interface ColaboradorResponse.
 */

public class ColaboradorDto {

    private Long   codigoPersona;
    private String nombres;
    private Long   codigoEmpresa;
    private String nombreEmpresa;
    private String estado;

    public ColaboradorDto() {}

    public Long getCodigoPersona() { return codigoPersona; }
    public void setCodigoPersona(Long v) { this.codigoPersona = v; }

    public String getNombres() { return nombres; }
    public void setNombres(String v) { this.nombres = v; }

    public Long getCodigoEmpresa() { return codigoEmpresa; }
    public void setCodigoEmpresa(Long v) { this.codigoEmpresa = v; }

    public String getNombreEmpresa() { return nombreEmpresa; }
    public void setNombreEmpresa(String v) { this.nombreEmpresa = v; }

    public String getEstado() { return estado; }
    public void setEstado(String v) { this.estado = v; }

}
