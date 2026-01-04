
package model.releve;

import java.time.LocalDate;

/**
 * @author Changmei KE
 * 
 * Relevé de compteur pour un contrat à tarif plein.
 * Le compteur fournit un index cumulatif unique.
 */

public class ReleveClassique extends Releve {
    /** Index cumulatif en tarif plein */
    private final double indexCumulPlein;

    /**
     * Constructeur d'un relevé classique.
     *
     * @param dateReleve date du relevé
     * @param indexCumulPlein index cumulatif du compteur
     */
    public ReleveClassique(String email, LocalDate dateReleve, double indexCumulPlein) {
        super(email, dateReleve);
        this.indexCumulPlein = indexCumulPlein;
    }

    /**
     * Calcule la consommation en tarif plein entre deux relevés.
     *
     * @param relevePrecedent relevé précédent
     * @return consommation en kWh
     */
    @Override
    public double getConsommationPleine(Releve relevePrecedent) {
        if (relevePrecedent == null) return indexCumulPlein;
        return indexCumulPlein - ((ReleveClassique) relevePrecedent).indexCumulPlein;
    }

    /**
     * Pas de consommation en heures creuses pour un contrat classique.
     *
     * @param relevePrecedent relevé précédent
     * @return 0
     */
    @Override
    public double getConsommationCreuse(Releve relevePrecedent) {
        return 0;
    }

    @Override
    public String toString() {
        return "ReleveClassique [Client="+getEmail()+", date=" + getDateReleve() +
               ", indexCumulPlein=" + indexCumulPlein + "]";
    }
}

