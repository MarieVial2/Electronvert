
package sae;

import java.time.LocalDate;

public class ContratClassique extends Contrat {

    public ContratClassique(LocalDate dateSouscription,
                            String typeTarif) {

        super(dateSouscription,
              Contrat.CLASSIQUE,      
              typeTarif,
              Contrat.MENSUEL);
    }

    @Override
    public double calculerFacture(Releve releve) {

        if (getTypeTarif().equals(Contrat.PLEIN)) {
            return releve.getConsommationPleine() * getTarifKWhPlein();
        }

        return releve.getConsommationPleine() * getTarifKWhPlein()
             + releve.getConsommationCreuse() * getTarifKWhCreuse();
    }

    // Tarifs simples (niveau SAE)
    private double getTarifKWhPlein() {
        return 0.15;
    }

    private double getTarifKWhCreuse() {
        return 0.10;
    }
}
