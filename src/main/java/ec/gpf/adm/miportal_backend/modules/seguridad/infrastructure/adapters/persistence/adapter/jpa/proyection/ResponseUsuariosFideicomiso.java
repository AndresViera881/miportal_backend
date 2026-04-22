package ec.gpf.adm.miportal_backend.modules.seguridad.infrastructure.adapters.persistence.adapter.jpa.proyection;

/**
 * Spring Data projection — resultado de las queries de fideicomiso.
 */

public interface ResponseUsuariosFideicomiso {
    Long getCodigo();
    String getNombres();
    String getIdentificacion();
    Double getMonto();
    Double getPlazo();
    Double getCuota();
    Double getInteres();
    Double getCodigoMotivoPrestamo();
}
