package ec.gpf.adm.miportal_backend.modules.ab.infrastructure.adapters.persistence.adapter.jpa.entity.mapper;

import ec.gpf.adm.miportal_backend.modules.ab.domain.model.AbPersona;
import ec.gpf.adm.miportal_backend.modules.ab.infrastructure.adapters.persistence.adapter.jpa.entity.AbPersonaEntity;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class AbPersonaEntityMapper {

    public AbPersona toDomain(AbPersonaEntity entity) {
        if (entity == null) return null;
        AbPersona domain = new AbPersona();
        domain.setCodigo(entity.getCodigo());
        domain.setTipoPersona(entity.getTipoPersona());
        domain.setTipoIdentificacion(entity.getTipoIdentificacion());
        domain.setIdentificacion(entity.getIdentificacion());
        domain.setPrimerApellido(entity.getPrimerApellido());
        domain.setSegundoApellido(entity.getSegundoApellido());
        domain.setPrimerNombre(entity.getPrimerNombre());
        domain.setSegundoNombre(entity.getSegundoNombre());
        domain.setNombreComercial(entity.getNombreComercial());
        domain.setRazonSocial(entity.getRazonSocial());
        domain.setTercero(entity.getTercero());
        domain.setSexo(entity.getSexo());
        domain.setEstadoCivil(entity.getEstadoCivil());
        return domain;
    }

    public AbPersonaEntity toEntity(AbPersona domain) {
        if (domain == null) return null;
        AbPersonaEntity entity = new AbPersonaEntity();
        entity.setCodigo(domain.getCodigo());
        entity.setTipoPersona(domain.getTipoPersona());
        entity.setTipoIdentificacion(domain.getTipoIdentificacion());
        entity.setIdentificacion(domain.getIdentificacion());
        entity.setPrimerApellido(domain.getPrimerApellido());
        entity.setSegundoApellido(domain.getSegundoApellido());
        entity.setPrimerNombre(domain.getPrimerNombre());
        entity.setSegundoNombre(domain.getSegundoNombre());
        entity.setNombreComercial(domain.getNombreComercial());
        entity.setRazonSocial(domain.getRazonSocial());
        entity.setTercero(domain.getTercero());
        entity.setSexo(domain.getSexo());
        entity.setEstadoCivil(domain.getEstadoCivil());
        return entity;
    }

    public List<AbPersona> toDomainList(List<AbPersonaEntity> entities) {
        if (entities == null) return List.of();
        return entities.stream().map(this::toDomain).collect(Collectors.toList());
    }
}
