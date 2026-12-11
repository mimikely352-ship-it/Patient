package main.java.Controller;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;

import main.annotation.Controller;
import main.annotation.UrlMapping;
import main.annotation.WebApi;
import main.java.ModelAndView;
import main.java.Modele.Patient;
import main.java.service.PatientService;

@Controller 
public class PatientController {
    @UrlMapping (value = "/")
    public ModelAndView toIndex(){
        ModelAndView mv=new ModelAndView();
        mv.setView("inscription");
        return mv;
    }

    @UrlMapping(value = "/savePatient",method = "POST")
    public ModelAndView inserer(Patient p) throws SQLException{
        ModelAndView mv=new ModelAndView();
        HashMap<String,Object> data= new HashMap<>();
        if (p == null) {
            data.put("erreur", "Données du patient invalides.");
            mv.setAttribute(data);
            mv.setView("login");
        }
        try {
            PatientService.ajouterPatient(p);
            data.put("patient", p);
            data.put("message", "Patient enregistré avec succès.");
            mv.setAttribute(data);
            mv.setView("accueil");
            return mv;
        } 
        catch (SQLException e) {
            e.printStackTrace();
            data.put("erreur", "Erreur lors de l'enregistrement : " + e.getMessage());
            mv.setAttribute(data);
            mv.setView("inscription");
        }
        return mv;
    }

    @WebApi
    @UrlMapping(value = "/api/patients", method = "get")
    public ArrayList<Patient> getAll(){
        try {
            return PatientService.listerPatients();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    @UrlMapping(value = "/patient", method = "GET")
    public ModelAndView afficherFiche(int id) {
        ModelAndView mv = new ModelAndView();
        HashMap<String, Object> data = new HashMap<>();
        try {
            Patient patient = PatientService.findByIdPatient(id);
            if (patient == null) {
                data.put("erreur", "Patient introuvable (ID : " + id + ").");
                mv.setAttribute(data);
                mv.setView("erreur"); 
                return mv;
            }
            data.put("patient", patient);
            mv.setAttribute(data);
            mv.setView("fichePatient"); 
        } catch (Exception e) {
            e.printStackTrace();
            data.put("erreur", "Erreur lors du chargement de la fiche : " + e.getMessage());
            mv.setAttribute(data);
            mv.setView("erreur");
        }
        return mv;
    }
}