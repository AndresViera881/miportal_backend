package ec.gpf.adm.miportal_backend.modules.administracion.domain.model;

import java.io.Serializable;

public class AdSucursal implements Serializable {
    private static final long serialVersionUID = 1L;

    private long codigo;
    private String nombre;
    private long empresa;
    private String instalaRRHH;
    private String campo7;

    public AdSucursal(){

    }

    public AdSucursal(long codigo, String nombre, long empresa, String instalaRRHH, String campo7) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.empresa = empresa;
        this.instalaRRHH = instalaRRHH;
        this.campo7 = campo7;
    }

    public long getCodigo() {
        return codigo;
    }

    public void setCodigo(long codigo) {
        this.codigo = codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public long getEmpresa() {
        return empresa;
    }

    public void setEmpresa(long empresa) {
        this.empresa = empresa;
    }

    public String getInstalaRRHH() {
        return instalaRRHH;
    }

    public void setInstalaRRHH(String instalaRRHH) {
        this.instalaRRHH = instalaRRHH;
    }

    public String getCampo7() {
        return campo7;
    }

    public void setCampo7(String campo7) {
        this.campo7 = campo7;
    }
}
