package ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.adapter.jpa.repository.gestionMatrizPrestamos;

import ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.entity.gestionMatrizPrestamos.WfTipoPrestamosEntity;
import ec.gpf.adm.miportal_backend.modules.servicios.application.dto.response.TiposPrestamosResponse;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

public interface WfTipoPrestamosJpaRepository extends JpaRepository<WfTipoPrestamosEntity,Long> {
    @Query(value="select wftp.codigo, \n" +
            "wftp.codigo_producto as codigoProducto, wfpf.descripcion as descripcionProducto, wfpf.codigo_fid as codigoFid, wfpf.destino_general as destinoGeneral,\n" +
            "wftp.codigo_nivel_femsa as codigoNivelFemsa,wfnf.descripcion as descripcionNivelFemsa, wfnf.limite_menor as limiteMenor ,wfnf.limite_mayor as limiteMayor,\n" +
            "wftp.codigos_nivel_aprobacion as codigosNivelAprobacion, \n" +
            "wftp.encaje,wftp.tasa_nominal as tasaNominal, \n" +
            "wftp.monto_max as montoMax,wftp.monto_min as montoMin,\n" +
            "wftp.plazo_max as plazoMax, wftp.plazo_min as plazoMin, wftp.activo\n" +
            "from wf_tipos_prestamos wftp\n" +
            "inner join wf_productos_fid wfpf\n" +
            "on wfpf.codigo=wftp.codigo_producto\n" +
            "inner join wf_niveles_femsa wfnf\n" +
            "on wfnf.codigo=wftp.codigo_nivel_femsa\n" +
            "where wftp.activo='S' order by wftp.codigo_producto,wftp.codigo_nivel_femsa",nativeQuery = true)
    public List<TiposPrestamosResponse> buscarTiposPrestamos();

    @Transactional
    @Modifying
    @Query(value="update wf_tipos_prestamos set activo= :activo where codigo_producto=:codigoProducto",nativeQuery = true)
    public void actualizarEstadoProductoFid(@Param("codigoProducto") Long codigoProducto, @Param("activo")String activo );
}
