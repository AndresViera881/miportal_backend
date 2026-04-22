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
@Table(name="WF_TIPO_ITEMS")
public class WfTipoItemsEntity {
    private static final long serialVersionUID = 1L;

    @Id
//    @SequenceGenerator(name="WfTomSeq", sequenceName="WF_TOM_SEQ")
//    @GeneratedValue(generator="WfTomSeq")
    @Column(name="CODIGO", updatable=false, unique=true, nullable=false, precision=12)
    private long codigo;

    @Column(name="DESCRIPCION", nullable=false, length=120)
    private String descripcion;
}
