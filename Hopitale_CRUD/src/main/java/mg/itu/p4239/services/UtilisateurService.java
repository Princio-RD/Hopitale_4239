package mg.itu.p4239.services;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.passerelle.database.Database;

import mg.itu.p4239.models.Utilisateurs;

public class UtilisateurService {

    public Utilisateurs authenticate(String telephone, String mdp) {
        String sql = "SELECT id_personne, nom, prenom, adresse, genre, telephone, mdp, role " +
                     "FROM utilisateur WHERE telephone = ? AND mdp = ?";

        try (Connection c = Database.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setString(1, telephone);
            ps.setString(2, mdp);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Utilisateurs u = new Utilisateurs();
                    u.setIdPersonne(rs.getInt("id_personne"));
                    u.setNom(rs.getString("nom"));
                    u.setPrenom(rs.getString("prenom"));
                    u.setAdresse(rs.getString("adresse"));
                    u.setGenre(rs.getString("genre"));
                    u.setTelephone(rs.getString("telephone"));
                    u.setMdp(rs.getString("mdp"));
                    u.setRole(rs.getString("role"));
                    return u;
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
}
