package ec.gpf.adm.miportal_backend.modules.administracionHome.application.mapper;

import ec.gpf.adm.miportal_backend.modules.administracionHome.application.dto.request.AdminHomeRequest;
import ec.gpf.adm.miportal_backend.modules.administracionHome.application.dto.response.AdminHomeResponse;
import ec.gpf.adm.miportal_backend.modules.administracionHome.application.dto.response.AdminHomeResponseDto;
import ec.gpf.adm.miportal_backend.modules.administracionHome.domain.model.AdminHome;
import org.springframework.stereotype.Component;

import java.util.Base64;

/**
 * Mapper entre el modelo de dominio y los DTOs de la capa de aplicación/web.
 *
 * Dos responsabilidades claras:
 * 1. AdminHomeRequest  → AdminHome  (entrada: construir dominio desde el request)
 * 2. AdminHome         → AdminHomeResponse (salida: incluye conversión a Base64)
 */
@Component
public class AdminHomeMapper {
    /** Domain → Response DTO (incluye conversión byte[] → Base64) */
    public AdminHomeResponseDto toResponse(AdminHome domain) {
        AdminHomeResponseDto response = new AdminHomeResponseDto();

        response.setCodigo(domain.getCodigo());
        response.setCodigoDivision(domain.getCodigoDivision());
        response.setCodigoPadre(domain.getCodigoPadre());
        response.setTipoContenedor(domain.getTipoContenedor());
        response.setNombre(domain.getNombre());
        response.setComentario(domain.getComentario());
        response.setActivo(domain.isActivo());
        response.setTipoImagenContenedor(domain.getTipoImagenContenedor());
        response.setIconoCard(domain.getIconoCard());
        response.setVistaCard(domain.getVistaCard());
        response.setTipoContenido(domain.getTipoContenido());
        response.setUrl(domain.getUrl());
        response.setNombrePdf(domain.getNombrePdf());
        response.setUsuarioActualizacion(domain.getUsuarioActualizacion());
        response.setFechaActualizacion(domain.getFechaActualizacion());

        // Conversión Base64 — solo ocurre si hay datos
        if (domain.getImagenCard() != null && domain.getImagenCard().length > 0) {
            response.setBase64Imagen(Base64.getEncoder().encodeToString(domain.getImagenCard()));
        }
        if (domain.getArchivoPdf() != null && domain.getArchivoPdf().length > 0) {
            response.setBase64Archivo(Base64.getEncoder().encodeToString(domain.getArchivoPdf()));
        }

        return response;
    }

    /** Request DTO → Domain (construcción desde datos de entrada) */
    public AdminHome toDomain(AdminHomeRequest request) {
        AdminHome domain = new AdminHome();
        domain.setCodigoDivision(request.getCodigoDivision());
        domain.setCodigoPadre(request.getCodigoPadre());
        domain.setTipoContenedor(request.getTipoContenedor());
        domain.setNombre(request.getNombre());
        domain.setComentario(request.getComentario());
        domain.setActivo("S".equalsIgnoreCase(request.getActivo()));
        domain.setTipoImagenContenedor(request.getTipoImagenContenedor());
        domain.setIconoCard(request.getIconoCard());
        domain.setVistaCard(request.getVistaCard());
        domain.setTipoContenido(request.getTipoContenido());
        domain.setUrl(request.getUrl());
        domain.setNombrePdf(request.getNombrePdf());

        // Decodificación base64 → byte[] (lógica que antes vivía en el controller)
        if (request.getBase64Imagen() != null) {
            String[] parts = request.getBase64Imagen().split(",");
            domain.setImagenCard(Base64.getDecoder().decode(parts[parts.length - 1]));
        }
        if (request.getBase64Archivo() != null) {
            String[] parts = request.getBase64Archivo().split(",");
            domain.setArchivoPdf(Base64.getDecoder().decode(parts[parts.length - 1]));
        }

        return domain;
    }
}
