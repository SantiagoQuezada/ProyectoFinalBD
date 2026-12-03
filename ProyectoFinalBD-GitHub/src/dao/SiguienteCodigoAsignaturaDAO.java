package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Locale;

import conexion.Conexion;
import modelo.Asignatura;


public class SiguienteCodigoAsignaturaDAO {

    private static final int MAXIMO = 9999;

    private static final String CONSULTA_SIGUIENTE =
            "SELECT ISNULL(MAX(TRY_CONVERT(INT, "
            + "SUBSTRING(RTRIM(CodigoAsignatura), 3, 4))), 0) + 1 "
            + "FROM dbo.Asignatura "
            + "WHERE RTRIM(CodigoAsignatura) LIKE 'AS[0-9][0-9][0-9][0-9]'";

    private static final String CONSULTA_BLOQUEADA =
            "SELECT ISNULL(MAX(TRY_CONVERT(INT, "
            + "SUBSTRING(RTRIM(CodigoAsignatura), 3, 4))), 0) + 1 "
            + "FROM dbo.Asignatura WITH (TABLOCKX, HOLDLOCK) "
            + "WHERE RTRIM(CodigoAsignatura) LIKE 'AS[0-9][0-9][0-9][0-9]'";

    private static final String INSERTAR =
            "INSERT INTO dbo.Asignatura "
            + "(CodigoAsignatura, Nombre, Creditos, HorasTeoricas, HorasPracticas) "
            + "VALUES (?, ?, ?, ?, ?)";

    private String formatear(int numero) {
        if (numero < 1 || numero > MAXIMO) {
            return null;
        }
        return String.format(Locale.ROOT, "AS%04d", numero);
    }

    /**
     * Muestra el proximo codigo probable; NO reserva el numero.
     */
    public String obtenerSiguienteCodigo() {
        try (Connection con = Conexion.conectar()) {
            if (con == null) {
                return null;
            }

            try (PreparedStatement ps = con.prepareStatement(CONSULTA_SIGUIENTE);
                 ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return formatear(rs.getInt(1));
                }
            }

        } catch (SQLException e) {
            System.err.println("Error al consultar codigo de asignatura: "
                    + e.getMessage());
        }
        return null;
    }

    /**
     * Registra una asignatura con un codigo definitivo y devuelve ese
     * codigo. En caso de error devuelve null y revierte la transaccion.
     * El CodigoAsignatura del objeto recibido no se utiliza para insertar.
     */
    public String registrar(Asignatura asignatura) {
        if (asignatura == null) {
            return null;
        }

        try (Connection con = Conexion.conectar()) {
            if (con == null) {
                return null;
            }

            con.setTransactionIsolation(Connection.TRANSACTION_SERIALIZABLE);
            con.setAutoCommit(false);

            try {
                String codigo;

                // Bloqueo exclusivo hasta commit/rollback. Evita que otra
                // conexion inserte mientras se consulta el proximo codigo.
                try (PreparedStatement ps = con.prepareStatement(CONSULTA_BLOQUEADA);
                     ResultSet rs = ps.executeQuery()) {
                    if (!rs.next()) {
                        con.rollback();
                        return null;
                    }
                    codigo = formatear(rs.getInt(1));
                }

                if (codigo == null) {
                    con.rollback();
                    return null;
                }

                try (PreparedStatement ps = con.prepareStatement(INSERTAR)) {
                    ps.setString(1, codigo);
                    ps.setString(2, asignatura.getNombre().trim());
                    ps.setInt(3, asignatura.getCreditos());
                    ps.setInt(4, asignatura.getHorasTeoricas());
                    ps.setInt(5, asignatura.getHorasPracticas());

                    if (ps.executeUpdate() != 1) {
                        con.rollback();
                        return null;
                    }
                }

                con.commit();
                return codigo;

            } catch (SQLException e) {
                try {
                    con.rollback();
                } catch (SQLException ex) {
                    System.err.println("Error al revertir asignatura: "
                            + ex.getMessage());
                }
                System.err.println("Error al registrar asignatura: "
                        + e.getMessage());
                return null;
            }

        } catch (SQLException e) {
            System.err.println("Error de conexion o transaccion: "
                    + e.getMessage());
            return null;
        }
    }
}
