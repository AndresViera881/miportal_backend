package ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.entity;

import ec.gpf.adm.miportal_backend.modules.ab.infrastructure.adapters.persistence.adapter.jpa.entity.AbPersonaEntity;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Entity
@Table(name="WF_PROVEEDORES_GPFSERV")
public class WfProveedoresGPFentity {
    private static final long serialVersionUID = 1L;

    @Id
    @Column(name="CODIGO_PERSONA", unique=true, nullable=false, precision=12)
    private long codigoPersona;

    @Column(name="USUARIO_BANCO_DEPOSITO_CELULAR")
    private String usuarioBancoDepositoCelular;

    @Column(name="BANCO_DEPOSITO_CELULARES")
    private String bancoDepositoCelulares;

    @Column(name="CLIENTE_DEPOSITO_CELULAR")
    private String clienteDepositoCelular;

    @Column(name="URL_TELEFONOS")
    private String urlTelefonos;

    @Column(name="URL_LOGO")
    private String urlLogo;

    @Column(name="URL_PLANTILLA_ARCHIVO")
    private String urlPlantillaArchivo;

    @Column(name="TIEMPO_RENOVACION")
    private Long tiempoRenovacion;

    @Column(name="SALARIO_INTERNET_MOVIL")
    private Long salarioInternetMovil;

    @Column(name="TIPO_ITEM_PLAN_LAPTOP_EXTRA")
    private String tipoItemPlanLaptopExtra;

    @Column(name="SALARIO_LAPTOP")
    private String salarioLaptop;

    @Column(name="TIEMPO_RENOVACION_PLAN_LAPTOP")
    private Long tiempoRenovacionPlanLaptop;

    @OneToOne
    @JoinColumn(name="CODIGO_PERSONA", referencedColumnName="CODIGO", insertable=false, updatable=false)
    private AbPersonaEntity abPersona;
}
