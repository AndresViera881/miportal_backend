package ec.gpf.adm.miportal_backend.modules.ab.infrastructure.adapters.persistence.adapter.jpa.entity;

import jakarta.persistence.Column;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;
import java.util.Date;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name="AB_CARGAS_NOMINA")
public class AbCargasNominaEntity implements Serializable {
    private static final long serialVersionUID = 1L;

    @EmbeddedId
    private AbCargasNominaPK id = new AbCargasNominaPK();

    @Column(name="TIPO_IDENTIFICACION", nullable=false, length=1)
    private String tipoIdentificacion;


    @Column(name="IDENTIFICACION", nullable=true, length=13)
    private String identificacion;

    @Column(name="PARENTESCO", nullable=true, length=1)
    private String parentesco;

    @Column(name="TIPO_RELACION", nullable=true, length=1)
    private String tipoRelacion;

    @Column(name="NOMBRE", length=256)
    private String nombre;

    @Column(name="PRIMER_APELLIDO", length=80)
    private String primerApellido;

    @Column(name="SEGUNDO_APELLIDO", length=80)
    private String segundoApellido;

    @Column(name="PRIMER_NOMBRE", length=80)
    private String primerNombre;

    @Column(name="SEGUNDO_NOMBRE", length=80)
    private String segundoNombre;

    @Column(name="FECHA_NACIMIENTO", nullable=true)
    private Date fechaNacimiento;

    @Column(name="SEXO", nullable=true, length=1)
    private String sexo;

    @Column(name="ESTUDIOS", length=1)
    private String estudios;

    @Column(name="DISCAPACIDAD", nullable=true, length=1)
    private String discapacidad;

    @Column(name="NUMERO_CARNET_CONADIS", length=30)
    private String numeroCarnetConadis;

    @Column(name="TIPO_DISCAPACIDAD", length=1)
    private Long tipo_discapacidad;

    @Column(name="TIPO_ESTUDIO", length=10)
    private String tipoEstudio;

    @Column(name="USUARIO", precision=30)
    private String usuario;

    @Column(name="FECHA")
    private Date fecha;

    @Column(name="CARGA", nullable=true, length=1)
    private String carga;

    @Column(name="OBSERVACIONES", length=4000)
    private String observaciones;

    @Column(name="FECHA_CADUCIDAD_CONADIS")
    private Date fechaCaducidadConadis;

    @Column(name="PORCENTAJE_DISCAPACIDAD", length=3)
    private Double porcentajeDiscapacidad;
}
