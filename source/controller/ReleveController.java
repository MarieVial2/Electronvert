
package controller;

import data.Persistance;
import java.util.HashMap;
import model.releve.Releve;

/**
 * 
 * @author Marie Vial
 */
public class ReleveController {
    private Persistance persistance;
    
    
    public ReleveController(Persistance persistance){
        this.persistance = persistance;
    }
    
    /**
     * Méthode permettant de charger les relevés et d'afficher les relevés
     */
    public void consulterReleve(){
       
        persistance.chargerReleve();
        HashMap<String, Releve> releves = persistance.getReleves();
        for (String identifiant : releves.keySet()) {
            Releve releve = releves.get(identifiant);
            System.out.println(releve);
        }
    }
}
