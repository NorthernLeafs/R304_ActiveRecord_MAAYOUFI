package activeRecord;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class DBConnection {
    private String userName = "root";
    private String password = "root";
    private String serverName = "127.0.0.1";
    private String portNumber = "3306";
    private static String dbName = "testpersonne";
    private static DBConnection instance;
    private Connection connect;

    private DBConnection() throws SQLException {
        Properties connectionProps = new Properties();
        connectionProps.put("user", userName);
        connectionProps.put("password", password);
        String urlDB = "jdbc:mysql://" + serverName + ":" + portNumber + "/" + dbName;
        connect = DriverManager.getConnection(urlDB, connectionProps);
    }

    public static synchronized Connection getConnection() throws SQLException {
        if (instance == null || instance.connect.isClosed()) {
            instance = new DBConnection();
        }
        return instance.connect;
    }

    public static synchronized void setNomDB(String nomDB) {
        if (instance != null) {
            try {
                instance.connect.close();
            } catch (SQLException ignored) {
            }
            instance = null;
        }
        dbName = nomDB;
    }
}
