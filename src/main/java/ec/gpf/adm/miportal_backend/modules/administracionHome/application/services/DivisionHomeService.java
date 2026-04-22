package ec.gpf.adm.miportal_backend.modules.administracionHome.application.services;

import ec.gpf.adm.miportal_backend.modules.administracionHome.application.dto.request.DivisionHomeFiltroRequest;
import ec.gpf.adm.miportal_backend.modules.administracionHome.application.dto.request.DivisionHomeRequest;
import ec.gpf.adm.miportal_backend.modules.administracionHome.application.dto.response.CatalogoResponseDto;
import ec.gpf.adm.miportal_backend.modules.administracionHome.application.dto.response.DivisionHomeResponseDto;
import ec.gpf.adm.miportal_backend.modules.administracionHome.application.mapper.DivisionHomeMapper;
import ec.gpf.adm.miportal_backend.modules.administracionHome.application.port.in.DivisionHomeUseCase;
import ec.gpf.adm.miportal_backend.modules.administracionHome.application.port.out.AdminHomeRepositoryPort;
import ec.gpf.adm.miportal_backend.modules.administracionHome.application.port.out.DivisionHomeRepositoryPort;
import ec.gpf.adm.miportal_backend.modules.administracionHome.domain.exception.DivisionHomeNotFoundException;
import ec.gpf.adm.miportal_backend.modules.administracionHome.domain.model.DivisionHome;
import jakarta.transaction.Transactional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DivisionHomeService implements DivisionHomeUseCase {

    private final DivisionHomeRepositoryPort divisionHomeRepositoryPort;
    private final AdminHomeRepositoryPort adminHomeRepositoryPort; // ← para eliminar hijos
    private final DivisionHomeMapper mapper;

    public DivisionHomeService(DivisionHomeRepositoryPort divisionHomeRepositoryPort,
                               AdminHomeRepositoryPort adminHomeRepositoryPort,
                               DivisionHomeMapper mapper) {
        this.divisionHomeRepositoryPort = divisionHomeRepositoryPort;
        this.adminHomeRepositoryPort = adminHomeRepositoryPort;
        this.mapper = mapper;
    }


    @Override
    public List<CatalogoResponseDto> listarCatalogoDivisiones() {
        return divisionHomeRepositoryPort.listardivisionesHome();
    }

    @Override
    public Page<DivisionHomeResponseDto> buscarConFiltros(DivisionHomeFiltroRequest filtro, Pageable pageable) {
        return divisionHomeRepositoryPort
                .buscarFiltrosBusqueda(filtro.getCodigo(), filtro.getEstadosFiltro(), pageable)
                .map(mapper::toResponse);
    }

    @Override
    public DivisionHomeResponseDto buscarPorCodigo(Long codigo) {
        DivisionHome domain = divisionHomeRepositoryPort.findById(codigo)
                .orElseThrow(() -> new DivisionHomeNotFoundException("El codigo no ha sido encontrado"));
        return mapper.toResponse(domain);
    }

    @Override
    public DivisionHomeResponseDto guardar(DivisionHomeRequest request, String usuarioResponsable) {
        DivisionHome domain = mapper.toDomain(request);
        domain.registrarActualizacion(usuarioResponsable);
        return mapper.toResponse(divisionHomeRepositoryPort.save(domain));
    }

    @Override
    public DivisionHomeResponseDto actualizar(Long codigo, DivisionHomeRequest request, String usuarioResponsable) {
        DivisionHome existente = divisionHomeRepositoryPort.findById(codigo)
                .orElseThrow(() -> new DivisionHomeNotFoundException("El codigo no ha sido encontrado"));
        existente.setNombre(request.getNombre());
        existente.setComentario(request.getComentario());
        existente.setActivo("S".equalsIgnoreCase(request.getActivo()));
        existente.registrarActualizacion(usuarioResponsable);
        return mapper.toResponse(divisionHomeRepositoryPort.save(existente));
    }

    @Override
    @Transactional
    public void eliminar(Long codigo) {
        divisionHomeRepositoryPort.findById(codigo)
                .orElseThrow(() -> new DivisionHomeNotFoundException("El codigo no ha sido encontrado"));
        adminHomeRepositoryPort.deleteContenedoresInternos(codigo);
        // Luego eliminar la división
        divisionHomeRepositoryPort.deleteById(codigo);
    }
}
