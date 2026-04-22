package ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.adapter.jpa.projection;

import java.math.BigDecimal;
import java.util.Date;

public interface ReporteTblAmortizacionProjection {
    String getIdentificacion();
    Integer getNumeroCuotas();
    Double getMonto();
    BigDecimal getTasaInteres();
    String getNombres();
    Long getCodigo();
    String getEmpresa();
    Integer getCuota();
    Date getFechaCuota();
    Double getCapital();
    Double getAlicuota();
    Double getInteres();
    Double getAmortizacion();
    Double getValor();
    Double getPorcentaje();
}
