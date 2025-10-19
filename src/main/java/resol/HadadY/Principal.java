package resol.HadadY;

import resol.HadadY.controller.EmpleadoController;
import resol.HadadY.controller.ProductoController;
import resol.HadadY.model.entidad.Empleado;
import resol.HadadY.model.entidad.Producto;
import resol.HadadY.view.MenuView;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Scanner;

public class Principal {
    public static void main(String[] args) {
        var view  = new MenuView();
        var empC  = new EmpleadoController();
        var prodC = new ProductoController();
        var in    = new Scanner(System.in);


        try { new resol.HadadY.model.dao.EmpleadoDAO().debugPing(); }
        catch (Exception e) { e.printStackTrace(); }

        while (true) {
            int op = view.menuPrincipal(in);
            if (op == 0) { System.out.println("Chau!"); break; }

            switch (op) {
                case 1 -> { // Empleados
                    int opE = view.menuEmpleados(in);
                    switch (opE) {
                        case 1 -> empC.listarAntiguedadYBonos();
                        case 2 -> {
                            Empleado e = new Empleado();
                            System.out.print("Nombre: ");   e.setNombre(in.nextLine().trim());
                            System.out.print("Apellido: "); e.setApellido(in.nextLine().trim());
                            e.setFechaNacimiento(LocalDate.of(1999,1,1));
                            e.setFechaContratacion(LocalDate.of(2021,1,1));
                            e.setIdLocalidad(1);
                            empC.agregar(e);
                        }
                        case 3 -> empC.cumpleaniosMes();
                        case 0 -> {}
                        default -> System.out.println("Opción inválida");
                    }
                    view.pause(in);
                }

                case 2 -> { // Productos
                    int opP = view.menuProductos(in);
                    switch (opP) {
                        case 1 -> prodC.listarDisponibles();
                        case 2 -> prodC.listarReposicion();
                        case 3 -> {
                            Producto p = new Producto();
                            p.setNombreProducto("Snack nuevo");
                            p.setPrecioUnidad(new BigDecimal("9.99"));
                            p.setUnidadesEnExistencia(5);
                            p.setNivelNuevoPedido(10);
                            p.setSuspendido(false);
                            prodC.agregar(p);
                        }
                        case 0 -> {}
                        default -> System.out.println("Opción inválida");
                    }
                    view.pause(in);
                }
            }
        }
    }
}
