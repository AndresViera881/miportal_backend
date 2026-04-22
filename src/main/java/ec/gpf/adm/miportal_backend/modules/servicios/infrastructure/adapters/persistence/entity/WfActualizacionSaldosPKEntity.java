package ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;

@Embeddable
@Getter
@Setter
public class WfActualizacionSaldosPKEntity implements Serializable {
    private static final long serialVersionUID = 1L;

    @Column(name="CODIGO")
    private String codigo;

    @Column(name="LINEA" )
    private long linea;
}
