package ec.gpf.adm.miportal_backend.modules.vitalcard.infrastructure.adapters.persistence.adapter.jpa.mapper;


import ec.gpf.adm.miportal_backend.modules.vitalcard.application.dto.TransaccionesTarjetaDto;
import ec.gpf.adm.miportal_backend.modules.vitalcard.domain.model.VcTarjetas;
import ec.gpf.adm.miportal_backend.modules.vitalcard.domain.model.VcTransacciones;
import ec.gpf.adm.miportal_backend.modules.vitalcard.infrastructure.adapters.persistence.adapter.jpa.projection.TransaccionesTarjetaResponse;
import ec.gpf.adm.miportal_backend.modules.vitalcard.infrastructure.adapters.persistence.entity.VcTarjetasEntity;
import ec.gpf.adm.miportal_backend.modules.vitalcard.infrastructure.adapters.persistence.entity.VcTransaccionesEntity;

import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Mapper único para el módulo vitalcard.
 * Cubre entity ↔ domain para VcTarjetas y VcTransacciones,
 * y projection → DTO para TransaccionesTarjetaResponse.
 */
@Component
public class VitalcardEntityMapper {

    // VcTarjetas

    public VcTarjetas toDomain(VcTarjetasEntity entity) {
        if (entity == null) return null;
        VcTarjetas domain = new VcTarjetas();
        domain.setNumeroTarjeta(entity.getNumeroTarjeta());
        domain.setSaldoCupo(entity.getSaldoCupo());
        domain.setPorcentajeSobregiro(entity.getPorcentajeSobregiro());
        domain.setFechaCaducidadPlastico(entity.getFechaCaducidadPlastico());
        domain.setPagos(entity.getPagos());
        domain.setSaldoConsumos(entity.getSaldoConsumos());
        domain.setCupo(entity.getCupo());
        domain.setFechaRetiro(entity.getFechaRetiro());
        domain.setFechaRenovacion(entity.getFechaRenovacion());
        domain.setEstadoCuenta(entity.getEstadoCuenta());
        domain.setFechaPerdida(entity.getFechaPerdida());
        domain.setSaldoFavor(entity.getSaldoFavor());
        domain.setFechaCaducidad(entity.getFechaCaducidad());
        domain.setDebitos(entity.getDebitos());
        domain.setSaldoTarjeta(entity.getSaldoTarjeta());
        domain.setFechaIngreso(entity.getFechaIngreso());
        domain.setMoraAcumulada(entity.getMoraAcumulada());
        domain.setFechaCorte(entity.getFechaCorte());
        domain.setFechaCancelacion(entity.getFechaCancelacion());
        domain.setFechaEmision(entity.getFechaEmision());
        domain.setInteresMora(entity.getInteresMora());
        domain.setCreditos(entity.getCreditos());
        domain.setFechaProximoCorte(entity.getFechaProximoCorte());
        domain.setSaldoCuenta(entity.getSaldoCuenta());
        domain.setFechaPago(entity.getFechaPago());
        domain.setDuplicados(entity.getDuplicados());
        domain.setTipoCliente(entity.getTipoCliente());
        domain.setFechaVencimiento(entity.getFechaVencimiento());
        domain.setFechaActualizacion(entity.getFechaActualizacion());
        domain.setCupoFarmacia(entity.getCupoFarmacia());
        domain.setRenovaciones(entity.getRenovaciones());
        domain.setFechaEnvio(entity.getFechaEnvio());
        domain.setEstadoTarjeta(entity.getEstadoTarjeta());
        domain.setTarjetaPrincipal(entity.getTarjetaPrincipal());
        domain.setRadicacionAdicional(entity.getRadicacionAdicional());
        domain.setNumeroRadicacion(entity.getNumeroRadicacion());
        domain.setTarjetaPerdida(entity.getTarjetaPerdida());
        domain.setProductoVitalcard(entity.getProductoVitalcard());
        domain.setCodigoPersona(entity.getCodigoPersona());
        domain.setCausalCancelacion(entity.getCausalCancelacion());
        domain.setCorte(entity.getCorte());
        domain.setFechaAnulacion(entity.getFechaAnulacion());
        domain.setFechaDuplicado(entity.getFechaDuplicado());
        domain.setDebitoAutomatico(entity.getDebitoAutomatico());
        domain.setNumeroCuenta(entity.getNumeroCuenta());
        domain.setTipoCuenta(entity.getTipoCuenta());
        domain.setFechaReactivacion(entity.getFechaReactivacion());
        domain.setBanco(entity.getBanco());
        domain.setConvenio(entity.getConvenio());
        domain.setCausalAnulacion(entity.getCausalAnulacion());
        domain.setCausalModificacionCupo(entity.getCausalModificacionCupo());
        domain.setCausalReactivacion(entity.getCausalReactivacion());
        domain.setCentroCostosVitalcard(entity.getCentroCostosVitalcard());
        domain.setTarjetaOrigen(entity.getTarjetaOrigen());
        domain.setTarjetaCanjeada(entity.getTarjetaCanjeada());
        domain.setDocumento(entity.getDocumento());
        domain.setContrato(entity.getContrato());
        domain.setCodigoEmpleadoEmpresa(entity.getCodigoEmpleadoEmpresa());
        domain.setActivoFacturaCuenta(entity.getActivoFacturaCuenta());
        domain.setTraCorte(entity.getTraCorte());
        domain.setCalificacionCliente(entity.getCalificacionCliente());
        domain.setCostoTarjeta(entity.getCostoTarjeta());
        domain.setCostoEstadoTarjeta(entity.getCostoEstadoTarjeta());
        domain.setImprimeEstCta(entity.getImprimeEstCta());
        domain.setCupoRotativo(entity.getCupoRotativo());
        domain.setCupoAcumulado(entity.getCupoAcumulado());
        domain.setCalificacionTarjeta(entity.getCalificacionTarjeta());
        domain.setCampoNum1(entity.getCampoNum1());
        domain.setCampoNum2(entity.getCampoNum2());
        domain.setCampoFecha1(entity.getCampoFecha1());
        domain.setCampoFecha2(entity.getCampoFecha2());
        domain.setCampoVarc1(entity.getCampoVarc1());
        domain.setCampoVarc2(entity.getCampoVarc2());
        return domain;
    }

    public List<VcTarjetas> toTarjetasDomainList(List<VcTarjetasEntity> entities) {
        if (entities == null) return List.of();
        return entities.stream().map(this::toDomain).collect(Collectors.toList());
    }

    // VcTransacciones

    public VcTransacciones toDomain(VcTransaccionesEntity entity) {
        if (entity == null) return null;
        VcTransacciones domain = new VcTransacciones();
        domain.setCodigo(entity.getCodigo());
        domain.setCampoFecha1(entity.getCampoFecha1());
        domain.setCampoFecha2(entity.getCampoFecha2());
        domain.setCampoNum1(entity.getCampoNum1());
        domain.setCampoNum2(entity.getCampoNum2());
        domain.setCampoVarc1(entity.getCampoVarc1());
        domain.setCampoVarc2(entity.getCampoVarc2());
        domain.setCentroCostosVitalcard(entity.getCentroCostosVitalcard());
        domain.setCuotaActual(entity.getCuotaActual());
        domain.setDocumento(entity.getDocumento());
        domain.setDomicilio(entity.getDomicilio());
        domain.setFarmacia(entity.getFarmacia());
        domain.setFechaFactura(entity.getFechaFactura());
        domain.setFechaTransaccion(entity.getFechaTransaccion());
        domain.setFormaPago(entity.getFormaPago());
        domain.setInteresDocumento(entity.getInteresDocumento());
        domain.setLlevado(entity.getLlevado());
        domain.setNotaAjuste(entity.getNotaAjuste());
        domain.setNumeroFactura(entity.getNumeroFactura());
        domain.setNumeroPlazos(entity.getNumeroPlazos());
        domain.setNumeroTarjeta(entity.getNumeroTarjeta());
        domain.setPendiente(entity.getPendiente());
        domain.setProtestado(entity.getProtestado());
        domain.setSaldo(entity.getSaldo());
        domain.setSaldoInteres(entity.getSaldoInteres());
        domain.setTipoCredito(entity.getTipoCredito());
        domain.setUsuario(entity.getUsuario());
        domain.setValor(entity.getValor());
        domain.setValorCuota(entity.getValorCuota());
        domain.setValorInteres(entity.getValorInteres());
        domain.setValorIva(entity.getValorIva());
        domain.setValorProtesto(entity.getValorProtesto());
        domain.setClasificacionMovimiento(entity.getClasificacionMovimiento());
        domain.setTipoMovimiento(entity.getTipoMovimiento());
        return domain;
    }

    // Projection - DTO

    public TransaccionesTarjetaDto toDto(TransaccionesTarjetaResponse projection) {
        if (projection == null) return null;
        TransaccionesTarjetaDto dto = new TransaccionesTarjetaDto();
        dto.setNumeroTarjeta(projection.getNumeroTarjeta());
        dto.setCupo(projection.getCupo());
        dto.setFechaTransaccion(projection.getFechaTransaccion());
        dto.setDocumento(projection.getDocumento());
        dto.setDescripcion(projection.getDescripcion());
        dto.setValor(projection.getValor());
        dto.setMesConsulta(projection.getMesConsulta());
        dto.setAnioConsulta(projection.getAnioConsulta());
        dto.setCupoUtilizado(projection.getCupoUtilizado());
        dto.setTipoMovimiento(projection.getTipoMovimiento());
        return dto;
    }

    public List<TransaccionesTarjetaDto> toDtoList(List<TransaccionesTarjetaResponse> projections) {
        if (projections == null) return List.of();
        return projections.stream().map(this::toDto).collect(Collectors.toList());
    }

}
