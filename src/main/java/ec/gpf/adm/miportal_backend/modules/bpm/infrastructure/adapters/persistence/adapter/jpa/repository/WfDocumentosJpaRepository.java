package ec.gpf.adm.miportal_backend.modules.bpm.infrastructure.adapters.persistence.adapter.jpa.repository;

import ec.gpf.adm.miportal_backend.modules.bpm.infrastructure.adapters.persistence.adapter.jpa.entity.WfDocumentosEntity;
import ec.gpf.adm.miportal_backend.modules.bpm.infrastructure.adapters.persistence.adapter.jpa.projection.ArchivoResponse;
import ec.gpf.adm.miportal_backend.modules.bpm.infrastructure.adapters.persistence.adapter.jpa.projection.CatalogoDocumentoResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

public interface WfDocumentosJpaRepository extends JpaRepository<WfDocumentosEntity,Long> {

    @Query(value = "SELECT CODIGO, CODIGO_PROCESO, DESCRIPCION, COMENTARIO, FECHA_CREACION, " +
            "FILE_NAME, MIME_TYPE, TIPO_DOCUMENTO, USUARIO_CREACION, DIRIGIDO_A, " +
            "ACTIVO, OBLIGATORIO, null CONTENIDO, EXTENSIONES_PERMITIDAS " +
            "FROM WF_DOCUMENTOS WHERE CODIGO_PROCESO = :codigoProceso", nativeQuery = true)
    Page<WfDocumentosEntity> listarPorProcesoSinContenido(Pageable pageable, @Param("codigoProceso") Long codigoProceso);

    @Query(value = "select codigo, codigo_proceso as codigoProceso, descripcion " +
            "from wf_documentos where codigo_proceso = :codigoProceso and activo='S'",
            nativeQuery = true)
    List<CatalogoDocumentoResponse> buscarCatalogoDocumentos(
            @Param("codigoProceso") Long codigoProceso);

    @Transactional
    @Modifying
    @Query(value = "delete from wf_documentos where codigo = :codigo", nativeQuery = true)
    void borrarPorCodigo(@Param("codigo") Long codigo);

    @Query(value = "select CODIGO, CODIGO_PROCESO, DESCRIPCION, COMENTARIO, FECHA_CREACION, " +
            "FILE_NAME, MIME_TYPE, DIRIGIDO_A, EXTENSIONES_PERMITIDAS, " +
            "TIPO_DOCUMENTO, USUARIO_CREACION, ACTIVO, OBLIGATORIO, null contenido " +
            "from wf_documentos " +
            "where CODIGO_PROCESO = :codigoProceso " +
            "and DIRIGIDO_A = COALESCE(:dirigidoA, DIRIGIDO_A) " +
            "and ACTIVO = 'S'", nativeQuery = true)
    Page<WfDocumentosEntity> listarSinContenido(
            Pageable pageable,
            @Param("codigoProceso") Long codigoProceso,
            @Param("dirigidoA") String dirigidoA);

    @Query(value = "select wfd.codigo, wfd.codigo_proceso as codigoProceso, " +
            "wfd.descripcion, wfd.dirigido_a as dirigidoA, " +
            "wfd.fecha_creacion as fechaCreacion, wfd.file_name as fileName, " +
            "wfd.mime_type as mimeType, wfd.tipo_documento as tipoDocumento, " +
            "wfd.usuario_creacion as usuarioCreacion, " +
            "wfd.extensiones_permitidas as extensionesPermitidas, " +
            "wfd.comentario, wfd.activo, wfd.obligatorio " +
            "from wf_documentos wfd " +
            "where wfd.codigo_proceso = :codigoProceso " +
            "and wfd.codigo = COALESCE(:codigo, wfd.codigo) " +
            "and wfd.descripcion = COALESCE(:descripcion, wfd.descripcion) " +
            "and wfd.activo in :estadosFiltro " +
            "order by codigo asc", nativeQuery = true)
    Page<ArchivoResponse> buscarDocumentosPorFiltros(
            @Param("codigoProceso") Long codigoProceso,
            @Param("codigo") Long codigo,
            @Param("descripcion") String descripcion,
            @Param("estadosFiltro") List<String> estadosFiltro,
            Pageable pageable);
}
