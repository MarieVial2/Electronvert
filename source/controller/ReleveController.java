
package controller;

import data.Persistance;
import java.util.HashMap;
import model.releve.Releve;
import model.releve.ReleveClassique;

/**
 * Controller des Relevés
 * @author Marie Vial
 */
public class ReleveController {
    private Persistance persistance;
 /**
 * Constructeur des Relevés avec une persistance passée dans le constructeur pour maintenir une seule instance de Persistance dans le projet
 * @author Marie Vial
 */
    
    public ReleveController(Persistance persistance){
        this.persistance = persistance;
    }
    
    /**
     * Méthode permettant de charger les relevés et d'afficher les relevés
     * @param email L'email du client
     */
    public void consulterReleve(String email){
       
        HashMap<String, Releve> releves = persistance.getReleves();
        for (String identifiant : releves.keySet()) {
            ReleveClassique releve = (ReleveClassique) releves.get(identifiant);
            if (releve.getEmail().equals(email)) {
                System.out.println(releve);
            }
        }
    }
}
