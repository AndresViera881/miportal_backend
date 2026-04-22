package ec.gpf.adm.miportal_backend.modules.bpm.application.ports.out;

import ec.gpf.adm.miportal_backend.modules.bpm.application.dto.DocumentoArchivoDto;
import ec.gpf.adm.miportal_backend.modules.bpm.application.dto.DocumentoCatalogoDto;
import ec.gpf.adm.miportal_backend.modules.bpm.domain.model.WfDocumento;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

/**
 * OUTPUT PORT — lo que la aplicación necesita de persistencia para Documento.
 * Implementado por DocumentoJpaAdapter (infrastructure).
 */

public interface DocumentoRepositoryPort {
    WfDocumento findById(Long id);
    List<DocumentoCatalogoDto> buscarCatalogoDocumentos(Long codigoProceso);
    Page<WfDocumento> listarSinContenido(Pageable pageable, Long codigoProceso, String dirigidoA);
    WfDocumento save(WfDocumento documento);
    Page<DocumentoArchivoDto> buscarDocumentosPorFiltros(Long codigoProceso, Long codigo,
                                                         String descripcion,
                                                         List<String> estadosFiltro,
                                                         Pageable pageable);
}
