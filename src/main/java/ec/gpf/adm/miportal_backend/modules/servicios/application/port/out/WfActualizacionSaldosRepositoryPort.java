package ec.gpf.adm.miportal_backend.modules.servicios.application.port.out;

import ec.gpf.adm.miportal_backend.modules.servicios.application.dto.ActualizacionSaldosDto;
import ec.gpf.adm.miportal_backend.modules.servicios.domain.model.WfActualizacionSaldos;

import java.util.List;

public interface WfActualizacionSaldosRepositoryPort {
    WfActualizacionSaldos guardar(WfActualizacionSaldos saldos);
    List<WfActualizacionSaldos> guardarLista(List<WfActualizacionSaldos> lista);
    List<ActualizacionSaldosDto>    buscarNulosActualizacionSaldos();
    List<ActualizacionSaldosDto>    buscarDuplicadosActualizacionSaldos();
    List<ActualizacionSaldosDto>    buscarCodigosNoExistenteRegFid();
    List<ActualizacionSaldosDto>    buscarCodigosNoExistentesMovFid();
    void                            eliminarDatosActualizacionSaldos();
    void                            actualizarSaldos();
    void                            actualizarRegistroFideicomiso();
    void                            borrarUltimoMovimiento(String fechaMovimiento);
    void                            actualizarMovimientosFideicomiso();
    void                            borrarActualizarSaldos(String codigo);
}
