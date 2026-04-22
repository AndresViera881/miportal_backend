package ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.adapter.jpa.repository;


import ec.gpf.adm.miportal_backend.modules.seguridad.infrastructure.adapters.persistence.adapter.jpa.proyection.CatalogoResponse;
import ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.entity.WfEstadosCelularEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface WfEstadosCelularJpaRepository extends JpaRepository<WfEstadosCelularEntity, Long> {
    @Query(value="select * from wf_estados_celular",nativeQuery = true)
    public Page<WfEstadosCelularEntity> listarEstadosCelularPorPagina(Pageable pageable);

    @Query(value="select * from wf_estados_celular where estado='S'",nativeQuery = true)
    public List<CatalogoResponse> listarCatalogoEstadosCelular();
}
