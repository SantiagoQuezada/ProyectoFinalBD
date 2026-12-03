package conexion;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexion {

    private static final String URL =
            "jdbc:sqlserver://localhost:1433;"
            + "databaseName=AcadDB_SACX0001_CKHA0001;"
            + "integratedSecurity=true;"
            + "encrypt=true;"
            + "trustServerCertificate=true;";

    public static Connection conectar() {

        try {
            Connection conexion = DriverManager.getConnection(URL);

            System.out.println("Conexion exitosa con SQL Server");

            return conexion;

        } catch (SQLException e) {

            System.out.println("Error de conexion: " + e.getMessage());

            return null;
        }
    }
}

