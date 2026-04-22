package ec.gpf.adm.miportal_backend.modules.seguridad.infrastructure.adapters.persistence.mapper;

import ec.gpf.adm.miportal_backend.modules.seguridad.application.dto.PreguntaSeguridadDto;
import ec.gpf.adm.miportal_backend.modules.seguridad.domain.model.RespuestaResetClave;
import ec.gpf.adm.miportal_backend.modules.seguridad.infrastructure.adapters.persistence.adapter.jpa.proyection.PreguntasSeguridadResponse;
import ec.gpf.adm.miportal_backend.modules.seguridad.infrastructure.adapters.persistence.entity.RespuestasRestClavePK;
import ec.gpf.adm.miportal_backend.modules.seguridad.infrastructure.adapters.persistence.entity.WfRespuestasResetClaveEntity;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class RespuestaResetClaveEntityMapper {
    public RespuestaResetClave toDomain(WfRespuestasResetClaveEntity entity) {
        if (entity == null) return null;
        RespuestaResetClave domain = new RespuestaResetClave();
        if (entity.getId() != null) {
            domain.setNombreUsuario(entity.getId().getNombreUsuario());
            domain.setCodigo(entity.getId().getCodigo());
        }
        domain.setCodigoPregunta(entity.getCodigoPregunta());
        domain.setValorTexto(entity.getValorTexto());
        return domain;
    }

    public WfRespuestasResetClaveEntity toEntity(RespuestaResetClave domain) {
        if (domain == null) return null;
        WfRespuestasResetClaveEntity entity = new WfRespuestasResetClaveEntity();
        entity.setId(new RespuestasRestClavePK(domain.getNombreUsuario(), domain.getCodigo()));
        entity.setCodigoPregunta(domain.getCodigoPregunta());
        entity.setValorTexto(domain.getValorTexto());
        return entity;
    }

    public List<WfRespuestasResetClaveEntity> toEntityList(List<RespuestaResetClave> list) {
        return list.stream().map(this::toEntity).collect(Collectors.toList());
    }

    public List<RespuestaResetClave> toDomainList(List<WfRespuestasResetClaveEntity> list) {
        return list.stream().map(this::toDomain).collect(Collectors.toList());
    }

    public PreguntaSeguridadDto toPreguntaDto(PreguntasSeguridadResponse projection) {
        if (projection == null) return null;
        PreguntaSeguridadDto dto = new PreguntaSeguridadDto();
        dto.setCodigo(projection.getCodigo());
        dto.setCodigoPregunta(projection.getCodigoPregunta());
        dto.setValorTexto(projection.getValorTexto());
        dto.setTextoPregunta(projection.getTextoPregunta());
        dto.setTipoDato(projection.getTipoDato());
        return dto;
    }

    public List<PreguntaSeguridadDto> toPreguntaDtoList(List<PreguntasSeguridadResponse> list) {
        return list.stream().map(this::toPreguntaDto).collect(Collectors.toList());
    }
}
