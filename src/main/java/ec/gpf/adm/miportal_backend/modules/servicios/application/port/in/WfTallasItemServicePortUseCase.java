package ec.gpf.adm.miportal_backend.modules.servicios.application.port.in;

import ec.gpf.adm.miportal_backend.modules.servicios.domain.model.WfTallasItem;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface WfTallasItemServicePortUseCase {
    Page<WfTallasItem> buscarPorItem(Long codigoItem, Pageable pageable);
    List<WfTallasItem> buscarPorCodigosItem(List<Long> codigosItems);
    WfTallasItem        guardar(WfTallasItem tallasItem);
    WfTallasItem        buscarPorCodigo(Long codigoItem, Long codigoTalla);
    void                eliminar(Long codigoItem, Long codigoTalla);
}
