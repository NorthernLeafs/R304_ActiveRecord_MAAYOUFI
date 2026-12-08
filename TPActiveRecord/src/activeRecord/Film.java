package activeRecord;

import java.sql.*;
import java.util.ArrayList;

public class Film {
    private String titre;
    private int id;
    private int id_real;

    public Film(String titre, Personne realisateur) {
        this.titre = titre;
        this.id_real = realisateur.getId();
        this.id = -1;
    }

    private Film(int id, String titre, int id_real) {
        this.id = id;
        this.titre = titre;
        this.id_real = id_real;
    }

    private static Film fromResultSet(ResultSet rs) throws SQLException {
        return new Film(rs.getInt("id"), rs.getString("titre"), rs.getInt("id_real"));
    }

    public int getId() {
        return id;
    }

    public String getTitre() {
        return titre;
    }

    public void setTitre(String titre) {
        this.titre = titre;
    }

    public static Film findById(int id) throws SQLException {
        Connection c = DBConnection.getConnection();
        try (PreparedStatement ps = c.prepareStatement("SELECT * FROM film WHERE id=?")) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? fromResultSet(rs) : null;
            }
        }
    }

    public static ArrayList<Film> findByRealisateur(Personne p) throws SQLException {
        Connection c = DBConnection.getConnection();
        ArrayList<Film> list = new ArrayList<>();
        try (PreparedStatement ps = c.prepareStatement("SELECT * FROM film WHERE id_real=?")) {
            ps.setInt(1, p.getId());
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(fromResultSet(rs));
                }
            }
        }
        return list;
    }

    public Personne getRealisateur() throws SQLException {
        return Personne.findById(id_real);
    }

    public static void createTable() throws SQLException {
        Connection c = DBConnection.getConnection();
        String create = "CREATE TABLE film ("
                + "id INTEGER AUTO_INCREMENT, "
                + "titre VARCHAR(40) NOT NULL, "
                + "id_real INTEGER NOT NULL, "
                + "PRIMARY KEY (id), "
                + "FOREIGN KEY (id_real) REFERENCES personne(id))";
        try (Statement stmt = c.createStatement()) {
            stmt.executeUpdate(create);
        }
    }

    public static void deleteTable() throws SQLException {
        Connection c = DBConnection.getConnection();
        try (Statement stmt = c.createStatement()) {
            stmt.executeUpdate("DROP TABLE IF EXISTS film");
        }
    }

    public void delete() throws SQLException {
        if (id == -1) {
            return;
        }
        Connection c = DBConnection.getConnection();
        try (PreparedStatement ps = c.prepareStatement("DELETE FROM film WHERE id=?")) {
            ps.setInt(1, id);
            ps.executeUpdate();
        }
        id = -1;
    }

    public void save() throws SQLException, RealisateurAbsentException {
        if (id_real == -1 || Personne.findById(id_real) == null) {
            throw new RealisateurAbsentException("Le réalisateur du film n'est pas présent dans la base");
        }
        if (id == -1) {
            saveNew();
        } else {
            update();
        }
    }

    private void saveNew() throws SQLException {
        Connection c = DBConnection.getConnection();
        try (PreparedStatement ps = c.prepareStatement(
                "INSERT INTO film (titre, id_real) VALUES (?,?)", Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, titre);
            ps.setInt(2, id_real);
            ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    id = rs.getInt(1);
                }
            }
        }
    }

    private void update() throws SQLException {
        Connection c = DBConnection.getConnection();
        try (PreparedStatement ps = c.prepareStatement("UPDATE film SET titre=?, id_real=? WHERE id=?")) {
            ps.setString(1, titre);
            ps.setInt(2, id_real);
            ps.setInt(3, id);
            ps.executeUpdate();
        }
    }

    @Override
    public String toString() {
        return "(" + id + ") " + titre + ", réalisateur : " + id_real;
    }
}