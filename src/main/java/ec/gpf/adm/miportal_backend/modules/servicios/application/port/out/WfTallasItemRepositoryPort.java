package ec.gpf.adm.miportal_backend.modules.servicios.application.port.out;

import ec.gpf.adm.miportal_backend.modules.servicios.domain.model.WfTallasItem;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Optional;

public interface WfTallasItemRepositoryPort {
    Page<WfTallasItem> buscarPorItem(Long codigoItem, Pageable pageable);
    List<WfTallasItem> buscarPorCodigosItem(List<Long> codigosItems);
    WfTallasItem          guardar(WfTallasItem tallasItem);
    Optional<WfTallasItem> buscarPorCodigo(Long codigoItem, Long codigoTalla);
    void                  eliminar(Long codigoItem, Long codigoTalla);
}
