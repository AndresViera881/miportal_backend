package ec.gpf.adm.miportal_backend.modules.administracion.infrastructure.adapters.rest.dto.response;

/**
 * DTO de salida para empresa activa.
 * Refleja exactamente los campos de la query nativa en AdEmpresasJpaRepository.
 */

public class AdEmpresaResponseDto {
    /** Código PK de la empresa en AD_EMPRESAS. */
    private Long codigoEmpresa;

    /** Indicador S/N de si maneja farmacias. */
    private String farmacias;

    /** Código de empresa en módulo de nómina. */
    private String empresaNomina;

    /** Nombre comercial (CAMPO4 de AD_EMPRESAS). */
    private String nombreEmpresa;

    /** Tipo de empresa (TIPO_EMPRESA). */
    private String tipoEmpresa;

    /** Razón social desde AB_PERSONAS. */
    private String razonSocial;

    public AdEmpresaResponseDto() {}

    public AdEmpresaResponseDto(Long codigoEmpresa, String farmacias, String empresaNomina,
                                String nombreEmpresa, String tipoEmpresa, String razonSocial) {
        this.codigoEmpresa = codigoEmpresa;
        this.farmacias = farmacias;
        this.empresaNomina = empresaNomina;
        this.nombreEmpresa = nombreEmpresa;
        this.tipoEmpresa = tipoEmpresa;
        this.razonSocial = razonSocial;
    }

    public Long getCodigoEmpresa() { return codigoEmpresa; }
    public void setCodigoEmpresa(Long codigoEmpresa) { this.codigoEmpresa = codigoEmpresa; }

    public String getFarmacias() { return farmacias; }
    public void setFarmacias(String farmacias) { this.farmacias = farmacias; }

    public String getEmpresaNomina() { return empresaNomina; }
    public void setEmpresaNomina(String empresaNomina) { this.empresaNomina = empresaNomina; }

    public String getNombreEmpresa() { return nombreEmpresa; }
    public void setNombreEmpresa(String nombreEmpresa) { this.nombreEmpresa = nombreEmpresa; }

    public String getTipoEmpresa() { return tipoEmpresa; }
    public void setTipoEmpresa(String tipoEmpresa) { this.tipoEmpresa = tipoEmpresa; }

    public String getRazonSocial() { return razonSocial; }
    public void setRazonSocial(String razonSocial) { this.razonSocial = razonSocial; }
}
