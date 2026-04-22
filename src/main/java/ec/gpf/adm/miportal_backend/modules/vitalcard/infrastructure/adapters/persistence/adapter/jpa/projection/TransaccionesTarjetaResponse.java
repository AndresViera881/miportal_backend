package ec.gpf.adm.miportal_backend.modules.vitalcard.infrastructure.adapters.persistence.adapter.jpa.projection;

/**
 * Spring Data projection — resultado de los JOINs en VcTransaccionesJpaRepository.
 * Cubre tanto obtenerTransaccionesTarjetaEmpleado() como obtenerCuposTarjetasEmpleado().
 * Los campos no aplican en una query quedan null — Spring los ignora.
 */

public interface TransaccionesTarjetaResponse {
    String getNumeroTarjeta();
    Double getCupo();
    String getFechaTransaccion();
    String getDocumento();
    String getDescripcion();
    Double getValor();
    String getMesConsulta();
    String getAnioConsulta();
    Double getCupoUtilizado();
    String getTipoMovimiento();
}
