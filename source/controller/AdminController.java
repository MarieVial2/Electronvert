package controller;

import data.Persistance;
import model.utilisateurs.Entreprise;


/*
 * @author Jounaid Mazni
 */

public class AdminController {
    
    private Persistance persistance;
    
    public AdminController() {
        this.persistance = new Persistance();
    }
    
    public Entreprise ajouterAdministrateur(String nom, String prenom, String email, int motDePasseHash) {
        Entreprise nouvelAdmin = new Entreprise(nom, prenom, email, motDePasseHash);
        persistance.ajouterAdministrateur(nouvelAdmin);
        return nouvelAdmin;
    }
}
