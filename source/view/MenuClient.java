package view;

import controller.FactureController;
import data.Persistance;
import model.utilisateurs.Client;

import java.util.Scanner;

/**
 * Menu de l'espace personnel client.
 * Permet au client connecté de consulter ses factures, consommations,
 * paiements et de modifier ses préférences de facturation
 * @author Jounaid Mazni
 */

public class MenuClient {
    /**
     * Constructeur du menu client.
     * Initialise le menu avec le client connecté et l'instance de persistance.
     *
     * @author Jounaid Mazni
     */
    public MenuClient(Client session, Persistance persistance){
        this.actif = session;
        this.scanner = new Scanner(System.in);
        this.persistance = persistance;
        
    }
    /**
     * Affiche le menu de l'espace personnel client.
     * Présente les options disponibles : consultation de factures,
     * consommations, paiements et modification des préférences.
     * @author Jounaid Mazni
     */
    public void afficherMenu() {
        System.out.println("=== Espace personel : " + actif.getNom() + " " + actif.getPrenom() +" ===");
        System.out.println("1. Consulter factures");
        System.out.println("2. Consulter consommations");
        System.out.println("3. Consulter paiements");
        System.out.println("4. Changer mode de facturation");
        System.out.println("5. Changer offre tarifaire");
        System.out.println("0. Quitter");
    }
    /**
     * Démarre la boucle principale du menu client.
     * Génère d'abord les factures pour ce client, puis affiche le menu
     * et traite les choix de l'utilisateur jusqu'à la déconnexion
     * @author Jounaid Mazni
     * @author marie vial
     */
    public void demarrer(){
        boolean continuer = true;
        FactureController factureController = new FactureController(persistance);
        factureController.genererFacture();

        while(continuer){
            afficherMenu();
            System.out.println("Veuillez saisir votre choix : ");
            choix = scanner.nextInt();
            scanner.nextLine();
            System.out.println(this.actif.getEmail());
            if(choix == 1){ factureController.consulterFacture(this.actif.getEmail());}
            else if(choix == 2){ System.out.println("à coder");}
            else if(choix == 3){ System.out.println("à coder");}
            else if(choix == 4){ System.out.println("à coder");}
            else if(choix == 5){ System.out.println("à coder");}
            else if(choix == 0){
                continuer = false;
                System.out.println("Retour Menu Principale \n");
            }
            else {
                System.out.println("Choix invalide. Veuillez réessayer.");
            }
        }


    }
    private Client actif;
    private Scanner scanner;
    private int choix;
    private Persistance persistance;
}
