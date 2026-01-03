package view;

import controller.FactureController;
import data.Persistance;
import model.utilisateurs.Client;

import java.util.Scanner;

/*
 * @p1911799 Jounaid Mazni
 */

public class MenuClient {
    public MenuClient(Client session, Persistance persistance){
        this.actif = session;
        this.scanner = new Scanner(System.in);
        this.persistance = persistance;
        
    }
    public void afficherMenu() {
        System.out.println("=== Espace personel : " + actif.getNom() + " " + actif.getPrenom() +" ===");
        System.out.println("1. Consulter factures");
        System.out.println("2. Consulter consommations");
        System.out.println("3. Consulter paiements");
        System.out.println("4. Changer mode de facturation");
        System.out.println("5. Changer offre tarifaire");
        System.out.println("0. Quitter");
    }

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
