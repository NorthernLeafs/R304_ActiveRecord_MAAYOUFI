package activeRecord;

import com.mysql.cj.jdbc.exceptions.ConnectionFeatureNotAvailableException;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Objects;
import java.util.Properties;

public class DBConnection {
    // variables de connection
    private String userName = "root";
    private String password = "root";
    private String serverName= "127.0.0.1";
    private String portNumber= "3306";
    private static String dbName = "testpersonne";
    private static Connection connect;

    private DBConnection() throws SQLException {
        Properties connectionProps = new Properties();
        connectionProps.put("user", userName);
        connectionProps.put("password", password);
        String urlDB = "jdbc:mysql://" + serverName + ":";
        urlDB += portNumber + "/" + dbName;
        connect = DriverManager.getConnection(urlDB, connectionProps);
    }

    public static Connection getConnection() throws SQLException {
        if (connect == null) {
            new DBConnection();
        }
        if (!Objects.equals(connect.getCatalog(), dbName)) {
            new DBConnection();
            return connect;
        } else {
            return connect;
        }
    }

    public static void setNomDB(String nom) {
        dbName = nom;
    }
}
