package ec.gpf.adm.miportal_backend.modules.bpm.application.ports.in;

import ec.gpf.adm.miportal_backend.modules.bpm.application.dto.DocumentoArchivoDto;
import ec.gpf.adm.miportal_backend.modules.bpm.application.dto.DocumentoCatalogoDto;
import ec.gpf.adm.miportal_backend.modules.bpm.domain.model.WfDocumento;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

/**
 * INPUT PORT — casos de uso expuestos para Documento.
 * Llamado por DocumentosController (infrastructure).
 * Implementado por DocumentoService (application).
 */

public interface DocumentoServicePortUseCase {
    WfDocumento buscarPorId(Long id);
    List<DocumentoCatalogoDto> buscarCatalogoDocumentos(Long codigoProceso);
    Page<WfDocumento> listarSinContenido(Pageable pageable, Long codigoProceso, String dirigidoA);
    WfDocumento guardar(WfDocumento documento);
    Page<DocumentoArchivoDto> buscarDocumentosPorFiltros(Long codigoProceso, Long codigo,
                                                         String descripcion,
                                                         List<String> estadosFiltro,
                                                         Pageable pageable);
}
