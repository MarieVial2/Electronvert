package view;

import data.Persistance;

import model.contrat.TypeContrat;
import model.utilisateurs.Client;
import model.utilisateurs.Entreprise;

import java.time.LocalDate;
import java.util.Date;
import java.util.Scanner;

/**
 * Menu de l'espace personnel administrateur.
 * Permet à l'administrateur connecté de créer des comptes, modifier les clients.
 *
 * @author Jounaid Mazni
 */

public class MenuAdmin {


    /**
     * Constructeur du menu administrateur.
     * Initialise le menu avec l'administrateur connecté et l'instance de persistance.
     * @author Jounaid Mazni
     */
    public MenuAdmin(Entreprise session, Persistance persistance) {
        this.actif = session;
        this.scanner = new Scanner(System.in);
        this.menu = new Menu();
        this.persistance = persistance;
    }

    /**
     * Affiche le menu de l'espace personnel administrateur.
     * Présente les options disponibles : création de comptes, modification,
     * relances et suivi.
     * @author Jounaid Mazni
     */
    public void afficherMenu() {
        System.out.println("=== Espace personel : " + actif.getNom() + " " + actif.getPrenom() +" ===");
        System.out.println("1. Création client/admin");
        System.out.println("2. Modification client");
        System.out.println("3. Relance");
        System.out.println("4. Suivi");
        System.out.println("0. Quitter");
    }
    /**
    * Démarre la boucle principale du menu administrateur.
    * Affiche le menu et traite les choix de l'administrateur jusqu'à la déconnexion.
    * @author Jounaid Mazni
    */
    public void demarrer(){
        boolean continuer = true;

        while(continuer){
            afficherMenu();
            System.out.println("Veuillez saisir votre choix : ");
            choix = scanner.nextInt();
            scanner.nextLine();
            if(choix == 1){ menu.Inscription();}
            else if(choix == 2){
                System.out.println("veuillez saisir le mail de l'utilisateur :");
                email = scanner.nextLine();
                System.out.println("Que voulez-vous modifier ?");
                System.out.println("1.Type de contrat");
                System.out.println("2.Mettre à jour date de souscription");
                System.out.println("3.Mettre fin au contrat");
                choix2 = scanner.nextInt();
                scanner.nextLine();
                Client client = persistance.getClient(email);
                if (choix2==1){
                    System.out.println("Veuillez saisir un nom :");
                    String nom = scanner.nextLine();
                    System.out.println("Veuillez saisir un Tarif :");
                    double tarif = scanner.nextDouble();
                    TypeContrat typeContrat = new TypeContrat();
                    typeContrat.setNom(nom);
                    typeContrat.setTarif(tarif);
                    client.setTypeContrat(typeContrat);
                } else if (choix2 == 2) {
                    client.setDateSouscription(LocalDate);
                } else if (choix2 == 3) {
                    client.setDateFinContrat(LocalDate);
                }
                else {
                    System.out.println("Choix invalide. Veuillez réessayer.");}
                }

            else if(choix == 3){ System.out.println("Fonctionnalité indisponible. Merci de votre compréhension."); }
            else if(choix == 4){ System.out.println("Fonctionnalité indisponible. Merci de votre compréhension."); }
            else if(choix == 0){
                continuer = false;
                System.out.println("Retour Menu Principal \n");
            }
            else{
                System.out.println("Choix invalide. Veuillez réessayer.");}
        }
        }


    private Date LocalDate;

    private Entreprise actif;
    private Scanner scanner;
    private int choix;
    private int choix2;
    private Menu menu;
    private String email;
    private Persistance persistance;
}
