package ec.gpf.adm.miportal_backend.modules.administracionHome.infrastructure.adapters.persistence.entity.mapper;

import ec.gpf.adm.miportal_backend.modules.administracionHome.application.dto.response.AdminHomeResponse;
import ec.gpf.adm.miportal_backend.modules.administracionHome.domain.model.AdminHome;
import ec.gpf.adm.miportal_backend.modules.administracionHome.infrastructure.adapters.persistence.entity.WfAdminHomeEntity;
import org.springframework.stereotype.Component;

/**
 * MAPPER DE INFRAESTRUCTURA
 *
 * Traduce entre la entidad JPA (infraestructura) y el modelo de dominio.
 * Es el único lugar donde convierte "S"/"N" → boolean y viceversa.
 */
@Component
public class AdminHomeEntityMapper {
    /**
     * JPA Entity → Domain
     * Úsalo cuando necesitas los campos @Lob (imagenCard, archivoPdf).
     * Ejemplo: buscarPorCodigo(), guardar()
     */
    public AdminHome toDomain(WfAdminHomeEntity e) {
        return new AdminHome(
                e.getCodigo(),
                e.getCodigoDivision(),
                e.getCodigoPadre(),
                e.getTipoContenedor(),
                e.getNombre(),
                e.getComentario(),
                "S".equalsIgnoreCase(e.getActivo()),
                e.getTipoImagenContenedor(),
                e.getIconoCard(),
                e.getImagenCard(),    // ✅ @Lob disponible
                e.getVistaCard(),
                e.getTipoContenido(),
                e.getUrl(),
                e.getNombrePdf(),
                e.getArchivoPdf(),    // ✅ @Lob disponible
                e.getUsuarioActualizacion(),
                e.getFechaActualizacion()
        );
    }

    /**
     * Proyección JPA → Domain
     * Úsalo en queries nativos que NO seleccionan IMAGEN_CARD ni ARCHIVO_PDF.
     * Ejemplo: buscarFiltrosBusqueda(), buscarPorCodigoDivision(), buscarContenedoresHijos()
     *
     * imagenCard y archivoPdf quedan null intencionalmente — el query no los trae
     * para evitar cargar datos pesados en listados.
     */
    public AdminHome projectionToDomain(AdminHomeResponse p) {
        AdminHome domain = new AdminHome();
        domain.setCodigo(p.getCodigo());
        domain.setCodigoDivision(p.getCodigoDivision());
        domain.setCodigoPadre(p.getCodigoPadre());
        domain.setTipoContenedor(p.getTipoContenedor());
        domain.setNombre(p.getNombre());
        domain.setComentario(p.getComentario());
        domain.setActivo("S".equalsIgnoreCase(p.getActivo())); // "S"/"N" → boolean
        domain.setTipoImagenContenedor(p.getTipoImagenContenedor());
        domain.setIconoCard(p.getIconoCard());
        domain.setVistaCard(p.getVistaCard());
        domain.setTipoContenido(p.getTipoContenido());
        domain.setUrl(p.getUrl());
        domain.setNombrePdf(p.getNombrePdf());
        domain.setUsuarioActualizacion(p.getUsuarioActualizacion());
        domain.setFechaActualizacion(p.getFechaActualizacion());
        // imagenCard = null — no viene en el query de listado
        // archivoPdf = null — no viene en el query de listado
        return domain;
    }

    /**
     * Domain → JPA Entity
     * Úsalo siempre antes de llamar a jpaRepository.save()
     */
    public WfAdminHomeEntity toEntity(AdminHome d) {
        WfAdminHomeEntity e = new WfAdminHomeEntity();
        e.setCodigo(d.getCodigo());
        e.setCodigoDivision(d.getCodigoDivision());
        e.setCodigoPadre(d.getCodigoPadre());
        e.setTipoContenedor(d.getTipoContenedor());
        e.setNombre(d.getNombre());
        e.setComentario(d.getComentario());
        e.setActivo(d.isActivo() ? "S" : "N");        // boolean → "S"/"N"
        e.setTipoImagenContenedor(d.getTipoImagenContenedor());
        e.setIconoCard(d.getIconoCard());
        e.setImagenCard(d.getImagenCard());
        e.setVistaCard(d.getVistaCard());
        e.setTipoContenido(d.getTipoContenido());
        e.setUrl(d.getUrl());
        e.setNombrePdf(d.getNombrePdf());
        e.setArchivoPdf(d.getArchivoPdf());
        e.setUsuarioActualizacion(d.getUsuarioActualizacion());
        e.setFechaActualizacion(d.getFechaActualizacion());
        return e;
    }
}
