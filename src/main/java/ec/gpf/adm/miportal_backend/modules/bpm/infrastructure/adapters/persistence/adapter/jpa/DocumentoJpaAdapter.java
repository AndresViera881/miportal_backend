package ec.gpf.adm.miportal_backend.modules.bpm.infrastructure.adapters.persistence.adapter.jpa;

import ec.gpf.adm.miportal_backend.modules.bpm.application.dto.DocumentoArchivoDto;
import ec.gpf.adm.miportal_backend.modules.bpm.application.dto.DocumentoCatalogoDto;
import ec.gpf.adm.miportal_backend.modules.bpm.application.ports.out.DocumentoRepositoryPort;
import ec.gpf.adm.miportal_backend.modules.bpm.domain.model.WfDocumento;
import ec.gpf.adm.miportal_backend.modules.bpm.infrastructure.adapters.persistence.adapter.jpa.mapper.DocumentoEntityMapper;
import ec.gpf.adm.miportal_backend.modules.bpm.infrastructure.adapters.persistence.adapter.jpa.repository.WfDocumentosJpaRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * Implementa DocumentoRepositoryPort (output port).
 * Único punto donde la capa de aplicación toca JPA para Documento.
 */

@Component
public class DocumentoJpaAdapter implements DocumentoRepositoryPort {

    private final WfDocumentosJpaRepository jpaRepository;
    private final DocumentoEntityMapper mapper;

    public DocumentoJpaAdapter(WfDocumentosJpaRepository jpaRepository,
                               DocumentoEntityMapper mapper) {
        this.jpaRepository = jpaRepository;
        this.mapper        = mapper;
    }

    @Override
    public WfDocumento findById(Long id) {
        return jpaRepository.findById(id)
                .map(mapper::toDomain)
                .orElse(null);
    }

    @Override
    public List<DocumentoCatalogoDto> buscarCatalogoDocumentos(Long codigoProceso) {
        return mapper.toCatalogoDtoList(jpaRepository.buscarCatalogoDocumentos(codigoProceso));
    }

    @Override
    public Page<WfDocumento> listarSinContenido(Pageable pageable,
                                                Long codigoProceso,
                                                String dirigidoA) {
        return mapper.toDomainPage(
                jpaRepository.listarSinContenido(pageable, codigoProceso, dirigidoA));
    }

    @Override
    public WfDocumento save(WfDocumento documento) {
        return mapper.toDomain(
                jpaRepository.save(mapper.toEntity(documento)));
    }

    @Override
    public Page<DocumentoArchivoDto> buscarDocumentosPorFiltros(Long codigoProceso,
                                                                Long codigo,
                                                                String descripcion,
                                                                List<String> estadosFiltro,
                                                                Pageable pageable) {
        return mapper.toArchivoDtoPage(
                jpaRepository.buscarDocumentosPorFiltros(
                        codigoProceso, codigo, descripcion, estadosFiltro, pageable));
    }
}
