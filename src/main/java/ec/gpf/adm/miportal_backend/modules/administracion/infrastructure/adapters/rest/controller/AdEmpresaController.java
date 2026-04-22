package ec.gpf.adm.miportal_backend.modules.administracion.infrastructure.adapters.rest.controller;


import ec.gpf.adm.miportal_backend.modules.administracion.application.port.in.ListarAdEmpresasUseCase;
import ec.gpf.adm.miportal_backend.modules.administracion.domain.model.EmpresaActiva;
import ec.gpf.adm.miportal_backend.modules.administracion.infrastructure.adapters.rest.dto.mapper.AdDtoMapper;
import ec.gpf.adm.miportal_backend.modules.administracion.infrastructure.adapters.rest.dto.request.AdEmpresaRequest;
import ec.gpf.adm.miportal_backend.modules.administracion.infrastructure.adapters.rest.dto.response.AdEmpresaResponseDto;
import ec.gpf.adm.miportal_backend.shared.utils.InfoTransactionEntity;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DataAccessException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Adaptador de entrada REST para empresas.
 * Depende del puerto (interfaz), nunca del Service concreto → inversión de dependencias.
 */
@CrossOrigin(origins = "*", allowedHeaders = "*")
@RestController
@RequestMapping("/api/administracion/empresas")
public class AdEmpresaController {
    private static final Logger logger = LoggerFactory.getLogger(AdEmpresaController.class);

    private final ListarAdEmpresasUseCase listarEmpresasUseCase;
    private final AdDtoMapper dtoMapper;

    public AdEmpresaController(ListarAdEmpresasUseCase listarEmpresasUseCase,
                               AdDtoMapper dtoMapper) {
        this.listarEmpresasUseCase = listarEmpresasUseCase;
        this.dtoMapper = dtoMapper;
    }

    /**
     * POST porque la lista de códigos puede ser extensa para un query param.
     * Body: { "listaEmpresas": [1, 2, 3] }
     */
    @PostMapping("/activas")
    public ResponseEntity<?> listarEmpresasActivas(@RequestBody AdEmpresaRequest request) {
        InfoTransactionEntity response = new InfoTransactionEntity();
        try {
            List<EmpresaActiva> dominios =
                    listarEmpresasUseCase.listarEmpresasActivas(request.getListaEmpresas());

            List<AdEmpresaResponseDto> dtos = dtoMapper.toEmpresaDtoList(dominios);

            response.setDato(dtos);
            response.setMensaje(dtos.isEmpty()
                    ? "La lista se encuentra vacía"
                    : "Información cargada exitosamente");
            response.setError(null);
            return new ResponseEntity<>(response, HttpStatus.OK);

        } catch (DataAccessException e) {
            logger.error("Error al listar empresas activas: {}", e.getMessage());
            response.setDato(null);
            response.setMensaje("Error al realizar la consulta en la base de datos");
            response.setError(e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}
