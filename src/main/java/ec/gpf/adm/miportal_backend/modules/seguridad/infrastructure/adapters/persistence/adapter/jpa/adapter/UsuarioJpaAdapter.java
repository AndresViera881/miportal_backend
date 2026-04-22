package ec.gpf.adm.miportal_backend.modules.seguridad.infrastructure.adapters.persistence.adapter.jpa.adapter;

import ec.gpf.adm.miportal_backend.modules.seguridad.application.dto.ColaboradorDto;
import ec.gpf.adm.miportal_backend.modules.seguridad.application.dto.LoginDto;
import ec.gpf.adm.miportal_backend.modules.seguridad.application.dto.UsuarioDetalleDto;
import ec.gpf.adm.miportal_backend.modules.seguridad.application.dto.UsuarioFideicomisoDto;
import ec.gpf.adm.miportal_backend.modules.seguridad.application.ports.out.UsuarioRepositoryPort;
import ec.gpf.adm.miportal_backend.modules.seguridad.infrastructure.adapters.persistence.mapper.UsuarioEntityMapper;
import ec.gpf.adm.miportal_backend.modules.seguridad.infrastructure.adapters.persistence.repository.WfUsuariosJpaRepository;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * Implementa UsuarioRepositoryPort (output port).
 * Es el único punto donde la capa de aplicación toca JPA.
 */
@Component
public class UsuarioJpaAdapter implements UsuarioRepositoryPort {

    private final WfUsuariosJpaRepository jpaRepository;
    private final UsuarioEntityMapper mapper;

    public UsuarioJpaAdapter(WfUsuariosJpaRepository jpaRepository,
                             UsuarioEntityMapper mapper) {
        this.jpaRepository = jpaRepository;
        this.mapper        = mapper;
    }

    @Override
    public UsuarioDetalleDto getUserResponse(String userName) {
        return mapper.toUsuarioDetalleDto(jpaRepository.getUserResponse(userName));
    }

    @Override
    public List<ColaboradorDto> obtenerColaboradorIdentificacion(String identificacion) {
        return mapper.toColaboradorDtoList(jpaRepository.obtenerColaboradorIdentificacion(identificacion));
    }

    @Override
    public UsuarioFideicomisoDto obtenerUsuariosFideicomisoCedula(String cedula) {
        return mapper.toFideicomisoBasicoDto(jpaRepository.obtenerUsuariosFideicomisoCedula(cedula));
    }

    @Override
    public LoginDto buscarUsuario(String nombreUsuario) {
        return mapper.toLoginDto(jpaRepository.buscarUsuario(nombreUsuario));
    }

    @Override
    public List<UsuarioFideicomisoDto> obtenerUsuariosFideicomisoCodigo(Long codigoPlantilla) {
        return mapper.toFideicomisoDtoList(jpaRepository.obtenerUsuariosFideicomisoCodigo(codigoPlantilla));
    }


    @Override
    public Double retornarNetoRecibirNominaOctubre(String identificacion, int mes, int anio) {
        return jpaRepository.retornarNetoRecibirNominaOctubre(identificacion, mes, anio);
    }
}
