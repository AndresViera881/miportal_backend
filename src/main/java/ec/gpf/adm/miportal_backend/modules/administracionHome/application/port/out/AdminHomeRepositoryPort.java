package ec.gpf.adm.miportal_backend.modules.administracionHome.application.port.out;

import ec.gpf.adm.miportal_backend.modules.administracionHome.domain.model.AdminHome;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import java.util.List;
import java.util.Optional;

/**
 * PUERTO DE SALIDA
 *
 * Define QUÉ operaciones necesita la aplicación de la persistencia.
 * NO sabe si la implementación usa JPA, MongoDB, una API externa, etc.
 *
 * Equivalente abstracto de tu WfAdminHomeRepository original,
 * pero sin @Query, sin JPA, sin Entity — solo firmas de métodos.
 */
public interface AdminHomeRepositoryPort {
    // Equivale a: buscarFiltrosBusqueda()
    Page<AdminHome> buscarFiltrosBusqueda(String tipo, List<String> estadosFiltro, Pageable pageable);

    // Equivale a: buscarPorTipoContenedorCodigoDivision()
    List<AdminHome> buscarPorTipoContenedorCodigoDivision(Long codigoDivision);

    // Equivale a: buscarContenedoresHijos()
    List<AdminHome> buscarContenedoresHijos(Long codigoPadre);

    // Equivale a: findById()
    Optional<AdminHome> buscarPorCodigo(Long codigo);

    // Equivale a: deleteContenedoresInternos()
    void deleteContenedoresInternos(Long codigoDivision);

    // Equivale a: save()
    AdminHome save(AdminHome adminHome);

    // Equivale a: deleteById()
    void deleteById(Long codigo);
}
