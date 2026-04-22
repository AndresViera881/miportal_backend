package ec.gpf.adm.miportal_backend.modules.redesHospitalarias.infrastructure.adapters.rest.controller;

import ec.gpf.adm.miportal_backend.modules.redesHospitalarias.application.dto.RedesHospitalariasDto;
import ec.gpf.adm.miportal_backend.modules.redesHospitalarias.application.ports.in.RedHospitalariaPortUseCase;
import ec.gpf.adm.miportal_backend.modules.redesHospitalarias.domain.model.WfRedHospitalaria;
import ec.gpf.adm.miportal_backend.modules.redesHospitalarias.infrastructure.adapters.persistence.adapter.rest.request.FiltrosRequest;
import ec.gpf.adm.miportal_backend.modules.redesHospitalarias.infrastructure.adapters.rest.dto.mappper.RedesHospitalariasDtoMapper;
import ec.gpf.adm.miportal_backend.modules.redesHospitalarias.infrastructure.adapters.rest.dto.request.RedHospitalariaRequest;
import ec.gpf.adm.miportal_backend.modules.redesHospitalarias.infrastructure.adapters.rest.dto.request.RedesHospitalariasFiltrosRequest;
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

import java.util.ArrayList;
import java.util.List;

/**
 * Original mapping: /api/redesHospitalarias
 */
@CrossOrigin(origins = "*", allowedHeaders = "*")
@RestController
@RequestMapping("/api/redesHospitalarias")
public class RedesHospitalariasController {

    private static final Logger logger = LoggerFactory.getLogger(RedesHospitalariasController.class);

    private final RedHospitalariaPortUseCase redHospitalariaPortUseCase;
    private final RedesHospitalariasDtoMapper dtoMapper;

    public RedesHospitalariasController(RedHospitalariaPortUseCase redHospitalariaPortUseCase,
                                        RedesHospitalariasDtoMapper dtoMapper) {
        this.redHospitalariaPortUseCase = redHospitalariaPortUseCase;
        this.dtoMapper = dtoMapper;
    }

    /** GET /api/redesHospitalarias/porCodigo/{codigo} */
    @GetMapping("/porCodigo/{codigo}")
    public ResponseEntity<?> buscarPorCodigo(@PathVariable Long codigo) {
        InfoTransactionEntity response = new InfoTransactionEntity();
        WfRedHospitalaria domain = redHospitalariaPortUseCase.buscarPorCodigo(codigo);
        if (domain == null) {
            response.setDato(null);
            response.setMensaje("No se encontró el registro con ID: " + codigo);
            response.setError(null);
            return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
        }
        response.setDato(dtoMapper.toResponseDto(domain));
        response.setMensaje("Información cargada exitosamente");
        response.setError(null);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    /** POST /api/redesHospitalarias/porFiltrosBusquedaPaginada */
    @PostMapping("/porFiltrosBusquedaPaginada")
    public ResponseEntity<?> buscarPorFiltrosBusqueda(
            @RequestBody RedesHospitalariasFiltrosRequest filtrosRequest,
            @RequestParam(value = "pagina",   required = false, defaultValue = "0")  Integer pagina,
            @RequestParam(value = "cantidad", required = false, defaultValue = "10") Integer cantidad) {

        InfoTransactionEntity response = new InfoTransactionEntity();
        Pageable pageable = PageRequest.of(pagina, cantidad);
        List<String> estadosFiltro = dtoMapper.parseEstados(filtrosRequest.getEstados());

        try {
            Page<RedesHospitalariasDto> pagina_dom = redHospitalariaPortUseCase.buscarFiltrosBusqueda(
                    filtrosRequest.getCodigoClasificacion(),
                    filtrosRequest.getCodigoTipo(),
                    filtrosRequest.getCodigoProvincia(),
                    filtrosRequest.getCiudad(),
                    filtrosRequest.getNombre(),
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

    /** POST /api/redesHospitalarias/guardar */
    @PostMapping("/guardar")
    public ResponseEntity<?> create(@Valid @RequestBody RedHospitalariaRequest request) {
        InfoTransactionEntity response = new InfoTransactionEntity();
        try {
            WfRedHospitalaria guardado = redHospitalariaPortUseCase.guardar(dtoMapper.toDomain(request));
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

    /** PUT /api/redesHospitalarias/actualizar/{codigo} */
    @PutMapping("/actualizar/{codigo}")
    public ResponseEntity<?> update(@Valid @RequestBody RedHospitalariaRequest request,
                                    @PathVariable Long codigo) {
        InfoTransactionEntity response = new InfoTransactionEntity();
        WfRedHospitalaria existente = redHospitalariaPortUseCase.buscarPorCodigo(codigo);
        if (existente == null) {
            response.setDato(null);
            response.setMensaje("No se pudo editar, el ID: " + codigo + " no existe en la base de datos!");
            response.setError(null);
            return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
        }
        try {
            WfRedHospitalaria actualizado = redHospitalariaPortUseCase.guardar(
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

    /** POST /api/redesHospitalarias/reporteRedesHospitalarias */
    @PostMapping("/reporteRedesHospitalarias")
    public ResponseEntity<?> reporteRedesHospitalarias(
            @RequestBody RedesHospitalariasFiltrosRequest filtrosRequest) {
        InfoTransactionEntity response = new InfoTransactionEntity();
        List<String> estadosFiltro = dtoMapper.parseEstados(filtrosRequest.getEstados());
        try {
            List<RedesHospitalariasDto> lista = redHospitalariaPortUseCase.reporteRedesHospitalarias(
                    filtrosRequest.getCodigoClasificacion(),
                    filtrosRequest.getCodigoTipo(),
                    filtrosRequest.getCodigoProvincia(),
                    filtrosRequest.getCiudad(),
                    filtrosRequest.getNombre(),
                    estadosFiltro);
            response.setDato(dtoMapper.toRedesResponseDtoList(lista));
            response.setMensaje(lista.isEmpty() ? "La lista se encuentra vacía" : "Información cargada exitosamente");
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
