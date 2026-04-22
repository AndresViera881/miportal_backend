package ec.gpf.adm.miportal_backend.modules.servicios.application.port.out;

import ec.gpf.adm.miportal_backend.modules.servicios.application.dto.CelularesEmpleadosDto;
import ec.gpf.adm.miportal_backend.modules.servicios.domain.model.WfCelularesEmpleados;

import java.util.Date;
import java.util.List;
import java.util.Optional;

public interface WfCelularesEmpleadosRepositoryPort {
    List<CelularesEmpleadosDto> listarLineasPorCodigoPersona(Long codigoPersona);
    List<CelularesEmpleadosDto>    listarPorCodigoPersona(Long codigoPersona);
    List<CelularesEmpleadosDto>    listarTodosPorCodigoPersona(Long codigoPersona);
    WfCelularesEmpleados guardar(WfCelularesEmpleados celularesEmpleados);
    Optional<WfCelularesEmpleados> consultarPorNumero(String numero);
    void                           modificarEstadoCelular(Long codigoPersona, String numeroCelular);
    void                           cambiaraPrepagoPorAdmin(Date fechaCancelacion, String usuarioCancelacion, String motivoCancelacion, String numeroCelular);
    void                           eliminarNumeroCelular(Long codigoPersona, String numeroCelular);
}
