package ec.gpf.adm.miportal_backend.modules.administracionHome.infrastructure.adapters.persistence.repository;

import ec.gpf.adm.miportal_backend.modules.administracionHome.infrastructure.adapters.persistence.entity.WfAdminHomeEntity;
import ec.gpf.adm.miportal_backend.modules.administracionHome.application.dto.response.AdminHomeResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

public interface WfAdminHomeJpaRepository extends JpaRepository<WfAdminHomeEntity,Long> {
    @Query(value="select wfah.codigo,wfah.codigo_division as codigoDivision,wfah.codigo_padre as codigoPadre, " +
            "wfah.tipo_contenedor as tipoContenedor, wfah.nombre, wfah.comentario,wfah.activo, " +
            "wfah.tipo_imagen_contenedor as tipoImagenContenedor, wfah.icono_card as iconoCard, " +
            "wfah.tipo_contenido as tipoContenido, wfah.url as url,wfah.vista_card as vistaCard, wfah.nombre_pdf as nombrePdf, " +
            "wfah.usuario_actualizacion as usuarioActualizacion, wfah.fecha_actualizacion as fechaActualizacion " +
            "from wf_admin_home wfah where tipo_contenedor=COALESCE(:tipo,tipo_contenedor) " +
            "and activo in :estadosFiltro order by codigo asc",nativeQuery = true)
    public Page<AdminHomeResponse> buscarFiltrosBusqueda(@Param("tipo")String tipo,
                                                         @Param("estadosFiltro") List<String> estadosFiltro,
                                                         Pageable pageable);

    @Query(value="select wfah.codigo, wfah.codigo_division as codigoDivision,wfah.nombre, wfah.icono_card as iconoCard, wfah.activo, " +
            "wfah.tipo_contenido as tipoContenido, wfah.url, wfah.tipo_contenedor as tipoContenedor, wfah.codigo_padre as codigoPadre, " +
            "wfah.tipo_imagen_contenedor as tipoImagenContenedor, wfah.comentario, wfah.tipo_contenido as tipoContenido,wfah.vista_card as vistaCard," +
            "wfah.nombre_pdf as nombrePdf \n" +
            "from wf_admin_home wfah " +
            "where wfah.codigo_division= :codigoDivision",nativeQuery = true)
    public List<AdminHomeResponse> buscarPorTipoContenedorCodigoDivision(@Param("codigoDivision")Long codigoDivision);

    @Query(value="select wfah.codigo, wfah.codigo_division as codigoDivision,wfah.nombre, wfah.icono_card as iconoCard," +
            "wfah.tipo_contenido as tipoContenido, wfah.url, wfah.tipo_contenedor as tipoContenedor, wfah.codigo_padre as codigoPadre, " +
            "wfah.tipo_imagen_contenedor as tipoImagenContenedor, wfah.comentario,wfah.activo,wfah.vista_card as vistaCard, wfah.nombre_pdf as nombrePdf \n" +
            "from wf_admin_home wfah " +
            "where wfah.codigo_padre= :codigoPadre",nativeQuery = true)
    public List<AdminHomeResponse> buscarContenedoresHijos(@Param("codigoPadre")Long codigoPadre);

    @Modifying
    @Transactional
    @Query(value="delete from wf_admin_home wfah " +
            "where wfah.codigo_division= :codigoDivision",nativeQuery = true)
    public void deleteContenedoresInternos(@Param("codigoDivision")Long codigoDivision);
}
