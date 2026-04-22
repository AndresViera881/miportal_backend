package ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.entity;

import ec.gpf.adm.miportal_backend.modules.servicios.application.dto.response.ResponseUsuariosFideicomiso;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Entity
@Table(name="WF_PLANTILLAS")
public class WfPlantillasEntity implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @SequenceGenerator(name="WfPnaSeq", sequenceName="WF_PNA_SEQ",allocationSize = 1)
    @GeneratedValue(generator="WfPnaSeq")
    @Column(name="CODIGO", unique=true, nullable=false, precision=12)
    private long codigo;

    @Column(name="CODIGO_PADRE", precision=12)
    private Long codigoPadre;

    @Column(name="CODIGO_PROCESO", nullable=false, precision=12)
    private long codigoProceso;

    @Column(name="CODIGO_EMPRESA", nullable=true, precision=12)
    private Long codigoEmpresa;

    @Column(name="CODIGO_SUCURSAL", nullable=true, precision=12)
    private Long codigoSucursal;

    @Column(name="CODIGO_ESTADO_PLANTILLA", nullable=false, precision=12)
    private long codigoEstadoPlantilla;

    @Column(name="CODIGO_MARCA", nullable=false, precision=12)
    private String codigoMarca;

    @Column(name="DESCRIPCION", nullable=false, length=120)
    private String descripcion;

    @Column(name="ENTREGA", length=1)
    private String entrega;

    @Column(name="FECHA_ENTREGA")
    private Date fechaEntrega;

    @Column(name="FECHA_FINAL", nullable=false)
    private Date fechaFinal;

    @Column(name="FECHA_INICIAL", nullable=false)
    private Date fechaInicial;

    @Column(name="FECHA_ANULACION")
    private Date fechaAnulacion;

    @Column(name="NOMBRE_USUARIO", nullable=false, length=30)
    private String nombreUsuario;

    @Column(name="PAGO_CUOTAS", nullable=false, length=1)
    private String pagoCuotas;

    @Column(name="PORCENTAJE_COLABORADOR", nullable=false, precision=6)
    private BigDecimal porcentajeColaborador;

    @Column(name="PORCENTAJE_EMPRESA", nullable=false, precision=6)
    private BigDecimal porcentajeEmpresa;

    @Column(name="PORCENTAJE_TIEMPO ")
    private String  porcentajeTiempo;

    @Column(name="PLANTILLA_EXTRAORDINARIA", length=1)
    private String plantillaExtraordinaria;

    @Column(name="GENERO", length=1)
    private String genero;

    @Column(name="CODIGO_REGIONAL", length=1)
    private Long codigoRegional;

    @Transient
    private String cuota;

//
//    @ManyToOne
//    @JoinColumn(name="CODIGO_PROCESO", nullable=false, insertable=false, updatable=false)
//    private WfProcesosEntity wfProcesos;

//    @ManyToOne
//    @JoinColumn(name="CODIGO_ESTADO_PLANTILLA", nullable=false, insertable=false, updatable=false)
//    private WfEstadosPlantilla wfEstadosPlantilla;

//    @ManyToOne
//    @JoinColumn(name="NOMBRE_USUARIO", nullable=false, insertable=false, updatable=false)
//    private WfUsuariosEntity wfUsuarios;

//    @OneToOne
//    @JoinColumn(name="CODIGO_EMPRESA", referencedColumnName="CODIGO", insertable=false, updatable=false)
//    private AdEmpresasEntity adEmpresa;

    @Transient
    private List<ResponseUsuariosFideicomiso> listaBeneficiarios;

    @Transient
    private List<WfPlantillasDetalleEntity> detallePlantillas;
}
