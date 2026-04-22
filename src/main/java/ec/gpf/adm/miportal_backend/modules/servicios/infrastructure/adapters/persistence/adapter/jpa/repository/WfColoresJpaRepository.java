package ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.adapter.jpa.repository;


import ec.gpf.adm.miportal_backend.modules.seguridad.infrastructure.adapters.persistence.adapter.jpa.proyection.CatalogoResponse;
import ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.entity.WfColoresEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface WfColoresJpaRepository extends JpaRepository<WfColoresEntity,Long> {
    @Query(value="select * from wf_colores",nativeQuery = true)
    public Page<WfColoresEntity> listarColoresPorPagina(Pageable pageable);

    @Query(value="select * from wf_colores where activo='S' order by descripcion ",nativeQuery = true)
    public List<CatalogoResponse> listarCatalogoColores();

    @Query(value="select * from wf_colores where codigo=COALESCE(:codigo,codigo) " +
            "and descripcion =COALESCE(:descripcion,descripcion) " +
            "and activo in :estadosFiltro order by codigo asc",nativeQuery = true)
    public  Page<CatalogoResponse> buscarFiltrosBusqueda(@Param("codigo")Long codigo,
                                                         @Param("descripcion")String descripcion,
                                                         @Param("estadosFiltro") List<String> estadosFiltro,
                                                         Pageable pageable);
}
