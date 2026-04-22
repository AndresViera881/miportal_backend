package ec.gpf.adm.miportal_backend.modules.seguridad.infrastructure.rest.dto.mapper;

import ec.gpf.adm.miportal_backend.modules.ab.domain.model.AbImagen;
import ec.gpf.adm.miportal_backend.modules.ab.domain.model.AbImagenId;
import ec.gpf.adm.miportal_backend.modules.seguridad.application.dto.*;
import ec.gpf.adm.miportal_backend.modules.seguridad.infrastructure.rest.dto.request.FotografiaRequest;
import ec.gpf.adm.miportal_backend.modules.seguridad.infrastructure.rest.dto.response.*;
import org.springframework.stereotype.Component;

import java.util.Base64;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Mapper REST del módulo seguridad para entidades de usuario.
 */
@Component
public class UsuarioDtoMapper {

    // ── UsuarioDetalle ────────────────────────────────────────────────────

    /**
     * Enriquece UsuarioDetalleDto con la cantidad de celulares calculada.
     * Centraliza el método helper que antes vivía en el controller.
     */
    public UsuarioDetalleConCelularesDto enriquecer(UsuarioDetalleDto src,
                                                    int cantidadMaximaCelulares) {
        if (src == null) return null;

        UsuarioDetalleConCelularesDto dto = new UsuarioDetalleConCelularesDto();
        dto.setCodigo(src.getCodigo());
        dto.setIdentificacion(src.getIdentificacion());
        dto.setNombres(src.getNombres());
        dto.setSexo(src.getSexo());
        dto.setEstadoCivil(src.getEstadoCivil());
        dto.setNombreUsuario(src.getNombreUsuario());
        dto.setCodigoCentroCosto(src.getCodigoCentroCosto());
        dto.setDescripcionCentroCosto(src.getDescripcionCentroCosto());
        dto.setCodigoEmpresa(src.getCodigoEmpresa());
        dto.setNombreEmpresa(src.getNombreEmpresa());
        dto.setCodigoMarca(src.getCodigoMarca());
        dto.setDescripcionMarca(src.getDescripcionMarca());
        dto.setFechaIngreso(src.getFechaIngreso());
        dto.setDescripcionCargo(src.getDescripcionCargo());
        dto.setFechaAntiguedad(src.getFechaAntiguedad());
        dto.setNivelFemsa(src.getNivelFemsa());
        dto.setSupervisorRh(src.getSupervisorRh());
        dto.setNombreCiudad(src.getNombreCiudad());
        dto.setRazonSocial(src.getRazonSocial());
        dto.setIdEmpresa(src.getIdEmpresa());
        dto.setCodigoRegionalSap(src.getCodigoRegionalSap());
        dto.setDescripcionRegional(src.getDescripcionRegional());
        dto.setRegional(src.getRegional());
        dto.setCodigoSucursal(src.getCodigoSucursal());
        dto.setNombreSucursal(src.getNombreSucursal());
        dto.setCantidadMaximaCelulares(cantidadMaximaCelulares);
        return dto;
    }

    /**
     * UsuarioDetalleConCelularesDto → UsuarioDetalleResponseDto.
     * netoRecibir NO se expone — es un campo interno de cálculo.
     */
    public UsuarioDetalleResponseDto toDto(UsuarioDetalleConCelularesDto src) {
        if (src == null) return null;

        UsuarioDetalleResponseDto dto = new UsuarioDetalleResponseDto();
        dto.setCodigo(src.getCodigo());
        dto.setIdentificacion(src.getIdentificacion());
        dto.setNombres(src.getNombres());
        dto.setSexo(src.getSexo());
        dto.setEstadoCivil(src.getEstadoCivil());
        dto.setNombreUsuario(src.getNombreUsuario());
        dto.setCodigoCentroCosto(src.getCodigoCentroCosto());
        dto.setDescripcionCentroCosto(src.getDescripcionCentroCosto());
        dto.setCodigoEmpresa(src.getCodigoEmpresa());
        dto.setNombreEmpresa(src.getNombreEmpresa());
        dto.setCodigoMarca(src.getCodigoMarca());
        dto.setDescripcionMarca(src.getDescripcionMarca());
        dto.setFechaIngreso(src.getFechaIngreso());
        dto.setDescripcionCargo(src.getDescripcionCargo());
        dto.setFechaAntiguedad(src.getFechaAntiguedad());
        dto.setNivelFemsa(src.getNivelFemsa());
        dto.setSupervisorRh(src.getSupervisorRh());
        dto.setCodigoSucursal(src.getCodigoSucursal());
        dto.setNombreSucursal(src.getNombreSucursal());
        dto.setNombreCiudad(src.getNombreCiudad());
        dto.setRazonSocial(src.getRazonSocial());
        dto.setIdEmpresa(src.getIdEmpresa());
        dto.setCodigoRegionalSap(src.getCodigoRegionalSap());
        dto.setDescripcionRegional(src.getDescripcionRegional());
        dto.setRegional(src.getRegional());
        dto.setCantidadMaximaCelulares(src.getCantidadMaximaCelulares());
        return dto;
    }

    /**
     * LoginDto (application) → LoginResponseDto (REST).
     */
    public LoginResponseDto toLoginDto(LoginDto src) {
        if (src == null) return null;
        return new LoginResponseDto(
                src.getNombreUsuario(),
                src.getCodigoPersona(),
                src.getIdentificacion()
        );
    }

    /**
     * ColaboradorDto (application) → ColaboradorResponseDto (REST).
     */
    public ColaboradorResponseDto toColaboradorDto(ColaboradorDto src) {
        if (src == null) return null;

        ColaboradorResponseDto dto = new ColaboradorResponseDto();
        dto.setCodigoPersona(src.getCodigoPersona());
        dto.setNombres(src.getNombres());
        dto.setCodigoEmpresa(src.getCodigoEmpresa());
        dto.setNombreEmpresa(src.getNombreEmpresa());
        dto.setEstado(src.getEstado());
        return dto;
    }

    public List<ColaboradorResponseDto> toColaboradorDtoList(List<ColaboradorDto> list) {
        if (list == null) return List.of();
        return list.stream()
                .filter(d -> d != null)
                .map(this::toColaboradorDto)
                .collect(Collectors.toList());
    }

    /**
     * UsuarioFideicomisoDto (application) → UsuarioFideicomisoResponseDto (REST).
     */
    public UsuarioFideicomisoResponseDto toFideicomisoDto(UsuarioFideicomisoDto src) {
        if (src == null) return null;

        UsuarioFideicomisoResponseDto dto = new UsuarioFideicomisoResponseDto();
        dto.setCodigo(src.getCodigo());
        dto.setNombres(src.getNombres());
        dto.setIdentificacion(src.getIdentificacion());
        dto.setMonto(src.getMonto());
        dto.setPlazo(src.getPlazo());
        dto.setCuota(src.getCuota());
        dto.setInteres(src.getInteres());
        dto.setCodigoMotivoPrestamo(src.getCodigoMotivoPrestamo());
        return dto;
    }


    /**
     * PreguntaSeguridadDto (application) → PreguntaSeguridadResponseDto (REST).
     * valorTexto se OMITE — no se expone al frontend para no revelar respuestas.
     */
    public PreguntaSeguridadResponseDto toPreguntaResponseDto(PreguntaSeguridadDto src) {
        if (src == null) return null;

        PreguntaSeguridadResponseDto dto = new PreguntaSeguridadResponseDto();
        dto.setCodigo(src.getCodigo());
        dto.setCodigoPregunta(src.getCodigoPregunta());
        dto.setTextoPregunta(src.getTextoPregunta());
        dto.setTipoDato(src.getTipoDato());
        // valorTexto se omite intencionalmente
        return dto;
    }

    public List<PreguntaSeguridadResponseDto> toPreguntaResponseDtoList(
            List<PreguntaSeguridadDto> list) {
        if (list == null) return List.of();
        return list.stream()
                .filter(d -> d != null)
                .map(this::toPreguntaResponseDto)
                .collect(Collectors.toList());
    }

    // ── Fotografía ────────────────────────────────────────────────────────

    /**
     * FotografiaRequest → AbImagen (dominio del módulo ab).
     */
    public AbImagen toAbImagen(FotografiaRequest request) {
        if (request == null) return null;

        AbImagen imagen = new AbImagen();

        // Construir el ID compuesto con tipos correctos
        AbImagenId id = new AbImagenId();
        id.setPersona(request.getCodigoPersona());
        id.setCodigo(request.getCodigo());
        imagen.setId(id);

        imagen.setTipoImagen(request.getTipoImagen());
        imagen.setUsuarioCreacion(request.getUsuarioCreacion());

        // Decodificación base64 → byte[] (acepta data URI y base64 puro)
        if (request.getBase64() != null && !request.getBase64().isBlank()) {
            String[] parts = request.getBase64().split(",");
            imagen.setImagen(Base64.getDecoder().decode(parts[parts.length - 1]));
        }

        return imagen;
    }
}
