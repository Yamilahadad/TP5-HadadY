package resol.HadadY.controller;

import resol.HadadY.model.entidad.Producto;
import resol.HadadY.model.negocio.ProductoNegocio;

import java.sql.SQLException;

public class ProductoController {
    private final ProductoNegocio negocio = new ProductoNegocio();

    public void listarDisponibles() {
        try {
            negocio.listarDisponibles().forEach(System.out::println);
        } catch (SQLException e) { e.printStackTrace(); }
    }

    public void listarReposicion() {
        try {
            negocio.listarReposicion().forEach(System.out::println);
        } catch (SQLException e) { e.printStackTrace(); }
    }

    public void agregar(Producto p) {
        try {
            Integer id = negocio.agregarValidando(p);
            System.out.println("Producto insertado. id=" + id);
        } catch (SQLException e) { e.printStackTrace(); }
    }
}
