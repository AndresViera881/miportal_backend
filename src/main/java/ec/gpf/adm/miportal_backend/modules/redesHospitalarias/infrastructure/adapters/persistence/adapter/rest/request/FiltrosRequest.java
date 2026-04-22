package ec.gpf.adm.miportal_backend.modules.redesHospitalarias.infrastructure.adapters.persistence.adapter.rest.request;

import lombok.Builder;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

/**
 * Request body genérico para búsquedas paginadas por filtros.
 * Mismo contrato que el FiltrosRequest original.
 */
@Data
@Builder
@Getter
@Setter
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
