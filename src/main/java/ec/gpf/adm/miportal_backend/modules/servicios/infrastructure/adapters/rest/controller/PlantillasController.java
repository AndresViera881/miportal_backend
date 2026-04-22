package ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.rest.controller;

import ec.gpf.adm.miportal_backend.modules.servicios.application.dto.DetallePlantillaDto;
import ec.gpf.adm.miportal_backend.modules.servicios.application.dto.PlantillaExtraordinariaDto;
import ec.gpf.adm.miportal_backend.modules.servicios.application.dto.PlantillasDto;
import ec.gpf.adm.miportal_backend.modules.servicios.application.port.in.WfPlantillaDetalleServicePortUseCase;
import ec.gpf.adm.miportal_backend.modules.servicios.application.port.in.WfPlantillaExtraordinariaServicePortUseCase;
import ec.gpf.adm.miportal_backend.modules.servicios.application.port.in.WfPlantillasServicePortUseCase;
import ec.gpf.adm.miportal_backend.modules.servicios.domain.model.WfPlantillas;
import ec.gpf.adm.miportal_backend.modules.servicios.domain.model.WfPlantillasDetalle;
import ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.rest.dto.request.PlantillaExtraordinariaRequest;
import ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.rest.dto.request.PlantillaRequest;
import ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.rest.mapper.PlantillaDtoMapper;
import ec.gpf.adm.miportal_backend.shared.utils.InfoTransactionEntity;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.List;

@CrossOrigin(origins = "*", allowedHeaders = "*")
@RestController
@RequestMapping("api/plantillas")
public class PlantillasController {

    private static final Logger logger = LoggerFactory.getLogger(PlantillasController.class);

    @Autowired private WfPlantillasServicePortUseCase plantillasUseCase;
    @Autowired private WfPlantillaDetalleServicePortUseCase plantillaDetalleUseCase;
    @Autowired
    private WfPlantillaExtraordinariaServicePortUseCase plantillaExtUseCase;
    @Autowired private PlantillaDtoMapper mapper;

    @GetMapping("/listarComoCatalogo/{codigoProceso}")
    public ResponseEntity<?> listarComoCatalogo(@PathVariable Long codigoProceso) {
        InfoTransactionEntity response = new InfoTransactionEntity();
        try {
            List<WfPlantillas> lista = plantillasUseCase.listarTodasProceso(codigoProceso);
            response.setDato(lista);
            response.setMensaje(lista.isEmpty() ? "La lista se encuentra vacía" : "Información cargada exitósamente");
            response.setError(null);
            return ResponseEntity.ok(response);
        } catch (DataAccessException e) {
            logger.error(e.getMessage());
            response.setDato(null);
            response.setMensaje("Error al realizar la consulta en la base de datos");
            response.setError(e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }

    @GetMapping("/listarDetallePorCodigoPlantilla/{codigoPlantilla}")
    public ResponseEntity<?> listarDetallePorCodigoPlantilla(@PathVariable Long codigoPlantilla) {
        InfoTransactionEntity response = new InfoTransactionEntity();
        try {
            List<DetallePlantillaDto> lista = plantillaDetalleUseCase.buscarDetallePorCodigoPlantilla(codigoPlantilla);
            response.setDato(lista);
            response.setMensaje(lista.isEmpty() ? "La lista se encuentra vacía" : "Información cargada exitósamente");
            response.setError(null);
            return ResponseEntity.ok(response);
        } catch (DataAccessException e) {
            logger.error(e.getMessage());
            response.setDato(null);
            response.setMensaje("Error al realizar la consulta en la base de datos");
            response.setError(e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }

    @GetMapping("/listarDetalle/{codigoPlantilla}")
    public ResponseEntity<?> detallesPorCodigoPlantilla(@PathVariable Long codigoPlantilla) {
        InfoTransactionEntity response = new InfoTransactionEntity();
        try {
            List<WfPlantillasDetalle> lista = plantillaDetalleUseCase.buscarPorCodigoPlantilla(codigoPlantilla);
            response.setDato(lista);
            response.setMensaje(lista.isEmpty() ? "La lista se encuentra vacía" : "Información cargada exitósamente");
            response.setError(null);
            return ResponseEntity.ok(response);
        } catch (DataAccessException e) {
            logger.error(e.getMessage());
            response.setDato(null);
            response.setMensaje("Error al realizar la consulta en la base de datos");
            response.setError(e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }

    @GetMapping("/buscarPlantillaExtPorCodigoPersona/{codigoPersona}")
    public ResponseEntity<?> buscarPlantillaExtPorCodigoPersona(@PathVariable Long codigoPersona) {
        InfoTransactionEntity response = new InfoTransactionEntity();
        try {
            PlantillaExtraordinariaDto obj = plantillasUseCase.buscarPlantillaExtCodigoPersona(codigoPersona);
            response.setDato(obj);
            response.setMensaje(obj == null ? "El código enviado no existe" : "Información cargada exitósamente");
            response.setError(null);
            return ResponseEntity.ok(response);
        } catch (DataAccessException e) {
            logger.error(e.getMessage());
            response.setDato(null);
            response.setMensaje("Error al realizar la consulta en la base de datos");
            response.setError(e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }

    @GetMapping("/listarPlantillaPorProceso")
    public ResponseEntity<?> listarPlantillaPorProceso(
            @RequestParam Long codigoProceso,
            @RequestParam(defaultValue = "0")  Integer pagina,
            @RequestParam(defaultValue = "10") Integer cantidad) {
        InfoTransactionEntity response = new InfoTransactionEntity();
        Pageable pageable = PageRequest.of(pagina, cantidad);
        try {
            Page<PlantillasDto> lista = plantillasUseCase.buscarPlantillasPorProceso(codigoProceso, pageable);
            response.setDato(lista);
            response.setMensaje(lista.isEmpty() ? "La lista se encuentra vacía" : "Información cargada exitósamente");
            response.setError(null);
            return ResponseEntity.ok(response);
        } catch (DataAccessException e) {
            logger.error(e.getMessage());
            response.setDato(null);
            response.setMensaje("Error al realizar la consulta en la base de datos");
            response.setError(e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }

    @GetMapping("/consultarPorCodigo/{id}")
    public ResponseEntity<?> show(@PathVariable Long id) {
        InfoTransactionEntity response = new InfoTransactionEntity();
        try {
            WfPlantillas plantilla = plantillasUseCase.buscarPoId(id);
            if (plantilla != null) {
                plantilla.setDetallePlantillas(plantillaDetalleUseCase.buscarPorCodigoPlantilla(plantilla.getCodigo()));
            }
            response.setMensaje(plantilla == null
                    ? "La plantilla con el código: " + id + " no existe en la base de datos!"
                    : "La información se ha cargado exitósamente.");
            response.setDato(plantilla);
            response.setError(null);
            return ResponseEntity.ok(response);
        } catch (DataAccessException e) {
            logger.error(e.getMessage());
            response.setDato(null);
            response.setMensaje("Error al realizar la consulta en la base de datos");
            response.setError(e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }

    @GetMapping("/ultimoRegistro")
    public ResponseEntity<?> mostrarUltimoRegistros() {
        InfoTransactionEntity response = new InfoTransactionEntity();
        try {
            Long ultimo = plantillasUseCase.buscarUltimoRegistro();
            response.setDato(ultimo);
            response.setMensaje("Información cargada exitósamente");
            response.setError(null);
            return ResponseEntity.ok(response);
        } catch (DataAccessException e) {
            logger.error(e.getMessage());
            response.setDato(null);
            response.setMensaje("Error al realizar la consulta en la base de datos");
            response.setError(e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }

    @GetMapping("/plantillaDisponible")
    public ResponseEntity<?> buscarPlantillaDisponible(
            @RequestParam String fechaActual,
            @RequestParam Long codigoProceso) {
        InfoTransactionEntity response = new InfoTransactionEntity();
        try {
            List<WfPlantillas> lista = plantillasUseCase.buscarPlantillaDisponible(fechaActual, codigoProceso);
            response.setDato(lista);
            response.setMensaje(lista.isEmpty() ? "La lista se encuentra vacía" : "Información cargada exitósamente");
            response.setError(null);
            return ResponseEntity.ok(response);
        } catch (DataAccessException e) {
            logger.error(e.getMessage());
            response.setDato(null);
            response.setMensaje("Error al realizar la consulta en la base de datos");
            response.setError(e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }

    @PostMapping("/crear")
    public ResponseEntity<?> crear(@RequestBody PlantillaRequest request) {
        InfoTransactionEntity response = new InfoTransactionEntity();
        try {
            WfPlantillas nueva = plantillasUseCase.guardar(mapper.toDomain(request));
            // Beneficiarios
            if (request.getListaBeneficiarios() != null && !request.getListaBeneficiarios().isEmpty()) {
                for (PlantillaExtraordinariaRequest benef : request.getListaBeneficiarios()) {
                    plantillaExtUseCase.guardar(mapper.toBeneficiarioDomain(benef, nueva.getCodigo()));
                }
            }
            // Detalle
            long linea = 1;
            if (request.getListaDetallePlantilla() != null) {
                for (var det : request.getListaDetallePlantilla()) {
                    plantillaDetalleUseCase.guardar(mapper.toDetalleDomain(det, nueva.getCodigo(), linea++));
                }
            }
            response.setDato(nueva);
            response.setMensaje("La plantilla ha sido creado con éxito!");
            response.setError(null);
            return ResponseEntity.status(HttpStatus.CREATED).body(response);
        } catch (DataAccessException e) {
            logger.error(e.getMessage());
            response.setDato(null);
            response.setMensaje("Error al realizar la consulta en la base de datos");
            response.setError(e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }

    @PutMapping("/actualizar/{id}")
    public ResponseEntity<?> actualizar(@RequestBody PlantillaRequest request, @PathVariable Long id) {
        InfoTransactionEntity response = new InfoTransactionEntity();
        WfPlantillas actual = plantillasUseCase.buscarPoId(id);
        if (actual == null) {
            response.setDato(null);
            response.setMensaje("No se puede editar la plantilla de codigo: " + id + ", no existe en la base de datos!");
            response.setError(null);
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
        }
        try {
            actual.setCodigoProceso(request.getCodigoProceso());
            actual.setCodigoEmpresa(request.getCodigoEmpresa());
            actual.setCodigoSucursal(request.getCodigoSucursal());
            actual.setCodigoEstadoPlantilla(request.getCodigoEstadoPlantilla());
            actual.setDescripcion(request.getDescripcion());
            actual.setFechaFinal(request.getFechaFinal());
            actual.setFechaInicial(request.getFechaInicial());
            actual.setFechaEntrega(request.getFechaEntrega());
            actual.setEntrega(request.getEntrega());
            actual.setNombreUsuario(request.getNombreUsuario());
            actual.setPagoCuotas(request.getPagoCuotas());
            actual.setPorcentajeColaborador(request.getPorcentajeColaborador());
            actual.setPorcentajeEmpresa(request.getPorcentajeEmpresa());
            actual.setPorcentajeTiempo(request.getPorcentajeTiempo());
            actual.setGenero(request.getGenero());
            actual.setCodigoRegional(request.getCodigoRegional());
            actual.setCodigoMarca(request.getCodigoMarca());
            actual.setPlantillaExtraordinaria(request.getPlantillaExtraordinaria());
            WfPlantillas actualizada = plantillasUseCase.guardar(actual);
            // Beneficiarios
            plantillaExtUseCase.eliminarBeneficiario(actual.getCodigo());
            if (request.getListaBeneficiarios() != null && !request.getListaBeneficiarios().isEmpty()) {
                for (PlantillaExtraordinariaRequest benef : request.getListaBeneficiarios()) {
                    plantillaExtUseCase.guardar(mapper.toBeneficiarioDomain(benef, actual.getCodigo()));
                }
            }
            // Detalle
            plantillaDetalleUseCase.eliminarDetallesCodigo(actual.getCodigo());
            long linea = 1;
            if (request.getListaDetallePlantilla() != null) {
                for (var det : request.getListaDetallePlantilla()) {
                    plantillaDetalleUseCase.guardar(mapper.toDetalleDomain(det, actual.getCodigo(), linea++));
                }
            }
            response.setDato(actualizada);
            response.setMensaje("La plantilla ha sido actualizada con éxito!");
            response.setError(null);
            return ResponseEntity.status(HttpStatus.CREATED).body(response);
        } catch (DataAccessException e) {
            logger.error(e.getMessage());
            response.setDato(null);
            response.setMensaje("Error al realizar el query en la base de datos");
            response.setError(e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }

    @PutMapping("/anular/{codigo}")
    public ResponseEntity<?> actualizarEstado(@RequestBody PlantillaRequest request, @PathVariable Long codigo) {
        InfoTransactionEntity response = new InfoTransactionEntity();
        WfPlantillas actual = plantillasUseCase.buscarPoId(codigo);
        if (actual == null) {
            response.setDato(null);
            response.setMensaje("No se editar la plantilla de codigo: " + codigo + ", no existe en la base de datos!");
            response.setError(null);
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
        }
        try {
            actual.setCodigoEstadoPlantilla(request.getCodigoEstadoPlantilla());
            actual.setFechaAnulacion(new Date());
            WfPlantillas actualizada = plantillasUseCase.guardar(actual);
            plantillaExtUseCase.eliminarBeneficiario(actual.getCodigo());
            response.setDato(actualizada);
            response.setMensaje("El estado de la plantilla ha sido actualizado con éxito!");
            response.setError(null);
            return ResponseEntity.status(HttpStatus.CREATED).body(response);
        } catch (DataAccessException e) {
            logger.error(e.getMessage());
            response.setDato(null);
            response.setMensaje("Error al realizar el query en la base de datos");
            response.setError(e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }

    @DeleteMapping("/eliminarPlantillaExtraordinaria/{codigoPlantilla}/{codigoPersona}")
    public ResponseEntity<?> delete(@PathVariable Long codigoPlantilla, @PathVariable Long codigoPersona) {
        InfoTransactionEntity response = new InfoTransactionEntity();
        try {
            plantillaExtUseCase.eliminarBeneficiarioPersona(codigoPlantilla, codigoPersona);
            response.setDato(null);
            response.setMensaje("Registro eliminado con éxito");
            response.setError(null);
            return ResponseEntity.ok(response);
        } catch (DataAccessException e) {
            logger.error(e.getMessage());
            response.setDato(null);
            response.setMensaje("Error al eliminar el registro.");
            response.setError(e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }

    @GetMapping("/buscarPorProcesoMarca/{codigoProceso}/{codigoMarca}")
    public ResponseEntity<?> buscarPorProcesoMarca(@PathVariable Long codigoProceso, @PathVariable String codigoMarca) {
        InfoTransactionEntity response = new InfoTransactionEntity();
        Calendar c = new GregorianCalendar();
        String fechaActual = c.get(Calendar.YEAR) + "/" + (c.get(Calendar.MONTH) + 1) + "/" + c.get(Calendar.DATE);
        try {
            WfPlantillas found = plantillasUseCase.buscarPorProcesoMarca(codigoProceso, codigoMarca, fechaActual);
            response.setDato(found);
            response.setMensaje(found == null ? "Plantilla no encontrada" : "La plantilla ya existe");
            response.setError(null);
            return ResponseEntity.ok(response);
        } catch (DataAccessException e) {
            logger.error(e.getMessage());
            response.setDato(null);
            response.setMensaje("Error al buscar la plantilla.");
            response.setError(e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }

    @GetMapping("/buscarPorProcesoYRegional/{codigoProceso}/{codigoRegional}")
    public ResponseEntity<?> buscarPorProcesoYRegional(@PathVariable Long codigoProceso, @PathVariable Long codigoRegional) {
        InfoTransactionEntity response = new InfoTransactionEntity();
        try {
            WfPlantillas found = plantillasUseCase.buscarPorProcesoyRegional(codigoProceso, codigoRegional);
            response.setDato(found);
            response.setMensaje(found == null ? "Plantilla no encontrada" : "La plantilla ya existe");
            response.setError(null);
            return ResponseEntity.ok(response);
        } catch (DataAccessException e) {
            logger.error(e.getMessage());
            response.setDato(null);
            response.setMensaje("Error al buscar la plantilla.");
            response.setError(e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }

    @GetMapping("/buscarPorProcesoMarcaGenero/{codigoProceso}/{codigoMarca}/{genero}")
    public ResponseEntity<?> buscarPorProcesoMarcaGenero(@PathVariable Long codigoProceso,
                                                         @PathVariable String codigoMarca,
                                                         @PathVariable String genero) {
        InfoTransactionEntity response = new InfoTransactionEntity();
        Calendar c = new GregorianCalendar();
        String fechaActual = c.get(Calendar.YEAR) + "/" + (c.get(Calendar.MONTH) + 1) + "/" + c.get(Calendar.DATE);
        try {
            WfPlantillas found = plantillasUseCase.buscarPorProcesoyMarcaGenero(codigoProceso, codigoMarca, genero, fechaActual);
            response.setDato(found);
            response.setMensaje(found == null ? "Plantilla no encontrada" : "La plantilla ya existe");
            response.setError(null);
            return ResponseEntity.ok(response);
        } catch (DataAccessException e) {
            logger.error(e.getMessage());
            response.setDato(null);
            response.setMensaje("Error al buscar la plantilla.");
            response.setError(e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }

    @PutMapping("/actualizarCampoPlantillaExtraordinaria/{id}")
    public ResponseEntity<?> actualizarCampoPlantillaExtraordinaria(@PathVariable Long id) {
        InfoTransactionEntity response = new InfoTransactionEntity();
        try {
            plantillasUseCase.actualizarPlantillaAExtraordinario(id);
            response.setDato(null);
            response.setMensaje("Se actualizó el campo correctamente");
            response.setError(null);
            return ResponseEntity.ok(response);
        } catch (DataAccessException e) {
            logger.error(e.getMessage());
            response.setDato(null);
            response.setMensaje("Error al realizar el query en la base de datos");
            response.setError(e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }
}
