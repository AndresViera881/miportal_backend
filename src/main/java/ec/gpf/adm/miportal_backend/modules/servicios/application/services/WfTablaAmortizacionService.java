package ec.gpf.adm.miportal_backend.modules.servicios.application.services;

import ec.gpf.adm.miportal_backend.modules.servicios.application.port.in.WfTablaAmortizacionServicePortUseCase;
import ec.gpf.adm.miportal_backend.modules.servicios.application.port.out.WfTablasAmortizacionRepositoryPort;
import ec.gpf.adm.miportal_backend.modules.servicios.domain.model.WfTablasAmortizacion;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class WfTablaAmortizacionService implements WfTablaAmortizacionServicePortUseCase {

    private final WfTablasAmortizacionRepositoryPort repositoryPort;

    public WfTablaAmortizacionService(WfTablasAmortizacionRepositoryPort repositoryPort) {
        this.repositoryPort = repositoryPort;
    }

    @Override
    public List<WfTablasAmortizacion> buscarTodo() {
        return repositoryPort.buscarTodo();
    }

    @Override
    public WfTablasAmortizacion guardar(WfTablasAmortizacion amortizacion) {
        return repositoryPort.guardar(amortizacion);
    }


}
