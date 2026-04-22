package ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.rest.mapper;

import ec.gpf.adm.miportal_backend.modules.servicios.domain.model.*;
import ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.rest.dto.request.PlantillaDetalleRequest;
import ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.rest.dto.request.PlantillaExtraordinariaRequest;
import ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.rest.dto.request.PlantillaRequest;
import org.springframework.stereotype.Component;

@Component
public class PlantillaDtoMapper {

    public WfPlantillas toDomain(PlantillaRequest r) {
        WfPlantillas d = new WfPlantillas();
        d.setCodigoProceso(r.getCodigoProceso());
        d.setCodigoEstadoPlantilla(r.getCodigoEstadoPlantilla());
        d.setCodigoEmpresa(r.getCodigoEmpresa());
        d.setCodigoSucursal(r.getCodigoSucursal());
        d.setCodigoMarca(r.getCodigoMarca());
        d.setDescripcion(r.getDescripcion());
        d.setFechaFinal(r.getFechaFinal());
        d.setFechaInicial(r.getFechaInicial());
        d.setFechaEntrega(r.getFechaEntrega());
        d.setEntrega(r.getEntrega());
        d.setNombreUsuario(r.getNombreUsuario());
        d.setPagoCuotas(r.getPagoCuotas());
        d.setPorcentajeColaborador(r.getPorcentajeColaborador());
        d.setPorcentajeEmpresa(r.getPorcentajeEmpresa());
        d.setPorcentajeTiempo(r.getPorcentajeTiempo());
        d.setGenero(r.getGenero());
        d.setCodigoRegional(r.getCodigoRegional());
        d.setPlantillaExtraordinaria(r.getPlantillaExtraordinaria());
        return d;
    }

    public WfPlantillasDetalle toDetalleDomain(PlantillaDetalleRequest r, long codigoPlantilla, long linea) {
        WfPlantillasDetalle d = new WfPlantillasDetalle();
        WfPlantillasDetallePK pk = new WfPlantillasDetallePK();
        pk.setCodigoPlantilla(codigoPlantilla);
        pk.setLinea(linea);
        d.setId(pk);
        d.setCodigoItem(r.getCodigoItem());
        d.setCantidadMaxima(r.getCantidadMaxima());
        d.setValorReferencial(r.getValorReferencial());
        d.setPorcentajeColaborador(r.getPorcentajeColaborador());
        d.setPorcentajeEmpresa(r.getPorcentajeEmpresa());
        d.setCodigoColor(r.getCodigoColor());
        return d;
    }

    public WfPlantillaExtraordinaria toBeneficiarioDomain(PlantillaExtraordinariaRequest r, long codigoPlantilla) {
        WfPlantillaExtraordinaria d = new WfPlantillaExtraordinaria();
        WfPlantillaExtraordinariaPK pk = new WfPlantillaExtraordinariaPK();
        pk.setCodigoPlantilla(codigoPlantilla);
        pk.setCodigoPersona(r.getCodigoPersona());
        d.setId(pk);
        d.setCuota(r.getCuota());
        d.setMonto(r.getMonto());
        d.setPlazo(r.getPlazo());
        d.setInteres(r.getInteres());
        d.setCodigoMotivoPrestamo(r.getCodigoMotivoPrestamo());
        return d;
    }
}
