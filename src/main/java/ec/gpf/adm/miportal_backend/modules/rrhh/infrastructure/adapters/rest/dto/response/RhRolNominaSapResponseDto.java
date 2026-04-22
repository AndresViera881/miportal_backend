package ec.gpf.adm.miportal_backend.modules.rrhh.infrastructure.adapters.rest.dto.response;

import java.util.Date;

/**
 * DTO de salida para un registro completo de RH_ROL_NOMINA_SAP.
 * Usado en el endpoint buscarPorIdentificacion (si se expone en el futuro)
 * y como referencia del contrato de respuesta completo del dominio.
 */
public class RhRolNominaSapResponseDto {
    private String codEmp;
    private String desEmp;
    private String idSap;
    private String identificacion;
    private String apellidos;
    private String nombre;
    private Date   fecAntiguedad;
    private Date   fecAlta;
    private Date   fecBaja;
    private String nivelFemsa;
    private String supervisorRh;
    private Double totalIngresos101;
    private Double dsctoPrest2111;
    private Double totalDsctos110;
    private Double netoRecibe559;
    private Date   fecCargaNomina;

    public RhRolNominaSapResponseDto() {}

    public String getCodEmp() { return codEmp; }
    public void setCodEmp(String v) { this.codEmp = v; }

    public String getDesEmp() { return desEmp; }
    public void setDesEmp(String v) { this.desEmp = v; }

    public String getIdSap() { return idSap; }
    public void setIdSap(String v) { this.idSap = v; }

    public String getIdentificacion() { return identificacion; }
    public void setIdentificacion(String v) { this.identificacion = v; }

    public String getApellidos() { return apellidos; }
    public void setApellidos(String v) { this.apellidos = v; }

    public String getNombre() { return nombre; }
    public void setNombre(String v) { this.nombre = v; }

    public Date getFecAntiguedad() { return fecAntiguedad; }
    public void setFecAntiguedad(Date v) { this.fecAntiguedad = v; }

    public Date getFecAlta() { return fecAlta; }
    public void setFecAlta(Date v) { this.fecAlta = v; }

    public Date getFecBaja() { return fecBaja; }
    public void setFecBaja(Date v) { this.fecBaja = v; }

    public String getNivelFemsa() { return nivelFemsa; }
    public void setNivelFemsa(String v) { this.nivelFemsa = v; }

    public String getSupervisorRh() { return supervisorRh; }
    public void setSupervisorRh(String v) { this.supervisorRh = v; }

    public Double getTotalIngresos101() { return totalIngresos101; }
    public void setTotalIngresos101(Double v) { this.totalIngresos101 = v; }

    public Double getDsctoPrest2111() { return dsctoPrest2111; }
    public void setDsctoPrest2111(Double v) { this.dsctoPrest2111 = v; }

    public Double getTotalDsctos110() { return totalDsctos110; }
    public void setTotalDsctos110(Double v) { this.totalDsctos110 = v; }

    public Double getNetoRecibe559() { return netoRecibe559; }
    public void setNetoRecibe559(Double v) { this.netoRecibe559 = v; }

    public Date getFecCargaNomina() { return fecCargaNomina; }
    public void setFecCargaNomina(Date v) { this.fecCargaNomina = v; }
}
