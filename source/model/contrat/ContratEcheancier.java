
package model.contrat;

import java.time.LocalDate;
import model.releve.Releve;

/**
 * @author Changmei KE
 * 
 * Contrat à échéancier.
 * <p>
 * Le client paie des mensualités fixes pendant l'année,
 * puis une facture de régularisation est calculée à partir
 * de la consommation réelle.
 * </p>
 */
public class ContratEcheancier extends Contrat {

    /** Nombre de mensualités fixes avant régularisation */
    private static final int NB_MENSUALITES = 11;

    /** Montant d'une mensualité fixe */
    private double montantMensualite;
    
     /**
     * Crée un contrat à échéancier.
     *
     * @param dateSouscription date de souscription du contrat
     * @param typeTarif type de tarif (PLEIN ou HP_HC)
     * @param montantMensualite montant d'une mensualité
     */

    public ContratEcheancier(LocalDate dateSouscription,
                             String typeTarif,
                             double montantMensualite) {

        super(dateSouscription,
              Contrat.ECHEANCIER,
              typeTarif,
              Contrat.ECHEANCIER_11);

        this.montantMensualite = montantMensualite;
    }

    
    /**
     * Retourne le montant d'une mensualité.
     *
     * @return montant de la mensualité
     */
    public double getMontantMensualite() {
        return montantMensualite;
    }

     /**
     * Modifie le montant de la mensualité.
     *
     * @param montantMensualite nouveau montant
     */
    public void setMontantMensualite(double montantMensualite) {
        this.montantMensualite = montantMensualite;
    }

    /**
     * Calcule la facture de régularisation.
     * <p>
     * La facture correspond à :
     * consommation réelle - sommes déjà payées
     * </p>
     *
     * @param releve relevé courant du compteur
     * @param relevePrecedent relevé précédent
     * @return montant de la facture de régularisation
     */
    @Override
    public double calculerFacture(Releve releve, Releve relevePrecedent) {

        double montantConsommation;

        if (getTypeTarif().equals(Contrat.PLEIN)) {
            montantConsommation = releve.getConsommationPleine(relevePrecedent) * getTarifKWhPlein();
        } else {
            montantConsommation = releve.getConsommationPleine(relevePrecedent) * getTarifKWhPlein()
                                + releve.getConsommationCreuse(relevePrecedent) * getTarifKWhCreuse();
        }

        // Somme déjà payée par le client
        double totalDejaPaye = NB_MENSUALITES * montantMensualite;

        // Montant de la facture de régularisation
        return montantConsommation - totalDejaPaye;
    }

     /**
     * Tarif du kWh en heures pleines.
     *
     * @return prix du kWh plein
     */
    private double getTarifKWhPlein() {
        return 0.15;
    }

    /**
     * Tarif du kWh en heures creuses.
     *
     * @return prix du kWh creux
     */
    private double getTarifKWhCreuse() {
        return 0.10;
    }
}

