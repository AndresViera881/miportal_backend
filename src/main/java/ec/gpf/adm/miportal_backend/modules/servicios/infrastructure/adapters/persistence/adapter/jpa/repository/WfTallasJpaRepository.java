package ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.adapter.jpa.repository;


import ec.gpf.adm.miportal_backend.modules.seguridad.infrastructure.adapters.persistence.adapter.jpa.proyection.CatalogoResponse;
import ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.entity.WfTallasEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface WfTallasJpaRepository extends JpaRepository<WfTallasEntity,Long> {
    @Query(value="select * from wf_tallas",nativeQuery = true)
    public Page<WfTallasEntity> listarTallasPorPagina(Pageable pageable);

    @Query(value="select * from wf_tallas where activo='S'",nativeQuery = true)
    public List<WfTallasEntity> listarCatalogoTallas();

    @Query(value="select * from wf_tallas where codigo=COALESCE(:codigo,codigo) " +
            "and descripcion =COALESCE(:descripcion,descripcion) " +
            "and activo in :estadosFiltro order by codigo asc",nativeQuery = true)
    public  Page<CatalogoResponse> buscarFiltrosBusqueda(@Param("codigo")Long codigo,
                                                         @Param("descripcion")String descripcion,
                                                         @Param("estadosFiltro") List<String> estadosFiltro,
                                                         Pageable pageable);
}
