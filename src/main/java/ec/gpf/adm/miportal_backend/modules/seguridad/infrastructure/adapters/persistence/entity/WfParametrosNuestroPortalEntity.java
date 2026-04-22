package ec.gpf.adm.miportal_backend.modules.seguridad.infrastructure.adapters.persistence.entity;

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
@Table(name="WF_PARAMETROS_NUESTRO_PORTAL")
public class WfParametrosNuestroPortalEntity {
    private static final long serialVersionUID = 1L;
    @Id
    @SequenceGenerator(name="WfPnpSeq", sequenceName="WF_PNP_SEQ",allocationSize=1)
    @GeneratedValue(generator="WfPnpSeq")
    @Column(name="CODIGO", unique=true, nullable=false, precision=12)
    private long codigo;

    @Column(name="CODIGO_PROCESO", unique=true, nullable=false, precision=12)
    private long codigoProceso;

    @Column(name="NOMBRE", nullable=false, length=120)
    private String nombre;

    @Column(name="DESCRIPCION", nullable=false, length=120)
    private String descripcion;

    @Column(name="VALOR")
    private int valor;

    @Column(name="TIPO")
    private String tipo;

    @Column(name="TEXTO")
    private String texto;
}
