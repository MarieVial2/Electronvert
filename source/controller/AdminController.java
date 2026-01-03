package controller;

import data.Persistance;
import model.utilisateurs.Entreprise;


/*
 * @author Jounaid Mazni
 */

public class AdminController {
    
    private Persistance persistance;
    
    public AdminController(Persistance persistance) {
        this.persistance = persistance;
    }
    
    public Entreprise ajouterAdministrateur(String nom, String prenom, String email, int motDePasseHash) {
        Entreprise nouvelAdmin = new Entreprise(nom, prenom, email, motDePasseHash);
        persistance.ajouterAdministrateur(nouvelAdmin);
        return nouvelAdmin;
    }
}
