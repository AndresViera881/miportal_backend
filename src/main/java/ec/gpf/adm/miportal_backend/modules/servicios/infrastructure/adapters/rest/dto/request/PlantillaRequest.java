package ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.rest.dto.request;

import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

@Data
public class PlantillaRequest {
    private long                              codigoProceso;
    private long                              codigoEstadoPlantilla;
    private Long                              codigoEmpresa;
    private Long                              codigoSucursal;
    private String                            codigoMarca;
    private String                            descripcion;
    private Date fechaFinal;
    private Date                              fechaInicial;
    private Date                              fechaEntrega;
    private String                            nombreUsuario;
    private String                            pagoCuotas;
    private BigDecimal porcentajeColaborador;
    private BigDecimal                        porcentajeEmpresa;
    private String                            porcentajeTiempo;
    private String                            plantillaExtraordinaria;
    private String                            entrega;
    private String                            genero;
    private Long                              codigoRegional;
    private List<PlantillaDetalleRequest> listaDetallePlantilla;
    private List<PlantillaExtraordinariaRequest> listaBeneficiarios;
}
