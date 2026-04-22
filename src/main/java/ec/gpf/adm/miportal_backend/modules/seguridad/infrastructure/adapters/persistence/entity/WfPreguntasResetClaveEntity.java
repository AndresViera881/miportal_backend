package ec.gpf.adm.miportal_backend.modules.seguridad.infrastructure.adapters.persistence.entity;

import jakarta.persistence.*;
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
@Table(name = "WF_PREGUNTAS_RESET_CLAVE")
public class WfPreguntasResetClaveEntity implements Serializable {
    @Id
    @SequenceGenerator(name="WfPrvSeq",sequenceName="WF_PRV_SEQ")
    @GeneratedValue(generator="WfPrvSeq")
    @Column(name = "CODIGO", unique=true, nullable = false)
    private Long codigo;

    @Column(name = "TEXTO_PREGUNTA", nullable = false)
    private String textoPregunta;

    @Column(name = "TIPO_DATO", nullable = false)
    private String tipoDato;

    @Column(name = "NUMERO_PREGUNTA", nullable = false)
    private long numeroPregunta;
}
