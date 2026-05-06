package zona_fit.database;

import java.sql.Connection;
import java.sql.DriverManager;

public class Conexion {
    public static  Connection getConnection(){
        Connection conexion = null;

        String url = System.getenv("DATABASE_URL");
        String usuario = System.getenv("USER_DB");
        String password = System.getenv("PASSWORD_DB");

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            conexion = DriverManager.getConnection(url,usuario, password);

        } catch (Exception e) {
            throw new RuntimeException("Error al conectarnos a la base de datos"+e);
        }
        return conexion;
    };

    static void main(String[] args) {
        var conexion = Conexion.getConnection();
        if (conexion != null){
            System.out.println("conexión exitosa");
        }else System.out.println("conexión fallida");
    }

}
