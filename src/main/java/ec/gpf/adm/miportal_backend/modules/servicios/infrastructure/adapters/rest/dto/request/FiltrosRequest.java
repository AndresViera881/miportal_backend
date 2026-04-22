package ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.rest.dto.request;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class FiltrosRequest {
    private Long   codigoProceso;
    private Long   codigo;
    private Long   codigoSucursal;
    private String descripcion;
    private String tipo;
    private Long   codigoProveedor;
    private String genero;
    private String identificacion;
    public  String estados;
    public  String nombre;
    public  Long   codigoClasificacion;
    public  Long   codigoTipo;
    public  String codigoProvincia;
    public  String ciudad;
    public  String listaCodigosArchivos;
}
