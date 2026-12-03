package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import conexion.Conexion;
import modelo.Estudiante;

public class EstudianteDAO {

    public enum ResultadoEliminacion {
        INACTIVADO,
        TIENE_INSCRIPCIONES,
        NO_ENCONTRADO,
        ERROR
    }

    public ArrayList<Estudiante> listar() {
        ArrayList<Estudiante> estudiantes = new ArrayList<>();
        String sql = "SELECT * FROM dbo.Estudiante WHERE Activo = 1 ORDER BY IdEstudiante";

        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Estudiante estudiante = new Estudiante();
                estudiante.setIdEstudiante(rs.getString("IdEstudiante"));
                estudiante.setNombre(rs.getString("Nombre"));
                estudiante.setApellido(rs.getString("Apellido"));
                estudiante.setIdCarrera(rs.getString("IdCarrera"));
                estudiante.setIdCategoriaPago(rs.getString("IdCategoriaPago"));
                estudiante.setIdNacionalidad(rs.getString("IdNacionalidad"));
                estudiante.setDireccion(rs.getString("Direccion"));
                estudiantes.add(estudiante);
            }
        } catch (Exception e) {
            System.out.println("Error al listar estudiantes: " + e.getMessage());
        }
        return estudiantes;
    }

    public boolean insertar(Estudiante estudiante) {
        String sql = "INSERT INTO dbo.Estudiante "
                + "(IdEstudiante, Nombre, Apellido, IdCarrera, "
                + "IdCategoriaPago, IdNacionalidad, Direccion) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, estudiante.getIdEstudiante());
            ps.setString(2, estudiante.getNombre());
            ps.setString(3, estudiante.getApellido());
            ps.setString(4, estudiante.getIdCarrera());
            ps.setString(5, estudiante.getIdCategoriaPago());
            ps.setString(6, estudiante.getIdNacionalidad());
            ps.setString(7, estudiante.getDireccion());
            return ps.executeUpdate() == 1;
        } catch (Exception e) {
            System.out.println("Error al insertar estudiante: " + e.getMessage());
            return false;
        }
    }

    public boolean actualizar(Estudiante estudiante) {
        String sql = "UPDATE dbo.Estudiante SET "
                + "Nombre = ?, Apellido = ?, IdCarrera = ?, "
                + "IdCategoriaPago = ?, IdNacionalidad = ?, "
                + "Direccion = ? WHERE IdEstudiante = ? AND Activo = 1";

        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, estudiante.getNombre());
            ps.setString(2, estudiante.getApellido());
            ps.setString(3, estudiante.getIdCarrera());
            ps.setString(4, estudiante.getIdCategoriaPago());
            ps.setString(5, estudiante.getIdNacionalidad());
            ps.setString(6, estudiante.getDireccion());
            ps.setString(7, estudiante.getIdEstudiante());
            return ps.executeUpdate() == 1;
        } catch (Exception e) {
            System.out.println("Error al actualizar estudiante: " + e.getMessage());
            return false;
        }
    }

    public ResultadoEliminacion eliminarConResultado(String idEstudiante) {
        if (idEstudiante == null || idEstudiante.trim().isEmpty()) {
            return ResultadoEliminacion.NO_ENCONTRADO;
        }

        String buscarEstudiante = "SELECT Activo FROM dbo.Estudiante WITH (UPDLOCK, HOLDLOCK) "
                + "WHERE IdEstudiante = ?";
        String buscarInscripciones = "SELECT TOP (1) 1 FROM dbo.Inscripcion WITH (HOLDLOCK) "
                + "WHERE IdEstudiante = ?";
        String inactivar = "UPDATE dbo.Estudiante SET Activo = 0 "
                + "WHERE IdEstudiante = ? AND Activo = 1";

        try (Connection con = Conexion.conectar()) {
            if (con == null) {
                return ResultadoEliminacion.ERROR;
            }

            con.setTransactionIsolation(Connection.TRANSACTION_SERIALIZABLE);
            con.setAutoCommit(false);

            try {
                try (PreparedStatement ps = con.prepareStatement(buscarEstudiante)) {
                    ps.setString(1, idEstudiante.trim());

                    try (ResultSet rs = ps.executeQuery()) {
                        if (!rs.next() || !rs.getBoolean("Activo")) {
                            con.rollback();
                            return ResultadoEliminacion.NO_ENCONTRADO;
                        }
                    }
                }

                try (PreparedStatement ps = con.prepareStatement(buscarInscripciones)) {
                    ps.setString(1, idEstudiante.trim());

                    try (ResultSet rs = ps.executeQuery()) {
                        if (rs.next()) {
                            con.rollback();
                            return ResultadoEliminacion.TIENE_INSCRIPCIONES;
                        }
                    }
                }

                try (PreparedStatement ps = con.prepareStatement(inactivar)) {
                    ps.setString(1, idEstudiante.trim());

                    if (ps.executeUpdate() == 1) {
                        con.commit();
                        return ResultadoEliminacion.INACTIVADO;
                    }
                }

                con.rollback();
                return ResultadoEliminacion.NO_ENCONTRADO;
            } catch (SQLException e) {
                con.rollback();
                System.err.println("Error al verificar o inactivar estudiante: " + e.getMessage());
                return ResultadoEliminacion.ERROR;
            }
        } catch (SQLException e) {
            System.err.println("Error al procesar estudiante: " + e.getMessage());
            return ResultadoEliminacion.ERROR;
        }
    }

    public boolean eliminar(String idEstudiante) {
        return eliminarConResultado(idEstudiante) == ResultadoEliminacion.INACTIVADO;
    }

}
