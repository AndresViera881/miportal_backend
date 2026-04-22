package ec.gpf.adm.miportal_backend.modules.servicios.application.services;

import ec.gpf.adm.miportal_backend.modules.servicios.application.dto.ActualizacionSaldosDto;
import ec.gpf.adm.miportal_backend.modules.servicios.application.port.in.WfActualizacionSaldosServicePortUseCase;
import ec.gpf.adm.miportal_backend.modules.servicios.application.port.out.WfActualizacionSaldosRepositoryPort;
import ec.gpf.adm.miportal_backend.modules.servicios.domain.model.WfActualizacionSaldos;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class WfActualizacionSaldosService implements WfActualizacionSaldosServicePortUseCase {

    private final WfActualizacionSaldosRepositoryPort repositoryPort;

    public WfActualizacionSaldosService(WfActualizacionSaldosRepositoryPort repositoryPort) {
        this.repositoryPort = repositoryPort;
    }

    @Override
    public WfActualizacionSaldos guardar(WfActualizacionSaldos saldos) {
        return repositoryPort.guardar(saldos);
    }

    @Override
    public List<WfActualizacionSaldos> guardarLista(List<WfActualizacionSaldos> lista) {
        return repositoryPort.guardarLista(lista);
    }

    @Override
    public List<ActualizacionSaldosDto> buscarNulosActualizacionSaldos() {
        return repositoryPort.buscarNulosActualizacionSaldos();
    }

    @Override
    public List<ActualizacionSaldosDto> buscarDuplicadosActualizacionSaldos() {
        return repositoryPort.buscarDuplicadosActualizacionSaldos();
    }

    @Override
    public List<ActualizacionSaldosDto> buscarCodigosNoExistenteRegFid() {
        return repositoryPort.buscarCodigosNoExistenteRegFid();
    }

    @Override
    public List<ActualizacionSaldosDto> buscarCodigosNoExistentesMovFid() {
        return repositoryPort.buscarCodigosNoExistentesMovFid();
    }

    @Override
    public void eliminarDatosActualizacionSaldos() {
        repositoryPort.eliminarDatosActualizacionSaldos();
    }

    @Override
    public void actualizarSaldos() {
        repositoryPort.actualizarSaldos();
    }

    @Override
    public void actualizarRegistroFideicomiso() {
        repositoryPort.actualizarRegistroFideicomiso();
    }

    @Override
    public void borrarUltimoMovimiento(String fechaMovimiento) {
        repositoryPort.borrarUltimoMovimiento(fechaMovimiento);
    }

    @Override
    public void actualizarMovimientosFideicomiso() {
        repositoryPort.actualizarMovimientosFideicomiso();
    }

    @Override
    public void borrarActualizarSaldos(String codigo) {
        repositoryPort.borrarActualizarSaldos(codigo);
    }
}
