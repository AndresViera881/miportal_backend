package ec.gpf.adm.miportal_backend.modules.ab.infrastructure.adapters.persistence.adapter.jpa.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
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
@Table(name = "AB_TIPOS_IMAGEN")
public class AbTiposImagenEntity implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @Column
    private long codigo;
    @Column
    private String descripcion;
}
