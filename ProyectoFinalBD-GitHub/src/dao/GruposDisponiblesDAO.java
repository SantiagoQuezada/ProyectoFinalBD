package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import conexion.Conexion;

/**
 * Consulta los grupos que un estudiante puede inscribir en un periodo.
 * Esta clase no modifica las inscripciones existentes.
 */
public class GruposDisponiblesDAO {

    public ArrayList<String[]> listarDisponibles(
            String idEstudiante, String codigoPeriodo) {

        ArrayList<String[]> resultado = new ArrayList<>();

        if (idEstudiante == null || idEstudiante.isBlank()
                || codigoPeriodo == null || codigoPeriodo.isBlank()) {
            return resultado;
        }

        // Grupo no tiene columna Estado en el esquema de esta practica.
        // Los grupos abiertos son los registrados para el periodo elegido;
        // mostramos solamente los que aun tienen cupo.
        String sql =
                "WITH Ocupacion AS ( " +
                "    SELECT CodigoPeriodo, CodigoAsignatura, NumeroGrupo, " +
                "           COUNT(*) AS Inscritos " +
                "    FROM GrupoInscrito " +
                "    GROUP BY CodigoPeriodo, CodigoAsignatura, NumeroGrupo " +
                ") " +
                "SELECT RTRIM(g.CodigoAsignatura) AS Codigo, " +
                "       RTRIM(g.NumeroGrupo) AS Numero, " +
                "       a.Nombre AS Asignatura, " +
                "       a.Creditos AS Creditos, " +
                "       COALESCE(NULLIF(RTRIM(g.Horario), ''), 'Sin horario') AS Horario, " +
                "       g.Cupo AS Cupo, " +
                "       ISNULL(o.Inscritos, 0) AS Inscritos, " +
                "       g.Cupo - ISNULL(o.Inscritos, 0) AS Disponibles " +
                "FROM Grupo g " +
                "INNER JOIN Asignatura a " +
                "    ON a.CodigoAsignatura = g.CodigoAsignatura " +
                "LEFT JOIN Ocupacion o " +
                "    ON o.CodigoPeriodo = g.CodigoPeriodo " +
                "   AND o.CodigoAsignatura = g.CodigoAsignatura " +
                "   AND o.NumeroGrupo = g.NumeroGrupo " +
                "WHERE g.CodigoPeriodo = ? " +
                "  AND g.Cupo > ISNULL(o.Inscritos, 0) " +
                "  AND NOT EXISTS ( " +
                "      SELECT 1 FROM GrupoInscrito gi " +
                "      WHERE gi.CodigoPeriodo = g.CodigoPeriodo " +
                "        AND gi.IdEstudiante = ? " +
                "        AND gi.CodigoAsignatura = g.CodigoAsignatura " +
                "  ) " +
                "ORDER BY a.Nombre, g.CodigoAsignatura, g.NumeroGrupo";

        try (Connection con = Conexion.conectar()) {
            if (con == null) {
                throw new IllegalStateException(
                        "No se pudo establecer la conexion con SQL Server.");
            }

            try (PreparedStatement ps = con.prepareStatement(sql)) {
                ps.setString(1, codigoPeriodo.trim());
                ps.setString(2, idEstudiante.trim());

                try (ResultSet rs = ps.executeQuery()) {
                    while (rs.next()) {
                        resultado.add(new String[] {
                                rs.getString("Codigo"),
                                rs.getString("Numero"),
                                rs.getString("Asignatura"),
                                String.valueOf(rs.getInt("Creditos")),
                                rs.getString("Horario"),
                                String.valueOf(rs.getInt("Cupo")),
                                String.valueOf(rs.getInt("Inscritos")),
                                String.valueOf(rs.getInt("Disponibles"))
                        });
                    }
                }
            }
        } catch (SQLException e) {
            throw new IllegalStateException(
                    "No fue posible consultar los grupos disponibles: "
                            + e.getMessage(), e);
        }

        return resultado;
    }
}
