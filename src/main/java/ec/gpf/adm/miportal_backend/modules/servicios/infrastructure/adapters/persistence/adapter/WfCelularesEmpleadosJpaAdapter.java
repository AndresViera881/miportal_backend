package ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.adapter;

import ec.gpf.adm.miportal_backend.modules.servicios.application.dto.CelularesEmpleadosDto;
import ec.gpf.adm.miportal_backend.modules.servicios.application.port.out.WfCelularesEmpleadosRepositoryPort;
import ec.gpf.adm.miportal_backend.modules.servicios.domain.model.WfCelularesEmpleados;
import ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.adapter.jpa.repository.WfCelularesEmpleadosJpaRepository;
import org.springframework.stereotype.Component;

import java.util.Date;
import java.util.List;
import java.util.Optional;

@Component
public class WfCelularesEmpleadosJpaAdapter implements WfCelularesEmpleadosRepositoryPort {

    private final WfCelularesEmpleadosJpaRepository jpaRepository;
    private final WfCelularesEmpleadosMapper mapper;

    public WfCelularesEmpleadosJpaAdapter(WfCelularesEmpleadosJpaRepository jpaRepository,
                                          WfCelularesEmpleadosMapper mapper) {
        this.jpaRepository = jpaRepository;
        this.mapper = mapper;
    }

    // Query compleja con sub-select para obtener solo la última fecha de entrega
    // por línea celular activa del colaborador
    @Override
    public List<CelularesEmpleadosDto> listarLineasPorCodigoPersona(Long codigoPersona) {
        return mapper.toDtoList(jpaRepository.listarLineasPorCodigoPersona(codigoPersona));
    }

    // Query con JOIN simple — todos los celulares activos del colaborador
    @Override
    public List<CelularesEmpleadosDto> listarPorCodigoPersona(Long codigoPersona) {
        return mapper.toDtoList(jpaRepository.listarPorCodigoPersona(codigoPersona));
    }

    // Query con JOIN — todos los celulares (activos e inactivos) del colaborador
    @Override
    public List<CelularesEmpleadosDto> listarTodosPorCodigoPersona(Long codigoPersona) {
        return mapper.toDtoList(jpaRepository.listarTodosPorCodigoPersona(codigoPersona));
    }

    @Override
    public WfCelularesEmpleados guardar(WfCelularesEmpleados celularesEmpleados) {
        return mapper.toDomain(jpaRepository.save(mapper.toEntity(celularesEmpleados)));
    }

    // PK es String (numeroCelular) — findById funciona igual
    @Override
    public Optional<WfCelularesEmpleados> consultarPorNumero(String numero) {
        return Optional.ofNullable(
                mapper.toDomain(jpaRepository.consultarPorNumero(numero)));
    }

    // UPDATE nativo — setea código_estado_celular=6 (prepago)
    @Override
    public void modificarEstadoCelular(Long codigoPersona, String numeroCelular) {
        jpaRepository.modificarEstadoCelular(codigoPersona, numeroCelular);
    }

    // UPDATE nativo — cambio a prepago por desvinculación, actualiza múltiples campos
    @Override
    public void cambiaraPrepagoPorAdmin(Date fechaCancelacion, String usuarioCancelacion,
                                        String motivoCancelacion, String numeroCelular) {
        jpaRepository.cambiaraPrepagoPorAdmin(fechaCancelacion, usuarioCancelacion,
                motivoCancelacion, numeroCelular);
    }

    // DELETE nativo por codigoPersona + numeroCelular
    @Override
    public void eliminarNumeroCelular(Long codigoPersona, String numeroCelular) {
        jpaRepository.eliminarCelularEmpleado(codigoPersona, numeroCelular);
    }
}
