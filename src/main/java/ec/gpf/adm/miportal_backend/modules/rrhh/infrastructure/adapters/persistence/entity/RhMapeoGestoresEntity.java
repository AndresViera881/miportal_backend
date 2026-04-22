package ec.gpf.adm.miportal_backend.modules.rrhh.infrastructure.adapters.persistence.entity;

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
@Table(name="RH_MAPEO_GESTORES")
public class RhMapeoGestoresEntity {
    @Id
    @Column(name="IDENTIFICACION", unique=true, nullable=false, precision=12)
    private String identificacion;

    @Column(name="NOMBRES_APELLIDO", nullable=false)
    private String nombresApellido;
}
