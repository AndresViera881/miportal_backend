package ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.adapter.jpa.repository;

import ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.entity.WfCambiosEstadoSolicitudPKEntity;
import ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.entity.WfCambiosEstadosSolicitudEntity;
import ec.gpf.adm.miportal_backend.modules.servicios.application.dto.response.CambiosEstadosSolicitudResponse;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface WfCambiosEstadosSolicitudJpaRepository extends JpaRepository<WfCambiosEstadosSolicitudEntity, WfCambiosEstadoSolicitudPKEntity> {
    @Query(value="select * from wf_cambios_estado_solicitud where codigo_solicitud_colaborador = :codigo_solicitud_colaborador ",nativeQuery = true)
    public List<WfCambiosEstadosSolicitudEntity> buscarEstadosSolicitud(@Param("codigo_solicitud_colaborador")Long codigo_solicitud_colaborador);

    @Query(value="select * from wf_cambios_estado_solicitud where codigo_solicitud_colaborador in :codigosSolicitudes order by fecha  asc",nativeQuery = true)
    public List<WfCambiosEstadosSolicitudEntity> buscarcambiosEstadoSolicitudes(List<Long> codigosSolicitudes);

    @Query(value="select ces.codigo_solicitud_colaborador as codigoSolicitudColaborador,\n" +
            "ces.codigo, ces.codigo_estado_solicitud as codigoEstadosolicitud,es.descripcion as descripcionEstado, \n" +
            "ces.nombre_usuario as nombreUsuario,\n" +
            "ces.fecha, ces.comentario\n" +
            "from wf_cambios_estado_solicitud ces\n" +
            "inner join wf_estados_solicitud es\n" +
            "on es.codigo= ces.codigo_estado_solicitud\n" +
            "where ces.codigo_solicitud_colaborador = :codigoSolicitudColaborador order by ces.fecha",nativeQuery = true)
    public List<CambiosEstadosSolicitudResponse> buscarEstadosSolicitudResponse(@Param("codigoSolicitudColaborador")Long codigoSolicitudColaborador);
}
