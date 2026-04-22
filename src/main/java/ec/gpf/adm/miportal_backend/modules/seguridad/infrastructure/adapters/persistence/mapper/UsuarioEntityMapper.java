package ec.gpf.adm.miportal_backend.modules.seguridad.infrastructure.adapters.persistence.mapper;

import ec.gpf.adm.miportal_backend.modules.seguridad.application.dto.ColaboradorDto;
import ec.gpf.adm.miportal_backend.modules.seguridad.application.dto.LoginDto;
import ec.gpf.adm.miportal_backend.modules.seguridad.application.dto.UsuarioDetalleDto;
import ec.gpf.adm.miportal_backend.modules.seguridad.application.dto.UsuarioFideicomisoDto;
import ec.gpf.adm.miportal_backend.modules.seguridad.domain.model.Usuario;
import ec.gpf.adm.miportal_backend.modules.seguridad.infrastructure.adapters.persistence.adapter.jpa.proyection.*;
import ec.gpf.adm.miportal_backend.modules.seguridad.infrastructure.adapters.persistence.entity.WfUsuariosEntity;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class UsuarioEntityMapper {
    // ── Entity ↔ Domain ───────────────────────────────────────────────────

    public Usuario toDomain(WfUsuariosEntity entity) {
        if (entity == null) return null;
        Usuario domain = new Usuario();
        domain.setNombreUsuario(entity.getNombreUsuario());
        domain.setCodigoPersona(entity.getCodigoPersona());
        domain.setFechaCreacion(entity.getFechaCreacion());
        domain.setActivo(entity.getActivo());
        domain.setEmail(entity.getEmail());
        if (entity.getAbPersonas() != null) {
            domain.setIdentificacion(entity.getAbPersonas().getIdentificacion());
            domain.setPrimerApellido(entity.getAbPersonas().getPrimerApellido());
            domain.setSegundoApellido(entity.getAbPersonas().getSegundoApellido());
            domain.setPrimerNombre(entity.getAbPersonas().getPrimerNombre());
            domain.setSegundoNombre(entity.getAbPersonas().getSegundoNombre());
        }
        return domain;
    }

    public WfUsuariosEntity toEntity(Usuario domain) {
        if (domain == null) return null;
        WfUsuariosEntity entity = new WfUsuariosEntity();
        entity.setNombreUsuario(domain.getNombreUsuario());
        entity.setCodigoPersona(domain.getCodigoPersona());
        entity.setFechaCreacion(domain.getFechaCreacion());
        entity.setActivo(domain.getActivo());
        entity.setEmail(domain.getEmail());
        return entity;
    }

    // ── Projection → DTO ──────────────────────────────────────────────────

    public UsuarioDetalleDto toUsuarioDetalleDto(ResponseUsuarios p) {
        if (p == null) return null;
        UsuarioDetalleDto dto = new UsuarioDetalleDto();
        dto.setCodigo(p.getCodigo());
        dto.setIdentificacion(p.getIdentificacion());
        dto.setNombres(p.getNombres());
        dto.setSexo(p.getSexo());
        dto.setEstadoCivil(p.getEstadoCivil());
        dto.setNombreUsuario(p.getNombreUsuario());
        dto.setCodigoCentroCosto(p.getCodigoCentroCosto());
        dto.setDescripcionCentroCosto(p.getDescripcionCentroCosto());
        dto.setCodigoEmpresa(p.getCodigoEmpresa());
        dto.setNombreEmpresa(p.getNombreEmpresa());
        dto.setFechaIngreso(p.getFechaIngreso());
        dto.setDescripcionCargo(p.getDescripcionCargo());
        dto.setFechaAntiguedad(p.getFechaAntiguedad());
        dto.setNivelFemsa(p.getNivelFemsa());
        dto.setSupervisorRh(p.getSupervisorRh());
        dto.setNetoRecibir(p.getNetoRecibir());
        dto.setCodigoSucursal(p.getCodigoSucursal());
        dto.setNombreSucursal(p.getNombreSucursal());
        dto.setNombreCiudad(p.getNombreCiudad());
        dto.setRazonSocial(p.getRazonSocial());
        dto.setIdEmpresa(p.getIdEmpresa());
        dto.setCodigoRegionalSap(p.getCodigoRegionalSap());
        dto.setDescripcionRegional(p.getDescripcionRegional());
        dto.setCodigoMarca(p.getCodigoMarca());
        dto.setDescripcionMarca(p.getDescripcionMarca());
        dto.setRegional(p.getRegional());
        return dto;
    }

    public LoginDto toLoginDto(LoginResponse p) {
        if (p == null) return null;
        return new LoginDto(p.getNombreUsuario(), p.getCodigoPersona(), p.getIdentificacion());
    }

    public ColaboradorDto toColaboradorDto(ColaboradorResponse p) {
        if (p == null) return null;
        ColaboradorDto dto = new ColaboradorDto();
        dto.setCodigoPersona(p.getCodigoPersona());
        dto.setNombres(p.getNombres());
        dto.setCodigoEmpresa(p.getCodigoEmpresa());
        dto.setNombreEmpresa(p.getNombreEmpresa());
        dto.setEstado(p.getEstado());
        return dto;
    }

    public List<ColaboradorDto> toColaboradorDtoList(List<ColaboradorResponse> list) {
        return list.stream().map(this::toColaboradorDto).collect(Collectors.toList());
    }

    public UsuarioFideicomisoDto toFideicomisoDto(UsuarioFideicomisoProjection p) {
        if (p == null) return null;
        UsuarioFideicomisoDto dto = new UsuarioFideicomisoDto();
        dto.setCodigo(p.getCodigo());
        dto.setNombres(p.getNombres());
        dto.setIdentificacion(p.getIdentificacion());
        dto.setMonto(p.getMonto());
        dto.setPlazo(p.getPlazo());
        dto.setCuota(p.getCuota());
        dto.setInteres(p.getInteres());
        dto.setCodigoMotivoPrestamo(p.getCodigoMotivoPrestamo());
        return dto;
    }

    public UsuarioFideicomisoDto toFideicomisoBasicoDto(UsuarioFideicomisoBasicoProjection p) {
        if (p == null) return null;

        UsuarioFideicomisoDto dto = new UsuarioFideicomisoDto();
        dto.setCodigo(p.getCodigo());
        dto.setNombres(p.getNombres());
        dto.setIdentificacion(p.getIdentificacion());
        return dto;
    }

    public List<UsuarioFideicomisoDto> toFideicomisoDtoList(List<UsuarioFideicomisoProjection> list) {
        return list.stream().map(this::toFideicomisoDto).collect(Collectors.toList());
    }
}
