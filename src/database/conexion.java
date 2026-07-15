package database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class conexion {

    public Connection conexion;

    public static final String JDBC_DRIVER
            = "com.mysql.cj.jdbc.Driver";

    public static final String DB_URL
            = "jdbc:mysql://localhost:3306/Concesionaria"
            + "?useSSL=false"
            + "&allowPublicKeyRetrieval=true"
            + "&serverTimezone=UTC"
            + "&useUnicode=true"
            + "&characterEncoding=UTF-8";

    public static final String USER = "root";
    public static final String PASS = "141601";

    public void conectar() throws Exception {
        try {
            Class.forName(JDBC_DRIVER);

            conexion = DriverManager.getConnection(
                    DB_URL,
                    USER,
                    PASS
            );

        } catch (ClassNotFoundException | SQLException e) {
            throw e;
        }
    }

    public void cerrar() throws SQLException {
        if (conexion != null
                && !conexion.isClosed()) {

            conexion.close();
        }
    }

    public Connection getConexion() {
        return conexion;
    }
}
