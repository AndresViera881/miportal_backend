package ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.adapter.jpa.repository;

import ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.entity.WfTallasItemEntity;
import ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.entity.WfTallasItemPK;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface WfTallasItemJpaRepository extends JpaRepository<WfTallasItemEntity, WfTallasItemPK> {
    @Query(value="select * from wf_tallas_item where codigo_item = :codigoItem ",nativeQuery = true)
    public Page<WfTallasItemEntity> buscarPorCodigoItem(@Param("codigoItem")Long codigoItem, Pageable pageable);

    @Query(value="select * from wf_tallas_item where codigo_item = :codigoItem and codigo_talla = :codigoTalla",nativeQuery = true)
    public WfTallasItemEntity buscarPorCodigo(@Param("codigoItem")Long codigoItem, @Param("codigoTalla")Long codigoTalla );

    @Query(value="delete  from wf_tallas_item where codigo_item = :codigoItem and codigo_talla = :codigoTalla ",nativeQuery = true)
    public void eliminar(@Param("codigoItem")Long codigoItem,@Param("codigoTalla")Long codigoTalla );

    @Query(value="select * from wf_tallas_item where codigo_item in :codigosItems",nativeQuery = true)
    public List<WfTallasItemEntity> buscarTallasItemsPorCodigos(@Param("codigosItems") List<Long> codigosItems);
}
