package ec.gpf.adm.miportal_backend.modules.administracion.application.dto.response;

public class EmpresaResponseImpl implements EmpresaResponse{

    private final Long codigoEmpresa;
    private final String farmacias;
    private final String empresaNomina;
    private final String nombreEmpresa;
    private final String tipoEmpresa;
    private final String razonSocial;

    public EmpresaResponseImpl(Long codigoEmpresa,
                               String farmacias,
                               String empresaNomina,
                               String nombreEmpresa,
                               String tipoEmpresa,
                               String razonSocial) {
        this.codigoEmpresa = codigoEmpresa;
        this.farmacias = farmacias;
        this.empresaNomina = empresaNomina;
        this.nombreEmpresa = nombreEmpresa;
        this.tipoEmpresa = tipoEmpresa;
        this.razonSocial = razonSocial;
    }

    @Override
    public Long getCodigoEmpresa() {
        return codigoEmpresa;
    }

    @Override
    public String getFarmacias() {
        return farmacias;
    }

    @Override
    public String getEmpresaNomina() {
        return empresaNomina;
    }

    @Override
    public String getNombreEmpresa() {
        return nombreEmpresa;
    }

    @Override
    public String getTipoEmpresa() {
        return tipoEmpresa;
    }

    @Override
    public String getRazonSocial() {
        return razonSocial;
    }
}
