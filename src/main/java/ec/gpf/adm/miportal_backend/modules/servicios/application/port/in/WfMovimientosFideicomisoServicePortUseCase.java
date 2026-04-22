package ec.gpf.adm.miportal_backend.modules.servicios.application.port.in;

import ec.gpf.adm.miportal_backend.modules.servicios.domain.model.WfMovimientosFideicomiso;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface WfMovimientosFideicomisoServicePortUseCase {
    Page<WfMovimientosFideicomiso> buscarPorCodigoPersona(Long codigoPersona, Pageable pageable);
    WfMovimientosFideicomiso        buscarUltimoRegistro(Long codigoPersona);
    WfMovimientosFideicomiso        guardar(WfMovimientosFideicomiso movimiento);
    List<WfMovimientosFideicomiso> guardarLista(List<WfMovimientosFideicomiso> lista);
    Long                            cantidadAportaciones(Long codigoPersona);
}
