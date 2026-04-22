package ec.gpf.adm.miportal_backend.modules.redesHospitalarias.infrastructure.adapters.persistence.adapter.jpa.projection;

import java.util.Date;

/**
 * Spring Data projection — resultado enriquecido de búsquedas por filtros.
 * Usada por buscarFiltrosBusqueda() en los 4 repositories y
 * por reporteRedesHospitalarias() y catalogoNombres() en WfRedesHospitalariasJpaRepository.
 * El JOIN con proveedores, clasificaciones, tipos y provincias
 * puebla los campos nombre* solo en RedHospitalaria.
 */

public interface RedesHospitalariasResponse {
    Long   getCodigo();
    Long   getCodigoProveedor();
    Long   getCodigoClasificacion();
    Long   getCodigoTipo();
    Long   getCodigoProvincia();
    String getNombreProveedor();
    String getNombreClasificacion();
    String getNombreTipo();
    String getNombreProvincia();
    String getCiudad();
    String getNombre();
    String getDireccion();
    String getTelefono();
    String getActivo();
    String getComentario();
    String getUsuarioActualizacion();
    Date getFechaActualizacion();
}
