package ec.gpf.adm.miportal_backend.modules.administracion.infrastructure.adapters.persistence.entity;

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
@Table(name="AD_PROVINCIAS")
public class AdProvinciasEntity implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @Column(name="CODIGO", unique=true, nullable=false, length=3)
    private String codigo;

    @Column(name="NOMBRE", nullable=false, length=80)
    private String nombre;
}
