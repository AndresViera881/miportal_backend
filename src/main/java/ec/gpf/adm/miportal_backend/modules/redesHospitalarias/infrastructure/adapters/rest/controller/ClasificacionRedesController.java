package ec.gpf.adm.miportal_backend.modules.redesHospitalarias.infrastructure.adapters.rest.controller;

import ec.gpf.adm.miportal_backend.modules.redesHospitalarias.application.dto.CatalogoRedesDto;
import ec.gpf.adm.miportal_backend.modules.redesHospitalarias.application.dto.RedesHospitalariasDto;
import ec.gpf.adm.miportal_backend.modules.redesHospitalarias.application.ports.in.ClasificacionRedesPortUseCase;
import ec.gpf.adm.miportal_backend.modules.redesHospitalarias.domain.model.WfClasificacionRedes;

import ec.gpf.adm.miportal_backend.modules.redesHospitalarias.infrastructure.adapters.rest.dto.mappper.RedesHospitalariasDtoMapper;
import ec.gpf.adm.miportal_backend.modules.redesHospitalarias.infrastructure.adapters.rest.dto.request.CatalogoFiltrosRequest;
import ec.gpf.adm.miportal_backend.modules.redesHospitalarias.infrastructure.adapters.rest.dto.request.CatalogoRequest;
import ec.gpf.adm.miportal_backend.modules.redesHospitalarias.infrastructure.adapters.rest.dto.response.CatalogoItemResponseDto;
import ec.gpf.adm.miportal_backend.modules.redesHospitalarias.infrastructure.adapters.rest.dto.response.RedesHospitalariasResponseDto;
import ec.gpf.adm.miportal_backend.shared.utils.InfoTransactionEntity;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DataAccessException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Original mapping: /api/clasificacionRedes
 */
@CrossOrigin(origins = "*", allowedHeaders = "*")
@RestController
@RequestMapping("/api/clasificacionRedes")
public class ClasificacionRedesController {

    private static final Logger logger = LoggerFactory.getLogger(ClasificacionRedesController.class);

    private final ClasificacionRedesPortUseCase clasificacionRedesPortUseCase;
    private final RedesHospitalariasDtoMapper dtoMapper;

    public ClasificacionRedesController(ClasificacionRedesPortUseCase clasificacionRedesPortUseCase,
                                        RedesHospitalariasDtoMapper dtoMapper) {
        this.clasificacionRedesPortUseCase = clasificacionRedesPortUseCase;
        this.dtoMapper = dtoMapper;
    }

    /** GET /api/clasificacionRedes/catalogo */
    @GetMapping("/catalogo")
    public ResponseEntity<?> listarCatalogo() {
        InfoTransactionEntity response = new InfoTransactionEntity();
        try {
            List<CatalogoRedesDto> lista = clasificacionRedesPortUseCase.listarCatalogo();
            List<CatalogoItemResponseDto> resultado = dtoMapper.toCatalogoItemDtoList(lista);
            response.setDato(resultado);
            response.setMensaje(resultado.isEmpty() ? "La lista se encuentra vacía" : "Información cargada exitosamente");
            response.setError(null);
            return new ResponseEntity<>(response, HttpStatus.OK);
        } catch (DataAccessException e) {
            logger.error(e.getMessage());
            response.setDato(null);
            response.setMensaje("Error al cargar el catálogo");
            response.setError(e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    /** GET /api/clasificacionRedes/porCodigo/{codigo} */
    @GetMapping("/porCodigo/{codigo}")
    public ResponseEntity<?> buscarPorCodigo(@PathVariable Long codigo) {
        InfoTransactionEntity response = new InfoTransactionEntity();
        WfClasificacionRedes domain = clasificacionRedesPortUseCase.buscarPorCodigo(codigo);
        if (domain == null) {
            response.setDato(null);
            response.setMensaje("No se encontró el registro con ID: " + codigo);
            response.setError(null);
            return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
        }
        response.setDato(dtoMapper.toClasificacionResponseDto(domain));
        response.setMensaje("Información cargada exitosamente");
        response.setError(null);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    /** POST /api/clasificacionRedes/porFiltrosBusquedaPaginada */
    @PostMapping("/porFiltrosBusquedaPaginada")
    public ResponseEntity<?> buscarPorFiltrosBusqueda(
            @RequestBody CatalogoFiltrosRequest filtrosRequest,
            @RequestParam(value = "pagina",   required = false, defaultValue = "0")  Integer pagina,
            @RequestParam(value = "cantidad", required = false, defaultValue = "10") Integer cantidad) {

        InfoTransactionEntity response = new InfoTransactionEntity();
        Pageable pageable = PageRequest.of(pagina, cantidad);
        List<String> estadosFiltro = dtoMapper.parseEstados(filtrosRequest.getEstados());
        try {
            Page<RedesHospitalariasDto> pagina_dom = clasificacionRedesPortUseCase
                    .buscarFiltrosBusqueda(filtrosRequest.getCodigo(), filtrosRequest.getNombre(),
                            estadosFiltro, pageable);
            Page<RedesHospitalariasResponseDto> resultado = dtoMapper.toRedesResponseDtoPage(pagina_dom);
            response.setDato(resultado);
            response.setMensaje(resultado.isEmpty() ? "La lista se encuentra vacía" : "Información cargada exitosamente");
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

    /** POST /api/clasificacionRedes/guardar */
    @PostMapping("/guardar")
    public ResponseEntity<?> create(@Valid @RequestBody CatalogoRequest request) {
        InfoTransactionEntity response = new InfoTransactionEntity();
        try {
            WfClasificacionRedes guardado = clasificacionRedesPortUseCase
                    .guardar(dtoMapper.toClasificacionDomain(request));
            response.setDato(dtoMapper.toClasificacionResponseDto(guardado));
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

    /** PUT /api/clasificacionRedes/actualizar/{codigo} */
    @PutMapping("/actualizar/{codigo}")
    public ResponseEntity<?> update(@Valid @RequestBody CatalogoRequest request,
                                    @PathVariable Long codigo) {
        InfoTransactionEntity response = new InfoTransactionEntity();
        WfClasificacionRedes existente = clasificacionRedesPortUseCase.buscarPorCodigo(codigo);
        if (existente == null) {
            response.setDato(null);
            response.setMensaje("No se pudo editar, el ID: " + codigo + " no existe en la base de datos!");
            response.setError(null);
            return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
        }
        try {
            WfClasificacionRedes actualizado = clasificacionRedesPortUseCase
                    .guardar(dtoMapper.applyUpdateClasificacion(request, existente));
            response.setDato(dtoMapper.toClasificacionResponseDto(actualizado));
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
}
