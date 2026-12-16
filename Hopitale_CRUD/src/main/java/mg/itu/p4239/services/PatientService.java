package mg.itu.p4239.services;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import com.passerelle.database.Database;

import mg.itu.p4239.models.Patients;

public class PatientService {

    private static final String SELECT =
            "SELECT p.id_patient, u.id_personne, u.nom, u.prenom, u.adresse, u.genre, " +
            "u.telephone, u.mdp, u.role " +
            "FROM patients p JOIN utilisateur u ON p.id_personne = u.id_personne ";

    public ArrayList<Patients> getAllPatients() {
        ArrayList<Patients> patientsList = new ArrayList<>();
        try (Connection c = Database.getConnection();
             PreparedStatement ps = c.prepareStatement(SELECT + "ORDER BY p.id_patient");
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                patientsList.add(toPatient(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return patientsList;
    }

    public Patients getPatientById(int idPatient) {
        Patients patient = null;
        try (Connection c = Database.getConnection();
             PreparedStatement ps = c.prepareStatement(SELECT + "WHERE p.id_patient = ?")) {

            ps.setInt(1, idPatient);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    patient = toPatient(rs);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return patient;
    }

    public void addPatient(Patients patient) {
        String insertUtilisateur =
                "INSERT INTO utilisateur (nom, prenom, adresse, genre, telephone, mdp, role) " +
                "VALUES (?, ?, ?, ?, ?, ?, 'PATIENT') RETURNING id_personne";
        String insertPatient = "INSERT INTO patients (id_personne) VALUES (?)";

        try (Connection c = Database.getConnection()) {
            c.setAutoCommit(false);
            try (PreparedStatement ps1 = c.prepareStatement(insertUtilisateur);
                 PreparedStatement ps2 = c.prepareStatement(insertPatient)) {

                ps1.setString(1, patient.getNom());
                ps1.setString(2, patient.getPrenom());
                ps1.setString(3, patient.getAdresse());
                ps1.setString(4, patient.getGenre());
                ps1.setString(5, patient.getTelephone());
                ps1.setString(6, patient.getMdp());

                int idPersonne;
                try (ResultSet rs = ps1.executeQuery()) {
                    rs.next();
                    idPersonne = rs.getInt(1);
                }

                ps2.setInt(1, idPersonne);
                ps2.executeUpdate();

                c.commit();
            } catch (SQLException e) {
                c.rollback();
                throw e;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void updatePatient(Patients patient) {
        String update =
                "UPDATE utilisateur SET nom = ?, prenom = ?, adresse = ?, genre = ?, " +
                "telephone = ?, mdp = ? WHERE id_personne = ?";

        try (Connection c = Database.getConnection();
             PreparedStatement ps = c.prepareStatement(update)) {

            ps.setString(1, patient.getNom());
            ps.setString(2, patient.getPrenom());
            ps.setString(3, patient.getAdresse());
            ps.setString(4, patient.getGenre());
            ps.setString(5, patient.getTelephone());
            ps.setString(6, patient.getMdp());
            ps.setInt(7, patient.getIdPersonne());
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void deletePatient(int idPatient) {
        String delete =
                "DELETE FROM utilisateur WHERE id_personne = " +
                "(SELECT id_personne FROM patients WHERE id_patient = ?)";

        try (Connection c = Database.getConnection();
             PreparedStatement ps = c.prepareStatement(delete)) {

            ps.setInt(1, idPatient);
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private Patients toPatient(ResultSet rs) throws SQLException {
        Patients patient = new Patients();
        patient.setIdPatient(rs.getInt("id_patient"));
        patient.setIdPersonne(rs.getInt("id_personne"));
        patient.setNom(rs.getString("nom"));
        patient.setPrenom(rs.getString("prenom"));
        patient.setAdresse(rs.getString("adresse"));
        patient.setGenre(rs.getString("genre"));
        patient.setTelephone(rs.getString("telephone"));
        patient.setMdp(rs.getString("mdp"));
        patient.setRole(rs.getString("role"));
        return patient;
    }
}
