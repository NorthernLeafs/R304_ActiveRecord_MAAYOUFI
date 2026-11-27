import activeRecord.DBConnection;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Objects;
import java.util.Properties;
import java.sql.Connection;

import static junit.framework.TestCase.assertEquals;
import static junit.framework.TestCase.assertTrue;

class TestDBConnection {

    Connection c;
    @BeforeEach
    public void setup() throws SQLException {
        c = DBConnection.getConnection();
        DBConnection.setNomDB("testpersonne");
        c = DBConnection.getConnection();
    }

    @Test
    public void TestGetConnection() throws SQLException {
        Assertions.assertEquals("testpersonne", DBConnection.getConnection().getCatalog(), "probleme connection");
    }

    @Test
    public void TestSetNomDB() throws SQLException {
        DBConnection.setNomDB("Touiteur");
        c = DBConnection.getConnection();
        Assertions.assertEquals("Touiteur", DBConnection.getConnection().getCatalog(), "Probleme changement nom de database");
    }
}
