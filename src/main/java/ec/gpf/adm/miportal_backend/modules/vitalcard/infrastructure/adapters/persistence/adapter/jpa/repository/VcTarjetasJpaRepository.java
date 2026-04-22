package ec.gpf.adm.miportal_backend.modules.vitalcard.infrastructure.adapters.persistence.adapter.jpa.repository;

import ec.gpf.adm.miportal_backend.modules.vitalcard.infrastructure.adapters.persistence.entity.VcTarjetasEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface VcTarjetasJpaRepository extends JpaRepository<VcTarjetasEntity,String> {
    @Query(value="select * from vc_tarjetas where codigo_persona = :codigoPersona and producto_vitalcard= 'VCON' and estado_tarjeta=1",nativeQuery = true)
    public List<VcTarjetasEntity> obtenerListaTarjetasEmpleado(@Param("codigoPersona")Long codigoPersona);
}
