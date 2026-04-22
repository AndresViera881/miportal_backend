package ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.adapter.jpa.repository;


import ec.gpf.adm.miportal_backend.modules.seguridad.infrastructure.adapters.persistence.adapter.jpa.proyection.CatalogoResponse;
import ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.entity.WfCelularesEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface WfCelularesJpaRepository extends JpaRepository<WfCelularesEntity, Long> {
    @Query(value="select * from wf_celulares order by codigo",nativeQuery = true)
    public Page<CatalogoResponse> listarCelularesPorPagina(Pageable pageable);

    @Query(value="select * from wf_celulares where activo = 'S' order by descripcion",nativeQuery = true)
    public List<CatalogoResponse> listarCatalogoCelulares();

    @Query(value="select * from wf_celulares where codigo=COALESCE(:codigo,codigo) " +
            "and descripcion =COALESCE(:descripcion,descripcion) " +
            "and activo in :estadosFiltro order by codigo asc",nativeQuery = true)
    public  Page<CatalogoResponse> buscarFiltrosBusqueda(@Param("codigo")Long codigo,
                                                         @Param("descripcion")String descripcion,
                                                         @Param("estadosFiltro") List<String> estadosFiltro,
                                                         Pageable pageable);

    @Query(value="select * from wf_celulares where codigo in :codigosCelulares",nativeQuery = true)
    public List<CatalogoResponse> buscarCelularesPorListaCodigos(@Param("codigosCelulares") List<Long> codigosCelulares);

    @Query(value="select * from wf_celulares where codigo in :codigosCelulares",nativeQuery = true)
    public List<WfCelularesEntity> listarCelularesPorlistaCodigosEntity(@Param("codigosCelulares") List<Long> codigosCelulares);
}
