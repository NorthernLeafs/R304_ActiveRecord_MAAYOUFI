import activeRecord.DBConnection;
import activeRecord.Personne;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.sql.SQLException;
import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

public class TestPersonne {

    @BeforeEach
    public void setup() throws SQLException {
        DBConnection.setNomDB("testpersonne");
        Personne.deleteTable();
        Personne.createTable();
        new Personne("Spielberg", "Steven").save();
        new Personne("Scott", "Ridley").save();
        new Personne("Kubrick", "Stanley").save();
        new Personne("Fincher", "David").save();
    }

    @AfterEach
    public void teardown() throws SQLException {
        Personne.deleteTable();
    }

    @Test
    public void testFindAll() throws SQLException {
        ArrayList<Personne> p = Personne.findAll();
        assertEquals(4, p.size());
        assertEquals("Spielberg", p.get(0).getNom());
        assertEquals("Scott", p.get(1).getNom());
        assertEquals("Kubrick", p.get(2).getNom());
        assertEquals("Fincher", p.get(3).getNom());
    }

    @Test
    public void testFindById() throws SQLException {
        Personne p = Personne.findById(2);
        assertNotNull(p);
        assertEquals("Scott", p.getNom());
        assertEquals("Ridley", p.getPrenom());
    }

    @Test
    public void testFindByIdAbsent() throws SQLException {
        assertNull(Personne.findById(999));
    }

    @Test
    public void testFindByName() throws SQLException {
        ArrayList<Personne> p = Personne.findByName("Scott");
        assertEquals(1, p.size());
        assertEquals(2, p.get(0).getId());
        assertTrue(Personne.findByName("Inconnu").isEmpty());
    }

    @Test
    public void testSaveNew() throws SQLException {
        Personne p = new Personne("Nolan", "Christopher");
        assertEquals(-1, p.getId());
        p.save();
        assertNotEquals(-1, p.getId());
        assertEquals("Nolan", Personne.findById(p.getId()).getNom());
        assertEquals(5, Personne.findAll().size());
    }

    @Test
    public void testSaveUpdate() throws SQLException {
        Personne p = Personne.findById(1);
        p.setNom("Modif");
        p.setPrenom("Test");
        p.save();
        Personne p2 = Personne.findById(1);
        assertEquals("Modif", p2.getNom());
        assertEquals("Test", p2.getPrenom());
        assertEquals(4, Personne.findAll().size());
    }

    @Test
    public void testDelete() throws SQLException {
        Personne p = Personne.findById(1);
        p.delete();
        assertEquals(-1, p.getId());
        assertNull(Personne.findById(1));
        assertEquals(3, Personne.findAll().size());
    }
}
