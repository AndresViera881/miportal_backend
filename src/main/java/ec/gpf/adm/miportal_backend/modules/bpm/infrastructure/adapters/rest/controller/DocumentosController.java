package ec.gpf.adm.miportal_backend.modules.bpm.infrastructure.adapters.rest.controller;

import ec.gpf.adm.miportal_backend.modules.bpm.application.dto.DocumentoArchivoDto;
import ec.gpf.adm.miportal_backend.modules.bpm.application.dto.DocumentoCatalogoDto;
import ec.gpf.adm.miportal_backend.modules.bpm.application.ports.in.DocumentoServicePortUseCase;
import ec.gpf.adm.miportal_backend.modules.bpm.domain.model.WfDocumento;

import ec.gpf.adm.miportal_backend.modules.bpm.infrastructure.adapters.rest.dto.mapper.DocumentoDtoMapper;
import ec.gpf.adm.miportal_backend.modules.bpm.infrastructure.adapters.rest.dto.request.DocumentoFiltrosRequest;
import ec.gpf.adm.miportal_backend.modules.bpm.infrastructure.adapters.rest.dto.request.DocumentoRequest;
import ec.gpf.adm.miportal_backend.modules.bpm.infrastructure.adapters.rest.dto.response.DocumentoArchivoResponseDto;
import ec.gpf.adm.miportal_backend.modules.bpm.infrastructure.adapters.rest.dto.response.DocumentoCatalogoResponseDto;
import ec.gpf.adm.miportal_backend.modules.bpm.infrastructure.adapters.rest.dto.response.DocumentoResponseDto;
import ec.gpf.adm.miportal_backend.shared.utils.InfoTransactionEntity;
import jakarta.validation.Valid;
import net.minidev.json.JSONObject;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.dao.DataAccessException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.Base64;
import java.util.List;

/**
 * REST controller para Documento.
 * Original mapping: /api/documentos
 * Preserva exactamente endpoints, HTTP status y lógica del original.
 */
@CrossOrigin(origins = "*", allowedHeaders = "*")
@RestController
@RequestMapping("/api/documentos")
public class DocumentosController {

    private static final Logger logger = LoggerFactory.getLogger(DocumentosController.class);

    private final DocumentoServicePortUseCase documentoServicePortUseCase;
    private final DocumentoDtoMapper dtoMapper;

    @Value("${URLDOCTEMPLATER}")
    private String URLDOCTEMPLATER;

    HttpClient client = HttpClient.newHttpClient();

    public DocumentosController(DocumentoServicePortUseCase documentoServicePortUseCase,
                                DocumentoDtoMapper dtoMapper) {
        this.documentoServicePortUseCase = documentoServicePortUseCase;
        this.dtoMapper = dtoMapper;
    }

    /**
     * GET /api/documentos/consultarDocumentosPorProceso/{codigo}
     * Lista documentos sin contenido binario, paginado, filtrado por dirigidoA.
     */
    @GetMapping("/consultarDocumentosPorProceso/{codigo}")
    public ResponseEntity<?> documentos(
            @RequestParam(value = "dirigido",  required = false, defaultValue = "0") String dirigido,
            @RequestParam(value = "pagina",    required = false, defaultValue = "0")  Integer pagina,
            @RequestParam(value = "cantidad",  required = false, defaultValue = "10") Integer cantidad,
            @PathVariable Long codigo) {

        Pageable pageable = PageRequest.of(pagina, cantidad);
        InfoTransactionEntity response = new InfoTransactionEntity();
        try {
            // "0" → null para el COALESCE en SQL (sin filtro de dirigidoA)
            Page<WfDocumento> paginaDominio = documentoServicePortUseCase.listarSinContenido(
                    pageable, codigo, "0".equals(dirigido) ? null : dirigido);

            Page<DocumentoResponseDto> resultado = dtoMapper.toResponseDtoPage(paginaDominio);

            response.setDato(resultado);
            response.setMensaje(resultado.isEmpty()
                    ? "La lista se encuentra vacía"
                    : "Información cargada exitosamente");
            response.setError(null);
            return new ResponseEntity<>(response, HttpStatus.OK);
        } catch (DataAccessException e) {
            logger.error(e.getMessage());
            response.setDato(null);
            response.setMensaje("Error al realizar la consulta en la base de datos");
            response.setError(e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    /**
     * GET /api/documentos/catalogo/{codigoProceso}
     * Catálogo ligero de documentos activos por proceso (para combos).
     */
    @GetMapping("/catalogo/{codigoProceso}")
    public ResponseEntity<?> catalogo(@PathVariable Long codigoProceso) {
        InfoTransactionEntity response = new InfoTransactionEntity();
        try {
            List<DocumentoCatalogoDto> dtos = documentoServicePortUseCase.buscarCatalogoDocumentos(codigoProceso);
            List<DocumentoCatalogoResponseDto> resultado = dtoMapper.toCatalogoResponseDtoList(dtos);
            response.setDato(resultado);
            response.setMensaje(resultado.isEmpty()
                    ? "La lista se encuentra vacía"
                    : "Información cargada exitosamente");
            response.setError(null);
            return new ResponseEntity<>(response, HttpStatus.OK);
        } catch (DataAccessException e) {
            logger.error(e.getMessage());
            response.setDato(null);
            response.setMensaje("Error al cargar el catálogo de documentos");
            response.setError(e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    /**
     * POST /api/documentos/guardar
     * Guarda un nuevo documento. El mapper decodifica el base64.
     */
    @PostMapping("/guardar")
    public ResponseEntity<?> create(@Valid @RequestBody DocumentoRequest request) {
        InfoTransactionEntity response = new InfoTransactionEntity();
        try {
            // Request → Domain (decodificación base64 en el mapper)
            WfDocumento domain = dtoMapper.toDomain(request);
            WfDocumento guardado = documentoServicePortUseCase.guardar(domain);

            response.setDato(dtoMapper.toResponseDto(guardado));
            response.setMensaje("El registro ha sido creado con éxito!");
            response.setError(null);
            return new ResponseEntity<>(response, HttpStatus.CREATED);
        } catch (DataAccessException e) {
            logger.error(e.getMessage());
            response.setDato(null);
            response.setMensaje("Error al insertar en la base de datos");
            response.setError(e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    /**
     * PUT /api/documentos/actualizar/{codigo}
     * Actualiza un documento existente.
     */
    @PutMapping("/actualizar/{codigo}")
    public ResponseEntity<?> update(@Valid @RequestBody DocumentoRequest request,
                                    @PathVariable Long codigo) {
        InfoTransactionEntity response = new InfoTransactionEntity();
        WfDocumento existente = documentoServicePortUseCase.buscarPorId(codigo);
        if (existente == null) {
            response.setDato(null);
            response.setMensaje("No se pudo editar, el ID: "
                    .concat(codigo.toString().concat(" no existe en la base de datos!")));
            response.setError(null);
            return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
        }
        try {
            // Aplica los cambios del request sobre el dominio existente
            WfDocumento actualizado = documentoServicePortUseCase.guardar(
                    dtoMapper.applyUpdate(request, existente));

            response.setDato(dtoMapper.toResponseDto(actualizado));
            response.setMensaje("El registro ha sido actualizado con éxito!");
            response.setError(null);
            return new ResponseEntity<>(response, HttpStatus.OK);
        } catch (DataAccessException e) {
            logger.error(e.getMessage());
            response.setDato(null);
            response.setMensaje("Error al actualizar");
            response.setError(e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    /**
     * GET /api/documentos/consultarPorCodigo/{id}
     * Retorna un documento completo por su código.
     */
    @GetMapping("/consultarPorCodigo/{id}")
    public ResponseEntity<?> consultarPorCodigo(@PathVariable Long id) {
        InfoTransactionEntity response = new InfoTransactionEntity();
        WfDocumento documento = documentoServicePortUseCase.buscarPorId(id);
        if (documento == null) {
            response.setDato(null);
            response.setMensaje("No se pudo encontrar, el ID: "
                    .concat(id.toString().concat(" no existe en la base de datos!")));
            response.setError(null);
            return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
        }
        response.setDato(dtoMapper.toResponseDto(documento));
        response.setMensaje("El registro ha sido encontrado con éxito!");
        response.setError(null);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    /**
     * POST /api/documentos/generarDocumento/{id}
     * Convierte el documento a base64 y llama al servicio externo DocTemplater.
     */
    @PostMapping("/generarDocumento/{id}")
    public ResponseEntity<?> generarDocumento(@PathVariable Long id,
                                              @Valid @RequestBody JSONObject data) {
        InfoTransactionEntity response = new InfoTransactionEntity();
        WfDocumento documento = documentoServicePortUseCase.buscarPorId(id);
        if (documento == null) {
            response.setDato(null);
            response.setMensaje("No se pudo generar el documento, el ID: "
                    .concat(id.toString().concat(" no existe en la base de datos!")));
            response.setError(null);
            return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
        }

        data.put("base64", Base64.getEncoder().encodeToString(documento.getContenido()));

        HttpRequest httpRequest = HttpRequest.newBuilder()
                .POST(HttpRequest.BodyPublishers.ofString(data.toString()))
                .uri(URI.create(URLDOCTEMPLATER))
                .header("Content-Type", "application/json")
                .build();

        try {
            HttpResponse<?> responseReq = client.send(httpRequest, HttpResponse.BodyHandlers.ofString());
            if (responseReq.statusCode() == 201) {
                // DocTemplater devuelve base64 generado — limpiamos el binario
                documento.setContenido(null);
                documento.setBase64((String) responseReq.body());
                response.setDato(dtoMapper.toResponseDto(documento));
            } else {
                response.setDato(null);
                response.setMensaje("No se pudo generar el documento");
                response.setError(null);
                return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
            }
        } catch (IOException | InterruptedException e) {
            logger.error(e.getMessage());
            throw new RuntimeException(e);
        }

        response.setMensaje("Documento generado con éxito!");
        response.setError(null);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    /**
     * POST /api/documentos/porFiltrosBusquedaPaginada
     * Búsqueda paginada con filtros usando el DTO propio del módulo.
     */
    @PostMapping("/porFiltrosBusquedaPaginada")
    public ResponseEntity<?> buscarPorFiltrosBusqueda(
            @RequestBody DocumentoFiltrosRequest filtrosRequest,
            @RequestParam(value = "pagina",   required = false, defaultValue = "0")  Integer pagina,
            @RequestParam(value = "cantidad", required = false, defaultValue = "10") Integer cantidad) {

        Pageable pageable = PageRequest.of(pagina, cantidad);
        InfoTransactionEntity response = new InfoTransactionEntity();

        // Conversión "S,N" → List<String> delegada al mapper
        List<String> estadosFiltro = dtoMapper.parseEstados(filtrosRequest.getEstados());

        try {
            Page<DocumentoArchivoDto> pagina_dom = documentoServicePortUseCase.buscarDocumentosPorFiltros(
                    filtrosRequest.getCodigoProceso(),
                    filtrosRequest.getCodigo(),
                    filtrosRequest.getDescripcion(),
                    estadosFiltro,
                    pageable);

            Page<DocumentoArchivoResponseDto> resultado =
                    dtoMapper.toArchivoResponseDtoPage(pagina_dom);

            response.setDato(resultado);
            response.setMensaje(resultado.isEmpty()
                    ? "La lista se encuentra vacía"
                    : "Información cargada exitosamente");
            response.setError(null);
            return new ResponseEntity<>(response, HttpStatus.OK);
        } catch (DataAccessException e) {
            logger.error(e.getMessage());
            response.setDato(null);
            response.setMensaje("Error al realizar la consulta en la base de datos");
            response.setError(e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}
