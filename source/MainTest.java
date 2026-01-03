


import java.time.LocalDate;
import model.contrat.Contrat;
import model.contrat.ContratClassique;
import model.contrat.ContratEcheancier;
import model.releve.Releve;
import model.releve.ReleveClassique;
import model.releve.ReleveHPHC;

public class MainTest {

    public static void main(String[] args) {

        System.out.println("===== TEST SYSTEME FACTURATION ELECTRICITE COMBINÉ =====");

        /* ========================= */
        /* Contrat Classique - Ancien locataire */
        /* ========================= */
        Releve releveC1 = new ReleveClassique("mail", LocalDate.of(2025, 1, 1), 1000);
        Releve releveC2 = new ReleveClassique("mail", LocalDate.of(2025, 2, 1), 1200);
        Releve releveC3 = new ReleveClassique("mail", LocalDate.of(2025, 3, 1), 1350);

        Contrat contratClassique1 = new ContratClassique(LocalDate.of(2025, 1, 1), Contrat.PLEIN);

        System.out.println("\n--- Contrat Classique : Ancien locataire ---");
        System.out.println(contratClassique1);

        double facture = contratClassique1.calculerFacture(releveC2, releveC1);
        System.out.println("Février : Consommation = " + releveC2.getConsommationPleine(releveC1) + " kWh, Facture = " + facture + " €");

        facture = contratClassique1.calculerFacture(releveC3, releveC2);
        System.out.println("Mars : Consommation = " + releveC3.getConsommationPleine(releveC2) + " kWh, Facture = " + facture + " €");

        /* ========================= */
        /* Contrat Classique - Nouveau locataire */
        /* ========================= */
        Contrat contratClassique2 = new ContratClassique(LocalDate.of(2025, 3, 2), Contrat.PLEIN);

        Releve releveC4 = new ReleveClassique("mail", LocalDate.of(2025, 4, 1), 1500);

        System.out.println("\n--- Contrat Classique : Nouveau locataire ---");
        System.out.println(contratClassique2);

        facture = contratClassique2.calculerFacture(releveC4, releveC3);
        System.out.println("Avril : Consommation = " + releveC4.getConsommationPleine(releveC3) + " kWh, Facture = " + facture + " €");

        /* ========================= */
        /* Contrat Échéancier HP/HC */
        /* ========================= */
        Releve releveHP1 = new ReleveHPHC("mail", LocalDate.of(2025, 1, 1), 800, 400);
        Releve releveHP2 = new ReleveHPHC("mail", LocalDate.of(2025, 2, 1), 950, 520);
        Releve releveHP3 = new ReleveHPHC("mail", LocalDate.of(2025, 3, 1), 1100, 650);
        Releve releveHP4 = new ReleveHPHC("mail", LocalDate.of(2025, 4, 1), 1250, 780);

        Contrat contratEcheancier = new ContratEcheancier(LocalDate.of(2025, 1, 1), Contrat.HP_HC, 50.0);

        System.out.println("\n--- Contrat Échéancier HP/HC ---");
        System.out.println(contratEcheancier);

        double factureRegul;

        factureRegul = contratEcheancier.calculerFacture(releveHP2, releveHP1);
        System.out.println("Février : Plein = " + releveHP2.getConsommationPleine(releveHP1)
                + " kWh, Creuse = " + releveHP2.getConsommationCreuse(releveHP1)
                + " kWh, Facture régul = " + factureRegul + " €");

        factureRegul = contratEcheancier.calculerFacture(releveHP3, releveHP2);
        System.out.println("Mars : Plein = " + releveHP3.getConsommationPleine(releveHP2)
                + " kWh, Creuse = " + releveHP3.getConsommationCreuse(releveHP2)
                + " kWh, Facture régul = " + factureRegul + " €");

        factureRegul = contratEcheancier.calculerFacture(releveHP4, releveHP3);
        System.out.println("Avril : Plein = " + releveHP4.getConsommationPleine(releveHP3)
                + " kWh, Creuse = " + releveHP4.getConsommationCreuse(releveHP3)
                + " kWh, Facture régul = " + factureRegul + " €");

        System.out.println("\n===== FIN DES TESTS =====");
    }
}
