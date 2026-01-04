/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import data.Persistance;
import model.utilisateurs.Client;
import model.utils.Validation;

/**
 * Controller de Client 
 * @author p2510730 Marie Vial
 */
public class ClientController {
    private Persistance persistance;
    
    /**
 * @param persistance on récupère l'instance de Persistance dans le constructeur
 * @author p2510730 Marie Vial
 */
    
    public ClientController(Persistance persistance){
        this.persistance = persistance;
    }
/**
 * Ajoute un nouveau client dans le système.
 * Valide la saisie des champs email, nom et prenom.
 * Vérifie l'unicité de l'email avant de créer le client.
 * Si l'email existe déjà, affiche un message d'erreur et retourne null.
 * Sinon, crée le client, lui attribue un identifiant, le sauvegarde et affiche un message de succès.
 * @author jounam
 * @author Marie Vial
 * @param nom Le nom du client
 * @param prenom Le prénom du client
 * @param email l'email du client
 * @param motDePasse le mot de passe du client
 * @return Client le client créé ou null si erreur de saisie
 */
 public Client ajouterClient(String nom, String prenom, String email, int motDePasse){
     Client nouveauClient = null;
     if (Validation.verifierDonneesUtilisateur(email, nom, prenom)){
        if(!persistance.ClientUnique(email)) {
            nouveauClient = new Client(nom, prenom, email, motDePasse);            
            persistance.ajouterClient(nouveauClient);
            System.out.println("Inscription réussie en tant que client !");
        }
        else{
            System.out.println("Echec inscription le client existe deja !");
        }
        
     } 
     return nouveauClient;
    }    
    
/**
 * Une méthode permettant de retourner le nombre de Clients dans la HashMap
 * @return la taille de la HashMap
 * @author Marie Vial
 */ 
 
    public int compterClient() {
        return persistance.getClients().size();
    }
}
