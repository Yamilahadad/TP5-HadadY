package resol.HadadY.model.negocio;

import resol.HadadY.model.dao.EmpleadoDAO;
import resol.HadadY.model.entidad.Empleado;

import java.sql.SQLException;
import java.time.LocalDate;
import java.time.Period;
import java.util.List;

public class EmpleadoNegocio {

    public Integer agregarValidando(Empleado e) throws SQLException {
        // edad mínima: 16
        if (e.getFechaNacimiento() != null) {
            int edad = Period.between(e.getFechaNacimiento(), LocalDate.now()).getYears();
            if (edad < 16) throw new SQLException("Edad mínima 16 años");
        }

        if (e.getFechaContratacion() != null &&
                e.getFechaContratacion().isAfter(LocalDate.now())) {
            throw new SQLException("Fecha de contratación inválida");
        }
        return EmpleadoDAO.agregarEmpleado(e);
    }

    public List<Empleado> listarAntiguedadYBonos() throws SQLException {
        return EmpleadoDAO.obtenerEmpleados();
    }

    public List<Empleado> cumpleaniosMesActual() throws SQLException {
        int mes = LocalDate.now().getMonthValue();
        return EmpleadoDAO.obtenerEmpleados().stream()
                .filter(e -> e.getFechaNacimiento()!=null &&
                        e.getFechaNacimiento().getMonthValue()==mes)
                .toList();
    }
}
