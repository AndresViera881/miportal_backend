package ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.adapter.jpa.repository;

import ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.entity.WfProveedoresGPFentity;
import ec.gpf.adm.miportal_backend.modules.servicios.application.dto.response.ResponseProveedoresGPF;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface WfProveedoresGPFJpaRepository extends JpaRepository<WfProveedoresGPFentity,Long> {
    @Query(value="select pr.codigo_persona as codigoProveedor," +
            "pr.usuario_banco_deposito_celular as usuarioBancoDepositoCelular, pr.banco_deposito_celulares as bancoDepositoCelulares, " +
            "pr.cliente_deposito_celular as clienteDepositoCelular, \n" +
            "p.primer_apellido  || ' ' ||p.segundo_apellido|| ' ' ||p.primer_nombre ||' '|| p.segundo_nombre as nombres," +
            "p.razon_social as razonSocial\n" +
            "from wf_proveedores_gpfserv pr\n" +
            "   inner join ab_personas p\n" +
            "    on  pr.codigo_persona = p.codigo ",nativeQuery = true)
    public List<ResponseProveedoresGPF> buscarProveedores();
}
