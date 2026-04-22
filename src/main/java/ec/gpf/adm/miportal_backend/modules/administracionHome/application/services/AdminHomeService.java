package ec.gpf.adm.miportal_backend.modules.administracionHome.application.services;

import ec.gpf.adm.miportal_backend.modules.administracionHome.application.dto.request.AdminHomeFiltroRequest;
import ec.gpf.adm.miportal_backend.modules.administracionHome.application.dto.request.AdminHomeRequest;
import ec.gpf.adm.miportal_backend.modules.administracionHome.application.dto.response.AdminHomeResponse;
import ec.gpf.adm.miportal_backend.modules.administracionHome.application.dto.response.AdminHomeResponseDto;
import ec.gpf.adm.miportal_backend.modules.administracionHome.application.port.in.AdminHomeUseCase;
import ec.gpf.adm.miportal_backend.modules.administracionHome.application.port.out.AdminHomeRepositoryPort;
import ec.gpf.adm.miportal_backend.modules.administracionHome.domain.exception.AdminHomeNotFoundException;
import ec.gpf.adm.miportal_backend.modules.administracionHome.domain.model.AdminHome;
import ec.gpf.adm.miportal_backend.modules.administracionHome.application.mapper.AdminHomeMapper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

/**
 * IMPLEMENTACIÓN DEL CASO DE USO
 *
 * Implementa AdminHomeUseCase (puerto de entrada).
 * Usa AdminHomeRepositoryPort (puerto de salida) — nunca JPA directamente.
 * Usa AdminHomeDtoMapper para convertir entre dominio y DTOs.
 *
 * Equivalente a tu WfAdmHomeImpl, pero desacoplado de JPA.
 */
@Service
public class AdminHomeService implements AdminHomeUseCase {

    private final AdminHomeRepositoryPort repositoryPort;
    private final AdminHomeMapper mapper;

    public AdminHomeService(AdminHomeRepositoryPort repositoryPort,
                            AdminHomeMapper mapper) {
        this.repositoryPort = repositoryPort;
        this.mapper = mapper;
    }

    // -------------------------------------------------------
    // Consultas
    // -------------------------------------------------------

    @Override
    public Page<AdminHomeResponseDto> buscarFiltrosBusqueda(AdminHomeFiltroRequest filtro, Pageable pageable) {
        return repositoryPort
                .buscarFiltrosBusqueda(filtro.getTipo(), filtro.getEstadosFiltro(), pageable)
                .map(mapper::toResponse);
    }

    @Override
    public List<AdminHomeResponseDto> buscarPorTipoContenedorCodigoDivision(Long codigoDivision) {
        return repositoryPort.buscarPorTipoContenedorCodigoDivision(codigoDivision)
                .stream()
                .map(mapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public List<AdminHomeResponseDto> buscarContenedoresHijos(Long codigoPadre) {
        return repositoryPort.buscarContenedoresHijos(codigoPadre)
                .stream()
                .map(mapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public AdminHomeResponseDto buscarPorCodigo(Long codigo) {
        AdminHome domain = repositoryPort.buscarPorCodigo(codigo)
                .orElseThrow(() -> new AdminHomeNotFoundException("El codigo no ha sido encontrado"));
        return mapper.toResponse(domain);
    }

    // -------------------------------------------------------
    // Escritura
    // -------------------------------------------------------

    @Override
    public AdminHomeResponseDto guardar(AdminHomeRequest request, String usuarioResponsable) {
        AdminHome domain = mapper.toDomain(request);
        domain.registrarActualizacion(usuarioResponsable);
        AdminHome guardado = repositoryPort.save(domain);
        return mapper.toResponse(guardado);
    }

    @Override
    public AdminHomeResponseDto actualizar(Long codigo, AdminHomeRequest request, String usuarioResponsable) {
        AdminHome existente = repositoryPort.buscarPorCodigo(codigo)
                .orElseThrow(() -> new AdminHomeNotFoundException("El codigo no ha sido encontrado"));

        existente.setNombre(request.getNombre());
        existente.setComentario(request.getComentario());
        existente.setTipoContenedor(request.getTipoContenedor());
        existente.setTipoContenido(request.getTipoContenido());
        existente.setUrl(request.getUrl());
        existente.setIconoCard(request.getIconoCard());
        existente.setVistaCard(request.getVistaCard());
        existente.setNombrePdf(request.getNombrePdf());
        existente.setTipoImagenContenedor(request.getTipoImagenContenedor());
        existente.registrarActualizacion(usuarioResponsable);

        return mapper.toResponse(repositoryPort.save(existente));
    }

    @Override
    public void eliminarContenedoresHijos(Long codigoDivision) {
        repositoryPort.deleteContenedoresInternos(codigoDivision);
    }

    @Override
    public void delete(Long codigo) {
        repositoryPort.buscarPorCodigo(codigo)
                .orElseThrow(() -> new AdminHomeNotFoundException("El codigo no ha sido encontrado"));
        repositoryPort.deleteById(codigo);
    }
}
