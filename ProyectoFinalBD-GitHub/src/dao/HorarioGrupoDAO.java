
package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

import conexion.Conexion;

public class HorarioGrupoDAO {

    public ArrayList<String> listarPeriodos() {

        ArrayList<String> periodos = new ArrayList<>();

        String sql = "SELECT CodigoPeriodo "
                + "FROM PeriodoAcademico "
                + "ORDER BY CodigoPeriodo";

        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                periodos.add(rs.getString("CodigoPeriodo").trim());
            }

        } catch (Exception e) {
            System.out.println("Error al listar periodos: "
                    + e.getMessage());
        }

        return periodos;
    }

    public ArrayList<String[]> listarGrupos(String periodo) {

        ArrayList<String[]> grupos = new ArrayList<>();

        String sql = "SELECT g.CodigoAsignatura, "
                + "g.NumeroGrupo, a.Nombre, g.Horario "
                + "FROM Grupo g "
                + "INNER JOIN Asignatura a "
                + "ON g.CodigoAsignatura = a.CodigoAsignatura "
                + "WHERE g.CodigoPeriodo = ? "
                + "ORDER BY g.CodigoAsignatura, g.NumeroGrupo";

        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, periodo);

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    grupos.add(new String[] {
                        rs.getString("CodigoAsignatura").trim(),
                        rs.getString("NumeroGrupo").trim(),
                        rs.getString("Nombre").trim(),
                        rs.getString("Horario")
                    });
                }
            }

        } catch (Exception e) {
            System.out.println("Error al listar grupos: "
                    + e.getMessage());
        }

        return grupos;
    }

    public ArrayList<String[]> listarHorarios(
            String periodo, String asignatura, String grupo) {

        ArrayList<String[]> horarios = new ArrayList<>();

        String sql = "SELECT h.Dia, d.Descripcion, "
                + "h.HoraInicio, h.HoraFin "
                + "FROM HorarioGrupo h "
                + "INNER JOIN DiaSemana d ON h.Dia = d.Dia "
                + "WHERE h.CodigoPeriodo = ? "
                + "AND h.CodigoAsignatura = ? "
                + "AND h.NumeroGrupo = ? "
                + "ORDER BY h.Dia, h.HoraInicio";

        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, periodo);
            ps.setString(2, asignatura);
            ps.setString(3, grupo);

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    horarios.add(new String[] {
                        String.valueOf(rs.getInt("Dia")),
                        rs.getString("Descripcion").trim(),
                        rs.getTime("HoraInicio")
                            .toLocalTime().toString(),
                        rs.getTime("HoraFin")
                            .toLocalTime().toString()
                    });
                }
            }

        } catch (Exception e) {
            System.out.println("Error al listar horarios: "
                    + e.getMessage());
        }

        return horarios;
    }

    public boolean insertar(String periodo, String asignatura,
            String grupo, int dia, String inicio, String fin) {

        String sql = "INSERT INTO HorarioGrupo "
                + "(CodigoPeriodo, CodigoAsignatura, NumeroGrupo, "
                + "Dia, HoraInicio, HoraFin) "
                + "VALUES (?, ?, ?, ?, "
                + "CONVERT(time, ?, 108), "
                + "CONVERT(time, ?, 108))";

        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, periodo);
            ps.setString(2, asignatura);
            ps.setString(3, grupo);
            ps.setInt(4, dia);
            ps.setString(5, inicio);
            ps.setString(6, fin);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            System.out.println("Error al insertar horario: "
                    + e.getMessage());
            return false;
        }
    }

    public boolean eliminar(String periodo, String asignatura,
            String grupo, int dia, String inicio) {

        String sql = "DELETE FROM HorarioGrupo "
                + "WHERE CodigoPeriodo = ? "
                + "AND CodigoAsignatura = ? "
                + "AND NumeroGrupo = ? "
                + "AND Dia = ? "
                + "AND HoraInicio = CONVERT(time, ?, 108)";

        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, periodo);
            ps.setString(2, asignatura);
            ps.setString(3, grupo);
            ps.setInt(4, dia);
            ps.setString(5, inicio);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            System.out.println("Error al eliminar horario: "
                    + e.getMessage());
            return false;
        }
    }
}
