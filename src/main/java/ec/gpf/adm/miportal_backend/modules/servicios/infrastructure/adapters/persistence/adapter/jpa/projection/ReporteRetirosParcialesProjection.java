package ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.adapter.jpa.projection;

public interface ReporteRetirosParcialesProjection {
    String getIdentificacion();
    String getNombreEmpleado();
    String getEmpresa();
    String getBanco();
    String getNumeroCuenta();
    String getTipoCuenta();
    String getTotal();
}
