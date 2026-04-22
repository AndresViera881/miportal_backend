package ec.gpf.adm.miportal_backend.modules.administracion.infrastructure.adapters.persistence.repository;

import ec.gpf.adm.miportal_backend.modules.administracion.infrastructure.adapters.persistence.entity.AdEmpresasEntity;
import ec.gpf.adm.miportal_backend.modules.administracion.application.dto.response.EmpresaResponse;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface AdEmpresasJpaRepository extends JpaRepository<AdEmpresasEntity,Long> {
    @Query(value="select ade.codigo as codigoEmpresa, ade.farmacias as farmacias, ade.empresa_nomina as empresaNomina, " +
            "ade.campo4 as nombreEmpresa, ade.tipo_empresa as tipoEmpresa, abp.razon_social as razonSocial " +
            "from ad_empresas ade " +
            "inner join ab_personas abp " +
            "on ade.codigo=abp.codigo " +
            "where ade.codigo in :listaEmpresas ",nativeQuery = true)
    public List<EmpresaResponse> listarEmpresasActivas(@Param("listaEmpresas") List<Long>listaEmpresas);
}
