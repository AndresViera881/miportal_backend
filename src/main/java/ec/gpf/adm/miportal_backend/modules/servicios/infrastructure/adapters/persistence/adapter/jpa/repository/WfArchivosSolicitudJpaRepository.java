package ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.adapter.jpa.repository;

import ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.adapter.jpa.projection.ResponseArchivosProjection;
import ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.entity.WfArchivosSolicitudEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

public interface WfArchivosSolicitudJpaRepository extends JpaRepository<WfArchivosSolicitudEntity,Long> {
    /**
     * Buscar los archivos correspondientes a la solicitud del colaborador
     * @param codigo_solicitud_colaborador
     * @return
     */
    @Query(value="select * from wf_archivos_solicitud where codigo_solicitud_colaborador = :codigo_solicitud_colaborador ",nativeQuery = true)
    public List<WfArchivosSolicitudEntity> buscarArchivosPorCodigoSolicitudColaborador(@Param("codigo_solicitud_colaborador") Long codigo_solicitud_colaborador);


    @Query(value="select ar.archivo_emergente as archivoEmergente,ar.codigo, ar.codigo_documento as codigoDocumento, ar.codigo_solicitud_colaborador as codigoSolicitudColaborador, ar.descripcion, " +
            "ar.fecha_creacion as fechaCreacion, ar.fileName,ar.full_fileName as fullFileName,ar.mime_type as mimeType,ar.nombre_usuario as nombreUsuario, ar.validacion_solicitud as validacionSolicitud," +
            "ar.usuario_validacion as usuarioValidacion,  " +
            "d.descripcion as  descripcionDocumento, d.tipo_documento as tipoDocumento " +
            "from wf_archivos_solicitud ar " +
            "inner join wf_documentos d " +
            "on ar.codigo_documento=d.codigo " +
            "where codigo_solicitud_colaborador = :codigo_solicitud_colaborador ",nativeQuery = true)
    public List<ResponseArchivosProjection> buscarArchivosPorCodigoSolicitud(@Param("codigo_solicitud_colaborador") Long codigo_solicitud_colaborador);


    @Query(value="select * " +
            "from wf_archivos_solicitud  " +
            "where codigo in :listaCodigos",nativeQuery = true)
    public List<WfArchivosSolicitudEntity> buscarContenidoListaCodigo(@Param("listaCodigos") List<String> listaCodigos);

    @Transactional
    @Modifying
    @Query(value="delete from wf_archivos_solicitud where codigo_solicitud_colaborador  = :codigo_solicitud_colaborador ",nativeQuery = true)
    public void borrarArchivosSolicitud(@Param("codigo_solicitud_colaborador") Long codigo_solicitud_colaborador);

    @Transactional
    @Modifying
    @Query(value="update wf_archivos_solicitud set validacion_solicitud = :revalidacion, usuario_validacion = :usuarioValidacion where codigo in :codigos",nativeQuery = true)
    public void actualizarValidacionArchivos(@Param("codigos") List<Long> codigos,@Param("revalidacion") String revalidacion,@Param("usuarioValidacion") String usuarioValidacion );

    @Transactional
    @Modifying
    @Query(value="update wf_archivos_solicitud set validacion_solicitud = :validacion, usuario_validacion = :usuarioValidacion where codigo = :codigo",nativeQuery = true)
    public void validarArchivos(@Param("codigo") Long codigo,@Param("validacion") String validacion,@Param("usuarioValidacion") String usuarioValidacion );
}
