package ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.adapter.jpa.mapper;

import ec.gpf.adm.miportal_backend.modules.servicios.domain.model.WfRegistrosFideicomiso;
import ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.entity.WfRegistrosFideicomisoEntity;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class WfRegistrosFideicomisoMapper {

    public WfRegistrosFideicomiso toDomain(WfRegistrosFideicomisoEntity e) {
        if (e == null) return null;
        WfRegistrosFideicomiso d = new WfRegistrosFideicomiso();
        d.setCodigoPersona(e.getCodigoPersona());
        d.setActivo(e.getActivo());
        d.setFechaIngreso(e.getFechaIngreso());
        d.setFechaSalida(e.getFechaSalida());
        d.setValorActualAhorro(e.getValorActualAhorro());
        d.setSaldoInicial(e.getSaldoInicial());
        d.setTransfiereFondos(e.getTransfiereFondos());
        d.setCapitalAhorrado(e.getCapitalAhorrado());
        d.setInteresAhorrado(e.getInteresAhorrado());
        // @Formula — JPA lo calcula al leer; lo pasamos tal cual al dominio
        d.setTotalAhorrado(e.getTotalAhorrado());
        d.setFechaActualizacionAhorro(e.getFechaActualizacionAhorro());
        d.setSaldoPrestamoActual(e.getSaldoPrestamoActual());
        d.setFechaActualizacionPrestamo(e.getFechaActualizacionPrestamo());
        d.setCalificacionRiesgo(e.getCalificacionRiesgo());
        d.setObservacionCalificacion(e.getObservacionCalificacion());
        // La relación @OneToOne abPersonas se ignora
        return d;
    }

    public WfRegistrosFideicomisoEntity toEntity(WfRegistrosFideicomiso d) {
        if (d == null) return null;
        WfRegistrosFideicomisoEntity e = new WfRegistrosFideicomisoEntity();
        e.setCodigoPersona(d.getCodigoPersona());
        e.setActivo(d.getActivo());
        e.setFechaIngreso(d.getFechaIngreso());
        e.setFechaSalida(d.getFechaSalida());
        e.setValorActualAhorro(d.getValorActualAhorro());
        e.setSaldoInicial(d.getSaldoInicial());
        e.setTransfiereFondos(d.getTransfiereFondos());
        e.setCapitalAhorrado(d.getCapitalAhorrado());
        e.setInteresAhorrado(d.getInteresAhorrado());
        // totalAhorrado es @Formula — solo lectura, NO se persiste
        e.setFechaActualizacionAhorro(d.getFechaActualizacionAhorro());
        e.setSaldoPrestamoActual(d.getSaldoPrestamoActual());
        e.setFechaActualizacionPrestamo(d.getFechaActualizacionPrestamo());
        e.setCalificacionRiesgo(d.getCalificacionRiesgo());
        e.setObservacionCalificacion(d.getObservacionCalificacion());
        return e;
    }

    public List<WfRegistrosFideicomiso> toDomainList(List<WfRegistrosFideicomisoEntity> list) {
        if (list == null) return List.of();
        return list.stream().map(this::toDomain).collect(Collectors.toList());
    }
}
