package ec.gpf.adm.miportal_backend.modules.servicios.application.services;

import ec.gpf.adm.miportal_backend.modules.servicios.application.port.in.WfMovimientosFideicomisoServicePortUseCase;
import ec.gpf.adm.miportal_backend.modules.servicios.application.port.out.WfMovimientosFideicomisoRepositoryPort;
import ec.gpf.adm.miportal_backend.modules.servicios.domain.model.WfMovimientosFideicomiso;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class WfMovimientosFideicomisoService implements WfMovimientosFideicomisoServicePortUseCase {

    private final WfMovimientosFideicomisoRepositoryPort repositoryPort;

    public WfMovimientosFideicomisoService(WfMovimientosFideicomisoRepositoryPort repositoryPort) {
        this.repositoryPort = repositoryPort;
    }

    @Override
    public Page<WfMovimientosFideicomiso> buscarPorCodigoPersona(Long codigoPersona, Pageable pageable) {
        return repositoryPort.buscarPorCodigoPersona(codigoPersona, pageable);
    }

    @Override
    public WfMovimientosFideicomiso buscarUltimoRegistro(Long codigoPersona) {
        return repositoryPort.buscarUltimoRegistro(codigoPersona).orElse(null);
    }

    @Override
    public WfMovimientosFideicomiso guardar(WfMovimientosFideicomiso movimiento) {
        return repositoryPort.guardar(movimiento);
    }

    @Override
    public List<WfMovimientosFideicomiso> guardarLista(List<WfMovimientosFideicomiso> lista) {
        return repositoryPort.guardarLista(lista);
    }

    @Override
    public Long cantidadAportaciones(Long codigoPersona) {
        return repositoryPort.cantidadAportaciones(codigoPersona);
    }
}
