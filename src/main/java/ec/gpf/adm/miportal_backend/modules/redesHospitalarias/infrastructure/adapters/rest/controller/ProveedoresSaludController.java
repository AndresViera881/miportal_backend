package ec.gpf.adm.miportal_backend.modules.redesHospitalarias.infrastructure.adapters.rest.controller;

import ec.gpf.adm.miportal_backend.modules.redesHospitalarias.application.dto.CatalogoRedesDto;
import ec.gpf.adm.miportal_backend.modules.redesHospitalarias.application.dto.RedesHospitalariasDto;
import ec.gpf.adm.miportal_backend.modules.redesHospitalarias.application.ports.in.ProveedorSaludPortUseCase;
import ec.gpf.adm.miportal_backend.modules.redesHospitalarias.domain.model.WfProveedorSalud;
import ec.gpf.adm.miportal_backend.modules.redesHospitalarias.infrastructure.adapters.persistence.adapter.rest.request.FiltrosRequest;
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

import java.util.ArrayList;
import java.util.List;

/**
 * Original mapping: /api/proveedoresSalud
 */
@CrossOrigin(origins = "*", allowedHeaders = "*")
@RestController
@RequestMapping("/api/proveedoresSalud")
public class ProveedoresSaludController {

    private static final Logger logger = LoggerFactory.getLogger(ProveedoresSaludController.class);

    private final ProveedorSaludPortUseCase proveedorSaludPortUseCase;
    private final RedesHospitalariasDtoMapper dtoMapper;

    public ProveedoresSaludController(ProveedorSaludPortUseCase proveedorSaludPortUseCase,
                                      RedesHospitalariasDtoMapper dtoMapper) {
        this.proveedorSaludPortUseCase = proveedorSaludPortUseCase;
        this.dtoMapper = dtoMapper;
    }

    @GetMapping("/catalogo")
    public ResponseEntity<?> listarCatalogo() {
        InfoTransactionEntity response = new InfoTransactionEntity();
        try {
            List<CatalogoRedesDto> lista = proveedorSaludPortUseCase.listarCatalogo();
            List<CatalogoItemResponseDto> resultado = dtoMapper.toCatalogoItemDtoList(lista);

            response.setDato(resultado);
            response.setMensaje(resultado.isEmpty()
                    ? "La lista se encuentra vacía"
                    : "Información cargada exitosamente");
            response.setError(null);
            return new ResponseEntity<>(response, HttpStatus.OK);
        } catch (DataAccessException e) {
            logger.error("Error al cargar catálogo de proveedores: {}", e.getMessage());
            response.setDato(null);
            response.setMensaje("Error al cargar el catálogo");
            response.setError(e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping("/porCodigo/{codigo}")
    public ResponseEntity<?> buscarPorCodigo(@PathVariable Long codigo) {
        InfoTransactionEntity response = new InfoTransactionEntity();
        WfProveedorSalud domain = proveedorSaludPortUseCase.buscarPorCodigo(codigo);
        if (domain == null) {
            response.setDato(null);
            response.setMensaje("No se encontró el registro con ID: " + codigo);
            response.setError(null);
            return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
        }
        response.setDato(dtoMapper.toProveedorResponseDto(domain));
        response.setMensaje("Información cargada exitosamente");
        response.setError(null);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @PostMapping("/porFiltrosBusquedaPaginada")
    public ResponseEntity<?> buscarPorFiltrosBusqueda(
            @RequestBody CatalogoFiltrosRequest filtrosRequest,
            @RequestParam(value = "pagina",   required = false, defaultValue = "0")  Integer pagina,
            @RequestParam(value = "cantidad", required = false, defaultValue = "10") Integer cantidad) {

        InfoTransactionEntity response = new InfoTransactionEntity();
        Pageable pageable = PageRequest.of(pagina, cantidad);
        // Conversión "S,N" → List<String> delegada al mapper
        List<String> estadosFiltro = dtoMapper.parseEstados(filtrosRequest.getEstados());

        try {
            Page<RedesHospitalariasDto> pagina_dom = proveedorSaludPortUseCase
                    .buscarFiltrosBusqueda(filtrosRequest.getCodigo(),
                            filtrosRequest.getNombre(),
                            estadosFiltro, pageable);

            Page<RedesHospitalariasResponseDto> resultado =
                    dtoMapper.toRedesResponseDtoPage(pagina_dom);

            response.setDato(resultado);
            response.setMensaje(resultado.isEmpty()
                    ? "La lista se encuentra vacía"
                    : "Información cargada exitosamente");
            response.setError(null);
            return new ResponseEntity<>(response, HttpStatus.OK);
        } catch (DataAccessException e) {
            logger.error("Error al buscar proveedores por filtros: {}", e.getMessage());
            response.setDato(null);
            response.setMensaje("Error al realizar la consulta en la base de datos");
            response.setError(e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PostMapping("/guardar")
    public ResponseEntity<?> create(@Valid @RequestBody CatalogoRequest request) {
        InfoTransactionEntity response = new InfoTransactionEntity();
        try {
            // Request → Domain (en el mapper, no en el controller)
            WfProveedorSalud guardado = proveedorSaludPortUseCase
                    .guardar(dtoMapper.toProveedorDomain(request));

            response.setDato(dtoMapper.toProveedorResponseDto(guardado));
            response.setMensaje("El registro ha sido creado con éxito!");
            response.setError(null);
            return new ResponseEntity<>(response, HttpStatus.CREATED);
        } catch (DataAccessException e) {
            logger.error("Error al guardar proveedor: {}", e.getMessage());
            response.setDato(null);
            response.setMensaje("Error al insertar en la base de datos");
            response.setError(e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PutMapping("/actualizar/{codigo}")
    public ResponseEntity<?> update(@Valid @RequestBody CatalogoRequest request,
                                    @PathVariable Long codigo) {
        InfoTransactionEntity response = new InfoTransactionEntity();

        WfProveedorSalud existente = proveedorSaludPortUseCase.buscarPorCodigo(codigo);
        if (existente == null) {
            response.setDato(null);
            response.setMensaje("No se pudo editar, el ID: " + codigo
                    + " no existe en la base de datos!");
            response.setError(null);
            return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
        }
        try {
            // Aplica cambios sobre el dominio existente y guarda
            WfProveedorSalud actualizado = proveedorSaludPortUseCase
                    .guardar(dtoMapper.applyUpdateProveedor(request, existente));

            response.setDato(dtoMapper.toProveedorResponseDto(actualizado));
            response.setMensaje("El registro ha sido actualizado con éxito!");
            response.setError(null);
            return new ResponseEntity<>(response, HttpStatus.OK);
        } catch (DataAccessException e) {
            logger.error("Error al actualizar proveedor {}: {}", codigo, e.getMessage());
            response.setDato(null);
            response.setMensaje("Error al actualizar");
            response.setError(e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}
