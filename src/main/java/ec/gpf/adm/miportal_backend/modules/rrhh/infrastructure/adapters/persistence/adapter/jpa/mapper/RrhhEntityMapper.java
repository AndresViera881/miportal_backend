package ec.gpf.adm.miportal_backend.modules.rrhh.infrastructure.adapters.persistence.adapter.jpa.mapper;

import ec.gpf.adm.miportal_backend.modules.rrhh.domain.model.*;

import ec.gpf.adm.miportal_backend.modules.rrhh.domain.model.RhContratosPK;
import ec.gpf.adm.miportal_backend.modules.rrhh.infrastructure.adapters.persistence.entity.*;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Mapper único para todo el módulo rrhh.
 * Cubre las 3 entidades activas y las 2 de soporte.
 * Se consolida en un solo componente porque las entidades
 * son simples y no tienen projections propias.
 */
@Component
public class RrhhEntityMapper {
    // RhMapeoGestores

    public RhMapeoGestores toDomain(RhMapeoGestoresEntity entity) {
        if (entity == null) return null;
        RhMapeoGestores domain = new RhMapeoGestores();
        domain.setIdentificacion(entity.getIdentificacion());
        domain.setNombresApellido(entity.getNombresApellido());
        return domain;
    }

    public RhMapeoGestoresEntity toEntity(RhMapeoGestores domain) {
        if (domain == null) return null;
        RhMapeoGestoresEntity entity = new RhMapeoGestoresEntity();
        entity.setIdentificacion(domain.getIdentificacion());
        entity.setNombresApellido(domain.getNombresApellido());
        return entity;
    }

    public List<RhMapeoGestores> toGestoresDomainList(List<RhMapeoGestoresEntity> entities) {
        if (entities == null) return List.of();
        return entities.stream().map(this::toDomain).collect(Collectors.toList());
    }

    // RhMapeoMarca

    public RhMapeoMarca toDomain(RhMapeoMarcaEntity entity) {
        if (entity == null) return null;
        RhMapeoMarca domain = new RhMapeoMarca();
        domain.setCodigo(entity.getCodigo());
        domain.setDescripcion(entity.getDescripcion());
        return domain;
    }

    public RhMapeoMarcaEntity toEntity(RhMapeoMarca domain) {
        if (domain == null) return null;
        RhMapeoMarcaEntity entity = new RhMapeoMarcaEntity();
        entity.setCodigo(domain.getCodigo());
        entity.setDescripcion(domain.getDescripcion());
        return entity;
    }

    public List<RhMapeoMarca> toMarcaDomainList(List<RhMapeoMarcaEntity> entities) {
        if (entities == null) return List.of();
        return entities.stream().map(this::toDomain).collect(Collectors.toList());
    }

    // RhRolNominaSap

    public RhRolNominaSap toDomain(RhRolNominaSapEntity entity) {
        if (entity == null) return null;
        RhRolNominaSap domain = new RhRolNominaSap();
        domain.setCodEmp(entity.getCodEmp());
        domain.setDesEmp(entity.getDesEmp());
        domain.setIdSap(entity.getIdSap());
        domain.setIdentificacion(entity.getIdentificacion());
        domain.setApellidos(entity.getApellidos());
        domain.setNombre(entity.getNombre());
        domain.setFecAntiguedad(entity.getFecAntiguedad());
        domain.setFecAlta(entity.getFecAlta());
        domain.setFecBaja(entity.getFecBaja());
        domain.setNivelFemsa(entity.getNivelFemsa());
        domain.setSupervisorRh(entity.getSupervisorRh());
        domain.setTotalIngresos101(entity.getTotalIngresos101());
        domain.setDsctoPrest2111(entity.getDsctoPrest2111());
        domain.setTotalDsctos110(entity.getTotalDsctos110());
        domain.setNetoRecibe559(entity.getNetoRecibe559());
        domain.setFecCargaNomina(entity.getFecCargaNomina());
        return domain;
    }

    public RhRolNominaSapEntity toEntity(RhRolNominaSap domain) {
        if (domain == null) return null;
        RhRolNominaSapEntity entity = new RhRolNominaSapEntity();
        entity.setCodEmp(domain.getCodEmp());
        entity.setDesEmp(domain.getDesEmp());
        entity.setIdSap(domain.getIdSap());
        entity.setIdentificacion(domain.getIdentificacion());
        entity.setApellidos(domain.getApellidos());
        entity.setNombre(domain.getNombre());
        entity.setFecAntiguedad(domain.getFecAntiguedad());
        entity.setFecAlta(domain.getFecAlta());
        entity.setFecBaja(domain.getFecBaja());
        entity.setNivelFemsa(domain.getNivelFemsa());
        entity.setSupervisorRh(domain.getSupervisorRh());
        entity.setTotalIngresos101(domain.getTotalIngresos101());
        entity.setDsctoPrest2111(domain.getDsctoPrest2111());
        entity.setTotalDsctos110(domain.getTotalDsctos110());
        entity.setNetoRecibe559(domain.getNetoRecibe559());
        entity.setFecCargaNomina(domain.getFecCargaNomina());
        return entity;
    }

    // RhContratos

    public RhContratos toDomain(RhContratosEntity entity) {
        if (entity == null) return null;
        RhContratos domain = new RhContratos();
        if (entity.getId() != null) {
            domain.setId(new RhContratosPK(
                    entity.getId().getEmpleado(),
                    entity.getId().getEmpresa()));
        }
        domain.setBanco(entity.getBanco());
        domain.setCargo(entity.getCargo());
        domain.setCentroCosto(entity.getCentroCosto());
        domain.setCentroCostoNomina(entity.getCentroCostoNomina());
        domain.setClase(entity.getClase());
        domain.setCredito(entity.getCredito());
        domain.setCuenta(entity.getCuenta());
        domain.setEstado(entity.getEstado());
        domain.setFechaIngreso(entity.getFechaIngreso());
        domain.setFechaSalida(entity.getFechaSalida());
        domain.setHorario(entity.getHorario());
        domain.setMotivoSalida(entity.getMotivoSalida());
        domain.setSubcargo(entity.getSubcargo());
        domain.setSueldo(entity.getSueldo());
        domain.setTipoSalida(entity.getTipoSalida());
        domain.setTransporte(entity.getTransporte());
        domain.setUbicacion(entity.getUbicacion());
        domain.setVales(entity.getVales());
        return domain;
    }

    public RhContratosEntity toEntity(RhContratos domain) {
        if (domain == null) return null;
        RhContratosEntity entity = new RhContratosEntity();
        if (domain.getId() != null) {
            // ANTES: new ec.gpf.adm.miportal_backend...RhContratosPK(...)
            // DESPUÉS: limpio con import
            entity.setId(new RhContratosPKEntity(
                    domain.getId().getEmpleado(),
                    domain.getId().getEmpresa()));
        }
        entity.setBanco(domain.getBanco());
        entity.setCargo(domain.getCargo());
        entity.setCentroCosto(domain.getCentroCosto());
        entity.setCentroCostoNomina(domain.getCentroCostoNomina());
        entity.setClase(domain.getClase());
        entity.setCredito(domain.getCredito());
        entity.setCuenta(domain.getCuenta());
        entity.setEstado(domain.getEstado());
        entity.setFechaIngreso(domain.getFechaIngreso());
        entity.setFechaSalida(domain.getFechaSalida());
        entity.setHorario(domain.getHorario());
        entity.setMotivoSalida(domain.getMotivoSalida());
        entity.setSubcargo(domain.getSubcargo());
        entity.setSueldo(domain.getSueldo());
        entity.setTipoSalida(domain.getTipoSalida());
        entity.setTransporte(domain.getTransporte());
        entity.setUbicacion(domain.getUbicacion());
        entity.setVales(domain.getVales());
        return entity;
    }

    // ── RhEmpleados ───────────────────────────────────────────────────────

    public RhEmpleados toDomain(RhEmpleadosEntity entity) {
        if (entity == null) return null;
        RhEmpleados domain = new RhEmpleados();
        domain.setPersona(entity.getPersona());
        return domain;
    }

    public RhEmpleadosEntity toEntity(RhEmpleados domain) {
        if (domain == null) return null;
        RhEmpleadosEntity entity = new RhEmpleadosEntity();
        entity.setPersona(domain.getPersona());
        return entity;
    }
}
