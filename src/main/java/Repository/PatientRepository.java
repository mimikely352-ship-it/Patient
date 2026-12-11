package main.java.Repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.ArrayList;

import main.java.Modele.Patient;
import main.java.connect.Connexion;

public class PatientRepository {
    public static void ajouter(Patient p) throws SQLException{
        String sql="INSERT INTO Patient(nom,prenom,dateNaissance,email,motDePasse) VALUES (?,?,?,?,?)";
        try(Connection conn = Connexion.getConnexion();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, p.getNom());
            stmt.setString(2, p.getPrenom());
            stmt.setTimestamp(3, p.getDateNaissance() != null ? Timestamp.valueOf(p.getDateNaissance()) : null);
            stmt.setString(4, p.getEmail());
            stmt.setString(5, p.getMotDePasse());
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
            throw new SQLException("Erreur lors de l'insertion du patient : " + e.getMessage(), e);
        }
    }

    public static ArrayList<Patient> listerTous() throws SQLException {
        String sql = "SELECT idPatient, nom, prenom, dateNaissance, email, motDePasse FROM Patient";
        ArrayList<Patient> patients = new ArrayList<>();

        try (Connection conn = Connexion.getConnexion();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

                 while (rs.next()) {
                Patient a=new Patient();
                a.setIdPatient(rs.getInt("idPatient"));
                a.setNom(rs.getString("nom"));
                a.setPrenom(rs.getString("prenom"));
                Timestamp ts = rs.getTimestamp("dateNaissance");
                a.setDateNaissance(ts != null ? ts.toLocalDateTime() : null);
                a.setEmail(rs.getString("email"));
                a.setMotDePasse(rs.getString("motDePasse"));

                patients.add(a);
            }
            return patients;
        }
        catch(SQLException e){
            throw new SQLException("Erreur lors de la recuperation de la liste des patients");
        }
    }

    public static void supprimer(Patient p) throws SQLException{
        String sql="DELETE FROM Patient WHERE idPatient=?";
        try(Connection conn = Connexion.getConnexion();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, p.getIdPatient());
            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new SQLException("Erreur lors de la suppression du patient");
        }
    }

    public static void updatePatient(Patient p) throws SQLException{
        String sql="UPDATE Patient SET nom=?,prenom=?,dateNaissance=?,email=?,motDePasse=? WHERE idPatient=?";
        try(Connection conn = Connexion.getConnexion();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, p.getNom());
            stmt.setString(2, p.getPrenom());
            stmt.setTimestamp(3, p.getDateNaissance() != null ? Timestamp.valueOf(p.getDateNaissance()) : null);
            stmt.setString(4, p.getEmail());
            stmt.setString(5, p.getMotDePasse());
            stmt.setInt(6, p.getIdPatient());
            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new SQLException("Erreur lors de la mise a jour du patient");
        }
    }

    public static Patient trouverParId(int idPatient) throws SQLException {
        String sql = "SELECT idPatient, nom, prenom, dateNaissance, email, motDePasse FROM Patient WHERE idPatient = ?";

        try (Connection conn = Connexion.getConnexion();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, idPatient);

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    int id=rs.getInt("idPatient");
                    String nom=rs.getString("nom");
                    String prenom=rs.getString("prenom");
                    Timestamp ts = rs.getTimestamp("dateNaissance");
                    LocalDateTime dtn = ts != null ? ts.toLocalDateTime() : null;

                    String email=rs.getString("email");
                    String mdp=rs.getString("motDePasse");

                    Patient a= new Patient(id, nom, prenom, dtn, email, mdp);
                    return a;
                }
            }
            catch(SQLException e){
                throw new SQLException("Erreur lors de la recherche du patient: "+e.getMessage());
            }
            return null;
        }
    }
}
 