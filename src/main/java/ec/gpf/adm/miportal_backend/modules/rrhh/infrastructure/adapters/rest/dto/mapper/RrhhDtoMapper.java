package ec.gpf.adm.miportal_backend.modules.rrhh.infrastructure.adapters.rest.dto.mapper;

import ec.gpf.adm.miportal_backend.modules.rrhh.domain.model.RhMapeoGestores;
import ec.gpf.adm.miportal_backend.modules.rrhh.domain.model.RhMapeoMarca;
import ec.gpf.adm.miportal_backend.modules.rrhh.domain.model.RhRolNominaSap;
import ec.gpf.adm.miportal_backend.modules.rrhh.infrastructure.adapters.rest.dto.response.RhColaboradoresTotalResponseDto;
import ec.gpf.adm.miportal_backend.modules.rrhh.infrastructure.adapters.rest.dto.response.RhMapeoGestoresResponseDto;
import ec.gpf.adm.miportal_backend.modules.rrhh.infrastructure.adapters.rest.dto.response.RhMapeoMarcaResponseDto;
import ec.gpf.adm.miportal_backend.modules.rrhh.infrastructure.adapters.rest.dto.response.RhRolNominaSapResponseDto;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Mapper REST del módulo RRHH.
 *
 * Este módulo es principalmente de consulta (read-only), por lo que
 * solo existen conversiones Domain → ResponseDto.
 * No hay Request → Domain porque los endpoints reciben parámetros
 * simples (@RequestParam String) en vez de @RequestBody.
 *
 * Responsabilidades:
 *  1. RhRolNominaSap  → RhRolNominaSapResponseDto
 *  2. RhMapeoGestores → RhMapeoGestoresResponseDto
 *  3. RhMapeoMarca    → RhMapeoMarcaResponseDto
 *  4. int + List<String> → RhColaboradoresTotalResponseDto
 */
@Component
public class RrhhDtoMapper {

    public RhRolNominaSapResponseDto toRolNominaDto(RhRolNominaSap domain) {
        if (domain == null) return null;
        RhRolNominaSapResponseDto dto = new RhRolNominaSapResponseDto();
        dto.setCodEmp(domain.getCodEmp());
        dto.setDesEmp(domain.getDesEmp());
        dto.setIdSap(domain.getIdSap());
        dto.setIdentificacion(domain.getIdentificacion());
        dto.setApellidos(domain.getApellidos());
        dto.setNombre(domain.getNombre());
        dto.setFecAntiguedad(domain.getFecAntiguedad());
        dto.setFecAlta(domain.getFecAlta());
        dto.setFecBaja(domain.getFecBaja());
        dto.setNivelFemsa(domain.getNivelFemsa());
        dto.setSupervisorRh(domain.getSupervisorRh());
        dto.setTotalIngresos101(domain.getTotalIngresos101());
        dto.setDsctoPrest2111(domain.getDsctoPrest2111());
        dto.setTotalDsctos110(domain.getTotalDsctos110());
        dto.setNetoRecibe559(domain.getNetoRecibe559());
        dto.setFecCargaNomina(domain.getFecCargaNomina());
        return dto;
    }


    /**
     * Construye el DTO de total de colaboradores (sin lista).
     * Usado por el endpoint /totalColaboradores.
     */
    public RhColaboradoresTotalResponseDto toTotalDto(int total) {
        return new RhColaboradoresTotalResponseDto(total);
    }

    /**
     * Construye el DTO con total e identificaciones.
     * Usado por el endpoint /listaColaboradores.
     */
    public RhColaboradoresTotalResponseDto toColaboradoresDto(List<String> identificaciones) {
        return new RhColaboradoresTotalResponseDto(
                identificaciones != null ? identificaciones.size() : 0,
                identificaciones
        );
    }

    public RhMapeoGestoresResponseDto toGestoresDto(RhMapeoGestores domain) {
        if (domain == null) return null;
        return new RhMapeoGestoresResponseDto(
                domain.getIdentificacion(),
                domain.getNombresApellido()
        );
    }

    public List<RhMapeoGestoresResponseDto> toGestoresDtoList(List<RhMapeoGestores> dominios) {
        if (dominios == null) return List.of();
        return dominios.stream()
                .filter(d -> d != null)
                .map(this::toGestoresDto)
                .collect(Collectors.toList());
    }

    public RhMapeoMarcaResponseDto toMarcaDto(RhMapeoMarca domain) {
        if (domain == null) return null;
        return new RhMapeoMarcaResponseDto(
                domain.getCodigo(),
                domain.getDescripcion()
        );
    }

    public List<RhMapeoMarcaResponseDto> toMarcaDtoList(List<RhMapeoMarca> dominios) {
        if (dominios == null) return List.of();
        return dominios.stream()
                .filter(d -> d != null)
                .map(this::toMarcaDto)
                .collect(Collectors.toList());
    }
}
