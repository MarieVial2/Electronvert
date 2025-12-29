
package sae;

import java.time.LocalDate;

public class ContratClassique extends Contrat {

    public ContratClassique(int idContrat, LocalDate dateSouscription, String typeTarif, String modeFacturation) {
        super(idContrat, dateSouscription, Contrat.CLASSIQUE, typeTarif, modeFacturation);
    }

    @Override
    public double calculerFacture(Releve releve) {
        if (getTypeTarif().equals(Contrat.PLEIN)) {
            return releve.getConsommationPleine() * getTarifKWhPlein();
        } else { // HP/HC
            return releve.getConsommationPleine() * getTarifKWhPlein() +
                   releve.getConsommationCreuse() * getTarifKWhCreuse();
        }
    }

    // Exemple simple : tarifs fixes (peuvent être modifiés)
    private double getTarifKWhPlein() { return 0.15; }   // 0,15€ par kWh
    private double getTarifKWhCreuse() { return 0.10; } // 0,10€ par kWh
}




