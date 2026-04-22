package ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.adapter.jpa.mapper;


import ec.gpf.adm.miportal_backend.modules.servicios.application.dto.DetallePlantillaDto;
import ec.gpf.adm.miportal_backend.modules.servicios.application.dto.response.DetallePlantillaResponse;
import ec.gpf.adm.miportal_backend.modules.servicios.domain.model.WfPlantillasDetalle;
import ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.entity.WfPlantillasDetalleEntity;
import ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.entity.WfPlantillasDetallePK;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class WfPlantillasDetalleMapper {

    public WfPlantillasDetalle toDomain(WfPlantillasDetalleEntity e) {
        if (e == null) return null;
        WfPlantillasDetalle d = new WfPlantillasDetalle();
        if (e.getId() != null) {
            ec.gpf.adm.miportal_backend.modules.servicios.domain.model.WfPlantillasDetallePK pk =
                    new ec.gpf.adm.miportal_backend.modules.servicios.domain.model.WfPlantillasDetallePK();
            pk.setCodigoPlantilla(e.getId().getCodigoPlantilla());
            pk.setLinea(e.getId().getLinea());
            d.setId(pk);
        }
        d.setCantidadMaxima(e.getCantidadMaxima());
        d.setCodigoItem(e.getCodigoItem());
        d.setCodigoItemBazar(e.getCodigoItemBazar());
        d.setCodigoColor(e.getCodigoColor());
        d.setPorcentajeColaborador(e.getPorcentajeColaborador());
        d.setPorcentajeEmpresa(e.getPorcentajeEmpresa());
        d.setValorReferencial(e.getValorReferencial());
        // La relación @ManyToOne wfItems se ignora
        return d;
    }

    public WfPlantillasDetalleEntity toEntity(WfPlantillasDetalle d) {
        if (d == null) return null;
        WfPlantillasDetalleEntity e = new WfPlantillasDetalleEntity();
        if (d.getId() != null) {
            WfPlantillasDetallePK pk = new WfPlantillasDetallePK();
            pk.setCodigoPlantilla(d.getId().getCodigoPlantilla());
            pk.setLinea(d.getId().getLinea());
            e.setId(pk);
        }
        e.setCantidadMaxima(d.getCantidadMaxima());
        e.setCodigoItem(d.getCodigoItem());
        e.setCodigoItemBazar(d.getCodigoItemBazar());
        e.setCodigoColor(d.getCodigoColor());
        e.setPorcentajeColaborador(d.getPorcentajeColaborador());
        e.setPorcentajeEmpresa(d.getPorcentajeEmpresa());
        e.setValorReferencial(d.getValorReferencial());
        return e;
    }

    // DetallePlantillaResponse viene del JOIN con wf_items + wf_proveedores_gpfserv
    // + ab_personas + wf_colores — datos enriquecidos para el frontend
    public DetallePlantillaDto toDto(DetallePlantillaResponse r) {
        if (r == null) return null;
        DetallePlantillaDto dto = new DetallePlantillaDto();
        dto.setCodigoItem(r.getCodigoItem());
        dto.setDescripcionItem(r.getDescripcionItem());
        dto.setPrecioItem(r.getPrecioItem());
        dto.setCantidadMaxima(r.getCantidadMaxima());
        dto.setPorcentajeColaborador(r.getPorcentajeColaborador());
        dto.setPorcentajeEmpresa(r.getPorcentajeEmpresa());
        dto.setCodigoColor(r.getCodigoColor());
        dto.setCodigoPersona(r.getCodigoPersona());
        dto.setCodigoProveedor(r.getCodigoProveedor());
        dto.setRazonSocial(r.getRazonSocial());
        dto.setDescripcionColor(r.getDescripcionColor());
        dto.setValorReferencial(r.getValorReferencial());
        dto.setNoDisponible(r.getNoDisponible());
        return dto;
    }

    public List<WfPlantillasDetalle> toDomainList(List<WfPlantillasDetalleEntity> list) {
        if (list == null) return List.of();
        return list.stream().map(this::toDomain).collect(Collectors.toList());
    }

    public List<DetallePlantillaDto> toDtoList(List<DetallePlantillaResponse> list) {
        if (list == null) return List.of();
        return list.stream().map(this::toDto).collect(Collectors.toList());
    }
}
