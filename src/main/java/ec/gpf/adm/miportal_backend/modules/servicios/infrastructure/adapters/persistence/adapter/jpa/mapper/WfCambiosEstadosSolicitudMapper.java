package ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.adapter.jpa.mapper;

import ec.gpf.adm.miportal_backend.modules.servicios.application.dto.CambiosEstadosSolicitudDto;
import ec.gpf.adm.miportal_backend.modules.servicios.application.dto.response.CambiosEstadosSolicitudResponse;
import ec.gpf.adm.miportal_backend.modules.servicios.domain.model.WfCambiosEstadoSolicitudPK;
import ec.gpf.adm.miportal_backend.modules.servicios.domain.model.WfCambiosEstadosSolicitud;
import ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.entity.WfCambiosEstadoSolicitudPKEntity;
import ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.entity.WfCambiosEstadosSolicitudEntity;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class WfCambiosEstadosSolicitudMapper {

    public WfCambiosEstadosSolicitud toDomain(WfCambiosEstadosSolicitudEntity e) {
        if (e == null) return null;
        WfCambiosEstadosSolicitud d = new WfCambiosEstadosSolicitud();
        if (e.getId() != null) {
            WfCambiosEstadoSolicitudPK pk = new WfCambiosEstadoSolicitudPK();
            pk.setCodigoSolicitudColaborador(e.getId().getCodigoSolicitudColaborador());
            pk.setCodigo(e.getId().getCodigo());
            d.setId(pk);
        }
        d.setCodigoEstadoSolicitud(e.getCodigoEstadoSolicitud());
        d.setNombreUsuario(e.getNombreUsuario());
        d.setFecha(e.getFecha());
        d.setComentario(e.getComentario());
        return d;
    }

    public WfCambiosEstadosSolicitudEntity toEntity(WfCambiosEstadosSolicitud d) {
        if (d == null) return null;
        WfCambiosEstadosSolicitudEntity e = new WfCambiosEstadosSolicitudEntity();
        if (d.getId() != null) {
            WfCambiosEstadoSolicitudPKEntity pk = new WfCambiosEstadoSolicitudPKEntity();
            pk.setCodigoSolicitudColaborador(d.getId().getCodigoSolicitudColaborador());
            pk.setCodigo(d.getId().getCodigo());
            e.setId(pk);
        }
        e.setCodigoEstadoSolicitud(d.getCodigoEstadoSolicitud());
        e.setNombreUsuario(d.getNombreUsuario());
        e.setFecha(d.getFecha());
        e.setComentario(d.getComentario());
        return e;
    }

    // CambiosEstadosSolicitudResponse viene del JOIN con wf_estados_solicitud
    // para obtener descripcionEstado — campo enriquecido para el frontend
    public CambiosEstadosSolicitudDto toDto(CambiosEstadosSolicitudResponse r) {
        if (r == null) return null;
        CambiosEstadosSolicitudDto dto = new CambiosEstadosSolicitudDto();
        dto.setCodigo(r.getCodigo());
        dto.setCodigoSolicitudColaborador(r.getCodigoSolicitudColaborador());
        dto.setCodigoEstadoSolicitud(r.getCodigoEstadoSolicitud());
        dto.setNombreUsuario(r.getNombreUsuario());
        dto.setDescripcionEstado(r.getDescripcionEstado()); // del JOIN
        dto.setFecha(r.getFecha());
        dto.setComentario(r.getComentario());
        return dto;
    }

    public List<WfCambiosEstadosSolicitud> toDomainList(List<WfCambiosEstadosSolicitudEntity> list) {
        if (list == null) return List.of();
        return list.stream().map(this::toDomain).collect(Collectors.toList());
    }

    public List<CambiosEstadosSolicitudDto> toDtoList(List<CambiosEstadosSolicitudResponse> list) {
        if (list == null) return List.of();
        return list.stream().map(this::toDto).collect(Collectors.toList());
    }

}
