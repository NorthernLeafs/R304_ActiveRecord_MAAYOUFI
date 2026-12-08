package activeRecord;

import java.sql.*;
import java.util.ArrayList;

public class Personne {
    private int id;
    private String nom;
    private String prenom;

    public Personne(String n, String p) {
        this.nom = n;
        this.prenom = p;
        this.id = -1;
    }

    private static Personne fromResultSet(ResultSet rs) throws SQLException {
        Personne p = new Personne(rs.getString("nom"), rs.getString("prenom"));
        p.id = rs.getInt("id");
        return p;
    }

    public int getId() {
        return id;
    }

    public String getNom() {
        return nom;
    }

    public String getPrenom() {
        return prenom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public static ArrayList<Personne> findAll() throws SQLException {
        Connection c = DBConnection.getConnection();
        ArrayList<Personne> list = new ArrayList<>();
        try (PreparedStatement ps = c.prepareStatement("SELECT * FROM personne");
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(fromResultSet(rs));
            }
        }
        return list;
    }

    public static Personne findById(int id) throws SQLException {
        Connection c = DBConnection.getConnection();
        try (PreparedStatement ps = c.prepareStatement("SELECT * FROM personne WHERE id=?")) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? fromResultSet(rs) : null;
            }
        }
    }

    public static ArrayList<Personne> findByName(String nom) throws SQLException {
        Connection c = DBConnection.getConnection();
        ArrayList<Personne> list = new ArrayList<>();
        try (PreparedStatement ps = c.prepareStatement("SELECT * FROM personne WHERE nom=?")) {
            ps.setString(1, nom);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(fromResultSet(rs));
                }
            }
        }
        return list;
    }

    public static void createTable() throws SQLException {
        Connection c = DBConnection.getConnection();
        String create = "CREATE TABLE personne ("
                + "id INTEGER AUTO_INCREMENT, "
                + "nom VARCHAR(40) NOT NULL, "
                + "prenom VARCHAR(40) NOT NULL, "
                + "PRIMARY KEY (id))";
        try (Statement stmt = c.createStatement()) {
            stmt.executeUpdate(create);
        }
    }

    public static void deleteTable() throws SQLException {
        Connection c = DBConnection.getConnection();
        try (Statement stmt = c.createStatement()) {
            stmt.executeUpdate("DROP TABLE IF EXISTS personne");
        }
    }

    public void delete() throws SQLException {
        if (id == -1) {
            return;
        }
        Connection c = DBConnection.getConnection();
        try (PreparedStatement ps = c.prepareStatement("DELETE FROM personne WHERE id=?")) {
            ps.setInt(1, id);
            ps.executeUpdate();
        }
        id = -1;
    }

    public void save() throws SQLException {
        if (id == -1) {
            saveNew();
        } else {
            update();
        }
    }

    private void saveNew() throws SQLException {
        Connection c = DBConnection.getConnection();
        try (PreparedStatement ps = c.prepareStatement(
                "INSERT INTO personne (nom, prenom) VALUES (?,?)", Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, nom);
            ps.setString(2, prenom);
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
        try (PreparedStatement ps = c.prepareStatement("UPDATE personne SET nom=?, prenom=? WHERE id=?")) {
            ps.setString(1, nom);
            ps.setString(2, prenom);
            ps.setInt(3, id);
            ps.executeUpdate();
        }
    }

    @Override
    public String toString() {
        return "(" + id + ") " + nom + ", " + prenom;
    }
}