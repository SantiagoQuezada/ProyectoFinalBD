
package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

import conexion.Conexion;

public class InformeInscripcionDAO {

    public String[] obtenerDatos(
            String idEstudiante, String periodo) {

        String[] datos = null;

        String sql = "SELECT p.CodigoPeriodo, "
                + "p.Descripcion AS Periodo, "
                + "e.IdEstudiante, e.Nombre, e.Apellido, "
                + "c.Nombre AS Carrera "
                + "FROM Inscripcion i "
                + "INNER JOIN Estudiante e "
                + "ON i.IdEstudiante = e.IdEstudiante "
                + "INNER JOIN Carrera c "
                + "ON e.IdCarrera = c.IdCarrera "
                + "INNER JOIN PeriodoAcademico p "
                + "ON i.CodigoPeriodo = p.CodigoPeriodo "
                + "WHERE i.IdEstudiante = ? "
                + "AND i.CodigoPeriodo = ?";

        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, idEstudiante);
            ps.setString(2, periodo);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    datos = new String[] {
                        rs.getString("CodigoPeriodo").trim(),
                        rs.getString("Periodo").trim(),
                        rs.getString("IdEstudiante").trim(),
                        rs.getString("Nombre").trim() + " "
                            + rs.getString("Apellido").trim(),
                        rs.getString("Carrera").trim()
                    };
                }
            }

        } catch (Exception e) {

            System.out.println(
                    "Error al consultar datos del informe: "
                    + e.getMessage());
        }

        return datos;
    }

    public ArrayList<String[]> obtenerGrupos(
            String idEstudiante, String periodo) {

        ArrayList<String[]> grupos = new ArrayList<>();

        String sql = "SELECT gi.CodigoAsignatura, "
                + "gi.NumeroGrupo, a.Nombre, "
                + "a.Creditos, g.Horario "
                + "FROM GrupoInscrito gi "
                + "INNER JOIN Asignatura a "
                + "ON gi.CodigoAsignatura = a.CodigoAsignatura "
                + "INNER JOIN Grupo g "
                + "ON gi.CodigoPeriodo = g.CodigoPeriodo "
                + "AND gi.CodigoAsignatura = g.CodigoAsignatura "
                + "AND gi.NumeroGrupo = g.NumeroGrupo "
                + "WHERE gi.IdEstudiante = ? "
                + "AND gi.CodigoPeriodo = ? "
                + "ORDER BY gi.CodigoAsignatura";

        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, idEstudiante);
            ps.setString(2, periodo);

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    String horario = rs.getString("Horario");

                    grupos.add(new String[] {
                        rs.getString("CodigoAsignatura").trim(),
                        rs.getString("NumeroGrupo").trim(),
                        rs.getString("Nombre").trim(),
                        String.valueOf(rs.getInt("Creditos")),
                        horario == null ? "" : horario.trim()
                    });
                }
            }

        } catch (Exception e) {

            System.out.println(
                    "Error al consultar grupos del informe: "
                    + e.getMessage());
        }

        return grupos;
    }
}
