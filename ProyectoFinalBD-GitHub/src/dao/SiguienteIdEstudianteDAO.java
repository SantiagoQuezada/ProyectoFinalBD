package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Locale;

import conexion.Conexion;
import modelo.Estudiante;

/**
 * Genera matriculas de ocho digitos para los estudiantes.
 * El ID mostrado en la ventana es solo una vista previa.
 * El ID definitivo se calcula y registra dentro de una transaccion.
 */
public class SiguienteIdEstudianteDAO {

    private static final long LIMITE = 99999999L;

    private static final String CONSULTA_SIGUIENTE =
            "SELECT ISNULL(MAX(TRY_CONVERT(BIGINT, IdEstudiante)), 0) + 1 "
            + "FROM dbo.Estudiante";

    private static final String CONSULTA_CON_BLOQUEO =
            "SELECT ISNULL(MAX(TRY_CONVERT(BIGINT, IdEstudiante)), 0) + 1 "
            + "FROM dbo.Estudiante WITH (TABLOCKX, HOLDLOCK)";

    private static final String INSERTAR =
            "INSERT INTO dbo.Estudiante "
            + "(IdEstudiante, Nombre, Apellido, IdCarrera, "
            + "IdCategoriaPago, IdNacionalidad, Direccion) "
            + "VALUES (?, ?, ?, ?, ?, ?, ?)";

    private String formatear(long numero) {
        if (numero < 1 || numero > LIMITE) {
            return null;
        }
        return String.format(Locale.ROOT, "%08d", numero);
    }

    /**
     * Solo muestra el codigo probable. No reserva el numero.
     * Devuelve null si falla la conexion o el rango se agoto.
     */
    public String obtenerSiguienteId() {
        try (Connection con = Conexion.conectar()) {
            if (con == null) {
                return null;
            }

            try (PreparedStatement ps = con.prepareStatement(CONSULTA_SIGUIENTE);
                 ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return formatear(rs.getLong(1));
                }
            }
        } catch (SQLException e) {
            System.err.println("No se pudo consultar la siguiente matricula: "
                    + e.getMessage());
        }
        return null;
    }

    /**
     * Inserta un estudiante con un ID definitivo. No utiliza el
     * ID del objeto recibido: lo obtiene de SQL Server.
     * Devuelve el ID guardado o null cuando la operacion falla.
     */
    public String registrar(Estudiante estudiante) {
        if (estudiante == null) {
            return null;
        }

        try (Connection con = Conexion.conectar()) {
            if (con == null) {
                return null;
            }

            con.setTransactionIsolation(Connection.TRANSACTION_SERIALIZABLE);
            con.setAutoCommit(false);

            try {
                String nuevoId;

                // El bloqueo sigue vigente hasta commit o rollback.
                try (PreparedStatement ps = con.prepareStatement(CONSULTA_CON_BLOQUEO);
                     ResultSet rs = ps.executeQuery()) {
                    if (!rs.next()) {
                        con.rollback();
                        return null;
                    }
                    nuevoId = formatear(rs.getLong(1));
                }

                if (nuevoId == null) {
                    con.rollback();
                    return null;
                }

                try (PreparedStatement ps = con.prepareStatement(INSERTAR)) {
                    ps.setString(1, nuevoId);
                    ps.setString(2, estudiante.getNombre().trim());
                    ps.setString(3, estudiante.getApellido().trim());
                    ps.setString(4, estudiante.getIdCarrera().trim());
                    ps.setString(5, estudiante.getIdCategoriaPago().trim());
                    ps.setString(6, estudiante.getIdNacionalidad().trim());

                    String direccion = estudiante.getDireccion();
                    if (direccion == null || direccion.trim().isEmpty()) {
                        ps.setNull(7, java.sql.Types.VARCHAR);
                    } else {
                        ps.setString(7, direccion.trim());
                    }

                    if (ps.executeUpdate() != 1) {
                        con.rollback();
                        return null;
                    }
                }

                con.commit();
                return nuevoId;

            } catch (SQLException e) {
                try {
                    con.rollback();
                } catch (SQLException ex) {
                    System.err.println("Error al revertir registro: " + ex.getMessage());
                }
                System.err.println("No se pudo registrar estudiante: " + e.getMessage());
                return null;
            }

        } catch (SQLException e) {
            System.err.println("Error de conexion o transaccion: " + e.getMessage());
            return null;
        }
    }
}
