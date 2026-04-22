package ec.gpf.adm.miportal_backend.modules.rrhh.infrastructure.adapters.persistence.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Embeddable
public class RhContratosPKEntity implements Serializable {
    private static final long serialVersionUID = 1L;
    @Column(name="EMPLEADO", unique=true, nullable=false, precision=12)
    private long empleado;
    @Column(name="EMPRESA", unique=true, nullable=false, precision=12)
    private long empresa;
}
