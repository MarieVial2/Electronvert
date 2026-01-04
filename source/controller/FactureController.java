/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import data.Persistance;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import model.facture.Facture;
import model.releve.Releve;
import model.releve.ReleveClassique;

/**
 * Controller de Facture. 
 * @author p2510730 Marie Vial
 */
public class FactureController {
    private int compteur = 1;
    private Persistance persistance;
    
/**
 * Constructeur de Facture. Une persistance à passer dans le constructeur pour garder la même instance de Persistance sur le projet
 * @author p2510730 Marie Vial
 */
    public FactureController(Persistance persistance){
        this.persistance = persistance;
    }
    
/**
 * Récupère les relevés de la persistance dans une Hashmap et les place dans une Liste pour pouvoir faire un tri 
 * par mail puis par date. 
 * Parcourir tous les relevés, comparer la différence de consommation d’un mois à l'autre puis enfin, générer une facture.
 * @author p2510730 Marie Vial
 */
    public void genererFacture(){
        HashMap<String, Releve> releves = persistance.getReleves();
        List<Releve> liste = new ArrayList<Releve>(releves.values());
        //Je choisis cette notation pour éviter d'avoir à redéfinir le comparateur. 
        //Ici cela trie la liste par email, et si l’email est le même, trie par date.
        
        liste.sort(Comparator.comparing(Releve::getEmail).thenComparing(Releve::getDateReleve)); 
        
        String email = "";
        double montantTotal = 0;
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy/MM/dd");
        LocalDate date = LocalDate.parse("1991/01/01", formatter);
        

        for (Releve releve : liste){
            
            if (email.equals(releve.getEmail())){
                LocalDate dateUnMoisAvant = releve.getDateReleve().minusMonths(1);
                    
                if (dateUnMoisAvant.equals(date)){
                   Releve ancienReleve = new ReleveClassique(email, date, montantTotal);
                    double difference = releve.getConsommationPleine(ancienReleve);
                    ajouterFacture(email, difference);
                    montantTotal = montantTotal + difference;
                }
            }
            email = releve.getEmail();
            date = releve.getDateReleve();
            
        }
        
    }
    
 /**
 * Créé une facture en lui attribuant un Id s'incrémentant avec un compteur à chaque nouvelle facture. 
 * Puis, appel à la méthode ajouterFacture() de la persistance pour l'ajouter à la HashMap
 * @param email l'email du client
 * @param montantTotal le montant de la facture à ajouter
 * @return la facture créée au sein de la méthode
 * @author p2510730 Marie Vial
 */
    public Facture ajouterFacture(String email, double montantTotal){
        Facture facture = new Facture(email, montantTotal);
        compteur++;
        facture.setId(compteur);
        persistance.ajouterFacture(facture);
        return facture;
    }
    
 /**
 * Methode qui affiche toutes les factures d'un client en les récupérant de la HashMap de la persistance.
 * @param email l'email du client
 * @author p2510730 Marie Vial
 */
    public void consulterFacture(String email) {
        HashMap<String, Facture> factures = persistance.getFactures();
        for (Facture facture: factures.values()) {
            if (facture.getEmail().equals(email)) {
                System.out.println("------");
                System.out.println(facture);
            }
        }
    }
    
    
    
}
