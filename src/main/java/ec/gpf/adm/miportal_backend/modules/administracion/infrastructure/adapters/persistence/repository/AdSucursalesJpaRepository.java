package ec.gpf.adm.miportal_backend.modules.administracion.infrastructure.adapters.persistence.repository;

import ec.gpf.adm.miportal_backend.modules.administracion.infrastructure.adapters.persistence.entity.AdSucursalesEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface AdSucursalesJpaRepository extends JpaRepository<AdSucursalesEntity,Long> {
    @Query(value="select * from ad_sucursales where empresa = :empresa ",nativeQuery = true)
    public List<AdSucursalesEntity> buscarPorEmpresa(@Param("empresa")Long empresa);
}
