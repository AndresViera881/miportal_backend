package ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.adapter.jpa.repository;

import ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.entity.WfNumbersRaffleEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

public interface WfNumbersRaffleJpaRepository extends JpaRepository<WfNumbersRaffleEntity,Long> {
    @Query(value="SELECT * FROM WF_NUMBERS_RAFFLE WHERE CODIGO_PERSONA=:codigo_persona AND CODIGO_SOLICITUD=:codigo_solicitud order by codigo",nativeQuery = true)
    public List<WfNumbersRaffleEntity> buscarNumerosPorCodigoPersona(
            @Param("codigo_solicitud")Long codigo_solicitud,
            @Param("codigo_persona")Long codigo_persona);

    @Transactional
    @Modifying
    @Query(value="UPDATE WF_NUMBERS_RAFFLE SET ESTADO=:estado,USUARIO_ACTUALIZACION=:usuario_actualizacion, FECHA_ACTUALIZACION=sysdate WHERE CODIGO_PERSONA=:codigo_persona",nativeQuery = true)
    public void actualizarEstadoNumero(@Param("codigo_persona")Long codigo_persona,
                                       @Param("usuario_actualizacion")String usuario_actualizacion,
                                       @Param("estado")String estado);
}
