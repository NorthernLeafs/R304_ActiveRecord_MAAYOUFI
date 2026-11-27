package activeRecord;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class Personne {
    int id;
    String nom;
    String prenom;

    public Personne(String n, String p) {
        this.nom = n;
        this.prenom = p;
        id = -1;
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

    public static ArrayList<Personne> findAll(Connection c) throws SQLException {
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

    public static Personne findById(int id, Connection c) throws SQLException {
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

    public static ArrayList<Personne> findByName(String nom, Connection c) throws SQLException {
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
}
