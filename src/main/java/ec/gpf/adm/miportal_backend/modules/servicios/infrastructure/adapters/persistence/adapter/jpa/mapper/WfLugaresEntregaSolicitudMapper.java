package ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.adapter.jpa.mapper;

import ec.gpf.adm.miportal_backend.modules.seguridad.infrastructure.adapters.persistence.adapter.jpa.proyection.CatalogoResponse;
import ec.gpf.adm.miportal_backend.modules.servicios.application.dto.CatalogoDto;
import ec.gpf.adm.miportal_backend.modules.servicios.domain.model.WfLugaresEntregaSolicitud;
import ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.entity.WfLugaresEntregaSolicitudEntity;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class WfLugaresEntregaSolicitudMapper {

    public WfLugaresEntregaSolicitud toDomain(WfLugaresEntregaSolicitudEntity e) {
        if (e == null) return null;
        WfLugaresEntregaSolicitud d = new WfLugaresEntregaSolicitud();
        d.setCodigo(e.getCodigo());
        d.setCodigoProceso(e.getCodigoProceso());
        d.setDescripcion(e.getDescripcion());
        d.setCodigoSucursal(e.getCodigoSucursal());
        d.setDireccion(e.getDireccion());
        d.setReferencia(e.getReferencia());
        d.setTelefono(e.getTelefono());
        d.setActivo(e.getActivo());
        // La relación @ManyToOne adSucursales se ignora — dominio solo usa el código
        return d;
    }

    public WfLugaresEntregaSolicitudEntity toEntity(WfLugaresEntregaSolicitud d) {
        if (d == null) return null;
        WfLugaresEntregaSolicitudEntity e = new WfLugaresEntregaSolicitudEntity();
        e.setCodigo(d.getCodigo());
        e.setCodigoProceso(d.getCodigoProceso());
        e.setDescripcion(d.getDescripcion());
        e.setCodigoSucursal(d.getCodigoSucursal());
        e.setDireccion(d.getDireccion());
        e.setReferencia(d.getReferencia());
        e.setTelefono(d.getTelefono());
        e.setActivo(d.getActivo());
        return e;
    }

    // buscarFiltrosBusqueda() y buscarListaPorCodigoProceso() retornan CatalogoResponse
    // La query de filtros trae: codigo, descripcion, nombreSucursal, codigoSucursal, activo
    public CatalogoDto toCatalogoDto(CatalogoResponse r) {
        if (r == null) return null;
        CatalogoDto dto = new CatalogoDto();
        dto.setCodigo(r.getCodigo());
        dto.setDescripcion(r.getDescripcion());
        dto.setNombreSucursal(r.getNombreSucursal());
        dto.setCodigoSucursal(r.getCodigoSucursal());
        dto.setActivo(r.getActivo());
        return dto;
    }

    public List<WfLugaresEntregaSolicitud> toDomainList(List<WfLugaresEntregaSolicitudEntity> list) {
        if (list == null) return List.of();
        return list.stream().map(this::toDomain).collect(Collectors.toList());
    }

    public List<CatalogoDto> toCatalogoDtoList(List<CatalogoResponse> list) {
        if (list == null) return List.of();
        return list.stream().map(this::toCatalogoDto).collect(Collectors.toList());
    }

}
