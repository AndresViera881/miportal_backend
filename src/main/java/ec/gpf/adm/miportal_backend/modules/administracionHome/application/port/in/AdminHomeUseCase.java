package ec.gpf.adm.miportal_backend.modules.administracionHome.application.port.in;

import ec.gpf.adm.miportal_backend.modules.administracionHome.application.dto.request.AdminHomeFiltroRequest;
import ec.gpf.adm.miportal_backend.modules.administracionHome.application.dto.request.AdminHomeRequest;
import ec.gpf.adm.miportal_backend.modules.administracionHome.application.dto.response.AdminHomeResponse;
import ec.gpf.adm.miportal_backend.modules.administracionHome.application.dto.response.AdminHomeResponseDto;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

/**
 * PUERTO DE ENTRADA
 *
 * Define QUÉ puede hacer el sistema desde afuera (desde el Controller).
 * El Controller solo conoce esta interfaz, nunca la implementación.
 *
 * Equivalente abstracto de tu WfAdminHomeService original,
 * pero los métodos trabajan con DTOs, no con Entity JPA.
 */
public interface AdminHomeUseCase {
    // Equivale a: buscarFiltrosBusqueda()
    Page<AdminHomeResponseDto> buscarFiltrosBusqueda(AdminHomeFiltroRequest filtro, Pageable pageable);

    // Equivale a: buscarPorTipoContenedorCodigoDivision()
    List<AdminHomeResponseDto> buscarPorTipoContenedorCodigoDivision(Long codigoDivision);

    // Equivale a: buscarContenedoresHijos()
    List<AdminHomeResponseDto> buscarContenedoresHijos(Long codigoPadre);

    // Equivale a: buscarPorCodigo()
    AdminHomeResponseDto buscarPorCodigo(Long codigo);

    // Equivale a: guardar() — para crear
    AdminHomeResponseDto guardar(AdminHomeRequest request, String usuarioResponsable);

    // Para actualizar (busca + modifica + guarda)
    AdminHomeResponseDto actualizar(Long codigo, AdminHomeRequest request, String usuarioResponsable);

    // Equivale a: eliminarcontenedoresHijos()
    void eliminarContenedoresHijos(Long codigoDivision);

    // Equivale a: delete()
    void delete(Long codigo);
}
