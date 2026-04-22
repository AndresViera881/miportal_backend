package ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.rest.mapper;

import ec.gpf.adm.miportal_backend.modules.servicios.domain.model.WfSolicitudesColaborador;
import ec.gpf.adm.miportal_backend.modules.servicios.domain.model.WfSolicitudesColaboradorDet;
import ec.gpf.adm.miportal_backend.modules.servicios.domain.model.WfSolicitudesColaboradoresDetPK;
import ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.rest.dto.request.SolicitudDetalleRequest;
import ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.rest.dto.request.SolicitudRequest;
import org.springframework.stereotype.Component;

@Component
public class SolicitudDtoMapper {

    public WfSolicitudesColaborador toDomain(SolicitudRequest r) {
        WfSolicitudesColaborador d = new WfSolicitudesColaborador();
        d.setAcumulaDecimoCuarto(r.getAcumulaDecimoCuarto());
        d.setAcumulaDecimoTercero(r.getAcumulaDecimoTercero());
        d.setCodigoCentroCostos(r.getCodigoCentroCostos());
        d.setCodigoEmpleado(r.getCodigoEmpleado());
        d.setCodigoEmpresa(r.getCodigoEmpresa());
        d.setCodigoEstadoCelular(r.getCodigoEstadoCelular());
        d.setCodigoEstadoSolicitud(r.getCodigoEstadoSolicitud());
        d.setCodigoLugarEntrega(r.getCodigoLugarEntrega());
        d.setCodigoMotivoPrestamo(r.getCodigoMotivoPrestamo());
        d.setCodigoMotivoSolicitud(r.getCodigoMotivoSolicitud());
        d.setCodigoPlantilla(r.getCodigoPlantilla());
        d.setComentario(r.getComentario());
        d.setComentarioTramite(r.getComentarioTramite());
        d.setCuotaMaxima(r.getCuotaMaxima());
        d.setCuotaSolicitada(r.getCuotaSolicitada());
        d.setFechaAcreditacion(r.getFechaAcreditacion());
        d.setFechaAnulacion(r.getFechaAnulacion());
        d.setFechaAtencion(r.getFechaAtencion());
        d.setFechaEntrega(r.getFechaEntrega());
        d.setFechaEnvio(r.getFechaEnvio());
        d.setFechaPrimeraCuota(r.getFechaPrimeraCuota());
        d.setImpreso(r.getImpreso());
        d.setNombreUsuario(r.getNombreUsuario());
        d.setNuevoAportante(r.getNuevoAportante());
        d.setNumeroTarjeta(r.getNumeroTarjeta());
        d.setTasaInteres(r.getTasaInteres());
        d.setTipoSolicitud(r.getTipoSolicitud());
        d.setTotal(r.getTotal());
        d.setUsuarioAtiende(r.getUsuarioAtiende());
        d.setValorCuota(r.getValorCuota());
        d.setValorEncaje(r.getValorEncaje());
        d.setTerminosCondiciones(r.getTerminosCondiciones());
        d.setNotificacion(r.getNotificacion());
        return d;
    }

    public WfSolicitudesColaboradorDet toDetalleDomain(SolicitudDetalleRequest r,
                                                       long codigoSolicitud, long linea) {
        WfSolicitudesColaboradorDet d = new WfSolicitudesColaboradorDet();
        WfSolicitudesColaboradoresDetPK pk = new WfSolicitudesColaboradoresDetPK();
        pk.setCodigoSolicitudColaborador(codigoSolicitud);
        pk.setLinea(linea);
        d.setId(pk);
        d.setCantidadMaxima(r.getCantidadMaxima());
        d.setCantidadSolicitada(r.getCantidadSolicitada());
        d.setCodigoItem(r.getCodigoItem());
        d.setCodigoTalla(r.getCodigoTalla());
        d.setCodigoCelular(r.getCodigoCelular());
        d.setCodigoCabecera(r.getCodigoCabecera());
        d.setCodigoColor(r.getCodigoColor());
        d.setEquipoIncluido(r.getEquipoIncluido());
        d.setNota(r.getNota());
        d.setPorcentajeColaborador(r.getPorcentajeColaborador());
        d.setPorcentajeEmpresa(r.getPorcentajeEmpresa());
        d.setPrecioTotal(r.getPrecioTotal());
        d.setPrecioUnitario(r.getPrecioUnitario());
        d.setSubsidioTotal(r.getSubsidioTotal());
        d.setSubsidioUnitario(r.getSubsidioUnitario());
        d.setTotal(r.getTotal());
        d.setValorReferencial(r.getValorReferencial());
        d.setNumeroCelular(r.getNumeroCelular());
        d.setIdPadres(r.getIdPadres());
        d.setNombrePadres(r.getNombrePadres());
        d.setModeloEquipo(r.getModeloEquipo());
        return d;
    }

}
