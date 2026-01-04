
package model.releve;

import java.time.LocalDate;

/**
 * @author Changmei KE
 * 
 * Relevé de compteur pour un contrat heures pleines / heures creuses.
 * Le compteur fournit deux index cumulés : plein et creux.
 */

public class ReleveHPHC extends ReleveClassique {
     /** Index cumulatif en heures creuses */
    private final double indexCumulCreuse;
    
     /**
     * Constructeur d'un relevé HP/HC.
     *
     * @param dateReleve date du relevé
     * @param indexCumulPlein index cumulatif en heures pleines
     * @param indexCumulCreuse index cumulatif en heures creuses
     */
    public ReleveHPHC(String email, LocalDate dateReleve, double indexCumulPlein, double indexCumulCreuse) {
        super(email, dateReleve, indexCumulPlein);
        this.indexCumulCreuse = indexCumulCreuse;
    }

    /**
     * Calcule la consommation en heures creuses entre deux relevés.
     *
     * @param relevePrecedent relevé précédent
     * @return consommation en heures creuses
     */
    @Override
    public double getConsommationCreuse(Releve relevePrecedent) {
        if (relevePrecedent == null) return indexCumulCreuse;
        return indexCumulCreuse - ((ReleveHPHC) relevePrecedent).indexCumulCreuse;
    }

    @Override
    public String toString() {
        return "ReleveHPHC [[Client="+getEmail()+", date=" + getDateReleve() +
               ", indexCumulPlein=" + super.getConsommationPleine(null) +
               ", indexCumulCreuse=" + indexCumulCreuse + "]";
    }
}


