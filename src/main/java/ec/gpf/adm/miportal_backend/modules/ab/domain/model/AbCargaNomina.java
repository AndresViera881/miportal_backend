package ec.gpf.adm.miportal_backend.modules.ab.domain.model;

import java.io.Serializable;
import java.util.Date;

/**
 * Domain model: carga familiar de nómina (AB_CARGAS_NOMINA).
 * PK compuesta: (codigo, persona).
 */

public class AbCargaNomina implements Serializable {
    private static final long serialVersionUID = 1L;
    private AbCargasNominaId id;
    private String tipoIdentificacion;
    private String identificacion;
    private String parentesco;
    private String tipoRelacion;
    private String nombre;
    private String primerApellido;
    private String segundoApellido;
    private String primerNombre;
    private String segundoNombre;
    private Date fechaNacimiento;
    private String sexo;
    private String estudios;
    private String discapacidad;
    private String numeroCarnetConadis;
    private Long tipo_discapacidad;
    private String tipoEstudio;
    private String usuario;
    private Date fecha;
    private String carga;
    private String observaciones;
    private Date fechaCaducidadConadis;
    private Double porcentajeDiscapacidad;

    public AbCargasNominaId getId() {
        return id;
    }

    public void setId(AbCargasNominaId id) {
        this.id = id;
    }

    public String getTipoIdentificacion() {
        return tipoIdentificacion;
    }

    public void setTipoIdentificacion(String tipoIdentificacion) {
        this.tipoIdentificacion = tipoIdentificacion;
    }

    public String getIdentificacion() {
        return identificacion;
    }

    public void setIdentificacion(String identificacion) {
        this.identificacion = identificacion;
    }

    public String getParentesco() {
        return parentesco;
    }

    public void setParentesco(String parentesco) {
        this.parentesco = parentesco;
    }

    public String getTipoRelacion() {
        return tipoRelacion;
    }

    public void setTipoRelacion(String tipoRelacion) {
        this.tipoRelacion = tipoRelacion;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getPrimerApellido() {
        return primerApellido;
    }

    public void setPrimerApellido(String primerApellido) {
        this.primerApellido = primerApellido;
    }

    public String getSegundoApellido() {
        return segundoApellido;
    }

    public void setSegundoApellido(String segundoApellido) {
        this.segundoApellido = segundoApellido;
    }

    public String getPrimerNombre() {
        return primerNombre;
    }

    public void setPrimerNombre(String primerNombre) {
        this.primerNombre = primerNombre;
    }

    public String getSegundoNombre() {
        return segundoNombre;
    }

    public void setSegundoNombre(String segundoNombre) {
        this.segundoNombre = segundoNombre;
    }

    public Date getFechaNacimiento() {
        return fechaNacimiento;
    }

    public void setFechaNacimiento(Date fechaNacimiento) {
        this.fechaNacimiento = fechaNacimiento;
    }

    public String getSexo() {
        return sexo;
    }

    public void setSexo(String sexo) {
        this.sexo = sexo;
    }

    public String getEstudios() {
        return estudios;
    }

    public void setEstudios(String estudios) {
        this.estudios = estudios;
    }

    public String getDiscapacidad() {
        return discapacidad;
    }

    public void setDiscapacidad(String discapacidad) {
        this.discapacidad = discapacidad;
    }

    public String getNumeroCarnetConadis() {
        return numeroCarnetConadis;
    }

    public void setNumeroCarnetConadis(String numeroCarnetConadis) {
        this.numeroCarnetConadis = numeroCarnetConadis;
    }

    public Long getTipo_discapacidad() {
        return tipo_discapacidad;
    }

    public void setTipo_discapacidad(Long tipo_discapacidad) {
        this.tipo_discapacidad = tipo_discapacidad;
    }

    public String getTipoEstudio() {
        return tipoEstudio;
    }

    public void setTipoEstudio(String tipoEstudio) {
        this.tipoEstudio = tipoEstudio;
    }

    public String getUsuario() {
        return usuario;
    }

    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }

    public Date getFecha() {
        return fecha;
    }

    public void setFecha(Date fecha) {
        this.fecha = fecha;
    }

    public String getCarga() {
        return carga;
    }

    public void setCarga(String carga) {
        this.carga = carga;
    }

    public String getObservaciones() {
        return observaciones;
    }

    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
    }

    public Date getFechaCaducidadConadis() {
        return fechaCaducidadConadis;
    }

    public void setFechaCaducidadConadis(Date fechaCaducidadConadis) {
        this.fechaCaducidadConadis = fechaCaducidadConadis;
    }

    public Double getPorcentajeDiscapacidad() {
        return porcentajeDiscapacidad;
    }

    public void setPorcentajeDiscapacidad(Double porcentajeDiscapacidad) {
        this.porcentajeDiscapacidad = porcentajeDiscapacidad;
    }
}
