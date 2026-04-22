package ec.gpf.adm.miportal_backend.modules.rrhh.infrastructure.adapters.persistence.entity;

import ec.gpf.adm.miportal_backend.modules.ab.infrastructure.adapters.persistence.adapter.jpa.entity.AbPersonaEntity;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;

@Getter
@Setter
@Entity
@Table(name="RH_EMPLEADOS")
public class RhEmpleadosEntity implements Serializable {
    private static final long serialVersionUID = 1L;

    @Id
    @Column(name="PERSONA", unique=true, nullable=false, precision=12)
    private long persona;

    @ManyToOne
    @JoinColumn(name="PERSONA", nullable=false, insertable=false, updatable=false)
    private AbPersonaEntity abPersonas;
}
