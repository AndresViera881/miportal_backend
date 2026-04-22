package ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.adapter;

import ec.gpf.adm.miportal_backend.modules.servicios.application.dto.CatalogoDto;
import ec.gpf.adm.miportal_backend.modules.servicios.application.port.out.WfLugaresEntregaSolicitudRepositoryPort;
import ec.gpf.adm.miportal_backend.modules.servicios.domain.model.WfLugaresEntregaSolicitud;
import ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.adapter.jpa.mapper.WfLugaresEntregaSolicitudMapper;
import ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.adapter.jpa.repository.WfLugaresEntregaSolicitudJpaRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
public class WfLugaresEntregaSolicitudJpaAdapter implements WfLugaresEntregaSolicitudRepositoryPort {

    private final WfLugaresEntregaSolicitudJpaRepository jpaRepository;
    private final WfLugaresEntregaSolicitudMapper mapper;

    public WfLugaresEntregaSolicitudJpaAdapter(WfLugaresEntregaSolicitudJpaRepository jpaRepository,
                                               WfLugaresEntregaSolicitudMapper mapper) {
        this.jpaRepository = jpaRepository;
        this.mapper = mapper;
    }

    @Override
    public Page<WfLugaresEntregaSolicitud> listarTodas(Pageable pageable) {
        return jpaRepository.listarLugarEntregaPorPagina(pageable).map(mapper::toDomain);
    }

    @Override
    public Page<WfLugaresEntregaSolicitud> buscarPorProceso(Long codigoProceso, Pageable pageable) {
        return jpaRepository.buscarListaPaginadaPorProceso(codigoProceso, pageable)
                .map(mapper::toDomain);
    }

    @Override
    public WfLugaresEntregaSolicitud guardar(WfLugaresEntregaSolicitud lugar) {
        return mapper.toDomain(jpaRepository.save(mapper.toEntity(lugar)));
    }

    @Override
    public Optional<WfLugaresEntregaSolicitud> buscarPorCodigo(Long codigo) {
        return jpaRepository.findById(codigo).map(mapper::toDomain);
    }

    @Override
    public List<WfLugaresEntregaSolicitud> buscarListaPorProcesoSucursal(Long codigoProceso,
                                                                         Long codigoSucursal) {
        return mapper.toDomainList(
                jpaRepository.buscarListaPorProcesoSucursal(codigoProceso, codigoSucursal));
    }

    // buscarListaPorCodigoProceso retorna List<CatalogoResponse> — projection simple
    @Override
    public List<CatalogoDto> buscarListaPorCodigoProceso(Long codigoProceso) {
        return mapper.toCatalogoDtoList(
                jpaRepository.buscarListaPorCodigoProceso(codigoProceso));
    }

    // buscarFiltrosBusqueda hace JOIN con ad_sucursales — retorna Page<CatalogoResponse>
    // con codigo, descripcion, nombreSucursal, codigoSucursal, activo
    @Override
    public Page<CatalogoDto> buscarFiltrosBusqueda(Long codigoProceso, Long codigo,
                                                   Long codigoSucursal, String descripcion,
                                                   List<String> estadosFiltros, Pageable pageable) {
        return jpaRepository.buscarFiltrosBusqueda(
                        codigoProceso, codigo, codigoSucursal, descripcion, estadosFiltros, pageable)
                .map(mapper::toCatalogoDto);
    }

    @Override
    public void eliminar(Long codigo) {
        jpaRepository.deleteById(codigo);
    }
}
