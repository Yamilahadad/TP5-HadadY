package resol.HadadY.model.negocio;

import resol.HadadY.model.dao.ProductoDAO;
import resol.HadadY.model.entidad.Producto;

import java.sql.SQLException;
import java.util.List;

public class ProductoNegocio {

    /** Productos con stock disponible (existencia > 0) */
    public List<Producto> listarDisponibles() throws SQLException {
        return ProductoDAO.obtenerProductos().stream()
                .filter(p -> p.getUnidadesEnExistencia() != null && p.getUnidadesEnExistencia() > 0)
                .toList();
    }

    /** Productos que necesitan reposición (existencia <= nivel de pedido) */
    public List<Producto> listarReposicion() throws SQLException {
        return ProductoDAO.obtenerProductos().stream()
                .filter(p -> p.getUnidadesEnExistencia() != null && p.getNivelNuevoPedido() != null
                        && p.getUnidadesEnExistencia() <= p.getNivelNuevoPedido())
                .toList();
    }

    public Integer agregarValidando(Producto p) throws SQLException {
        return ProductoDAO.agregarProducto(p);
    }
}
