package controller;

import data.Persistance;
import model.utilisateurs.Entreprise;


/**
 * Contrôleur responsable de la gestion des administrateurs.
 * Gère la logique métier liée aux opérations sur les administrateurs
 * (ajout, vérification d'unicité).
 * Fait le lien entre la couche View et la couche Data (Persistance).
 *
 * @author Jounaid Mazni
 */

public class AdminController {
    
    private Persistance persistance;
    
    public AdminController(Persistance persistance) {
        this.persistance = persistance;
    }
    /**
     * Ajoute un nouvel administrateur dans le système.
     * Vérifie d'abord l'unicité de l'email avant de créer l'administrateur.
     * @author Jounaid Mazni
     */
    public Entreprise ajouterAdministrateur(String nom, String prenom, String email, int motDePasseHash) {
        Entreprise nouvelAdmin = null;
        if(!persistance.AdminUnique(email)) {
            nouvelAdmin = new Entreprise(nom, prenom, email, motDePasseHash);
            persistance.ajouterAdministrateur(nouvelAdmin);
            System.out.println("Inscription réussie en tant qu'administrateur !");
        }
        else{
            System.out.println("Echec Inscription cette administrateur existe deja!");
        }
        return nouvelAdmin;
    }
}
