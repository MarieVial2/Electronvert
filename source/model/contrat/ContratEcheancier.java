
package model.contrat;

import java.time.LocalDate;
import model.releve.Releve;

public class ContratEcheancier extends Contrat {

    // Nombre de mensualités fixes
    private static final int NB_MENSUALITES = 11;

    // Montant d'une mensualité fixe
    private double montantMensualite;

    public ContratEcheancier(LocalDate dateSouscription,
                             String typeTarif,
                             double montantMensualite) {

        super(dateSouscription,
              Contrat.ECHEANCIER,
              typeTarif,
              Contrat.ECHEANCIER_11);

        this.montantMensualite = montantMensualite;
    }

    public double getMontantMensualite() {
        return montantMensualite;
    }

    public void setMontantMensualite(double montantMensualite) {
        this.montantMensualite = montantMensualite;
    }

    /**
     * Calcul de la facture de régularisation
     * (consommation réelle - sommes déjà payées)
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

    // Tarifs fixes simplifiés (niveau SAE)
    private double getTarifKWhPlein() {
        return 0.15;
    }

    private double getTarifKWhCreuse() {
        return 0.10;
    }
}

