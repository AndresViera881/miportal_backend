package ec.gpf.adm.miportal_backend.modules.rrhh.application.port.in;


import java.util.List;

/**
 * INPUT PORT — casos de uso para RhRolNominaSap.
 * Llamado por RhRolNominaSapController (infrastructure).
 * Implementado por RhRolNominaSapService (application).
 * Refleja exactamente los métodos del RhRolNominaSapService original.
 */

public interface RhRolNominaSapServicePortUseCase {
    List<String> obtenerListaColaboradores(String supervisorActual);
    int buscarTotalColaboradoresSupervisor(String supervisorRh);
}
