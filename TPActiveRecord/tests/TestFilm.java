import activeRecord.DBConnection;
import activeRecord.Film;
import activeRecord.Personne;
import activeRecord.RealisateurAbsentException;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.sql.SQLException;
import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

public class TestFilm {

    @BeforeEach
    public void setup() throws SQLException {
        DBConnection.setNomDB("testpersonne");
        Film.deleteTable();
        Personne.deleteTable();
        Personne.createTable();
        Film.createTable();
        Personne spielberg = new Personne("Spielberg", "Steven");
        spielberg.save();
        Personne scott = new Personne("Scott", "Ridley");
        scott.save();
        new Film("Les dents de la mer", spielberg).save();
        new Film("Alien", scott).save();
        new Film("Gladiator", scott).save();
    }

    @AfterEach
    public void teardown() throws SQLException {
        Film.deleteTable();
        Personne.deleteTable();
    }

    @Test
    public void testFindById() throws SQLException {
        Film f = Film.findById(2);
        assertNotNull(f);
        assertEquals("Alien", f.getTitre());
        assertEquals(2, f.getId());
    }

    @Test
    public void testFindByIdAbsent() throws SQLException {
        assertNull(Film.findById(999));
    }

    @Test
    public void testGetRealisateur() throws SQLException {
        Personne p = Film.findById(2).getRealisateur();
        assertEquals("Scott", p.getNom());
    }

    @Test
    public void testFindByRealisateur() throws SQLException {
        ArrayList<Film> films = Film.findByRealisateur(Personne.findById(2));
        assertEquals(2, films.size());
        assertTrue(Film.findByRealisateur(new Personne("Absent", "Absent")).isEmpty());
    }

    @Test
    public void testSaveNew() throws SQLException {
        Film f = new Film("Blade Runner", Personne.findById(2));
        assertEquals(-1, f.getId());
        f.save();
        assertNotEquals(-1, f.getId());
        assertEquals("Blade Runner", Film.findById(f.getId()).getTitre());
    }

    @Test
    public void testSaveUpdate() throws SQLException {
        Film f = Film.findById(1);
        f.setTitre("Jaws");
        f.save();
        assertEquals("Jaws", Film.findById(1).getTitre());
        assertEquals(1, Film.findByRealisateur(Personne.findById(1)).size());
    }

    @Test
    public void testDelete() throws SQLException {
        Film f = Film.findById(1);
        f.delete();
        assertEquals(-1, f.getId());
        assertNull(Film.findById(1));
    }

    @Test
    public void testRealisateurAbsent() {
        Film f = new Film("Sans réalisateur", new Personne("Nolan", "Christopher"));
        assertThrows(RealisateurAbsentException.class, f::save);
    }

    @Test
    public void testRealisateurSupprime() throws SQLException {
        Personne p = new Personne("Nolan", "Christopher");
        p.save();
        Film f = new Film("Inception", p);
        f.delete();
        p.delete();
        Film f2 = new Film("Memento", p);
        assertThrows(RealisateurAbsentException.class, f2::save);
    }
}
