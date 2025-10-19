package resol.HadadY.model.dao;

import resol.HadadY.model.entidad.Empleado;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EmpleadoDAO {
    public static List<Empleado> obtenerEmpleados() throws SQLException {
        String sql = """
      SELECT e.id_empleado, e.nombre, e.apellido,
             e.fecha_nacimiento, e.fecha_contratacion,
             e.id_localidad, e.jefe AS id_jefe,
             l.nombre AS nombre_localidad,
             (j.nombre || ' ' || j.apellido) AS nombre_jefe
      FROM empleado e
      LEFT JOIN localidad l ON l.id_localidad = e.id_localidad
      LEFT JOIN empleado  j ON j.id_empleado  = e.jefe
      ORDER BY e.id_empleado
    """;
        List<Empleado> out = new ArrayList<>();
        try (Connection c = ConexionBD.obtenerConexion();
             PreparedStatement ps = c.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Empleado e = map(rs);
                e.setNombreLocalidad(rs.getString("nombre_localidad"));
                e.setNombreJefe(rs.getString("nombre_jefe"));
                out.add(e);
            }
        }
        return out;
    }

    // En EmpleadoDAO (temporal para diagnosticar)
    public void debugPing() throws SQLException {
        try (Connection c = ConexionBD.obtenerConexion();
             PreparedStatement ps = c.prepareStatement("SELECT COUNT(*) FROM public.empleado");
             ResultSet rs = ps.executeQuery()) {
            if (rs.next()) System.out.println("Filas en empleado = " + rs.getInt(1));
        }
    }


    public static Empleado obtenerEmpleado(int id) throws SQLException {
        String sql = """
      SELECT e.id_empleado, e.nombre, e.apellido,
             e.fecha_nacimiento, e.fecha_contratacion,
             e.id_localidad, e.jefe AS id_jefe,
             l.nombre AS nombre_localidad,
             (j.nombre || ' ' || j.apellido) AS nombre_jefe
      FROM empleado e
      LEFT JOIN localidad l ON l.id_localidad = e.id_localidad
      LEFT JOIN empleado  j ON j.id_empleado  = e.jefe
      WHERE e.id_empleado = ?
    """;
        try (Connection c = ConexionBD.obtenerConexion();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Empleado e = map(rs);
                    e.setNombreLocalidad(rs.getString("nombre_localidad"));
                    e.setNombreJefe(rs.getString("nombre_jefe"));
                    return e;
                }
            }
        }
        return null;
    }

    public static int obtenerUltimoId() throws SQLException {
        try (Connection c = ConexionBD.obtenerConexion();
             PreparedStatement ps = c.prepareStatement("SELECT MAX(id_empleado) FROM empleado");
             ResultSet rs = ps.executeQuery()) {
            return rs.next() ? rs.getInt(1) : 0;
        }
    }

    public static Integer agregarEmpleado(Empleado e) throws SQLException {
        String sql = """
      INSERT INTO empleado
        (id_empleado, apellido, nombre, fecha_nacimiento,
         fecha_contratacion, id_localidad, jefe)
      VALUES (?, ?, ?, ?, ?, ?, ?)
    """;
        Integer id = (e.getIdEmpleado()!=null) ? e.getIdEmpleado() : (obtenerUltimoId()+1);
        try (Connection c = ConexionBD.obtenerConexion();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.setString(2, e.getApellido());
            ps.setString(3, e.getNombre());
            ps.setObject(4, e.getFechaNacimiento()!=null ? Date.valueOf(e.getFechaNacimiento()) : null, Types.DATE);
            ps.setObject(5, e.getFechaContratacion()!=null ? Date.valueOf(e.getFechaContratacion()) : null, Types.DATE);
            if (e.getIdLocalidad()!=null) ps.setInt(6, e.getIdLocalidad()); else ps.setNull(6, Types.INTEGER);
            if (e.getIdJefe()!=null)      ps.setInt(7, e.getIdJefe());      else ps.setNull(7, Types.INTEGER);
            ps.executeUpdate();
        }
        return id;
    }

    public static int actualizarEmpleado(int id, Empleado e) throws SQLException {
        String sql = """
      UPDATE empleado SET
        apellido=?, nombre=?, fecha_nacimiento=?, fecha_contratacion=?,
        id_localidad=?, jefe=?
      WHERE id_empleado=?
    """;
        try (Connection c = ConexionBD.obtenerConexion();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, e.getApellido());
            ps.setString(2, e.getNombre());
            ps.setObject(3, e.getFechaNacimiento()!=null ? Date.valueOf(e.getFechaNacimiento()) : null, Types.DATE);
            ps.setObject(4, e.getFechaContratacion()!=null ? Date.valueOf(e.getFechaContratacion()) : null, Types.DATE);
            if (e.getIdLocalidad()!=null) ps.setInt(5, e.getIdLocalidad()); else ps.setNull(5, Types.INTEGER);
            if (e.getIdJefe()!=null)      ps.setInt(6, e.getIdJefe());      else ps.setNull(6, Types.INTEGER);
            ps.setInt(7, id);
            return ps.executeUpdate();
        }
    }

    public static int eliminarEmpleado(int id) throws SQLException {
        try (Connection c = ConexionBD.obtenerConexion();
             PreparedStatement ps = c.prepareStatement("DELETE FROM empleado WHERE id_empleado=?")) {
            ps.setInt(1, id);
            return ps.executeUpdate();
        }
    }

    private static Empleado map(ResultSet rs) throws SQLException {
        Empleado e = new Empleado();
        e.setIdEmpleado(rs.getInt("id_empleado"));
        e.setNombre(rs.getString("nombre"));
        e.setApellido(rs.getString("apellido"));
        Date fn = rs.getDate("fecha_nacimiento");   if (fn!=null) e.setFechaNacimiento(fn.toLocalDate());
        Date fc = rs.getDate("fecha_contratacion"); if (fc!=null) e.setFechaContratacion(fc.toLocalDate());
        int idLoc = rs.getInt("id_localidad");      e.setIdLocalidad(rs.wasNull()? null : idLoc);
        int idJ   = rs.getInt("id_jefe");           e.setIdJefe(rs.wasNull()? null : idJ);
        return e;
    }
}
