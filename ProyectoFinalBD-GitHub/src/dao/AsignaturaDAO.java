
package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

import conexion.Conexion;
import modelo.Asignatura;

public class AsignaturaDAO {

    public ArrayList<Asignatura> listar() {

        ArrayList<Asignatura> asignaturas = new ArrayList<>();

        String sql = "SELECT * FROM Asignatura ORDER BY CodigoAsignatura";

        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Asignatura asignatura = new Asignatura();

                asignatura.setCodigoAsignatura(
                        rs.getString("CodigoAsignatura"));

                asignatura.setNombre(rs.getString("Nombre"));
                asignatura.setCreditos(rs.getInt("Creditos"));
                asignatura.setHorasTeoricas(rs.getInt("HorasTeoricas"));
                asignatura.setHorasPracticas(rs.getInt("HorasPracticas"));

                asignaturas.add(asignatura);
            }

        } catch (Exception e) {
            System.out.println("Error al listar asignaturas: "
                    + e.getMessage());
        }

        return asignaturas;
    }

    public boolean insertar(Asignatura asignatura) {

        String sql = "INSERT INTO Asignatura "
                + "(CodigoAsignatura, Nombre, Creditos, "
                + "HorasTeoricas, HorasPracticas) "
                + "VALUES (?, ?, ?, ?, ?)";

        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, asignatura.getCodigoAsignatura());
            ps.setString(2, asignatura.getNombre());
            ps.setInt(3, asignatura.getCreditos());
            ps.setInt(4, asignatura.getHorasTeoricas());
            ps.setInt(5, asignatura.getHorasPracticas());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            System.out.println("Error al insertar asignatura: "
                    + e.getMessage());
            return false;
        }
    }

    public boolean actualizar(Asignatura asignatura) {

        String sql = "UPDATE Asignatura SET "
                + "Nombre = ?, Creditos = ?, "
                + "HorasTeoricas = ?, HorasPracticas = ? "
                + "WHERE CodigoAsignatura = ?";

        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, asignatura.getNombre());
            ps.setInt(2, asignatura.getCreditos());
            ps.setInt(3, asignatura.getHorasTeoricas());
            ps.setInt(4, asignatura.getHorasPracticas());
            ps.setString(5, asignatura.getCodigoAsignatura());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            System.out.println("Error al actualizar asignatura: "
                    + e.getMessage());
            return false;
        }
    }

    public boolean eliminar(String codigoAsignatura) {

        String sql = "DELETE FROM Asignatura "
                + "WHERE CodigoAsignatura = ?";

        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, codigoAsignatura);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            System.out.println("Error al eliminar asignatura: "
                    + e.getMessage());
            return false;
        }
    }
}
