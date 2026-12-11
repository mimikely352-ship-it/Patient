package main.java.service;

import java.sql.SQLException;
import java.util.ArrayList;

import main.java.Modele.Patient;
import main.java.Repository.PatientRepository;

public class PatientService {
    public static void ajouterPatient(Patient p) throws SQLException{
        PatientRepository.ajouter(p);
    }

    public static ArrayList<Patient> listerPatients() throws SQLException{
        return PatientRepository.listerTous();
    }

    public static void supprimerPatient(Patient p) throws SQLException{
        PatientRepository.supprimer(p);
    }

    public static void updatePatient(Patient p) throws SQLException {
        PatientRepository.updatePatient(p);
    }

    public static Patient findByIdPatient(int i) throws SQLException{
        return PatientRepository.trouverParId(i);
    }
}
