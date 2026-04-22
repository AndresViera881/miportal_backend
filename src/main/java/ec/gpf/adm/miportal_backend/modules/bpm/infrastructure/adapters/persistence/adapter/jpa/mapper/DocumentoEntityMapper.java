package ec.gpf.adm.miportal_backend.modules.bpm.infrastructure.adapters.persistence.adapter.jpa.mapper;

import ec.gpf.adm.miportal_backend.modules.bpm.application.dto.DocumentoArchivoDto;
import ec.gpf.adm.miportal_backend.modules.bpm.application.dto.DocumentoCatalogoDto;
import ec.gpf.adm.miportal_backend.modules.bpm.domain.model.WfDocumento;
import ec.gpf.adm.miportal_backend.modules.bpm.infrastructure.adapters.persistence.adapter.jpa.entity.WfDocumentosEntity;
import ec.gpf.adm.miportal_backend.modules.bpm.infrastructure.adapters.persistence.adapter.jpa.projection.ArchivoResponse;
import ec.gpf.adm.miportal_backend.modules.bpm.infrastructure.adapters.persistence.adapter.jpa.projection.CatalogoDocumentoResponse;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class DocumentoEntityMapper {
    // ── Entity ↔ Domain ───────────────────────────────────────────────────

    public WfDocumento toDomain(WfDocumentosEntity entity) {
        if (entity == null) return null;
        WfDocumento domain = new WfDocumento();
        domain.setCodigo(entity.getCodigo());
        domain.setCodigoProceso(entity.getCodigoProceso());
        domain.setContenido(entity.getContenido());
        domain.setDescripcion(entity.getDescripcion());
        domain.setMimeType(entity.getMimeType());
        domain.setFileName(entity.getFileName());
        domain.setFechaCreacion(entity.getFechaCreacion());
        domain.setUsuarioCreacion(entity.getUsuarioCreacion());
        domain.setTipoDocumento(entity.getTipoDocumento());
        domain.setDirigidoA(entity.getDirigidoA());
        domain.setExtensionesPermitidas(entity.getExtensionesPermitidas());
        domain.setComentario(entity.getComentario());
        domain.setActivo(entity.getActivo());
        domain.setObligatorio(entity.getObligatorio());
        domain.setBase64(entity.getBase64());
        return domain;
    }

    public WfDocumentosEntity toEntity(WfDocumento domain) {
        if (domain == null) return null;
        WfDocumentosEntity entity = new WfDocumentosEntity();
        entity.setCodigo(domain.getCodigo());
        entity.setCodigoProceso(domain.getCodigoProceso());
        entity.setContenido(domain.getContenido());
        entity.setDescripcion(domain.getDescripcion());
        entity.setMimeType(domain.getMimeType());
        entity.setFileName(domain.getFileName());
        // fechaCreacion NO se mapea — la setea @PrePersist en la entidad
        entity.setUsuarioCreacion(domain.getUsuarioCreacion());
        entity.setTipoDocumento(domain.getTipoDocumento());
        entity.setDirigidoA(domain.getDirigidoA());
        entity.setExtensionesPermitidas(domain.getExtensionesPermitidas());
        entity.setComentario(domain.getComentario());
        entity.setActivo(domain.getActivo());
        entity.setObligatorio(domain.getObligatorio());
        entity.setBase64(domain.getBase64());
        return entity;
    }

    public List<WfDocumento> toDomainList(List<WfDocumentosEntity> entities) {
        if (entities == null) return List.of();
        return entities.stream().map(this::toDomain).collect(Collectors.toList());
    }

    // Preserva metadata de paginación (totalElements, totalPages, etc.)
    public Page<WfDocumento> toDomainPage(Page<WfDocumentosEntity> page) {
        return page.map(this::toDomain);
    }

    // ── Projection → DTO ──────────────────────────────────────────────────

    public DocumentoCatalogoDto toCatalogoDto(CatalogoDocumentoResponse projection) {
        if (projection == null) return null;
        DocumentoCatalogoDto dto = new DocumentoCatalogoDto();
        dto.setCodigo(projection.getCodigo());
        dto.setCodigoProceso(projection.getCodigoProceso());
        dto.setDescripcion(projection.getDescripcion());
        return dto;
    }

    public List<DocumentoCatalogoDto> toCatalogoDtoList(List<CatalogoDocumentoResponse> projections) {
        return projections.stream().map(this::toCatalogoDto).collect(Collectors.toList());
    }

    public DocumentoArchivoDto toArchivoDto(ArchivoResponse projection) {
        if (projection == null) return null;
        DocumentoArchivoDto dto = new DocumentoArchivoDto();
        dto.setArchivoEmergente(projection.getArchivoEmergente());
        dto.setCodigo(projection.getCodigo());
        dto.setCodigoProceso(projection.getCodigoProceso());
        dto.setCodigoDocumento(projection.getCodigoDocumento());
        dto.setCodigoSolicitudColaborador(projection.getCodigoSolicitudColaborador());
        dto.setDescripcion(projection.getDescripcion());
        dto.setComentario(projection.getComentario());
        dto.setDirigidoA(projection.getDirigidoA());
        dto.setDescripcionDocumento(projection.getDescripcionDocumento());
        dto.setFechaCreacion(projection.getFechaCreacion());
        dto.setFileName(projection.getFileName());
        dto.setFullFileName(projection.getFullFileName());
        dto.setMimeType(projection.getMimeType());
        dto.setTipoDocumento(projection.getTipoDocumento());
        dto.setNombreUsuario(projection.getNombreUsuario());
        dto.setUsuarioCreacion(projection.getUsuarioCreacion());
        dto.setExtensionesPermitidas(projection.getExtensionesPermitidas());
        dto.setValidacionSolicitud(projection.getValidacionSolicitud());
        dto.setUsuarioValidacion(projection.getUsuarioValidacion());
        dto.setActivo(projection.getActivo());
        dto.setObligatorio(projection.getObligatorio());
        dto.setContenido(projection.getContenido());
        return dto;
    }

    public Page<DocumentoArchivoDto> toArchivoDtoPage(Page<ArchivoResponse> page) {
        return page.map(this::toArchivoDto);
    }
}
