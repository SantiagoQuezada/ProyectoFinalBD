
package dao;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.util.ArrayList;

import conexion.Conexion;

public class HorarioEstudianteDAO {

    public static class ResultadoHorario {

        public String estudiante = "";
        public String nombres = "";
        public String apellidos = "";
        public String carrera = "";
        public String periodo = "";

        public String[] columnas = {
            "Hora", "Lunes", "Martes", "Miercoles",
            "Jueves", "Viernes", "Sabado"
        };

        public ArrayList<String[]> filas = new ArrayList<>();

    }

    public ResultadoHorario consultar(
            String idEstudiante, String codigoPeriodo) {

        ResultadoHorario resultado = new ResultadoHorario();

        String sql = "{call dbo.sp_HorarioEstudiante(?, ?)}";

        try (Connection con = Conexion.conectar()) {

            if (con == null) {
                System.out.println("No se pudo conectar a SQL Server");
                return resultado;
            }

            try (CallableStatement cs = con.prepareCall(sql)) {

                cs.setString(1, idEstudiante);
                cs.setString(2, codigoPeriodo);

                boolean hayResultado = cs.execute();
                int numeroResultado = 0;

                while (hayResultado || cs.getUpdateCount() != -1) {

                    if (hayResultado) {

                        try (ResultSet rs = cs.getResultSet()) {

                            numeroResultado++;

                            if (numeroResultado == 1) {

                                if (rs.next()) {

                                    resultado.estudiante =
                                            rs.getString("Estudiante");

                                    resultado.carrera =
                                            rs.getString("Carrera");

                                    resultado.periodo =
                                            rs.getString("Periodo");
                                }

                            } else if (numeroResultado == 2) {

                                ResultSetMetaData md =
                                        rs.getMetaData();

                                int cantidadColumnas =
                                        md.getColumnCount();

                                resultado.columnas =
                                        new String[cantidadColumnas];

                                for (int i = 1;
                                        i <= cantidadColumnas; i++) {

                                    resultado.columnas[i - 1] =
                                            md.getColumnLabel(i);
                                }

                                while (rs.next()) {

                                    String[] fila =
                                            new String[cantidadColumnas];

                                    for (int i = 1;
                                            i <= cantidadColumnas; i++) {

                                        String valor =
                                                rs.getString(i);

                                        fila[i - 1] =
                                                valor == null ? "" : valor;
                                    }

                                    resultado.filas.add(fila);
                                }
                            }
                        }
                    }

                    hayResultado = cs.getMoreResults();
                }
            }

            String datosNombre = "SELECT Nombre, Apellido FROM Estudiante WHERE IdEstudiante = ?";
            try (PreparedStatement ps = con.prepareStatement(datosNombre)) {
                ps.setString(1, idEstudiante);
                try (ResultSet rs = ps.executeQuery()) {
                    if (rs.next()) {
                        resultado.nombres = rs.getString("Nombre");
                        resultado.apellidos = rs.getString("Apellido");
                    }
                }
            }

        } catch (Exception e) {

            System.out.println(
                    "Error al consultar horario: "
                    + e.getMessage());
        }

        return resultado;
    }
}
