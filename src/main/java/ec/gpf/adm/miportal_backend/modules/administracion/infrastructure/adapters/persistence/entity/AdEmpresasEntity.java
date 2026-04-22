package ec.gpf.adm.miportal_backend.modules.administracion.infrastructure.adapters.persistence.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;
import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Entity
@Table(name="AD_EMPRESAS")
public class AdEmpresasEntity implements Serializable {
    private static final long serialVersionUID = 1L;

    @Id
    @Column(name="CODIGO", unique=true, nullable=false, precision=12)
    private long codigo;

    @Column(name="CAMPO3")
    private String campo3;

    @Column(name="CAMPO4")
    private String campo4;

    @Column(name="TIPO_EMPRESA")
    private String tipoEmpresa;

    @OneToMany(mappedBy="empresa",fetch=FetchType.LAZY)
    private List<AdSucursalesEntity> sucursales;
}
