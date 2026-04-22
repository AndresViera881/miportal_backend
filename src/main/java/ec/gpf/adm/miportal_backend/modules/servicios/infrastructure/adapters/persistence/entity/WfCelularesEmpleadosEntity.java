package ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Date;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Entity
@Table(name="WF_CELULARES_EMPLEADOS")
public class WfCelularesEmpleadosEntity {
    private static final long serialVersionUID = 1L;
    @Id
    @Column(name="NUMERO_CELULAR", unique=true, nullable=false, length=15)
    private String numeroCelular;

    @Column(name="CODIGO_PERSONA", nullable=false, precision=4)
    private Long codigoPersona;

    @Column(name="ACEPTACION", nullable=false, length=1)
    private String aceptacion;

    @Temporal( TemporalType.DATE)
    @Column(name="FECHA_ACEPTACION")
    private Date fechaAceptacion;

    @Temporal(TemporalType.DATE)
    @Column(name="FECHA_RENOVACION")
    private Date fechaRenovacion;

    @Column(name="MODELO_EQUIPO", length=128)
    private String modeloEquipo;

    @Column(name="REPORTE", nullable=false)
    private Long reporte;

    @Column(name="CODIGO_ESTADO_CELULAR", nullable=false)
    private Long codigoEstadoCelular;

    @Column(name="CODIGO_PROVEEDOR", nullable=false, precision=12)
    private Long codigoProveedor;

    @Column(name="ULTIMO_ESTADO_CELULAR", nullable=false, precision=12)
    private Long ultimoEstadoCelular;

    @Column(name="ACTIVO")
    private String activo;

    @Column(name="USUARIO_MODIFICACION")
    private String usuarioModificacion;

    @Column(name="FECHA_MODIFICACION")
    private Date fechaModificacion;

    @Column(name="COMENTARIO")
    private String comentario;
}
