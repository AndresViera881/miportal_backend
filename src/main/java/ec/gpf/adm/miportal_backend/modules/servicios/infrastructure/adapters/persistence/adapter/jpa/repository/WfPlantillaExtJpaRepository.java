package ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.adapter.jpa.repository;

import ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.entity.WfPlantillaExtraordinariaEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

public interface WfPlantillaExtJpaRepository extends JpaRepository<WfPlantillaExtraordinariaEntity,Long> {
    @Query(value="select * from wf_plantilla_extraordinaria where codigo_plantilla = :codigo_plantilla ",nativeQuery = true)
    public List<WfPlantillaExtraordinariaEntity> buscarBeneficiarios(@Param("codigo_plantilla")Long codigo_plantilla);


    @Query(value="select * from wf_plantilla_extraordinaria where codigo_persona = :codigoPersona ",nativeQuery = true)
    public List<WfPlantillaExtraordinariaEntity> buscarBeneficiariosPorCodigoPersona(@Param("codigoPersona")Long codigoPersona);

    @Transactional
    @Modifying
    @Query(value="delete from wf_plantilla_extraordinaria where codigo_plantilla = :codigo_plantilla ",nativeQuery = true)
    public void eliminarBeneficiario(@Param("codigo_plantilla")Long codigo_plantilla);



    @Transactional
    @Modifying
    @Query(value="delete from wf_plantilla_extraordinaria where codigo_plantilla = :codigo_plantilla and codigo_persona = :codigo_persona ",nativeQuery = true)
    public void eliminarBeneficiarioPersona(@Param("codigo_plantilla")Long codigo_plantilla,@Param("codigo_persona")Long codigo_persona);
}
