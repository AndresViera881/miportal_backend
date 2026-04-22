package ec.gpf.adm.miportal_backend.modules.ab.infrastructure.adapters.persistence.adapter.jpa.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Embeddable
public class AbCargasNominaPK implements Serializable {
    private static final long serialVersionUID = 1L;

    @Column(unique=true, nullable=false, precision=4)
    private long codigo;

    @Column(unique=true, nullable=false, precision=12)
    private long persona;
}
