package ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Entity
@Table(name="WF_RANGO_PERMITIDOS_RIFA")
public class WfRangosPermitidosRifaEntity {
    private static final long serialVersionUID = 1L;

    @Id
    @Column(name="CODIGO", updatable=false, unique=true, nullable=false, precision=12)
    private long codigo;

    @Column(name="CANTIDAD_BOLETOS", nullable=false, precision=7)
    private int cantidadBoletos;

    @Column(name="VALOR_DESDE", nullable=false)
    private Double valorDesde;

    @Column(name="VALOR_HASTA", nullable=false)
    private Double valorHasta;
}
