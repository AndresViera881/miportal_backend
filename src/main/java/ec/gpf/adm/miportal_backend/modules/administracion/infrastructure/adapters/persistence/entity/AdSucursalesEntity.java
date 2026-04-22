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
@Table(name="AD_SUCURSALES")
public class AdSucursalesEntity implements Serializable {
    private static final long serialVersionUID = 1L;

    @Id
    @Column(name="CODIGO", unique=true, nullable=false, precision=12)
    private long codigo;

    @Column(name="NOMBRE", nullable=false, length=80)
    private String nombre;

    @Column(name="EMPRESA", unique=true, nullable=false, precision=12)
    private long empresa;

    @Column(name = "INSTALA_RRHH", nullable=false, length=10)
    private String instalaRRHH;

    @Column(name = "CAMPO7", nullable=false, length=1)
    private String campo7;
}
