package ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.adapter;

import ec.gpf.adm.miportal_backend.modules.servicios.application.dto.CelularesEmpleadosDto;
import ec.gpf.adm.miportal_backend.modules.servicios.application.dto.response.CelularesEmpleadosResponse;
import ec.gpf.adm.miportal_backend.modules.servicios.domain.model.WfCelularesEmpleados;
import ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.entity.WfCelularesEmpleadosEntity;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class WfCelularesEmpleadosMapper {
    // ── Entity → Domain ──────────────────────────────────────────────────────
    public WfCelularesEmpleados toDomain(WfCelularesEmpleadosEntity e) {
        if (e == null) return null;
        WfCelularesEmpleados d = new WfCelularesEmpleados();
        d.setNumeroCelular(e.getNumeroCelular());
        d.setCodigoPersona(e.getCodigoPersona());
        d.setAceptacion(e.getAceptacion());
        d.setFechaAceptacion(e.getFechaAceptacion());
        d.setFechaRenovacion(e.getFechaRenovacion());
        d.setModeloEquipo(e.getModeloEquipo());
        d.setReporte(e.getReporte());
        d.setCodigoEstadoCelular(e.getCodigoEstadoCelular());
        d.setCodigoProveedor(e.getCodigoProveedor());
        d.setUltimoEstadoCelular(e.getUltimoEstadoCelular());
        d.setActivo(e.getActivo());
        d.setUsuarioModificacion(e.getUsuarioModificacion());
        d.setFechaModificacion(e.getFechaModificacion());
        d.setComentario(e.getComentario());
        return d;
    }

    // ── Domain → Entity ──────────────────────────────────────────────────────
    public WfCelularesEmpleadosEntity toEntity(WfCelularesEmpleados d) {
        if (d == null) return null;
        WfCelularesEmpleadosEntity e = new WfCelularesEmpleadosEntity();
        e.setNumeroCelular(d.getNumeroCelular());
        e.setCodigoPersona(d.getCodigoPersona());
        e.setAceptacion(d.getAceptacion());
        e.setFechaAceptacion(d.getFechaAceptacion());
        e.setFechaRenovacion(d.getFechaRenovacion());
        e.setModeloEquipo(d.getModeloEquipo());
        e.setReporte(d.getReporte());
        e.setCodigoEstadoCelular(d.getCodigoEstadoCelular());
        e.setCodigoProveedor(d.getCodigoProveedor());
        e.setUltimoEstadoCelular(d.getUltimoEstadoCelular());
        e.setActivo(d.getActivo());
        e.setUsuarioModificacion(d.getUsuarioModificacion());
        e.setFechaModificacion(d.getFechaModificacion());
        e.setComentario(d.getComentario());
        return e;
    }

    // ── CelularesEmpleadosResponse (projection con JOINs) → Dto ─────────────
    // Las queries nativas hacen JOIN con wf_estados_celular, ab_personas,
    // wf_solicitudes_colaborador para enriquecer los datos
    // NOTA: la response usa getdescripcionUltimoEstado() con 'd' minúscula — respetamos eso
    public CelularesEmpleadosDto toDto(CelularesEmpleadosResponse r) {
        if (r == null) return null;
        CelularesEmpleadosDto dto = new CelularesEmpleadosDto();
        dto.setNumeroCelular(r.getNumeroCelular());
        dto.setCodigoPersona(r.getCodigoPersona());
        dto.setAceptacion(r.getAceptacion());
        dto.setFechaAceptacion(r.getFechaAceptacion());
        dto.setFechaRenovacion(r.getFechaRenovacion());
        dto.setModeloEquipo(r.getModeloEquipo());
        dto.setCodigoEstadoCelular(r.getCodigoEstadoCelular());
        dto.setDescripcionEstadoCelular(r.getDescripcionEstadoCelular());
        dto.setCodigoProveedor(r.getCodigoProveedor());
        dto.setRazonSocialProveedor(r.getRazonSocialProveedor());
        dto.setActivo(r.getActivo());
        dto.setUsuarioModificacion(r.getUsuarioModificacion());
        dto.setFechaModificacion(r.getFechaModificacion());
        dto.setUltimoEstadoCelular(r.getUltimoEstadoCelular());
        dto.setComentario(r.getComentario());
        dto.setDescripcionUltimoEstado(r.getdescripcionUltimoEstado()); // 'd' minúscula en la interface
        dto.setCodigoUltimoEstadoCelular(r.getCodigoUltimoEstadoCelular());
        dto.setCodigoSolicitud(r.getCodigoSolicitud());
        return dto;
    }

    public List<CelularesEmpleadosDto> toDtoList(List<CelularesEmpleadosResponse> list) {
        if (list == null) return List.of();
        return list.stream().map(this::toDto).collect(Collectors.toList());
    }
}
