package resol.HadadY.controller;

import resol.HadadY.model.entidad.Empleado;
import resol.HadadY.model.negocio.EmpleadoNegocio;

import java.time.LocalDate;
import java.time.Period;

public class EmpleadoController {
    private final EmpleadoNegocio negocio = new EmpleadoNegocio();

    public void listarAntiguedadYBonos() {
        try {
            var lista = negocio.listarAntiguedadYBonos();
            System.out.println("[DEBUG] tamaño lista = " + (lista == null ? "null" : lista.size()));
            if (lista == null || lista.isEmpty()) {
                System.out.println("(sin resultados)");
                return;
            }
            lista.forEach(e -> {
                int antig = 0;
                if (e.getFechaContratacion() != null) {
                    antig = Period.between(e.getFechaContratacion(), LocalDate.now()).getYears();
                }
                int bono = calcBono(antig);
                System.out.printf("%-3d %-20s antig:%2d años  bono:%2d%%%n",
                        e.getIdEmpleado(), (e.getNombre()+" "+e.getApellido()), antig, bono);
            });
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void cumpleaniosMes() {
        try {
            var lista = negocio.cumpleaniosMesActual();
            if (lista == null || lista.isEmpty()) {
                System.out.println("(sin cumpleañeros este mes)");
                return;
            }
            lista.forEach(e ->
                    System.out.printf("%-3d %-20s  (%s)%n",
                            e.getIdEmpleado(), (e.getNombre()+" "+e.getApellido()),
                            e.getFechaNacimiento()));
        } catch (Exception e) { e.printStackTrace(); }
    }

    public void agregar(Empleado e) {
        try {
            Integer id = negocio.agregarValidando(e);
            System.out.println("Insert empleado OK, id=" + id);
        } catch (Exception ex) { ex.printStackTrace(); }
    }

    private int calcBono(int antig) {
        if (antig >= 10) return 15;
        if (antig >= 5)  return 10;
        return 5;
    }
}
