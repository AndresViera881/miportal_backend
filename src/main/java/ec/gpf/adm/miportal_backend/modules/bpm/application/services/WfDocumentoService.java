package ec.gpf.adm.miportal_backend.modules.bpm.application.services;

import ec.gpf.adm.miportal_backend.modules.bpm.application.dto.DocumentoArchivoDto;
import ec.gpf.adm.miportal_backend.modules.bpm.application.dto.DocumentoCatalogoDto;
import ec.gpf.adm.miportal_backend.modules.bpm.application.ports.in.DocumentoServicePortUseCase;
import ec.gpf.adm.miportal_backend.modules.bpm.application.ports.out.DocumentoRepositoryPort;
import ec.gpf.adm.miportal_backend.modules.bpm.domain.model.WfDocumento;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Orquesta los casos de uso de Documento.
 * Solo depende del output port — nunca toca JPA directamente.
 */

@Service
public class WfDocumentoService implements DocumentoServicePortUseCase {
    private final DocumentoRepositoryPort documentoRepositoryPort;

    public WfDocumentoService(DocumentoRepositoryPort documentoRepositoryPort) {
        this.documentoRepositoryPort = documentoRepositoryPort;
    }

    @Override
    public WfDocumento buscarPorId(Long id) {
        return documentoRepositoryPort.findById(id);
    }

    @Override
    public List<DocumentoCatalogoDto> buscarCatalogoDocumentos(Long codigoProceso) {
        return documentoRepositoryPort.buscarCatalogoDocumentos(codigoProceso);
    }

    @Override
    public Page<WfDocumento> listarSinContenido(Pageable pageable, Long codigoProceso, String dirigidoA) {
        return documentoRepositoryPort.listarSinContenido(pageable, codigoProceso, dirigidoA);
    }

    @Override
    public WfDocumento guardar(WfDocumento documento) {
        return documentoRepositoryPort.save(documento);
    }

    @Override
    public Page<DocumentoArchivoDto> buscarDocumentosPorFiltros(Long codigoProceso, Long codigo,
                                                                String descripcion,
                                                                List<String> estadosFiltro,
                                                                Pageable pageable) {
        return documentoRepositoryPort.buscarDocumentosPorFiltros(
                codigoProceso, codigo, descripcion, estadosFiltro, pageable);
    }
}
