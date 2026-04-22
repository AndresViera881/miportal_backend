package ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.adapter.jpa.mapper;

import ec.gpf.adm.miportal_backend.modules.servicios.domain.model.WfArchivosSolicitud;
import ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.entity.WfArchivosSolicitudEntity;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class WfArchivosSolicitudMapper {
    public WfArchivosSolicitud toDomain(WfArchivosSolicitudEntity e) {
        if (e == null) return null;
        WfArchivosSolicitud d = new WfArchivosSolicitud();
        d.setCodigo(e.getCodigo());
        d.setMimeType(e.getMimeType());
        d.setFileName(e.getFileName());
        d.setFullFileName(e.getFullFileName());
        d.setTitulo(e.getTitulo());
        d.setDescripcion(e.getDescripcion());
        d.setFechaCreacion(e.getFechaCreacion());
        d.setNombreUsuario(e.getNombreUsuario());
        d.setContenido(e.getContenido());
        d.setTamano(e.getTamano());
        d.setCodigoSolicitudColaborador(e.getCodigoSolicitudColaborador());
        d.setArchivoEmergente(e.getArchivoEmergente());
        d.setCodigoDocumento(e.getCodigoDocumento());
        d.setValidacionSolicitud(e.getValidacionSolicitud());
        d.setUsuarioValidacion(e.getUsuarioValidacion());
        return d;
    }

    public WfArchivosSolicitudEntity toEntity(WfArchivosSolicitud d) {
        if (d == null) return null;
        WfArchivosSolicitudEntity e = new WfArchivosSolicitudEntity();
        e.setCodigo(d.getCodigo());
        e.setMimeType(d.getMimeType());
        e.setFileName(d.getFileName());
        e.setFullFileName(d.getFullFileName());
        e.setTitulo(d.getTitulo());
        e.setDescripcion(d.getDescripcion());
        e.setFechaCreacion(d.getFechaCreacion());
        e.setNombreUsuario(d.getNombreUsuario());
        e.setContenido(d.getContenido());
        e.setTamano(d.getTamano());
        e.setCodigoSolicitudColaborador(d.getCodigoSolicitudColaborador());
        e.setArchivoEmergente(d.getArchivoEmergente());
        e.setCodigoDocumento(d.getCodigoDocumento());
        e.setValidacionSolicitud(d.getValidacionSolicitud());
        e.setUsuarioValidacion(d.getUsuarioValidacion());
        return e;
    }

    public List<WfArchivosSolicitud> toDomainList(List<WfArchivosSolicitudEntity> list) {
        if (list == null) return List.of();
        return list.stream().map(this::toDomain).collect(Collectors.toList());
    }

}
