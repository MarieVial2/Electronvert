/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import data.Persistance;
import java.util.Date;
import model.utilisateurs.Client;

/**
 *
 * @author vialm
 */
public class ClientController {
    private int compteur = 0;
    private Persistance persistance = new Persistance();
    public ClientController(Persistance persistance){this.persistance = persistance;}
    public Client ajouterClient(String nom, String prenom, String email, int motDePasse){
        Client nouveauClient = new Client(nom, prenom, email, motDePasse);
        compteur++;
        nouveauClient.setId(compteur);
        persistance.ajouterClient(nouveauClient);
        return nouveauClient;
    }
    
    public int compterClient() {
        return compteur;
    }
}
