import activeRecord.DBConnection;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.sql.Connection;
import java.sql.SQLException;

import static org.junit.jupiter.api.Assertions.*;

class TestDBConnection {

    @BeforeEach
    public void setup() {
        DBConnection.setNomDB("testpersonne");
    }

    @AfterEach
    public void teardown() {
        DBConnection.setNomDB("testpersonne");
    }

    @Test
    public void testGetConnectionUnique() throws SQLException {
        Connection c1 = DBConnection.getConnection();
        Connection c2 = DBConnection.getConnection();
        assertNotNull(c1);
        assertSame(c1, c2, "Il doit y avoir une seule connexion");
    }

    @Test
    public void testSetNomDB() throws SQLException {
        Connection c1 = DBConnection.getConnection();
        assertEquals("testpersonne", c1.getCatalog());
        DBConnection.setNomDB("Touiteur");
        Connection c2 = DBConnection.getConnection();
        assertNotSame(c1, c2, "Une nouvelle connexion doit être créée");
        assertEquals("Touiteur", c2.getCatalog(), "Probleme changement nom de database");
    }
}
