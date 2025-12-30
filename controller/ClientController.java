/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sae.controller;

import java.util.Date;
import sae.model.Client;

/**
 *
 * @author vialm
 */
public class ClientController {
    private int compteur = 0;
    public Client ajouterClient(String nom, String prenom, String email){
        Client nouveauClient = new Client(nom, prenom, email);
        compteur++;
        nouveauClient.setId(compteur);
        return nouveauClient;
    }
    
    public int compterClient() {
        return compteur;
    }
}
