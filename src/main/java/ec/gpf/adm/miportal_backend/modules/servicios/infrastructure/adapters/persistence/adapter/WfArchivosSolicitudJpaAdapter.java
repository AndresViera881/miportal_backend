package ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.adapter;

import ec.gpf.adm.miportal_backend.modules.servicios.application.dto.ResponseArchivosDto;
import ec.gpf.adm.miportal_backend.modules.servicios.application.port.out.WfArchivosSolicitudRepositoryPort;
import ec.gpf.adm.miportal_backend.modules.servicios.domain.model.WfArchivosSolicitud;
import ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.adapter.jpa.projection.ResponseArchivosProjection;
import ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.adapter.jpa.repository.WfArchivosSolicitudJpaRepository;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Component
public class WfArchivosSolicitudJpaAdapter implements WfArchivosSolicitudRepositoryPort {

    private final WfArchivosSolicitudJpaRepository jpaRepository;
    private final WfArchivosSolicitudMapper mapper;

    public WfArchivosSolicitudJpaAdapter(WfArchivosSolicitudJpaRepository jpaRepository,
                                         WfArchivosSolicitudMapper mapper) {
        this.jpaRepository = jpaRepository;
        this.mapper = mapper;
    }

    @Override
    public WfArchivosSolicitud guardar(WfArchivosSolicitud archivo) {
        return mapper.toDomain(jpaRepository.save(mapper.toEntity(archivo)));
    }

    // Busca archivos por lista de códigos — retorna entities completas con contenido (@Lob)
    @Override
    public List<WfArchivosSolicitud> buscarContenidoListaCodigo(List<String> listaCodigos) {
        return mapper.toDomainList(jpaRepository.buscarContenidoListaCodigo(listaCodigos));
    }

    // NOTA ARQUITECTURAL: WfArchivosSolicitudJpaRepository.buscarArchivosPorCodigoSolicitud()
    // La conversión se hace directamente aquí usando una expresión lambda sobre la interface,
    // evitando que el mapper deba depender del módulo bpm.
    @Override
    public List<ResponseArchivosDto> buscarPorCodigoSolicitud(Long codigoSolicitudColaborador) {
        List<ResponseArchivosProjection> responses =
                jpaRepository.buscarArchivosPorCodigoSolicitud(codigoSolicitudColaborador);
        return responses.stream().map(r -> {
            ResponseArchivosDto dto = new ResponseArchivosDto();
            dto.setArchivoEmergente(r.getarchivoEmergente());
            dto.setCodigo(r.getCodigo());
            dto.setCodigoProceso(r.getCodigoProceso());
            dto.setCodigoDocumento(r.getCodigoDocumento());
            dto.setCodigoSolicitudColaborador(r.getCodigoSolicitudColaborador());
            dto.setDescripcion(r.getDescripcion());
            dto.setComentario(r.getComentario());
            dto.setDirigidoA(r.getDirigidoA());
            dto.setDescripcionDocumento(r.getDescripcionDocumento());
            dto.setFechaCreacion(r.getFechaCreacion());
            dto.setFileName(r.getFileName());
            dto.setFullFileName(r.getFullFileName());
            dto.setMimeType(r.getMimeType());
            dto.setTipoDocumento(r.getTipoDocumento());
            dto.setNombreUsuario(r.getNombreUsuario());
            dto.setUsuarioCreacion(r.getUsuarioCreacion());
            dto.setExtensionesPermitidas(r.getExtensionesPermitidas());
            dto.setValidacionSolicitud(r.getvalidacionSolicitud());
            dto.setUsuarioValidacion(r.getUsuarioValidacion());
            dto.setActivo(r.getActivo());
            dto.setObligatorio(r.getObligatorio());
            dto.setContenido(r.getContenido());
            return dto;
        }).collect(Collectors.toList());
    }

    // DELETE nativo — elimina todos los archivos de una solicitud
    @Override
    public void borrarArchivosSolicitud(Long codigoSolicitudColaborador) {
        jpaRepository.borrarArchivosSolicitud(codigoSolicitudColaborador);
    }

    @Override
    public Optional<WfArchivosSolicitud> buscarPorId(Long id) {
        return jpaRepository.findById(id).map(mapper::toDomain);
    }

    // UPDATE nativo — actualiza validacion_solicitud y usuario_validacion de un archivo
    @Override
    public void validarArchivo(Long codigoArchivo, String validacion, String usuarioValidacion) {
        jpaRepository.validarArchivos(codigoArchivo, validacion, usuarioValidacion);
    }
}
