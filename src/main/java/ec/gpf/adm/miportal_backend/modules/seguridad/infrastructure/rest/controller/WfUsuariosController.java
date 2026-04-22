package ec.gpf.adm.miportal_backend.modules.seguridad.infrastructure.rest.controller;

import ec.gpf.adm.miportal_backend.modules.ab.application.port.in.AbCargaNominaServicePort;
import ec.gpf.adm.miportal_backend.modules.ab.application.port.in.AbImagenServicePort;
import ec.gpf.adm.miportal_backend.modules.ab.domain.model.AbCargaNomina;
import ec.gpf.adm.miportal_backend.modules.ab.domain.model.AbImagen;
import ec.gpf.adm.miportal_backend.modules.seguridad.application.dto.ColaboradorDto;
import ec.gpf.adm.miportal_backend.modules.seguridad.application.dto.UsuarioDetalleConCelularesDto;
import ec.gpf.adm.miportal_backend.modules.seguridad.application.dto.UsuarioDetalleDto;
import ec.gpf.adm.miportal_backend.modules.seguridad.application.dto.UsuarioFideicomisoDto;
import ec.gpf.adm.miportal_backend.modules.seguridad.application.ports.in.ParametroPortalPortUseCase;
import ec.gpf.adm.miportal_backend.modules.seguridad.application.ports.in.UsuarioPortUseCase;
import ec.gpf.adm.miportal_backend.modules.seguridad.domain.model.ParametroPortal;
import ec.gpf.adm.miportal_backend.modules.seguridad.infrastructure.rest.dto.mapper.UsuarioDtoMapper;
import ec.gpf.adm.miportal_backend.modules.seguridad.infrastructure.rest.dto.request.FotografiaRequest;
import ec.gpf.adm.miportal_backend.modules.seguridad.infrastructure.rest.dto.response.ColaboradorResponseDto;
import ec.gpf.adm.miportal_backend.modules.seguridad.infrastructure.rest.dto.response.UsuarioDetalleResponseDto;
import ec.gpf.adm.miportal_backend.modules.seguridad.infrastructure.rest.dto.response.UsuarioFideicomisoResponseDto;
import ec.gpf.adm.miportal_backend.modules.servicios.application.port.in.WfLineasCelularesServicePortUseCase;
import ec.gpf.adm.miportal_backend.modules.servicios.application.port.in.WfPlantillaExtraordinariaServicePortUseCase;
import ec.gpf.adm.miportal_backend.modules.servicios.application.port.in.WfRangosPermitidosRifaServicePortUseCase;
import ec.gpf.adm.miportal_backend.modules.servicios.domain.model.WfLineasCelulares;
import ec.gpf.adm.miportal_backend.modules.servicios.domain.model.WfPlantillaExtraordinaria;
import ec.gpf.adm.miportal_backend.modules.servicios.domain.model.WfRangosPermitidosRifa;
import ec.gpf.adm.miportal_backend.shared.utils.InfoTransactionEntity;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.dao.DataAccessException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Controller del colaborador — consume UseCases hexagonales de seguridad
 * y UseCases hexagonales del módulo servicios (ya migrados).
 */
@CrossOrigin(origins = "*", allowedHeaders = "*")
@RestController
@RequestMapping("/api/colaborador")
public class WfUsuariosController {

    private static final Logger logger = LoggerFactory.getLogger(WfUsuariosController.class);

    // Seguridad
    private final UsuarioPortUseCase         usuarioPortUseCase;
    private final ParametroPortalPortUseCase  parametroPortalPortUseCase;
    private final UsuarioDtoMapper            usuarioMapper;

    // Módulo ab
    @Autowired private AbCargaNominaServicePort abCargaNominaServicePort;
    @Autowired private AbImagenServicePort      abImagenServicePort;

    // Módulo servicios
    @Autowired private WfLineasCelularesServicePortUseCase       lineasCelularesUseCase;
    @Autowired private WfPlantillaExtraordinariaServicePortUseCase plantillaExtUseCase;
    @Autowired private WfRangosPermitidosRifaServicePortUseCase   rangosRifaUseCase;

    @Value("${PARAM_MONTH_NOM_RAFFLE}") private String PARAM_MONTH_NOM_RAFFLE;
    @Value("${PARAM_YEAR_NOM_RAFFLE}")  private String PARAM_YEAR_NOM_RAFFLE;

    public WfUsuariosController(UsuarioPortUseCase usuarioPortUseCase,
                                ParametroPortalPortUseCase parametroPortalPortUseCase,
                                UsuarioDtoMapper usuarioMapper) {
        this.usuarioPortUseCase        = usuarioPortUseCase;
        this.parametroPortalPortUseCase = parametroPortalPortUseCase;
        this.usuarioMapper             = usuarioMapper;
    }

    @GetMapping("/dataUsuarioByUserName/{user_name}")
    public ResponseEntity<?> showDataUserByUserName(@PathVariable String user_name) {
        InfoTransactionEntity response = new InfoTransactionEntity();
        try {
            UsuarioDetalleDto detalle = usuarioPortUseCase.getUserResponse(user_name);
            Double neto = detalle.getNetoRecibir();

            // Cruce con líneas celulares — busca el rango que aplica al neto
            List<WfLineasCelulares> lineas = lineasCelularesUseCase.listarCatalogo();
            WfLineasCelulares lineaEncontrada = lineas.stream()
                    .filter(l -> neto >= l.getValorDesde() && neto <= l.getValorHasta())
                    .findAny()
                    .orElse(null);

            int cantidadMaxCelulares = lineaEncontrada != null
                    ? lineaEncontrada.getNumeroLineas()
                    : 4; // valor por defecto si no hay rango

            // Enriquecimiento delegado al mapper
            UsuarioDetalleConCelularesDto enriquecido =
                    usuarioMapper.enriquecer(detalle, cantidadMaxCelulares);

            UsuarioDetalleResponseDto dto = usuarioMapper.toDto(enriquecido);
            response.setDato(dto);
            response.setMensaje("Información cargada exitosamente");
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

    @GetMapping("/usuariosFideicomisoCedula")
    public ResponseEntity<?> usuariosFideicomisoCedula(
            @RequestParam(defaultValue = "") String cedula,
            @RequestParam(defaultValue = "0") String consultarExtraordinario) {

        InfoTransactionEntity response = new InfoTransactionEntity();
        UsuarioFideicomisoDto usuario =
                usuarioPortUseCase.obtenerUsuariosFideicomisoCedula(cedula);
        response.setMensaje(usuario != null
                ? "Información cargada exitosamente"
                : "Cédula no existe");
        try {
            if (usuario != null && consultarExtraordinario.equals("1")) {
                List<WfPlantillaExtraordinaria> lista =
                        plantillaExtUseCase.buscarBeneficiariosPorCodigoPersona(usuario.getCodigo());
                if (lista != null && !lista.isEmpty()) {
                    usuario = null;
                    response.setMensaje("El usuario ya cuenta con un retiro extraordinario");
                }
            }
            // Convertir DTO aplicación → DTO respuesta REST
            UsuarioFideicomisoResponseDto dto =
                    usuario != null ? usuarioMapper.toFideicomisoDto(usuario) : null;
            response.setDato(dto);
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

    @GetMapping("/buscarUsuario/{nombreUsuario}")
    public ResponseEntity<?> buscarUsuario(@PathVariable String nombreUsuario) {
        InfoTransactionEntity response = new InfoTransactionEntity();
        try {
            response.setDato(usuarioMapper.toLoginDto(
                    usuarioPortUseCase.buscarUsuario(nombreUsuario)));
            response.setMensaje("Información cargada exitosamente");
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

    @GetMapping("/cargasNomina/{codigoPersona}")
    public ResponseEntity<?> buscarCargasNomina(@PathVariable Long codigoPersona) {
        InfoTransactionEntity response = new InfoTransactionEntity();
        try {
            List<AbCargaNomina> lista =
                    abCargaNominaServicePort.buscarPorCodigoPersona(codigoPersona);
            response.setDato(lista);
            response.setMensaje(lista.isEmpty()
                    ? "La lista se encuentra vacía"
                    : "Información cargada exitosamente");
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

    @GetMapping("/colaboradorPorIdentificacion/{identificacion}")
    public ResponseEntity<?> buscarColaboradorPorIdentificacion(
            @PathVariable String identificacion) {
        InfoTransactionEntity response = new InfoTransactionEntity();
        try {
            List<ColaboradorDto> lista =
                    usuarioPortUseCase.buscarColaboradorIdentificacion(identificacion);
            List<ColaboradorResponseDto> resultado =
                    usuarioMapper.toColaboradorDtoList(lista);

            response.setDato(resultado);
            response.setMensaje(resultado.isEmpty()
                    ? "La lista se encuentra vacía"
                    : "Información cargada exitosamente");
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

    @PostMapping("/guardarFotografia")
    public ResponseEntity<?> crearFoto(@RequestBody FotografiaRequest request) {
        InfoTransactionEntity response = new InfoTransactionEntity();
        try {
            // Decodificación base64 y construcción del dominio delegada al mapper
            AbImagen nueva = usuarioMapper.toAbImagen(request);
            abImagenServicePort.guardar(nueva);

            response.setDato(null);
            response.setMensaje("El registro ha sido creado con éxito!");
            response.setError(null);
            return ResponseEntity.status(HttpStatus.CREATED).body(response);
        } catch (DataAccessException e) {
            logger.error(e.getMessage());
            response.setDato(null);
            response.setMensaje("Error al insertar en la base de datos");
            response.setError(e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }

    @GetMapping("/obtenerFotografía/{nombreUsuario}")
    public ResponseEntity<?> obtenerFotografia(@PathVariable String nombreUsuario) {
        InfoTransactionEntity response = new InfoTransactionEntity();
        try {
            response.setDato(abImagenServicePort.findOneByUsername(nombreUsuario));
            response.setMensaje("Información cargada exitosamente");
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

    @GetMapping("/buscarCantidadPermitida/{identificacion}")
    public ResponseEntity<?> buscarCantidadPermitidaNomina(
            @PathVariable String identificacion) {
        InfoTransactionEntity response = new InfoTransactionEntity();
        try {
            ParametroPortal paramMonth =
                    parametroPortalPortUseCase.buscarPorCodigo(Long.valueOf(PARAM_MONTH_NOM_RAFFLE));
            ParametroPortal paramYear =
                    parametroPortalPortUseCase.buscarPorCodigo(Long.valueOf(PARAM_YEAR_NOM_RAFFLE));

            Double neto = usuarioPortUseCase.retornarNetoRecibeNominaOctubre(
                    identificacion, paramMonth.getValor(), paramYear.getValor());
            List<WfRangosPermitidosRifa> rangos = rangosRifaUseCase.listarCatalogoRangos();
            WfRangosPermitidosRifa rangoEncontrado = rangos.stream()
                    .filter(r -> neto != null
                            && neto >= r.getValorDesde()
                            && neto <= r.getValorHasta())
                    .findAny()
                    .orElse(null);

            int cantidadBoletos = rangoEncontrado != null
                    ? rangoEncontrado.getCantidadBoletos()
                    : 0;

            response.setDato(cantidadBoletos);
            response.setMensaje("Información cargada exitosamente");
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
}
