package controller;

import data.Persistance;
import model.utilisateurs.Entreprise;
import model.utils.Validation;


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
     * 
        * @param nom Le nom du client
        * @param prenom Le prénom du client
        * @param email l'email du client
        * @param motDePasse le mot de passe du client
        * @return Client le client créé ou null si erreur de saisie
        
     */
    public Entreprise ajouterAdministrateur(String nom, String prenom, String email, int motDePasseHash) {
        Entreprise nouvelAdmin = null;
        if (Validation.verifierDonneesUtilisateur(email, nom, prenom)){
            if(!persistance.AdminUnique(email)) {
                nouvelAdmin = new Entreprise(nom, prenom, email, motDePasseHash);
                persistance.ajouterAdministrateur(nouvelAdmin);
                System.out.println("Inscription réussie en tant qu'administrateur !");
            }
            else{
                System.out.println("Echec Inscription cette administrateur existe deja!");
            }
        }
        
        return nouvelAdmin;
    }
}
