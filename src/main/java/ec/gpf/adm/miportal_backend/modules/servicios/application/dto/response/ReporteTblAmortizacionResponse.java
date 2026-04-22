package ec.gpf.adm.miportal_backend.modules.servicios.application.dto.response;

import java.math.BigDecimal;
import java.util.Date;

public interface ReporteTblAmortizacionResponse {
    public String getIdentificacion();
    public Integer getNumeroCuotas();
    public Double getMonto();
    public BigDecimal getTasaInteres();
    public String getNombres();
    public Long getCodigo();
    public String getEmpresa();
    public Integer getCuota(); //pk
    public Date getFechaCuota();
    public Double getCapital();
    public Double getAlicuota();
    public Double getInteres();
    public Double getAmortizacion();
    public Double getValor();
    public Double getPorcentaje();
}
