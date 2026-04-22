package ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.adapter;

import ec.gpf.adm.miportal_backend.modules.servicios.application.dto.PlantillaExtraordinariaDto;
import ec.gpf.adm.miportal_backend.modules.servicios.application.dto.PlantillasDto;
import ec.gpf.adm.miportal_backend.modules.servicios.application.port.out.WfPlantillasRepositoryPort;
import ec.gpf.adm.miportal_backend.modules.servicios.domain.model.WfPlantillas;
import ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.adapter.jpa.repository.WfPlantillasJpaRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
public class WfPlantillasJpaAdapter implements WfPlantillasRepositoryPort {

    private final WfPlantillasJpaRepository jpaRepository;
    private final WfPlantillasMapper mapper;

    public WfPlantillasJpaAdapter(WfPlantillasJpaRepository jpaRepository,
                                  WfPlantillasMapper mapper) {
        this.jpaRepository = jpaRepository;
        this.mapper = mapper;
    }

    // listaPlantillaporProceso retorna List<WfPlantillasEntity> con estado=1
    @Override
    public List<WfPlantillas> listarTodasProceso(Long codigoProceso) {
        return mapper.toDomainList(jpaRepository.listaPlantillaporProceso(codigoProceso));
    }

    @Override
    public Page<WfPlantillas> listarTodas(Pageable pageable) {
        return jpaRepository.findAll(pageable).map(mapper::toDomain);
    }

    // buscarPorProceso: estado=1, orden por fecha_final desc
    @Override
    public Page<WfPlantillas> buscarPorProceso(Long codigoProceso, Pageable pageable) {
        return jpaRepository.buscarPorProceso(codigoProceso, pageable).map(mapper::toDomain);
    }

    // buscarPlantillasPorProceso: query enriquecida con JOINs a ad_empresas,
    // ad_sucursales y rh_mapeo_marca — retorna Page<PlantillasResponse> (projection)
    @Override
    public Page<PlantillasDto> buscarPlantillasPorProceso(Long codigoProceso, Pageable pageable) {
        return jpaRepository.buscarPlantillasPorProceso(codigoProceso, pageable)
                .map(mapper::toPlantillasDto);
    }

    @Override
    public Optional<WfPlantillas> buscarPoId(Long id) {
        return jpaRepository.findById(id).map(mapper::toDomain);
    }

    @Override
    public WfPlantillas guardar(WfPlantillas plantilla) {
        return mapper.toDomain(jpaRepository.save(mapper.toEntity(plantilla)));
    }

    // MAX(codigo) — retorna el último código insertado
    @Override
    public Long buscarUltimoRegistro() {
        return jpaRepository.buscarUltimoRegistro();
    }

    @Override
    public void eliminar(Long id) {
        jpaRepository.deleteById(id);
    }

    // UPDATE nativo — setea plantilla_extraordinaria='N'
    @Override
    public void actualizarPlantillaAExtraordinario(Long codigoPlantilla) {
        jpaRepository.actualizarPlantillaPorExt(codigoPlantilla);
    }

    // buscarPlantillaDisponible: filtra por fecha_actual entre fechaInicial y fechaFinal
    // y estado=1 — usado para saber qué plantilla está vigente
    @Override
    public List<WfPlantillas> buscarPlantillaDisponible(String fechaActual, Long codigoProceso) {
        return mapper.toDomainList(
                jpaRepository.buscarPlantillaDisponible(fechaActual, codigoProceso));
    }

    // JOIN con wf_plantilla_extraordinaria — retorna datos del beneficiario + plantilla
    @Override
    public PlantillaExtraordinariaDto buscarPlantillaExtCodigoPersona(Long codigoPersona) {
        return mapper.toPlantillaExtDto(
                jpaRepository.buscarPlantillaExtCodigoPersona(codigoPersona));
    }

    // Busca por proceso + marca + fecha — retorna Optional para manejo de "no encontrado"
    @Override
    public Optional<WfPlantillas> buscarPorProcesoMarca(Long codigoProceso, String codigoMarca,
                                                        String fechaActual) {
        return Optional.ofNullable(
                mapper.toDomain(jpaRepository.buscarPlantillaPorProcesoMarca(
                        codigoProceso, codigoMarca, fechaActual)));
    }

    // Busca por proceso + regional (sin filtro de fecha — estado=1)
    @Override
    public Optional<WfPlantillas> buscarPorProcesoyRegional(Long codigoProceso,
                                                            Long codigoRegional) {
        return Optional.ofNullable(
                mapper.toDomain(jpaRepository.buscarPlantillaPorProcesoRegional(
                        codigoProceso, codigoRegional)));
    }

    // Busca por proceso + marca + género + fecha — más específico que buscarPorProcesoMarca
    @Override
    public Optional<WfPlantillas> buscarPorProcesoyMarcaGenero(Long codigoProceso,
                                                               String codigoMarca,
                                                               String genero,
                                                               String fechaActual) {
        return Optional.ofNullable(
                mapper.toDomain(jpaRepository.buscarPlantillaPorProcesoMarcaGenero(
                        codigoProceso, codigoMarca, genero, fechaActual)));
    }
}
