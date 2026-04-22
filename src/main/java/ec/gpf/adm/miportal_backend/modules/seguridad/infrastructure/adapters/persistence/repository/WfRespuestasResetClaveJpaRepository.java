package ec.gpf.adm.miportal_backend.modules.seguridad.infrastructure.adapters.persistence.repository;

import ec.gpf.adm.miportal_backend.modules.seguridad.infrastructure.adapters.persistence.adapter.jpa.proyection.PreguntasSeguridadResponse;
import ec.gpf.adm.miportal_backend.modules.seguridad.infrastructure.adapters.persistence.entity.WfRespuestasResetClaveEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

public interface WfRespuestasResetClaveJpaRepository extends JpaRepository<WfRespuestasResetClaveEntity,Long> {

    @Query(value= "select wfrc.codigo, wfrc.codigo_pregunta as codigoPregunta,\n" +
            "wfp.texto_pregunta as textoPregunta," +
            "wfp.tipo_dato as tipoDato,\n " +
            "wfrc.valor_texto as valorTexto \n" +
            "from wf_respuestas_reset_clave wfrc\n" +
            "inner join wf_preguntas_reset_clave wfp\n" +
            "on wfp.codigo=wfrc.codigo_pregunta\n" +
            "where wfrc.nombre_usuario=:nombreUsuario",
            nativeQuery = true)
    List<PreguntasSeguridadResponse> buscarPreguntasPorUsuario(@Param("nombreUsuario") String nombreUsuario);

    @Transactional
    @Modifying
    @Query(value= "delete from wf_respuestas_reset_clave wfrc" +
            "where wfrc.nombre_usuario=:nombreUsuario",
            nativeQuery = true)
    public void eliminarRespuestasSeguridad(@Param("nombreUsuario") String nombreUsuario);

    @Query(value= "select wfrc.codigo, wfrc.codigo_pregunta as codigoPregunta,\n" +
            "wfp.texto_pregunta as textoPregunta," +
            "wfp.tipo_dato as tipoDato,\n " +
            "wfrc.valor_texto as valorTexto \n" +
            "from wf_respuestas_reset_clave wfrc\n" +
            "inner join wf_preguntas_reset_clave wfp\n" +
            "on wfp.codigo=wfrc.codigo_pregunta\n" +
            "where wfrc.nombre_usuario=:nombreUsuario",
            nativeQuery = true)
    List<PreguntasSeguridadResponse> buscarPreguntasPorUsuarioConTexto(@Param("nombreUsuario") String nombreUsuario);
}
