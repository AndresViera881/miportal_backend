package ec.gpf.adm.miportal_backend.modules.administracion.infrastructure.adapters.persistence.repository;

import ec.gpf.adm.miportal_backend.modules.administracion.infrastructure.adapters.persistence.entity.AdProvinciasEntity;
import ec.gpf.adm.miportal_backend.modules.administracion.application.dto.response.CatalogoResponse;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface AdProvinciasJpaRepository extends JpaRepository<AdProvinciasEntity,String> {
    @Query(value="select * from ad_provincias",nativeQuery = true)
    public List<CatalogoResponse> listarProvincias();
}
