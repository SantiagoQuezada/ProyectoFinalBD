package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import conexion.Conexion;


public class InscripcionDAO {

    private static final String RETIRO_CORRECTO =
            "Grupo retirado correctamente.";

    public ArrayList<String[]> listarEstudiantes() {
        ArrayList<String[]> resultado = new ArrayList<>();

        String sql =
                "SELECT RTRIM(IdEstudiante) AS Id, " +
                "RTRIM(Nombre) + ' ' + RTRIM(Apellido) AS Estudiante " +
                "FROM Estudiante WHERE Activo = 1 ORDER BY IdEstudiante";

        try (Connection con = abrirConexion();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                resultado.add(new String[] {
                        rs.getString("Id"),
                        rs.getString("Estudiante")
                });
            }

        } catch (SQLException e) {
            throw new IllegalStateException(
                    "No se pudieron consultar los estudiantes: " + e.getMessage(), e);
        }
        return resultado;
    }

    public ArrayList<String> listarPeriodos() {
        ArrayList<String> resultado = new ArrayList<>();

        String sql =
                "SELECT RTRIM(CodigoPeriodo) AS Periodo " +
                "FROM PeriodoAcademico ORDER BY CodigoPeriodo DESC";

        try (Connection con = abrirConexion();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                resultado.add(rs.getString("Periodo"));
            }

        } catch (SQLException e) {
            throw new IllegalStateException(
                    "No se pudieron consultar los periodos: " + e.getMessage(), e);
        }
        return resultado;
    }
    public ArrayList<String[]> listarDisponibles(
            String idEstudiante, String codigoPeriodo) {
        return new GruposDisponiblesDAO().listarDisponibles(
                idEstudiante, codigoPeriodo);
    }

    public ArrayList<String[]> listarInscritos(
            String idEstudiante, String codigoPeriodo) {

        ArrayList<String[]> resultado = new ArrayList<>();
        if (vacio(idEstudiante) || vacio(codigoPeriodo)) {
            return resultado;
        }

        String sql =
                "SELECT RTRIM(gi.CodigoAsignatura) AS Codigo, " +
                "       RTRIM(gi.NumeroGrupo) AS Numero, " +
                "       a.Nombre AS Asignatura, " +
                "       a.Creditos AS Creditos, " +
                "       COALESCE(NULLIF(RTRIM(g.Horario), ''), 'Sin horario') AS Horario " +
                "FROM GrupoInscrito gi " +
                "INNER JOIN Grupo g " +
                "    ON g.CodigoPeriodo = gi.CodigoPeriodo " +
                "   AND g.CodigoAsignatura = gi.CodigoAsignatura " +
                "   AND g.NumeroGrupo = gi.NumeroGrupo " +
                "INNER JOIN Asignatura a ON a.CodigoAsignatura = gi.CodigoAsignatura " +
                "WHERE gi.CodigoPeriodo = ? AND gi.IdEstudiante = ? " +
                "ORDER BY a.Nombre, gi.CodigoAsignatura, gi.NumeroGrupo";

        try (Connection con = abrirConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, codigoPeriodo.trim());
            ps.setString(2, idEstudiante.trim());

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    resultado.add(new String[] {
                            rs.getString("Codigo"),
                            rs.getString("Numero"),
                            rs.getString("Asignatura"),
                            String.valueOf(rs.getInt("Creditos")),
                            rs.getString("Horario")
                    });
                }
            }

        } catch (SQLException e) {
            throw new IllegalStateException(
                    "No se pudieron consultar los grupos inscritos: " + e.getMessage(), e);
        }
        return resultado;
    }

    public ArrayList<String[]> listarHorario(
            String codigoPeriodo, String codigoAsignatura, String numeroGrupo) {

        ArrayList<String[]> resultado = new ArrayList<>();
        if (vacio(codigoPeriodo) || vacio(codigoAsignatura) || vacio(numeroGrupo)) {
            return resultado;
        }

        String sql =
                "SELECT d.Descripcion AS Dia, " +
                "       CONVERT(VARCHAR(5), h.HoraInicio, 108) AS Inicio, " +
                "       CONVERT(VARCHAR(5), h.HoraFin, 108) AS Fin " +
                "FROM HorarioGrupo h " +
                "INNER JOIN DiaSemana d ON d.Dia = h.Dia " +
                "WHERE h.CodigoPeriodo = ? " +
                "  AND h.CodigoAsignatura = ? " +
                "  AND h.NumeroGrupo = ? " +
                "ORDER BY h.Dia, h.HoraInicio";

        try (Connection con = abrirConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, codigoPeriodo.trim());
            ps.setString(2, codigoAsignatura.trim());
            ps.setString(3, numeroGrupo.trim());

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    resultado.add(new String[] {
                            rs.getString("Dia"),
                            rs.getString("Inicio"),
                            rs.getString("Fin")
                    });
                }
            }

        } catch (SQLException e) {
            throw new IllegalStateException(
                    "No se pudo consultar el horario: " + e.getMessage(), e);
        }
        return resultado;
    }

    public String inscribir(String idEstudiante, String codigoPeriodo,
                           String codigoAsignatura, String numeroGrupo) {

        if (vacio(idEstudiante) || vacio(codigoPeriodo)
                || vacio(codigoAsignatura) || vacio(numeroGrupo)) {
            return "Seleccione el estudiante, el periodo y un grupo valido.";
        }

        idEstudiante = idEstudiante.trim();
        codigoPeriodo = codigoPeriodo.trim();
        codigoAsignatura = codigoAsignatura.trim();
        numeroGrupo = numeroGrupo.trim();

        Connection con = null;
        try {
            con = abrirConexion();
            con.setTransactionIsolation(Connection.TRANSACTION_SERIALIZABLE);
            con.setAutoCommit(false);

            if (!existe(con,
                    "SELECT COUNT(*) FROM Estudiante WITH (UPDLOCK, HOLDLOCK) " +
                    "WHERE IdEstudiante = ? AND Activo = 1",
                    idEstudiante)) {
                con.rollback();
                return "El estudiante no existe o se encuentra inactivo.";
            }

            if (!existe(con,
                    "SELECT COUNT(*) FROM PeriodoAcademico WHERE CodigoPeriodo = ?",
                    codigoPeriodo)) {
                con.rollback();
                return "El periodo academico seleccionado no existe.";
            }

            int cupo = -1;
            String consultaGrupo =
                    "SELECT Cupo FROM Grupo WITH (XLOCK, HOLDLOCK) " +
                    "WHERE CodigoPeriodo = ? AND CodigoAsignatura = ? " +
                    "AND NumeroGrupo = ?";

            try (PreparedStatement ps = con.prepareStatement(consultaGrupo)) {
                ps.setString(1, codigoPeriodo);
                ps.setString(2, codigoAsignatura);
                ps.setString(3, numeroGrupo);
                try (ResultSet rs = ps.executeQuery()) {
                    if (rs.next()) {
                        cupo = rs.getInt("Cupo");
                    }
                }
            }

            if (cupo < 0) {
                con.rollback();
                return "El grupo ya no existe en el periodo seleccionado.";
            }

            String consultaDuplicado =
                    "SELECT COUNT(*) FROM GrupoInscrito WITH (UPDLOCK, HOLDLOCK) " +
                    "WHERE CodigoPeriodo = ? AND IdEstudiante = ? " +
                    "AND CodigoAsignatura = ?";

            if (existe(con, consultaDuplicado,
                    codigoPeriodo, idEstudiante, codigoAsignatura)) {
                con.rollback();
                return "El estudiante ya tiene inscrita esta asignatura " +
                        "en el periodo, posiblemente en otro grupo.";
            }

            String consultaOcupacion =
                    "SELECT COUNT(*) FROM GrupoInscrito WITH (HOLDLOCK) " +
                    "WHERE CodigoPeriodo = ? AND CodigoAsignatura = ? " +
                    "AND NumeroGrupo = ?";

            int ocupados = contar(con, consultaOcupacion,
                    codigoPeriodo, codigoAsignatura, numeroGrupo);

            if (ocupados >= cupo) {
                con.rollback();
                return "El grupo ya no tiene cupos disponibles.";
            }

            String consultaCabecera =
                    "SELECT COUNT(*) FROM Inscripcion WITH (UPDLOCK, HOLDLOCK) " +
                    "WHERE CodigoPeriodo = ? AND IdEstudiante = ?";

            if (!existe(con, consultaCabecera, codigoPeriodo, idEstudiante)) {
                String crearCabecera =
                        "INSERT INTO Inscripcion " +
                        "(CodigoPeriodo, IdEstudiante, FechaInscripcion) " +
                        "VALUES (?, ?, CONVERT(DATE, GETDATE()))";

                try (PreparedStatement ps = con.prepareStatement(crearCabecera)) {
                    ps.setString(1, codigoPeriodo);
                    ps.setString(2, idEstudiante);
                    ps.executeUpdate();
                }
            }

            String insertarGrupo =
                    "INSERT INTO GrupoInscrito " +
                    "(CodigoPeriodo, IdEstudiante, CodigoAsignatura, NumeroGrupo) " +
                    "VALUES (?, ?, ?, ?)";

            try (PreparedStatement ps = con.prepareStatement(insertarGrupo)) {
                ps.setString(1, codigoPeriodo);
                ps.setString(2, idEstudiante);
                ps.setString(3, codigoAsignatura);
                ps.setString(4, numeroGrupo);
                if (ps.executeUpdate() != 1) {
                    con.rollback();
                    return "No se pudo guardar la inscripcion del grupo.";
                }
            }

            con.commit();
            return "Grupo inscrito correctamente.";

        } catch (SQLException e) {
            deshacer(con);
            System.err.println("Error al inscribir: " + e.getMessage());
            return "No se pudo inscribir el grupo. " +
                    "Compruebe los datos o intente nuevamente.";
        } finally {
            cerrar(con);
        }
    }

    public String retirarConMensaje(String idEstudiante, String codigoPeriodo,
                                   String codigoAsignatura, String numeroGrupo) {

        if (vacio(idEstudiante) || vacio(codigoPeriodo)
                || vacio(codigoAsignatura) || vacio(numeroGrupo)) {
            return "Seleccione un estudiante, un periodo y un grupo inscrito.";
        }

        String sql =
                "DELETE FROM GrupoInscrito " +
                "WHERE CodigoPeriodo = ? AND IdEstudiante = ? " +
                "AND CodigoAsignatura = ? AND NumeroGrupo = ?";

        try (Connection con = abrirConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, codigoPeriodo.trim());
            ps.setString(2, idEstudiante.trim());
            ps.setString(3, codigoAsignatura.trim());
            ps.setString(4, numeroGrupo.trim());

            int eliminados = ps.executeUpdate();
            if (eliminados == 1) {
                return RETIRO_CORRECTO;
            }
            return "Ese grupo ya no esta inscrito para el estudiante seleccionado.";

        } catch (SQLException e) {
            System.err.println("Error al retirar: " + e.getMessage());
            return "No se pudo retirar el grupo. Revise la conexion o sus restricciones.";
        }
    }
    public boolean retirar(String idEstudiante, String codigoPeriodo,
                           String codigoAsignatura, String numeroGrupo) {
        return RETIRO_CORRECTO.equals(retirarConMensaje(
                idEstudiante, codigoPeriodo, codigoAsignatura, numeroGrupo));
    }

    private Connection abrirConexion() throws SQLException {
        Connection con = Conexion.conectar();
        if (con == null) {
            throw new SQLException("No se pudo conectar con SQL Server.");
        }
        return con;
    }

    private boolean existe(Connection con, String sql, String... valores)
            throws SQLException {
        return contar(con, sql, valores) > 0;
    }

    private int contar(Connection con, String sql, String... valores)
            throws SQLException {
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            for (int i = 0; i < valores.length; i++) {
                ps.setString(i + 1, valores[i]);
            }
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? rs.getInt(1) : 0;
            }
        }
    }

    private boolean vacio(String valor) {
        return valor == null || valor.isBlank();
    }

    private void deshacer(Connection con) {
        if (con != null) {
            try {
                con.rollback();
            } catch (SQLException e) {
                System.err.println("No fue posible revertir: " + e.getMessage());
            }
        }
    }

    private void cerrar(Connection con) {
        if (con != null) {
            try {
                con.close();
            } catch (SQLException e) {
                System.err.println("No fue posible cerrar la conexion: " + e.getMessage());
            }
        }
    }
}
