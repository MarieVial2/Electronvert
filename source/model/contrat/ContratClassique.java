
package model.contrat;

import java.time.LocalDate;
import model.releve.Releve;


public class ContratClassique extends Contrat {

    public ContratClassique(LocalDate dateSouscription, String typeTarif) {
        super(dateSouscription, Contrat.CLASSIQUE, typeTarif, Contrat.MENSUEL); // modeFacturation = Mensuel
    }

    @Override
    public double calculerFacture(Releve releve, Releve relevePrecedent) {
        if (getTypeTarif().equals(Contrat.PLEIN)) {
            return releve.getConsommationPleine(relevePrecedent) * getTarifKWhPlein();
        }
        return releve.getConsommationPleine(relevePrecedent) * getTarifKWhPlein()
             + releve.getConsommationCreuse(relevePrecedent) * getTarifKWhCreuse();
    }

    private double getTarifKWhPlein() { return 0.15; }
    private double getTarifKWhCreuse() { return 0.10; }
}

