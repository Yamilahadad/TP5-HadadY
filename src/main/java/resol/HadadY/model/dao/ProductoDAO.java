package resol.HadadY.model.dao;

import resol.HadadY.model.entidad.Producto;
import java.math.BigDecimal;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ProductoDAO {

    public static List<Producto> obtenerProductos() throws SQLException {
        String sql = """
      SELECT p.id_producto, p.nombre_producto, p.id_categoria, p.cantidad_por_unidad,
             p.precio_unidad, p.unidades_en_existencia, p.unidades_en_pedido,
             p.nivel_nuevo_pedido, p.suspendido, p.id_proveedor,
             pr.nombre_proveedor
      FROM producto p
      LEFT JOIN proveedor pr ON pr.id_proveedor = p.id_proveedor
      ORDER BY p.id_producto
    """;
        List<Producto> out = new ArrayList<>();
        try (Connection c = ConexionBD.obtenerConexion();
             PreparedStatement ps = c.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Producto p = map(rs);
                p.setNombreProveedor(rs.getString("nombre_proveedor"));
                out.add(p);
            }
        }
        return out;
    }

    public static Producto obtenerProducto(int id) throws SQLException {
        String sql = """
      SELECT p.id_producto, p.nombre_producto, p.id_categoria, p.cantidad_por_unidad,
             p.precio_unidad, p.unidades_en_existencia, p.unidades_en_pedido,
             p.nivel_nuevo_pedido, p.suspendido, p.id_proveedor,
             pr.nombre_proveedor
      FROM producto p
      LEFT JOIN proveedor pr ON pr.id_proveedor = p.id_proveedor
      WHERE p.id_producto = ?
    """;
        try (Connection c = ConexionBD.obtenerConexion();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Producto p = map(rs);
                    p.setNombreProveedor(rs.getString("nombre_proveedor"));
                    return p;
                }
            }
        }
        return null;
    }

    public static int obtenerUltimoId() throws SQLException {
        try (Connection c = ConexionBD.obtenerConexion();
             PreparedStatement ps = c.prepareStatement("SELECT MAX(id_producto) FROM producto");
             ResultSet rs = ps.executeQuery()) {
            return rs.next() ? rs.getInt(1) : 0;
        }
    }

    public static Integer agregarProducto(Producto p) throws SQLException {
        String sql = """
      INSERT INTO producto
        (id_producto, nombre_producto, id_categoria, cantidad_por_unidad,
         precio_unidad, unidades_en_existencia, unidades_en_pedido,
         nivel_nuevo_pedido, suspendido, id_proveedor)
      VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)
    """;
        Integer id = (p.getIdProducto()!=null) ? p.getIdProducto() : (obtenerUltimoId()+1);
        try (Connection c = ConexionBD.obtenerConexion();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.setString(2, p.getNombreProducto());
            if (p.getIdCategoria()!=null)          ps.setInt(3, p.getIdCategoria()); else ps.setNull(3, Types.INTEGER);
            ps.setString(4, p.getCantidadPorUnidad());
            if (p.getPrecioUnidad()!=null)         ps.setBigDecimal(5, p.getPrecioUnidad()); else ps.setNull(5, Types.NUMERIC);
            if (p.getUnidadesEnExistencia()!=null) ps.setInt(6, p.getUnidadesEnExistencia()); else ps.setNull(6, Types.INTEGER);
            if (p.getUnidadesEnPedido()!=null)     ps.setInt(7, p.getUnidadesEnPedido()); else ps.setNull(7, Types.INTEGER);
            if (p.getNivelNuevoPedido()!=null)     ps.setInt(8, p.getNivelNuevoPedido()); else ps.setNull(8, Types.INTEGER);
            if (p.getSuspendido()!=null)           ps.setBoolean(9, p.getSuspendido()); else ps.setNull(9, Types.BOOLEAN);
            if (p.getIdProveedor()!=null)          ps.setInt(10, p.getIdProveedor()); else ps.setNull(10, Types.INTEGER);
            ps.executeUpdate();
        }
        return id;
    }

    public static int actualizarProducto(int id, Producto p) throws SQLException {
        String sql = """
      UPDATE producto SET
        nombre_producto=?, id_categoria=?, cantidad_por_unidad=?,
        precio_unidad=?, unidades_en_existencia=?, unidades_en_pedido=?,
        nivel_nuevo_pedido=?, suspendido=?, id_proveedor=?
      WHERE id_producto=?
    """;
        try (Connection c = ConexionBD.obtenerConexion();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, p.getNombreProducto());
            if (p.getIdCategoria()!=null)          ps.setInt(2, p.getIdCategoria()); else ps.setNull(2, Types.INTEGER);
            ps.setString(3, p.getCantidadPorUnidad());
            if (p.getPrecioUnidad()!=null)         ps.setBigDecimal(4, p.getPrecioUnidad()); else ps.setNull(4, Types.NUMERIC);
            if (p.getUnidadesEnExistencia()!=null) ps.setInt(5, p.getUnidadesEnExistencia()); else ps.setNull(5, Types.INTEGER);
            if (p.getUnidadesEnPedido()!=null)     ps.setInt(6, p.getUnidadesEnPedido()); else ps.setNull(6, Types.INTEGER);
            if (p.getNivelNuevoPedido()!=null)     ps.setInt(7, p.getNivelNuevoPedido()); else ps.setNull(7, Types.INTEGER);
            if (p.getSuspendido()!=null)           ps.setBoolean(8, p.getSuspendido()); else ps.setNull(8, Types.BOOLEAN);
            if (p.getIdProveedor()!=null)          ps.setInt(9, p.getIdProveedor()); else ps.setNull(9, Types.INTEGER);
            ps.setInt(10, id);
            return ps.executeUpdate();
        }
    }

    public static int eliminarProducto(int id) throws SQLException {
        try (Connection c = ConexionBD.obtenerConexion();
             PreparedStatement ps = c.prepareStatement("DELETE FROM producto WHERE id_producto=?")) {
            ps.setInt(1, id);
            return ps.executeUpdate();
        }
    }

    private static Producto map(ResultSet rs) throws SQLException {
        Producto p = new Producto();
        p.setIdProducto(rs.getInt("id_producto"));
        p.setNombreProducto(rs.getString("nombre_producto"));
        int cat = rs.getInt("id_categoria");           p.setIdCategoria(rs.wasNull()? null : cat);
        p.setCantidadPorUnidad(rs.getString("cantidad_por_unidad"));
        BigDecimal precio = rs.getBigDecimal("precio_unidad"); p.setPrecioUnidad(precio);
        int ex  = rs.getInt("unidades_en_existencia"); p.setUnidadesEnExistencia(rs.wasNull()? null : ex);
        int ped = rs.getInt("unidades_en_pedido");     p.setUnidadesEnPedido(rs.wasNull()? null : ped);
        int niv = rs.getInt("nivel_nuevo_pedido");     p.setNivelNuevoPedido(rs.wasNull()? null : niv);
        boolean susp = rs.getBoolean("suspendido");    p.setSuspendido(rs.wasNull()? null : susp);
        int prov = rs.getInt("id_proveedor");          p.setIdProveedor(rs.wasNull()? null : prov);
        return p;
    }
}
