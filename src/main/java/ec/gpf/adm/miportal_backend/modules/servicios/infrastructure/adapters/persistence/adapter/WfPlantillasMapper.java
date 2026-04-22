package ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.adapter;

import ec.gpf.adm.miportal_backend.modules.servicios.application.dto.PlantillaExtraordinariaDto;
import ec.gpf.adm.miportal_backend.modules.servicios.application.dto.PlantillasDto;
import ec.gpf.adm.miportal_backend.modules.servicios.application.dto.response.PlantillaExtraordinariaResponse;
import ec.gpf.adm.miportal_backend.modules.servicios.application.dto.response.PlantillasResponse;
import ec.gpf.adm.miportal_backend.modules.servicios.domain.model.WfPlantillas;
import ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.entity.WfPlantillasEntity;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class WfPlantillasMapper {
    // Entity → Domain
    public WfPlantillas toDomain(WfPlantillasEntity e) {
        if (e == null) return null;
        WfPlantillas d = new WfPlantillas();
        d.setCodigo(e.getCodigo());
        d.setCodigoPadre(e.getCodigoPadre());
        d.setCodigoProceso(e.getCodigoProceso());
        d.setCodigoEmpresa(e.getCodigoEmpresa());
        d.setCodigoSucursal(e.getCodigoSucursal());
        d.setCodigoEstadoPlantilla(e.getCodigoEstadoPlantilla());
        d.setCodigoMarca(e.getCodigoMarca());
        d.setDescripcion(e.getDescripcion());
        d.setEntrega(e.getEntrega());
        d.setFechaEntrega(e.getFechaEntrega());
        d.setFechaFinal(e.getFechaFinal());
        d.setFechaInicial(e.getFechaInicial());
        d.setFechaAnulacion(e.getFechaAnulacion());
        d.setNombreUsuario(e.getNombreUsuario());
        d.setPagoCuotas(e.getPagoCuotas());
        d.setPorcentajeColaborador(e.getPorcentajeColaborador());
        d.setPorcentajeEmpresa(e.getPorcentajeEmpresa());
        d.setPorcentajeTiempo(e.getPorcentajeTiempo());
        d.setPlantillaExtraordinaria(e.getPlantillaExtraordinaria());
        d.setGenero(e.getGenero());
        d.setCodigoRegional(e.getCodigoRegional());
        d.setCuota(e.getCuota()); // @Transient
        // detallePlantillas y listaBeneficiarios (@Transient) NO se mapean desde entity
        // — son listas que el service ensambla por separado si se necesitan
        return d;
    }

    // Domain → Entity
    public WfPlantillasEntity toEntity(WfPlantillas d) {
        if (d == null) return null;
        WfPlantillasEntity e = new WfPlantillasEntity();
        e.setCodigo(d.getCodigo());
        e.setCodigoPadre(d.getCodigoPadre());
        e.setCodigoProceso(d.getCodigoProceso());
        e.setCodigoEmpresa(d.getCodigoEmpresa());
        e.setCodigoSucursal(d.getCodigoSucursal());
        e.setCodigoEstadoPlantilla(d.getCodigoEstadoPlantilla());
        e.setCodigoMarca(d.getCodigoMarca());
        e.setDescripcion(d.getDescripcion());
        e.setEntrega(d.getEntrega());
        e.setFechaEntrega(d.getFechaEntrega());
        e.setFechaFinal(d.getFechaFinal());
        e.setFechaInicial(d.getFechaInicial());
        e.setFechaAnulacion(d.getFechaAnulacion());
        e.setNombreUsuario(d.getNombreUsuario());
        e.setPagoCuotas(d.getPagoCuotas());
        e.setPorcentajeColaborador(d.getPorcentajeColaborador());
        e.setPorcentajeEmpresa(d.getPorcentajeEmpresa());
        e.setPorcentajeTiempo(d.getPorcentajeTiempo());
        e.setPlantillaExtraordinaria(d.getPlantillaExtraordinaria());
        e.setGenero(d.getGenero());
        e.setCodigoRegional(d.getCodigoRegional());
        e.setCuota(d.getCuota());
        return e;
    }

    // PlantillasResponse (projection con JOINs) → PlantillasDto
    // Query enriquecida con JOIN a ad_empresas, ad_sucursales, rh_mapeo_marca
    public PlantillasDto toPlantillasDto(PlantillasResponse r) {
        if (r == null) return null;
        PlantillasDto dto = new PlantillasDto();
        dto.setCodigo(r.getCodigo());
        dto.setCodigoMarca(r.getCodigoMarca());
        dto.setDescripcion(r.getDescripcion());
        dto.setFechaInicial(r.getFechaInicial());
        dto.setFechaFinal(r.getFechaFinal());
        dto.setCodigoRegional(r.getCodigoRegional());
        dto.setFechaEntrega(r.getFechaEntrega());
        dto.setPorcentajeEmpresa(r.getPorcentajeEmpresa());
        dto.setPorcentajeColaborador(r.getPorcentajeColaborador());
        dto.setGenero(r.getGenero());
        dto.setPagoCuotas(r.getPagoCuotas());
        dto.setEntrega(r.getEntrega());
        dto.setPorcentajeTiempo(r.getPorcentajeTiempo());
        dto.setCodigoEmpresa(r.getCodigoEmpresa());
        dto.setCodigoSucursal(r.getCodigoSucursal());
        dto.setNombreSucursal(r.getNombreSucursal());
        dto.setDescripcionEmpresa(r.getDescripcionEmpresa());
        dto.setCodigoEstadoPlantilla(r.getCodigoEstadoPlantilla());
        dto.setPlantillaExtraordinaria(r.getPlantillaExtraordinaria());
        dto.setNombreUsuario(r.getNombreUsuario());
        dto.setDescripcionMarca(r.getDescripcionMarca());
        return dto;
    }

    // PlantillaExtraordinariaResponse (JOIN wf_plantilla_extraordinaria) → Dto
    // NOTA: la interface usa plantillaExtraordinaria() sin "get" — es un error en la
    // interfaz original que se mantiene por compatibilidad
    public PlantillaExtraordinariaDto toPlantillaExtDto(PlantillaExtraordinariaResponse r) {
        if (r == null) return null;
        PlantillaExtraordinariaDto dto = new PlantillaExtraordinariaDto();
        dto.setCodigo(r.getCodigo());
        dto.setCodigoEstadoPlantilla(r.getCodigoEstadoPlantilla());
        dto.setCodigoProceso(r.getCodigoProceso());
        dto.setDescripcion(r.getDescripcion());
        dto.setPlantillaExtraordinaria(r.plantillaExtraordinaria()); // sin "get"
        dto.setCodigoPersona(r.getCodigoPersona());
        dto.setCodigoPlantilla(r.getCodigoPlantilla());
        dto.setMonto(r.getMonto());
        dto.setPlazo(r.getPlazo());
        dto.setCuota(r.getCuota());
        dto.setCodigoMotivoPrestamo(r.getCodigoMotivoPrestamo());
        return dto;
    }

    public List<WfPlantillas> toDomainList(List<WfPlantillasEntity> list) {
        if (list == null) return List.of();
        return list.stream().map(this::toDomain).collect(Collectors.toList());
    }
}
