package ec.gpf.adm.miportal_backend.modules.servicios.application.port.out;

import ec.gpf.adm.miportal_backend.modules.servicios.application.dto.CelularesItemsDto;
import ec.gpf.adm.miportal_backend.modules.servicios.domain.model.WfCelularesItem;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Optional;

public interface WfCelularesItemRepositoryPort {
    WfCelularesItem guardar(WfCelularesItem celularesItem);
    Optional<WfCelularesItem> buscarPorCodigo(Long codigoItem, Long codigoCelular);
    void                     eliminar(Long codigoItem, Long codigoCelular);
    List<WfCelularesItem> guardarListaCelularesItem(Iterable<WfCelularesItem> lista);
    Page<CelularesItemsDto> listarCelularesPorPlan(Long codigoItem, Pageable pageable);
    List<CelularesItemsDto>  listarCelularesPorPlan(Long codigoItem);
    void                     actualizarDisponibilidad(Long codigoCabecera, Long codigoItem, Long codigoCelular, String noDisponible);
}
