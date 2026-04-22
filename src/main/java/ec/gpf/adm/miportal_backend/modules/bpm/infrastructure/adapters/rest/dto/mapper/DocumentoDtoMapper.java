package ec.gpf.adm.miportal_backend.modules.bpm.infrastructure.adapters.rest.dto.mapper;

import ec.gpf.adm.miportal_backend.modules.bpm.application.dto.DocumentoArchivoDto;
import ec.gpf.adm.miportal_backend.modules.bpm.application.dto.DocumentoCatalogoDto;
import ec.gpf.adm.miportal_backend.modules.bpm.domain.model.WfDocumento;
import ec.gpf.adm.miportal_backend.modules.bpm.infrastructure.adapters.rest.dto.request.DocumentoRequest;
import ec.gpf.adm.miportal_backend.modules.bpm.infrastructure.adapters.rest.dto.response.DocumentoArchivoResponseDto;
import ec.gpf.adm.miportal_backend.modules.bpm.infrastructure.adapters.rest.dto.response.DocumentoCatalogoResponseDto;
import ec.gpf.adm.miportal_backend.modules.bpm.infrastructure.adapters.rest.dto.response.DocumentoResponseDto;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Component;

import java.util.Arrays;
import java.util.Base64;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Mapper REST del módulo BPM — traduce entre DTOs HTTP y modelos de dominio.
 *
 * Responsabilidades:
 *  1. DocumentoRequest → WfDocumento  (entrada: decodifica Base64 aquí, no en el controller)
 *  2. WfDocumento      → DocumentoResponseDto        (salida individual)
 *  3. DocumentoArchivoDto → DocumentoArchivoResponseDto  (salida listado filtros)
 *  4. DocumentoCatalogoDto → DocumentoCatalogoResponseDto (salida catálogo)
 *  5. DocumentoFiltrosRequest: convierte estados "S,N" → List<String>
 * La decodificación/codificación Base64 vive AQUÍ porque es una preocupación
 * del transporte HTTP — el dominio trabaja con byte[], no con Strings Base64.
 */
@Component
public class DocumentoDtoMapper {
    // ── Request → Domain ─────────────────────────────────────────────────────

    /**
     * Construye un WfDocumento desde el request de guardar.
     * Decodifica base64 → byte[] si viene contenido.
     *
     * @param request DTO de entrada del controller
     * @return dominio listo para pasar al use case
     */
    public WfDocumento toDomain(DocumentoRequest request) {
        if (request == null) return null;

        WfDocumento domain = new WfDocumento();
        domain.setCodigoProceso(request.getCodigoProceso());
        domain.setDescripcion(request.getDescripcion());
        domain.setMimeType(request.getMimeType());
        domain.setFileName(request.getFileName());
        domain.setUsuarioCreacion(request.getUsuarioCreacion());
        domain.setTipoDocumento(request.getTipoDocumento());
        domain.setDirigidoA(request.getDirigidoA());
        domain.setExtensionesPermitidas(request.getExtensionesPermitidas());
        domain.setComentario(request.getComentario());
        domain.setActivo(request.getActivo());
        domain.setObligatorio(request.getObligatorio());

        // Decodificación Base64 → byte[] (antes vivía en el controller)
        // Acepta "data:application/pdf;base64,JVBERi..." y "JVBERi..." (sin prefijo)
        if (request.getBase64() != null && !request.getBase64().isBlank()) {
            String[] parts = request.getBase64().split(",");
            domain.setContenido(Base64.getDecoder().decode(parts[parts.length - 1]));
        }

        return domain;
    }

    /**
     * Aplica los campos del request sobre un dominio existente (para actualizar).
     * Preserva el código y la fechaCreacion del registro original.
     *
     * @param request datos nuevos
     * @param existente dominio cargado de BD
     * @return dominio actualizado listo para save()
     */
    public WfDocumento applyUpdate(DocumentoRequest request, WfDocumento existente) {
        if (request == null || existente == null) return existente;

        existente.setCodigoProceso(request.getCodigoProceso());
        existente.setDescripcion(request.getDescripcion());
        existente.setMimeType(request.getMimeType());
        existente.setFileName(request.getFileName());
        existente.setUsuarioCreacion(request.getUsuarioCreacion());
        existente.setTipoDocumento(request.getTipoDocumento());
        existente.setDirigidoA(request.getDirigidoA());
        existente.setExtensionesPermitidas(request.getExtensionesPermitidas());
        existente.setComentario(request.getComentario());
        existente.setActivo(request.getActivo());
        existente.setObligatorio(request.getObligatorio());

        if (request.getBase64() != null && !request.getBase64().isBlank()) {
            String[] parts = request.getBase64().split(",");
            existente.setContenido(Base64.getDecoder().decode(parts[parts.length - 1]));
        }

        return existente;
    }

    // Domain → Response DTO

    /**
     * Convierte WfDocumento → DocumentoResponseDto.
     * Codifica byte[] contenido → Base64 si existe.
     */
    public DocumentoResponseDto toResponseDto(WfDocumento domain) {
        if (domain == null) return null;

        DocumentoResponseDto dto = new DocumentoResponseDto();
        dto.setCodigo(domain.getCodigo());
        dto.setCodigoProceso(domain.getCodigoProceso());
        dto.setDescripcion(domain.getDescripcion());
        dto.setMimeType(domain.getMimeType());
        dto.setFileName(domain.getFileName());
        dto.setFechaCreacion(domain.getFechaCreacion());
        dto.setUsuarioCreacion(domain.getUsuarioCreacion());
        dto.setTipoDocumento(domain.getTipoDocumento());
        dto.setDirigidoA(domain.getDirigidoA());
        dto.setExtensionesPermitidas(domain.getExtensionesPermitidas());
        dto.setComentario(domain.getComentario());
        dto.setActivo(domain.getActivo());
        dto.setObligatorio(domain.getObligatorio());

        // byte[] → Base64 para el frontend (solo si hay contenido)
        if (domain.getContenido() != null && domain.getContenido().length > 0) {
            dto.setBase64(Base64.getEncoder().encodeToString(domain.getContenido()));
        } else if (domain.getBase64() != null) {
            // Caso generarDocumento: el service ya pone el base64 generado por DocTemplater
            dto.setBase64(domain.getBase64());
        }

        return dto;
    }

    /**
     * Convierte Page<WfDocumento> → Page<DocumentoResponseDto>.
     * Preserva metadata de paginación (totalElements, totalPages, etc.).
     */
    public Page<DocumentoResponseDto> toResponseDtoPage(Page<WfDocumento> page) {
        return page.map(this::toResponseDto);
    }

    // ── DocumentoArchivoDto → DocumentoArchivoResponseDto ────────────────────

    /**
     * Convierte el DTO enriquecido del listado filtrado en su DTO de respuesta REST.
     * Codifica byte[] contenido → Base64 si existe.
     */
    public DocumentoArchivoResponseDto toArchivoResponseDto(DocumentoArchivoDto dto) {
        if (dto == null) return null;

        DocumentoArchivoResponseDto response = new DocumentoArchivoResponseDto();
        response.setArchivoEmergente(dto.getArchivoEmergente());
        response.setCodigo(dto.getCodigo());
        response.setCodigoProceso(dto.getCodigoProceso());
        response.setCodigoDocumento(dto.getCodigoDocumento());
        response.setCodigoSolicitudColaborador(dto.getCodigoSolicitudColaborador());
        response.setDescripcion(dto.getDescripcion());
        response.setComentario(dto.getComentario());
        response.setDirigidoA(dto.getDirigidoA());
        response.setDescripcionDocumento(dto.getDescripcionDocumento());
        response.setFechaCreacion(dto.getFechaCreacion());
        response.setFileName(dto.getFileName());
        response.setFullFileName(dto.getFullFileName());
        response.setMimeType(dto.getMimeType());
        response.setTipoDocumento(dto.getTipoDocumento());
        response.setNombreUsuario(dto.getNombreUsuario());
        response.setUsuarioCreacion(dto.getUsuarioCreacion());
        response.setExtensionesPermitidas(dto.getExtensionesPermitidas());
        response.setValidacionSolicitud(dto.getValidacionSolicitud());
        response.setUsuarioValidacion(dto.getUsuarioValidacion());
        response.setActivo(dto.getActivo());
        response.setObligatorio(dto.getObligatorio());

        if (dto.getContenido() != null && dto.getContenido().length > 0) {
            response.setBase64(Base64.getEncoder().encodeToString(dto.getContenido()));
        }

        return response;
    }

    public Page<DocumentoArchivoResponseDto> toArchivoResponseDtoPage(Page<DocumentoArchivoDto> page) {
        return page.map(this::toArchivoResponseDto);
    }

    // ── DocumentoCatalogoDto → DocumentoCatalogoResponseDto ──────────────────

    public DocumentoCatalogoResponseDto toCatalogoResponseDto(DocumentoCatalogoDto dto) {
        if (dto == null) return null;
        return new DocumentoCatalogoResponseDto(
                dto.getCodigo(),
                dto.getCodigoProceso(),
                dto.getDescripcion()
        );
    }

    public List<DocumentoCatalogoResponseDto> toCatalogoResponseDtoList(List<DocumentoCatalogoDto> dtos) {
        if (dtos == null) return List.of();
        return dtos.stream()
                .filter(d -> d != null)
                .map(this::toCatalogoResponseDto)
                .collect(Collectors.toList());
    }

    // ── Helper: estados "S,N" → List<String> ─────────────────────────────────

    /**
     * Convierte el string de estados separado por coma en una lista.
     * Centralizado aquí para no repetir lógica en el controller.
     *
     * @param estados "S", "N" o "S,N"
     * @return ["S"], ["N"] o ["S","N"]
     */
    public List<String> parseEstados(String estados) {
        if (estados == null || estados.isBlank()) return List.of("S", "N");
        return Arrays.stream(estados.split(","))
                .map(String::trim)
                .filter(s -> !s.isBlank())
                .collect(Collectors.toList());
    }
}
