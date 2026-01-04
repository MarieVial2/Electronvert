
package model.contrat;

import java.time.LocalDate;
import model.releve.Releve;

/**
 * @author Changmei KE
 * 
 * Contrat classique d'électricité.
 * <p>
 * La facturation est mensuelle et basée uniquement
 * sur la consommation réelle entre deux relevés.
 * </p>
 */

public class ContratClassique extends Contrat {

    public ContratClassique(LocalDate dateSouscription, String typeTarif) {
        super(dateSouscription, Contrat.CLASSIQUE, typeTarif, Contrat.MENSUEL); // modeFacturation = Mensuel
    }

    
     /**
     * Calcule le montant de la facture mensuelle
     * à partir du relevé courant et du relevé précédent.
     *
     * @param releve relevé courant du compteur
     * @param relevePrecedent relevé précédent
     * @return montant de la facture
     */
    @Override
    public double calculerFacture(Releve releve, Releve relevePrecedent) {
        if (getTypeTarif().equals(Contrat.PLEIN)) {
            return releve.getConsommationPleine(relevePrecedent) * getTarifKWhPlein();
        }
        return releve.getConsommationPleine(relevePrecedent) * getTarifKWhPlein()
             + releve.getConsommationCreuse(relevePrecedent) * getTarifKWhCreuse();
    }

    
     /**
     * Tarif du kWh en heures pleines.
     *
     * @return prix du kWh plein
     */
    private double getTarifKWhPlein() { return 0.15; }
    
     /**
     * Tarif du kWh en heures creuses.
     *
     * @return prix du kWh creux
     */
    private double getTarifKWhCreuse() { return 0.10; }
}

