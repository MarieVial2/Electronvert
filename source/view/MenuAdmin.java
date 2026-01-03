package view;

import view.Menu;

import model.utilisateurs.Client;
import model.utilisateurs.Entreprise;

import java.util.Scanner;

/*
 * @p1911799 Jounaid Mazni
 */

public class MenuAdmin {
    public MenuAdmin(Entreprise session) {
        this.actif = session;
        this.scanner = new Scanner(System.in);
        this.menu = new Menu();

    }
    public void afficherMenu() {
        System.out.println("=== Espace personel : " + actif.getNom() + " " + actif.getPrenom() +" ===");
        System.out.println("1. Création client/admin");
        System.out.println("2. Modification client");
        System.out.println("3. Clôture de contrat");
        System.out.println("4. Relance");
        System.out.println("5. Suivi");
        System.out.println("0. Quitter");
    }

    public void demarrer(){
        boolean continuer = true;

        while(continuer){
            afficherMenu();
            System.out.println("Veuillez saisir votre choix : ");
            choix = scanner.nextInt();
            scanner.nextLine();
            if(choix == 1){ menu.Inscription();}
            else if(choix == 2){ System.out.println("à coder"); }
            else if(choix == 3){ System.out.println("à coder"); }
            else if(choix == 4){ System.out.println("à coder"); }
            else if(choix == 5){ System.out.println("à coder"); }
            else if(choix == 0){
                continuer = false;
                System.out.println("Retour Menu Principale \n");
            }
            else{
                System.out.println("Choix invalide. Veuillez réessayer.");}
        }
        }



    private Entreprise actif;
    private Scanner scanner;
    private int choix;
    private Menu menu;
}
