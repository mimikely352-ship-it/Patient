package main.java.Modele;

import java.time.LocalDateTime;

public class Patient {
    private int idPatient;
    private String nom;
    private String prenom;
    private LocalDateTime dateNaissance;
    private String email;
    private String motDePasse;


    public Patient(){

    }

    public Patient(int idPatient, String nom, String prenom, LocalDateTime dateNaissance, String email,String motDePasse){
        this.idPatient=idPatient;
        this.nom=nom;
        this.prenom=prenom;
        this.dateNaissance=dateNaissance;
        this.email=email;
        this.motDePasse=motDePasse;
    }
    public int getIdPatient() {
        return idPatient;
    }

    public void setIdPatient(int idPatient) {
        this.idPatient = idPatient;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getPrenom() {
        return prenom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public LocalDateTime getDateNaissance() {
        return dateNaissance;
    }

    public void setDateNaissance(LocalDateTime dateNaissance) {
        this.dateNaissance = dateNaissance;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getMotDePasse() {
        return motDePasse;
    }

    public void setMotDePasse(String motDePasse) {
        this.motDePasse = motDePasse;
    }
}