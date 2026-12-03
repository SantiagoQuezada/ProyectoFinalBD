package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import conexion.Conexion;

public class CatalogosEstudianteDAO {

    public static class Opcion {
        private final String codigo;
        private final String nombre;

        public Opcion(String codigo, String nombre) {
            this.codigo = codigo == null ? "" : codigo.trim();
            this.nombre = nombre == null ? "" : nombre.trim();
        }

        public String getCodigo() {
            return codigo;
        }

        public String getNombre() {
            return nombre;
        }

        @Override
        public String toString() {
            return nombre;
        }
    }

    public List<Opcion> listarCarreras() {
        return consultar("SELECT IdCarrera, Nombre FROM Carrera ORDER BY Nombre");
    }

    public List<Opcion> listarCategoriasPago() {
        return consultar("SELECT IdCategoriaPago, Descripcion FROM CategoriaPago ORDER BY Descripcion");
    }

    public List<Opcion> listarNacionalidades() {
        return consultar("SELECT IdNacionalidad, Nombre FROM Nacionalidad ORDER BY Nombre");
    }

    private List<Opcion> consultar(String sql) {
        List<Opcion> opciones = new ArrayList<>();
        try (Connection con = Conexion.conectar()) {
            if (con == null) {
                throw new IllegalStateException("No se pudo conectar a SQL Server.");
            }
            try (PreparedStatement ps = con.prepareStatement(sql);
                 ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    opciones.add(new Opcion(rs.getString(1), rs.getString(2)));
                }
            }
        } catch (SQLException e) {
            throw new IllegalStateException("No se pudo cargar el catalogo: " + e.getMessage(), e);
        }
        return opciones;
    }
}
