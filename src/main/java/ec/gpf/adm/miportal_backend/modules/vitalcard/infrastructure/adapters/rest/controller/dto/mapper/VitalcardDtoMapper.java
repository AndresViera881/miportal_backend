package ec.gpf.adm.miportal_backend.modules.vitalcard.infrastructure.adapters.rest.controller.dto.mapper;

import ec.gpf.adm.miportal_backend.modules.vitalcard.application.dto.TransaccionesTarjetaDto;
import ec.gpf.adm.miportal_backend.modules.vitalcard.domain.model.VcTarjetas;
import ec.gpf.adm.miportal_backend.modules.vitalcard.infrastructure.adapters.rest.controller.dto.response.TransaccionesTarjetaResponseDto;
import ec.gpf.adm.miportal_backend.modules.vitalcard.infrastructure.adapters.rest.controller.dto.response.VcTarjetasResponseDto;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Mapper REST del módulo vitalcard.
 * Convierte domain models y application DTOs a response DTOs de la capa REST.
 * No necesita toDomain() porque todos los endpoints son de solo lectura.
 */
@Component
public class VitalcardDtoMapper {
    // ── VcTarjetas ──────────────────────────────────────────────────────────

    public VcTarjetasResponseDto toDto(VcTarjetas d) {
        if (d == null) return null;
        VcTarjetasResponseDto dto = new VcTarjetasResponseDto();
        dto.setNumeroCuenta(d.getNumeroTarjeta());
        dto.setCupoFarmacia(d.getCupoFarmacia());
        dto.setCupoFarmacia(d.getCupoFarmacia());
        dto.setSaldoCupo(d.getSaldoCupo());
        dto.setEstadoCuenta(d.getEstadoCuenta());
        dto.setEstadoTarjeta(d.getEstadoTarjeta());
        dto.setProductoVitalcard(d.getProductoVitalcard());
        dto.setCodigoPersona(d.getCodigoPersona());
        dto.setFechaEmision(d.getFechaEmision());
        dto.setFechaCaducidad(d.getFechaCaducidad());
        dto.setFechaCorte(d.getFechaCorte());
        dto.setFechaProximoCorte(d.getFechaProximoCorte());
        dto.setFechaPago(d.getFechaPago());
        dto.setFechaVencimiento(d.getFechaVencimiento());
        dto.setTipoCliente(d.getTipoCliente());
        dto.setTarjetaPrincipal(d.getTarjetaPrincipal());
        dto.setCorte(d.getCorte());
        dto.setDebitoAutomatico(d.getDebitoAutomatico());
        dto.setNumeroCuenta(d.getNumeroCuenta());
        dto.setTipoCuenta(d.getTipoCuenta());
        dto.setBanco(d.getBanco());
        dto.setCalificacionCliente(d.getCalificacionCliente());
        dto.setCalificacionTarjeta(d.getCalificacionTarjeta());
        dto.setImprimeEstCta(d.getImprimeEstCta());
        dto.setConvenio(d.getConvenio());
        dto.setContrato(d.getContrato());
        dto.setDocumento(d.getDocumento());
        dto.setActivoFacturaCuenta(d.getActivoFacturaCuenta());
        return dto;
    }

    public List<VcTarjetasResponseDto> toDtoList(List<VcTarjetas> list) {
        if (list == null) return List.of();
        return list.stream().map(this::toDto).collect(Collectors.toList());
    }

    // ── TransaccionesTarjeta ────────────────────────────────────────────────

    public TransaccionesTarjetaResponseDto toDto(TransaccionesTarjetaDto d) {
        if (d == null) return null;
        TransaccionesTarjetaResponseDto dto = new TransaccionesTarjetaResponseDto();
        dto.setNumeroTarjeta(d.getNumeroTarjeta());
        dto.setCupo(d.getCupo());
        dto.setFechaTransaccion(d.getFechaTransaccion());
        dto.setDocumento(d.getDocumento());
        dto.setDescripcion(d.getDescripcion());
        dto.setValor(d.getValor());
        dto.setMesConsulta(d.getMesConsulta());
        dto.setAnioConsulta(d.getAnioConsulta());
        dto.setCupoUtilizado(d.getCupoUtilizado());
        dto.setTipoMovimiento(d.getTipoMovimiento());
        return dto;
    }

    public List<TransaccionesTarjetaResponseDto> toDtoTransList(List<TransaccionesTarjetaDto> list) {
        if (list == null) return List.of();
        return list.stream().map(this::toDto).collect(Collectors.toList());
    }
}
