package ec.gpf.adm.miportal_backend.modules.administracion.infrastructure.adapters.rest.dto.request;

import java.util.List;

/**
 * DTO de entrada para el endpoint de listar empresas activas.
 * Vive en infraestructura REST porque es una preocupación del transporte HTTP.
 */

public class AdEmpresaRequest {
    /**
     * Lista de códigos de empresa sobre los cuales se quiere obtener información.
     */
    private List<Long> listaEmpresas;
    public AdEmpresaRequest() {}

    public AdEmpresaRequest(List<Long> listaEmpresas) {
        this.listaEmpresas = listaEmpresas;
    }

    public List<Long> getListaEmpresas() { return listaEmpresas; }
    public void setListaEmpresas(List<Long> listaEmpresas) { this.listaEmpresas = listaEmpresas; }
}
