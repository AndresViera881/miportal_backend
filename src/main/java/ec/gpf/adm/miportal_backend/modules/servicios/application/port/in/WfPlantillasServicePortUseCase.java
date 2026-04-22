package ec.gpf.adm.miportal_backend.modules.servicios.application.port.in;

import ec.gpf.adm.miportal_backend.modules.servicios.application.dto.PlantillaExtraordinariaDto;
import ec.gpf.adm.miportal_backend.modules.servicios.application.dto.PlantillasDto;
import ec.gpf.adm.miportal_backend.modules.servicios.domain.model.WfPlantillas;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface WfPlantillasServicePortUseCase {
    List<WfPlantillas> listarTodasProceso(Long codigoProceso);
    Page<WfPlantillas> listarTodas(Pageable pageable);
    Page<WfPlantillas>        buscarPorProceso(Long codigoProceso, Pageable pageable);
    Page<PlantillasDto>       buscarPlantillasPorProceso(Long codigoProceso, Pageable pageable);
    WfPlantillas              buscarPoId(Long id);
    WfPlantillas              guardar(WfPlantillas plantilla);
    Long                      buscarUltimoRegistro();
    void                      eliminar(Long id);
    void                      actualizarPlantillaAExtraordinario(Long codigoPlantilla);
    List<WfPlantillas>        buscarPlantillaDisponible(String fechaActual, Long codigoProceso);
    PlantillaExtraordinariaDto buscarPlantillaExtCodigoPersona(Long codigoPersona);
    WfPlantillas              buscarPorProcesoMarca(Long codigoProceso, String codigoMarca, String fechaActual);
    WfPlantillas              buscarPorProcesoyRegional(Long codigoProceso, Long codigoRegional);
    WfPlantillas              buscarPorProcesoyMarcaGenero(Long codigoProceso, String codigoMarca, String genero, String fechaActual);
}
