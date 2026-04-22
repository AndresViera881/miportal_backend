package ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;
import java.util.Date;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Entity
@Table(name="WF_TABLAS_AMORTIZACION")
public class WfTablasAmortizacionEntity implements Serializable {
    private static final long serialVersionUID = 1L;

    @EmbeddedId
    private WfTablasAmortizacionPk id = new WfTablasAmortizacionPk();

    @Column(name="ALICUOTA")
    private Double alicuota;

    @Column(name="AMORTIZACION")
    private Double amortizacion;

    @Column(name="CAPITAL")
    private Double capital;

    @Temporal( TemporalType.DATE)
    @Column(name="FECHA_CUOTA")
    private Date fechaCuota;

    @Column(name="INTERES")
    private Double interes;

    @Column(name="PORCENTAJE_MENSUAL")
    private Double porcentajeMensual;

    @Column(name="VALOR_ACTUAL")
    private Double valorActual;
}
