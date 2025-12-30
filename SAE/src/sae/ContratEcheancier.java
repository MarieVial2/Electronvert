
package sae;

import java.time.LocalDate;

public class ContratEcheancier extends Contrat {

    private double mensualiteFixe = 30.0; // exemple de montant mensuel fixe

    public ContratEcheancier(int idContrat, LocalDate dateSouscription, String typeTarif, String modeFacturation) {
        super(idContrat, dateSouscription, Contrat.ECHEANCIER, typeTarif, modeFacturation);
    }

    @Override
    public double calculerFacture(Releve releve) {
        // Pour simplifier : retourne la mensualité fixe
        // La régularisation sera ajoutée sur la 12ème facture
        return mensualiteFixe;
    }

    public double getMensualiteFixe() { return mensualiteFixe; }
    public void setMensualiteFixe(double mensualiteFixe) { this.mensualiteFixe = mensualiteFixe; }
}
