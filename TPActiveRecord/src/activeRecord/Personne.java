package activeRecord;

import java.sql.*;
import java.util.ArrayList;

public class Personne {
    int id;
    String nom;
    String prenom;

    public Personne(String n, String p) {
        this.nom = n;
        this.prenom = p;
        this.id = -1;
    }

    public String getNom() {
        return this.nom;
    }
    public String getPrenom() {
        return this.prenom;
    }
    public int getId() {
        return this.id;
    }

    public static ArrayList<Personne> findAll() throws SQLException {
        Connection c = DBConnection.getConnection();
        String SQLPrep = "SELECT * FROM Personne;";
        ArrayList<Personne> list = new ArrayList<>();
        PreparedStatement prep1 = c.prepareStatement(SQLPrep);
        prep1.execute();
        ResultSet rs = prep1.getResultSet();

        while(rs.next()) {
            String nom = rs.getString("nom");
            String prenom = rs.getString("prenom");
            int newid = rs.getInt("id");
            Personne p = new Personne(nom,prenom);
            p.id = newid;
            list.add(p);
        }
        return list;
    }

    public static Personne findById(int id) throws SQLException {
        Connection c = DBConnection.getConnection();
        String SQLPrep = "SELECT * FROM Personne WHERE Personne.id =?;";
        Personne p;
        PreparedStatement prep1 = c.prepareStatement(SQLPrep);
        prep1.setInt(1, id);
        prep1.execute();
        ResultSet rs = prep1.getResultSet();

        if (rs.next()) {
            String nom = rs.getString("nom");
            String prenom = rs.getString("prenom");
            int newid = rs.getInt("id");
            p = new Personne(nom,prenom);
            p.id = newid;
            return p;
        } else {
            return null;
        }
    }

    public static ArrayList<Personne> findByName(String nom) throws SQLException {
        Connection c = DBConnection.getConnection();
        String SQLPrep = "SELECT * FROM Personne WHERE Personne.nom =?;";
        ArrayList<Personne> list = new ArrayList<>();
        PreparedStatement prep1 = c.prepareStatement(SQLPrep);
        prep1.setString(1,nom);
        prep1.execute();
        ResultSet rs = prep1.getResultSet();

        while(rs.next()) {
            String prenom = rs.getString("prenom");
            int newid = rs.getInt("id");
            Personne p = new Personne(nom,prenom);
            p.id = newid;
            list.add(p);
        }
        return list;
    }

    public static void createTable() throws SQLException {
        Connection c = DBConnection.getConnection();
        String createString = "CREATE TABLE Personne ( "
                + "ID INTEGER  AUTO_INCREMENT, " + "NOM varchar(40) NOT NULL, "
                + "PRENOM varchar(40) NOT NULL, " + "PRIMARY KEY (ID))";
        Statement stmt = c.createStatement();
        stmt.executeUpdate(createString);
    }

    public static void deleteTable() throws SQLException {
        Connection c= DBConnection.getConnection();
        String drop = "DROP TABLE Personne";
        Statement stmt = c.createStatement();
        stmt.executeUpdate(drop);
    }

    public void update() throws SQLException {
        Connection c = DBConnection.getConnection();
        if (this.id == -1) {
            ArrayList<Personne> p = findByName(this.nom);
            for (Personne per: p) {
                if(per.getNom() == this.nom && per.getPrenom() == this.prenom) {
                    this.id = per.getId();
                }
            }
        }
    }

    public void delete() throws SQLException {
        Connection c = DBConnection.getConnection();
        String del = "DELETE FROM Personne WHERE Personne.id=?;";
        PreparedStatement prep1 = c.prepareStatement(del);
        prep1.setString(1,this.nom);
        Statement stmt = c.createStatement();
        stmt.executeUpdate(del);
    }
}
