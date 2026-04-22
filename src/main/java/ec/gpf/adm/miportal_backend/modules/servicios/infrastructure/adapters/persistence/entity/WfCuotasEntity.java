package ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.entity;

import jakarta.persistence.Column;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Entity
@Table(name="WF_CUOTAS")
public class WfCuotasEntity implements Serializable {
    private static final long serialVersionUID = 1L;

    @EmbeddedId
    private WfCuotasPK id = new WfCuotasPK();

    @Column(name="NUMERO_CUOTAS", nullable=false, precision=7)
    private int numeroCuotas;

    @Column(name="VALOR_DESDE", nullable=false, precision=12)
    private double valorDesde;

    @Column(name="VALOR_HASTA", nullable=false, precision=12)
    private double valorHasta;
}
