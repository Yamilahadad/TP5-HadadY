package resol.HadadY.view;

import java.util.Scanner;

public class MenuView {

    public int menuPrincipal(Scanner in) {
        System.out.println("\n=== TP5 — Menú Principal ===");
        System.out.println("1) Empleados");
        System.out.println("2) Productos");
        System.out.println("0) Salir");
        return readInt(in, "> ");
    }

    public int menuEmpleados(Scanner in) {
        System.out.println("\n--- Empleados ---");
        System.out.println("1) Listar: id, nombre, antigüedad, bono%");
        System.out.println("2) Agregar (valida edad y fecha contratación)");
        System.out.println("3) Cumpleañeros del mes");
        System.out.println("0) Volver");
        return readInt(in, "> ");
    }

    public int menuProductos(Scanner in) {
        System.out.println("\n--- Productos ---");
        System.out.println("1) Listar disponibles (no suspendidos)");
        System.out.println("2) Listar que necesitan reposición");
        System.out.println("3) Agregar (valida precio>0 y stock>=0)");
        System.out.println("0) Volver");
        return readInt(in, "> ");
    }

    public void pause(Scanner in) {
        System.out.print("\n(Enter para continuar) ");
        in.nextLine();
    }

    private int readInt(Scanner in, String prompt) {
        while (true) {
            System.out.print(prompt);
            if (in.hasNextInt()) {
                int v = in.nextInt();
                in.nextLine();
                return v;
            }
            in.nextLine();
            System.out.println("Ingrese un número válido…");
        }
    }
}
