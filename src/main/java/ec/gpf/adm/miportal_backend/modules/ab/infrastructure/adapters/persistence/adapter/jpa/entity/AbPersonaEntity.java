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
@Table(name="AB_PERSONAS")
public class AbPersonaEntity implements Serializable {
    private static final long serialVersionUID = 1L;

    @Id
    @Column(name="CODIGO", unique=true, nullable=false, precision=12)
    private long codigo;

    @Column(name="TIPO_PERSONA", nullable=false, length=3)
    private String tipoPersona;

    @Column(name="TIPO_IDENTIFICACION", nullable=false, length=1)
    private String tipoIdentificacion;

    @Column(name="IDENTIFICACION", length=13)
    private String identificacion;

    @Column(name="PRIMER_APELLIDO", length=80)
    private String primerApellido;

    @Column(name="SEGUNDO_APELLIDO", length=80)
    private String segundoApellido;

    @Column(name="PRIMER_NOMBRE", length=80)
    private String primerNombre;

    @Column(name="SEGUNDO_NOMBRE", length=80)
    private String segundoNombre;

    @Column(name="NOMBRE_COMERCIAL", length=80)
    private String nombreComercial;

    @Column(name="RAZON_SOCIAL", length=80)
    private String razonSocial;

    @Column(name="TERCERO", length=10)
    private String tercero;

    @Column(name="SEXO", length=1)
    private String sexo;

    @Column(name="ESTADO_CIVIL", length=1)
    private String estadoCivil;

}
