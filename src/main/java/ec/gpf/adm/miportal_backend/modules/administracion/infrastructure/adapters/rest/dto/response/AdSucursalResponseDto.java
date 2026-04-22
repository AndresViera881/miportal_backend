package ec.gpf.adm.miportal_backend.modules.administracion.infrastructure.adapters.rest.dto.response;

/**
 * DTO de salida para sucursal.
 * Refleja todos los campos del dominio AdSucursal.
 */
public class AdSucursalResponseDto {
    /** Código PK de la sucursal en AD_SUCURSALES. */
    private Long codigo;

    /** Nombre descriptivo de la sucursal. */
    private String nombre;

    /** Código de la empresa a la que pertenece. */
    private Long empresa;

    /** Indica si tiene módulo RRHH instalado: "S" o "N". */
    private String instalaRRHH;

    /** Campo genérico CAMPO7 de AD_SUCURSALES. */
    private String campo7;

    public AdSucursalResponseDto() {}

    public AdSucursalResponseDto(Long codigo, String nombre, Long empresa,
                                 String instalaRRHH, String campo7) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.empresa = empresa;
        this.instalaRRHH = instalaRRHH;
        this.campo7 = campo7;
    }

    public Long getCodigo() { return codigo; }
    public void setCodigo(Long codigo) { this.codigo = codigo; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public Long getEmpresa() { return empresa; }
    public void setEmpresa(Long empresa) { this.empresa = empresa; }

    public String getInstalaRRHH() { return instalaRRHH; }
    public void setInstalaRRHH(String instalaRRHH) { this.instalaRRHH = instalaRRHH; }

    public String getCampo7() { return campo7; }
    public void setCampo7(String campo7) { this.campo7 = campo7; }
}
