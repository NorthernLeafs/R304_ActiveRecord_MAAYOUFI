import activeRecord.DBConnection;
import activeRecord.Personne;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.ArrayList;

import static org.junit.Assert.assertEquals;

public class TestPersonne {

    Connection c;
    @BeforeEach
    public void setup() throws SQLException {
        c = DBConnection.getConnection();
        DBConnection.setNomDB("testpersonne");
        c = DBConnection.getConnection();
    }

    @AfterEach


    @Test
    public void testFindAll() throws SQLException {
        ArrayList<Personne> p = new ArrayList<>();
        p = Personne.findAll();
        System.out.println(p);
        assertEquals("","Spielberg", p.get(0).getNom());
        assertEquals("","Scott", p.get(1).getNom());
        assertEquals("","Kubrick", p.get(2).getNom());
        assertEquals("","Fincher", p.get(3).getNom());
    }

    @Test
    public void testFindById() throws SQLException {
        Personne p;
        p = Personne.findById(2);
        assertEquals("Probleme findById", p.getNom(), "Scott");
    }

    @Test
    public void testFindByName() throws SQLException {
        ArrayList<Personne> p = new ArrayList<>();
        p = Personne.findByName("Scott");
        assertEquals(2, p.get(0).getId());
    }
}
