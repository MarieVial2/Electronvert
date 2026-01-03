package view;

import model.utilisateurs.Client;
import view.Menu;

import java.util.Scanner;

/*
 * @p1911799 Jounaid Mazni
 */

public class MenuClient {
    public MenuClient(Client session){
        this.actif = session;
        this.scanner = new Scanner(System.in);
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

        while(continuer){
            afficherMenu();
            System.out.println("Veuillez saisir votre choix : ");
            choix = scanner.nextInt();
            scanner.nextLine();
            if(choix == 1){ System.out.println("à coder");}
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
}
