package ec.gpf.adm.miportal_backend.modules.ab.infrastructure.adapters.persistence.adapter.jpa.entity.mapper;

import ec.gpf.adm.miportal_backend.modules.ab.domain.model.AbCargaNomina;
import ec.gpf.adm.miportal_backend.modules.ab.domain.model.AbCargasNominaId;
import ec.gpf.adm.miportal_backend.modules.ab.infrastructure.adapters.persistence.adapter.jpa.entity.AbCargasNominaEntity;
import ec.gpf.adm.miportal_backend.modules.ab.infrastructure.adapters.persistence.adapter.jpa.entity.AbCargasNominaPK;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class AbCargaNominaEntityMapper {
    public AbCargaNomina toDomain(AbCargasNominaEntity entity) {
        if (entity == null) return null;
        AbCargaNomina domain = new AbCargaNomina();

        // Mapeo del PK compuesto → value object de dominio
        if (entity.getId() != null) {
            domain.setId(new AbCargasNominaId(entity.getId().getCodigo(), entity.getId().getPersona()));
        }

        domain.setTipoIdentificacion(entity.getTipoIdentificacion());
        domain.setIdentificacion(entity.getIdentificacion());
        domain.setParentesco(entity.getParentesco());
        domain.setTipoRelacion(entity.getTipoRelacion());
        domain.setNombre(entity.getNombre());
        domain.setPrimerApellido(entity.getPrimerApellido());
        domain.setSegundoApellido(entity.getSegundoApellido());
        domain.setPrimerNombre(entity.getPrimerNombre());
        domain.setSegundoNombre(entity.getSegundoNombre());
        domain.setFechaNacimiento(entity.getFechaNacimiento());
        domain.setSexo(entity.getSexo());
        domain.setEstudios(entity.getEstudios());
        domain.setDiscapacidad(entity.getDiscapacidad());
        domain.setNumeroCarnetConadis(entity.getNumeroCarnetConadis());
        domain.setTipo_discapacidad(entity.getTipo_discapacidad());
        domain.setTipoEstudio(entity.getTipoEstudio());
        domain.setUsuario(entity.getUsuario());
        domain.setFecha(entity.getFecha());
        domain.setCarga(entity.getCarga());
        domain.setObservaciones(entity.getObservaciones());
        domain.setFechaCaducidadConadis(entity.getFechaCaducidadConadis());
        domain.setPorcentajeDiscapacidad(entity.getPorcentajeDiscapacidad());
        return domain;
    }

    public AbCargasNominaEntity toEntity(AbCargaNomina domain) {
        if (domain == null) return null;
        AbCargasNominaEntity entity = new AbCargasNominaEntity();

        // Mapeo del value object de dominio → PK embebida de JPA
        if (domain.getId() != null) {
            entity.setId(new AbCargasNominaPK(domain.getId().getCodigo(), domain.getId().getPersona()));
        }

        entity.setTipoIdentificacion(domain.getTipoIdentificacion());
        entity.setIdentificacion(domain.getIdentificacion());
        entity.setParentesco(domain.getParentesco());
        entity.setTipoRelacion(domain.getTipoRelacion());
        entity.setNombre(domain.getNombre());
        entity.setPrimerApellido(domain.getPrimerApellido());
        entity.setSegundoApellido(domain.getSegundoApellido());
        entity.setPrimerNombre(domain.getPrimerNombre());
        entity.setSegundoNombre(domain.getSegundoNombre());
        entity.setFechaNacimiento(domain.getFechaNacimiento());
        entity.setSexo(domain.getSexo());
        entity.setEstudios(domain.getEstudios());
        entity.setDiscapacidad(domain.getDiscapacidad());
        entity.setNumeroCarnetConadis(domain.getNumeroCarnetConadis());
        entity.setTipo_discapacidad(domain.getTipo_discapacidad());
        entity.setTipoEstudio(domain.getTipoEstudio());
        entity.setUsuario(domain.getUsuario());
        entity.setFecha(domain.getFecha());
        entity.setCarga(domain.getCarga());
        entity.setObservaciones(domain.getObservaciones());
        entity.setFechaCaducidadConadis(domain.getFechaCaducidadConadis());
        entity.setPorcentajeDiscapacidad(domain.getPorcentajeDiscapacidad());
        return entity;
    }

    public List<AbCargaNomina> toDomainList(List<AbCargasNominaEntity> entities) {
        if (entities == null) return List.of();
        return entities.stream().map(this::toDomain).collect(Collectors.toList());
    }
}
