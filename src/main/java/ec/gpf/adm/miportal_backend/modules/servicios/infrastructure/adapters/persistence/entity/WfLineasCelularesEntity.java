package ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Entity
@Table(name="WF_LINEAS_CELULARES")
public class WfLineasCelularesEntity {
    private static final long serialVersionUID = 1L;

    @Id
    @SequenceGenerator(name="WfLcrSeq", sequenceName="WF_LCR_SEQ",allocationSize = 1)
    @GeneratedValue(generator="WfLcrSeq")
    @Column(name="CODIGO", updatable=false, unique=true, nullable=false, precision=12)
    private long codigo;

    @Column(name="NUMERO_LINEAS", nullable=false, precision=7)
    private int numeroLineas;

    @Column(name="VALOR_DESDE", nullable=false)
    private Double valorDesde;

    @Column(name="VALOR_HASTA", nullable=false)
    private Double valorHasta;
}
