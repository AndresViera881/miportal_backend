package ec.gpf.adm.miportal_backend.modules.administracion.infrastructure.adapters.rest.controller;

import ec.gpf.adm.miportal_backend.modules.administracion.application.port.in.ListarAdSucursalesUseCase;
import ec.gpf.adm.miportal_backend.modules.administracion.domain.model.AdSucursal;
import ec.gpf.adm.miportal_backend.modules.administracion.infrastructure.adapters.rest.dto.mapper.AdDtoMapper;
import ec.gpf.adm.miportal_backend.modules.administracion.infrastructure.adapters.rest.dto.response.AdSucursalResponseDto;
import ec.gpf.adm.miportal_backend.shared.utils.InfoTransactionEntity;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DataAccessException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Adaptador de entrada REST para sucursales.
 * Expone dos operaciones: listar todas o filtrar por empresa.
 */
@CrossOrigin(origins = "*", allowedHeaders = "*")
@RestController
@RequestMapping("/api/administracion/sucursales")
public class AdSucursalController {

    private static final Logger logger = LoggerFactory.getLogger(AdSucursalController.class);

    private final ListarAdSucursalesUseCase listarSucursalesUseCase;
    private final AdDtoMapper dtoMapper;

    public AdSucursalController(ListarAdSucursalesUseCase listarSucursalesUseCase,
                                AdDtoMapper dtoMapper) {
        this.listarSucursalesUseCase = listarSucursalesUseCase;
        this.dtoMapper = dtoMapper;
    }

    /** GET /api/administracion/sucursales */
    @GetMapping
    public ResponseEntity<?> listarSucursales() {
        InfoTransactionEntity response = new InfoTransactionEntity();
        try {
            List<AdSucursal> dominios = listarSucursalesUseCase.listarSucursales();
            List<AdSucursalResponseDto> dtos = dtoMapper.toSucursalDtoList(dominios);

            response.setDato(dtos);
            response.setMensaje(dtos.isEmpty()
                    ? "La lista se encuentra vacía"
                    : "Información cargada exitosamente");
            response.setError(null);
            return new ResponseEntity<>(response, HttpStatus.OK);

        } catch (DataAccessException e) {
            logger.error("Error al listar sucursales: {}", e.getMessage());
            response.setDato(null);
            response.setMensaje("Error al realizar la consulta en la base de datos");
            response.setError(e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    /** GET /api/administracion/sucursales/porEmpresa/{codigoEmpresa} */
    @GetMapping("/porEmpresa/{codigoEmpresa}")
    public ResponseEntity<?> buscarPorEmpresa(@PathVariable Long codigoEmpresa) {
        InfoTransactionEntity response = new InfoTransactionEntity();
        try {
            List<AdSucursal> dominios = listarSucursalesUseCase.buscarPorEmpresa(codigoEmpresa);
            List<AdSucursalResponseDto> dtos = dtoMapper.toSucursalDtoList(dominios);

            response.setDato(dtos);
            response.setMensaje(dtos.isEmpty()
                    ? "No se encontraron sucursales para la empresa indicada"
                    : "Información cargada exitosamente");
            response.setError(null);
            return new ResponseEntity<>(response, HttpStatus.OK);

        } catch (DataAccessException e) {
            logger.error("Error al buscar sucursales por empresa {}: {}", codigoEmpresa, e.getMessage());
            response.setDato(null);
            response.setMensaje("Error al realizar la consulta en la base de datos");
            response.setError(e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}
