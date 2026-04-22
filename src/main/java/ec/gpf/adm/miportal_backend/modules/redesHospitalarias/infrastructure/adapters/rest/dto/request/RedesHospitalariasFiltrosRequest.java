package ec.gpf.adm.miportal_backend.modules.redesHospitalarias.infrastructure.adapters.rest.dto.request;

/**
 * DTO de entrada para búsqueda paginada de redes hospitalarias.
 * Reemplaza el FiltrosRequest genérico — solo contiene los campos
 * que usa buscarFiltrosBusqueda() de RedHospitalariaPortUseCase.
 */
public class RedesHospitalariasFiltrosRequest {
    /** Código de clasificación (opcional, COALESCE en SQL). */
    private Long codigoClasificacion;

    /** Código de tipo de centro (opcional, COALESCE en SQL). */
    private Long codigoTipo;

    /** Código de provincia (opcional, COALESCE en SQL). */
    private String codigoProvincia;

    /** Ciudad (opcional, COALESCE en SQL). */
    private String ciudad;

    /** Nombre parcial o exacto (opcional, COALESCE en SQL). */
    private String nombre;

    /**
     * Estados separados por coma: "S", "N" o "S,N".
     * El mapper convierte esto a List<String> antes de llamar al use case.
     */
    private String estados;

    public RedesHospitalariasFiltrosRequest() {}

    public Long getCodigoClasificacion() { return codigoClasificacion; }
    public void setCodigoClasificacion(Long codigoClasificacion) { this.codigoClasificacion = codigoClasificacion; }

    public Long getCodigoTipo() { return codigoTipo; }
    public void setCodigoTipo(Long codigoTipo) { this.codigoTipo = codigoTipo; }

    public String getCodigoProvincia() { return codigoProvincia; }
    public void setCodigoProvincia(String codigoProvincia) { this.codigoProvincia = codigoProvincia; }

    public String getCiudad() { return ciudad; }
    public void setCiudad(String ciudad) { this.ciudad = ciudad; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getEstados() { return estados; }
    public void setEstados(String estados) { this.estados = estados; }
}
