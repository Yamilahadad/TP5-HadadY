package resol.HadadY.model.entidad;

import java.math.BigDecimal;

public class Producto {
    private Integer idProducto;
    private String  nombreProducto;
    private Integer idCategoria;
    private String  cantidadPorUnidad;
    private BigDecimal precioUnidad;
    private Integer unidadesEnExistencia;
    private Integer unidadesEnPedido;
    private Integer nivelNuevoPedido;
    private Boolean suspendido;
    private Integer idProveedor;

    private String nombreCategoria;
    private String nombreProveedor;

    public Integer getIdProducto() { return idProducto; }
    public void setIdProducto(Integer idProducto) { this.idProducto = idProducto; }
    public String getNombreProducto() { return nombreProducto; }
    public void setNombreProducto(String nombreProducto) { this.nombreProducto = nombreProducto; }
    public Integer getIdCategoria() { return idCategoria; }
    public void setIdCategoria(Integer idCategoria) { this.idCategoria = idCategoria; }
    public String getCantidadPorUnidad() { return cantidadPorUnidad; }
    public void setCantidadPorUnidad(String cantidadPorUnidad) { this.cantidadPorUnidad = cantidadPorUnidad; }
    public BigDecimal getPrecioUnidad() { return precioUnidad; }
    public void setPrecioUnidad(BigDecimal precioUnidad) { this.precioUnidad = precioUnidad; }
    public Integer getUnidadesEnExistencia() { return unidadesEnExistencia; }
    public void setUnidadesEnExistencia(Integer unidadesEnExistencia) { this.unidadesEnExistencia = unidadesEnExistencia; }
    public Integer getUnidadesEnPedido() { return unidadesEnPedido; }
    public void setUnidadesEnPedido(Integer unidadesEnPedido) { this.unidadesEnPedido = unidadesEnPedido; }
    public Integer getNivelNuevoPedido() { return nivelNuevoPedido; }
    public void setNivelNuevoPedido(Integer nivelNuevoPedido) { this.nivelNuevoPedido = nivelNuevoPedido; }
    public Boolean getSuspendido() { return suspendido; }
    public void setSuspendido(Boolean suspendido) { this.suspendido = suspendido; }
    public Integer getIdProveedor() { return idProveedor; }
    public void setIdProveedor(Integer idProveedor) { this.idProveedor = idProveedor; }
    public String getNombreCategoria() { return nombreCategoria; }
    public void setNombreCategoria(String nombreCategoria) { this.nombreCategoria = nombreCategoria; }
    public String getNombreProveedor() { return nombreProveedor; }
    public void setNombreProveedor(String nombreProveedor) { this.nombreProveedor = nombreProveedor; }

    @Override public String toString() {
        return ("Producto{id=%d, nombre='%s', categoria='%s', proveedor='%s'}")
                .formatted(idProducto, nombreProducto,
                        nombreCategoria != null ? nombreCategoria : "-",
                        nombreProveedor != null ? nombreProveedor : "-");
    }
}
