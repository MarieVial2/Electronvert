
package model;

import java.time.LocalDate;

public class MainTest {

    public static void main(String[] args) {

        System.out.println("===== TEST SYSTEME FACTURATION ELECTRICITE =====");

        /* ========================= */
        /* Relevés CLASSIQUE (plein) */
        /* ========================= */
        Releve releve1 = new ReleveClassique(
                LocalDate.of(2025, 1, 1),
                1200
        );

        Releve releve2 = new ReleveClassique(
                LocalDate.of(2025, 2, 1),
                1350
        );

        /* ========================= */
        /* Contrat classique (mensuel) */
        /* ========================= */
        Contrat contratClassique = new ContratClassique(
                LocalDate.of(2025, 1, 1),
                Contrat.PLEIN
        );

        double factureClassique = contratClassique.calculerFacture(releve2, releve1);

        System.out.println("\n--- Contrat Classique ---");
        System.out.println(contratClassique);
        System.out.println("Consommation (kWh) : " + releve2.getConsommationPleine(releve1));
        System.out.println("Montant facture : " + factureClassique + " €");

        /* ========================= */
        /* Relevés HEURES PLEINES/CREUSES */
        /* ========================= */
        Releve releveHPHC1 = new ReleveHPHC(
                LocalDate.of(2025, 1, 1),
                800,   // plein
                400    // creuse
        );

        Releve releveHPHC2 = new ReleveHPHC(
                LocalDate.of(2025, 2, 1),
                950,
                520
        );

        /* ========================= */
        /* Contrat échéancier (11 mensualités) */
        /* ========================= */
        Contrat contratEcheancier = new ContratEcheancier(
                LocalDate.of(2025, 1, 1),
                Contrat.HP_HC,
                50.0   // montant d'une mensualité fixe
        );

        double factureRegul = contratEcheancier.calculerFacture(releveHPHC2, releveHPHC1);

        System.out.println("\n--- Contrat Échéancier ---");
        System.out.println(contratEcheancier);
        System.out.println("Consommation plein (kWh) : " + releveHPHC2.getConsommationPleine(releveHPHC1));
        System.out.println("Consommation creuse (kWh) : " + releveHPHC2.getConsommationCreuse(releveHPHC1));
        System.out.println("Facture de régularisation : " + factureRegul + " €");

        System.out.println("\n===== FIN DES TESTS =====");
    }
}
    

