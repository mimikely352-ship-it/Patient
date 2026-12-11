package autonome;

public class PatientApi {
    public int idPatient;
    public String nom;
    public String prenom;
    public String email;

    public PatientApi() {
    }

    public PatientApi(int idPatient, String nom, String prenom, String email) {
        this.idPatient = idPatient;
        this.nom = nom;
        this.prenom = prenom;
        this.email = email;
    }
}
