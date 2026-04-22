package ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.adapter;

import ec.gpf.adm.miportal_backend.modules.servicios.application.dto.ResponseArchivosDto;
import ec.gpf.adm.miportal_backend.modules.servicios.domain.model.WfArchivosSolicitud;
import ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.adapter.jpa.projection.ResponseArchivosProjection;
import ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.entity.WfArchivosSolicitudEntity;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class WfArchivosSolicitudMapper {
    // Entity → Domain
    public WfArchivosSolicitud toDomain(WfArchivosSolicitudEntity e) {
        if (e == null) return null;
        WfArchivosSolicitud d = new WfArchivosSolicitud();
        d.setCodigo(e.getCodigo());
        d.setMimeType(e.getMimeType());
        d.setFileName(e.getFileName());
        d.setFullFileName(e.getFullFileName());
        d.setTitulo(e.getTitulo());
        d.setDescripcion(e.getDescripcion());
        d.setFechaCreacion(e.getFechaCreacion()); // seteada por @PrePersist
        d.setNombreUsuario(e.getNombreUsuario());
        d.setContenido(e.getContenido());          // @Lob byte[]
        d.setTamano(e.getTamano());
        d.setTamanoConFormato(e.getTamanoConFormato()); // @Transient
        d.setCodigoSolicitudColaborador(e.getCodigoSolicitudColaborador());
        d.setArchivoEmergente(e.getArchivoEmergente());
        d.setCodigoDocumento(e.getCodigoDocumento());
        d.setValidacionSolicitud(e.getValidacionSolicitud());
        d.setUsuarioValidacion(e.getUsuarioValidacion());
        d.setDescripcionDocumento(e.getDescripcionDocumento()); // @Transient
        d.setBase64(e.getBase64());                             // @Transient
        return d;
    }

    // Domain → Entity
    public WfArchivosSolicitudEntity toEntity(WfArchivosSolicitud d) {
        if (d == null) return null;
        WfArchivosSolicitudEntity e = new WfArchivosSolicitudEntity();
        e.setCodigo(d.getCodigo());
        e.setMimeType(d.getMimeType());
        e.setFileName(d.getFileName());
        e.setFullFileName(d.getFullFileName());
        e.setTitulo(d.getTitulo());
        e.setDescripcion(d.getDescripcion());
        // fechaCreacion NO se mapea: @PrePersist la asigna automáticamente
        e.setNombreUsuario(d.getNombreUsuario());
        e.setContenido(d.getContenido());
        e.setTamano(d.getTamano());
        e.setTamanoConFormato(d.getTamanoConFormato());
        e.setCodigoSolicitudColaborador(d.getCodigoSolicitudColaborador());
        e.setArchivoEmergente(d.getArchivoEmergente());
        e.setCodigoDocumento(d.getCodigoDocumento());
        e.setValidacionSolicitud(d.getValidacionSolicitud());
        e.setUsuarioValidacion(d.getUsuarioValidacion());
        e.setDescripcionDocumento(d.getDescripcionDocumento());
        e.setBase64(d.getBase64());
        return e;
    }

    // ResponseArchivosProjection (JOIN con wf_documentos) → ResponseArchivosDto
    // La query JOIN devuelve descripcionDocumento, tipoDocumento y otros campos
    // del documento que no existen en la entity principal
    public ResponseArchivosDto toDto(ResponseArchivosProjection r) {
        if (r == null) return null;
        ResponseArchivosDto dto = new ResponseArchivosDto();
        dto.setArchivoEmergente(r.getarchivoEmergente()); // 'a' minúscula en la interface
        dto.setCodigo(r.getCodigo());
        dto.setCodigoProceso(r.getCodigoProceso());
        dto.setCodigoDocumento(r.getCodigoDocumento());
        dto.setCodigoSolicitudColaborador(r.getCodigoSolicitudColaborador());
        dto.setDescripcion(r.getDescripcion());
        dto.setComentario(r.getComentario());
        dto.setDirigidoA(r.getDirigidoA());
        dto.setDescripcionDocumento(r.getDescripcionDocumento());
        dto.setFechaCreacion(r.getFechaCreacion());
        dto.setFileName(r.getFileName());
        dto.setFullFileName(r.getFullFileName());
        dto.setMimeType(r.getMimeType());
        dto.setTipoDocumento(r.getTipoDocumento());
        dto.setNombreUsuario(r.getNombreUsuario());
        dto.setUsuarioCreacion(r.getUsuarioCreacion());
        dto.setExtensionesPermitidas(r.getExtensionesPermitidas());
        dto.setValidacionSolicitud(r.getvalidacionSolicitud()); // 'v' minúscula en la interface
        dto.setUsuarioValidacion(r.getUsuarioValidacion());
        dto.setActivo(r.getActivo());
        dto.setObligatorio(r.getObligatorio());
        dto.setContenido(r.getContenido());
        return dto;
    }

    public List<WfArchivosSolicitud> toDomainList(List<WfArchivosSolicitudEntity> list) {
        if (list == null) return List.of();
        return list.stream().map(this::toDomain).collect(Collectors.toList());
    }

    public List<ResponseArchivosDto> toDtoList(List<ResponseArchivosProjection> list) {
        if (list == null) return List.of();
        return list.stream().map(this::toDto).collect(Collectors.toList());
    }
}
