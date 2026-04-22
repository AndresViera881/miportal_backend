package ec.gpf.adm.miportal_backend.modules.servicios.domain.model;

import java.io.Serializable;

/** Domain model: WF_PROCESOS. PK: codigo (long, sequence WF_PCO_SEQ). */
public class WfProcesos implements Serializable {
    private long   codigo;
    private String descripcion;
    private String pagoCuotas;
    private String nombreInternoProceso;
    private String nombreServicio;
    private String parametros;

    public WfProcesos() {}
    public long getCodigo() { return codigo; }
    public void setCodigo(long v) { this.codigo = v; }
    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String v) { this.descripcion = v; }
    public String getPagoCuotas() { return pagoCuotas; }
    public void setPagoCuotas(String v) { this.pagoCuotas = v; }
    public String getNombreInternoProceso() { return nombreInternoProceso; }
    public void setNombreInternoProceso(String v) { this.nombreInternoProceso = v; }
    public String getNombreServicio() { return nombreServicio; }
    public void setNombreServicio(String v) { this.nombreServicio = v; }
    public String getParametros() { return parametros; }
    public void setParametros(String v) { this.parametros = v; }
}
