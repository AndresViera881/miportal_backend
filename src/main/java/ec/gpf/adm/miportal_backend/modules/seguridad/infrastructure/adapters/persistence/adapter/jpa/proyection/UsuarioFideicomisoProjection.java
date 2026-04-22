package ec.gpf.adm.miportal_backend.modules.seguridad.infrastructure.adapters.persistence.adapter.jpa.proyection;

public interface UsuarioFideicomisoProjection {
    Long getCodigo();
    String getNombres();
    String getIdentificacion();
    Double getMonto();
    Double getPlazo();
    Double getCuota();
    Double getInteres();
    Double getCodigoMotivoPrestamo();
}
