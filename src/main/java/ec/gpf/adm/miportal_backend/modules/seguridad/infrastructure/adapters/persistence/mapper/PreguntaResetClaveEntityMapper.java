package ec.gpf.adm.miportal_backend.modules.seguridad.infrastructure.adapters.persistence.mapper;

import ec.gpf.adm.miportal_backend.modules.seguridad.domain.model.PreguntaResetClave;
import ec.gpf.adm.miportal_backend.modules.seguridad.infrastructure.adapters.persistence.entity.WfPreguntasResetClaveEntity;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class PreguntaResetClaveEntityMapper {
    public PreguntaResetClave toDomain(WfPreguntasResetClaveEntity entity) {
        if (entity == null) return null;
        PreguntaResetClave domain = new PreguntaResetClave();
        domain.setCodigo(entity.getCodigo());
        domain.setTextoPregunta(entity.getTextoPregunta());
        domain.setTipoDato(entity.getTipoDato());
        domain.setNumeroPregunta(entity.getNumeroPregunta());
        return domain;
    }

    public WfPreguntasResetClaveEntity toEntity(PreguntaResetClave domain) {
        if (domain == null) return null;
        WfPreguntasResetClaveEntity entity = new WfPreguntasResetClaveEntity();
        entity.setCodigo(domain.getCodigo());
        entity.setTextoPregunta(domain.getTextoPregunta());
        entity.setTipoDato(domain.getTipoDato());
        entity.setNumeroPregunta(domain.getNumeroPregunta());
        return entity;
    }

    public List<PreguntaResetClave> toDomainList(List<WfPreguntasResetClaveEntity> entities) {
        return entities.stream().map(this::toDomain).collect(Collectors.toList());
    }
}
