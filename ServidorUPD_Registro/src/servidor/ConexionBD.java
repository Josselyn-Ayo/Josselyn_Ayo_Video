package servidor;

import java.sql.Connection;
import java.sql.DriverManager;

public class ConexionBD {

    public static Connection conectar() throws Exception {

        String url = "jdbc:mysql://localhost:3306/transporte";
        String user = "root";
        String pass = "1234";

        return DriverManager.getConnection(url, user, pass);
    }
}