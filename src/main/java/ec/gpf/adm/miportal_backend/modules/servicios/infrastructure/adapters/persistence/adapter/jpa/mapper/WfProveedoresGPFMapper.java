package ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.adapter.jpa.mapper;

import ec.gpf.adm.miportal_backend.modules.servicios.application.dto.ResponseProveedoresGPFDto;
import ec.gpf.adm.miportal_backend.modules.servicios.application.dto.response.ResponseProveedoresGPF;
import ec.gpf.adm.miportal_backend.modules.servicios.domain.model.WfProveedoresGPF;
import ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.entity.WfProveedoresGPFentity;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class WfProveedoresGPFMapper {
    public WfProveedoresGPF toDomain(WfProveedoresGPFentity e) {
        if (e == null) return null;
        WfProveedoresGPF d = new WfProveedoresGPF();
        d.setCodigoPersona(e.getCodigoPersona());
        d.setUsuarioBancoDepositoCelular(e.getUsuarioBancoDepositoCelular());
        d.setBancoDepositoCelulares(e.getBancoDepositoCelulares());
        d.setClienteDepositoCelular(e.getClienteDepositoCelular());
        d.setUrlTelefonos(e.getUrlTelefonos());
        d.setUrlLogo(e.getUrlLogo());
        d.setUrlPlantillaArchivo(e.getUrlPlantillaArchivo());
        d.setTiempoRenovacion(e.getTiempoRenovacion());
        d.setSalarioInternetMovil(e.getSalarioInternetMovil());
        d.setTipoItemPlanLaptopExtra(e.getTipoItemPlanLaptopExtra());
        d.setSalarioLaptop(e.getSalarioLaptop());
        d.setTiempoRenovacionPlanLaptop(e.getTiempoRenovacionPlanLaptop());
        // NOTA: la relación @OneToOne abPersona se ignora — no pertenece al dominio
        return d;
    }

    public WfProveedoresGPFentity toEntity(WfProveedoresGPF d) {
        if (d == null) return null;
        WfProveedoresGPFentity e = new WfProveedoresGPFentity();
        e.setCodigoPersona(d.getCodigoPersona());
        e.setUsuarioBancoDepositoCelular(d.getUsuarioBancoDepositoCelular());
        e.setBancoDepositoCelulares(d.getBancoDepositoCelulares());
        e.setClienteDepositoCelular(d.getClienteDepositoCelular());
        e.setUrlTelefonos(d.getUrlTelefonos());
        e.setUrlLogo(d.getUrlLogo());
        e.setUrlPlantillaArchivo(d.getUrlPlantillaArchivo());
        e.setTiempoRenovacion(d.getTiempoRenovacion());
        e.setSalarioInternetMovil(d.getSalarioInternetMovil());
        e.setTipoItemPlanLaptopExtra(d.getTipoItemPlanLaptopExtra());
        e.setSalarioLaptop(d.getSalarioLaptop());
        e.setTiempoRenovacionPlanLaptop(d.getTiempoRenovacionPlanLaptop());
        return e;
    }

    // La query buscarProveedores() hace JOIN con ab_personas y devuelve
    // ResponseProveedoresGPF (projection) con nombres y razonSocial calculados.
    // Lo mapeamos al DTO que el service y controller consumen.
    public ResponseProveedoresGPFDto toDto(ResponseProveedoresGPF r) {
        if (r == null) return null;
        ResponseProveedoresGPFDto dto = new ResponseProveedoresGPFDto();
        dto.setCodigoProveedor(r.getCodigoProveedor());
        dto.setNombres(r.getNombres());
        dto.setRazonSocial(r.getRazonSocial());
        dto.setUsuarioBancoDepositoCelular(r.getUsuarioBancoDepositoCelular());
        dto.setBancoDepositoCelulares(r.getBancoDepositoCelulares());
        dto.setClienteDepositoCelular(r.getClienteDepositoCelular());
        return dto;
    }

    public List<ResponseProveedoresGPFDto> toDtoList(List<ResponseProveedoresGPF> list) {
        if (list == null) return List.of();
        return list.stream().map(this::toDto).collect(Collectors.toList());
    }
}
