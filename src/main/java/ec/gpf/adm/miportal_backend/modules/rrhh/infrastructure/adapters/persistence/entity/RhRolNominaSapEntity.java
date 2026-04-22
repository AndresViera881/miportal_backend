package ec.gpf.adm.miportal_backend.modules.rrhh.infrastructure.adapters.persistence.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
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
@Table(name="RH_ROL_NOMINA_SAP")
public class RhRolNominaSapEntity {
    @Id
    @Column(name="COD_EMP", unique=true, nullable=false, precision=12)
    private String codEmp;

    @Column(name="DES_EMP", nullable=false)
    private String desEmp;

    @Column(name="ID_SAP", nullable=false)
    private String idSap;

    @Column(name="IDENTIFICACION", unique=true, nullable=false, precision=12)
    private String identificacion;

    @Column(name="APELLIDOS")
    private String apellidos;

    @Column(name="NOMBRE")
    private String nombre;

    @Column(name="FEC_ANTIGUEDAD")
    private Date fecAntiguedad;

    @Column(name="FEC_ALTA")
    private Date fecAlta;

    @Column(name="FEC_BAJA")
    private Date fecBaja;

    @Column(name="NIVEL_FEMSA")
    private String nivelFemsa;

    @Column(name="SUPERVISOR_RH")
    private String supervisorRh;

    @Column(name="TOTAL_INGRESOS_101")
    private Double totalIngresos101;

    @Column(name="DSCTO_PREST_2111")
    private Double dsctoPrest2111;

    @Column(name="TOTAL_DSCTOS_110")
    private Double totalDsctos110;

    @Column(name="NETO_RECIBE_559")
    private Double netoRecibe559;

    @Column(name="FEC_CARGA_NOMINA")
    private Date fecCargaNomina;
}
