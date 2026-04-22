package ec.gpf.adm.miportal_backend.modules.servicios.application.services;

import ec.gpf.adm.miportal_backend.modules.servicios.application.dto.CelularesEmpleadosDto;
import ec.gpf.adm.miportal_backend.modules.servicios.application.port.in.WfCelularesEmpleadosServicePortUseCase;
import ec.gpf.adm.miportal_backend.modules.servicios.application.port.out.WfCelularesEmpleadosRepositoryPort;
import ec.gpf.adm.miportal_backend.modules.servicios.domain.model.WfCelularesEmpleados;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

@Service
public class WfCelularesEmpleadosService implements WfCelularesEmpleadosServicePortUseCase {

    private final WfCelularesEmpleadosRepositoryPort repositoryPort;

    public WfCelularesEmpleadosService(WfCelularesEmpleadosRepositoryPort repositoryPort) {
        this.repositoryPort = repositoryPort;
    }

    @Override public List<CelularesEmpleadosDto> listarLineasPorCodigoPersona(Long cp) {
        return repositoryPort.listarLineasPorCodigoPersona(cp);
    }
    @Override public List<CelularesEmpleadosDto>  listarPorCodigoPersona(Long cp) {
        return repositoryPort.listarPorCodigoPersona(cp);
    }
    @Override public List<CelularesEmpleadosDto>  listarTodosPorCodigoPersona(Long cp) {
        return repositoryPort.listarTodosPorCodigoPersona(cp);
    }
    @Override public WfCelularesEmpleados guardar(WfCelularesEmpleados c) {
        return repositoryPort.guardar(c);
    }
    @Override public WfCelularesEmpleados consultarPorNumero(String n) {
        return repositoryPort.consultarPorNumero(n).orElse(null);
    }
    @Override public void modificarEstadoCelular(Long cp, String nc) {
        repositoryPort.modificarEstadoCelular(cp, nc);
    }
    @Override public void cambiaraPrepagoPorAdmin(Date fc, String uc, String mc, String nc) {
        repositoryPort.cambiaraPrepagoPorAdmin(fc, uc, mc, nc);
    }
    @Override public void eliminarNumeroCelular(Long cp, String nc) {
        repositoryPort.eliminarNumeroCelular(cp, nc);
    }
}
