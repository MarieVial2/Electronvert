package view;

import controller.ClientController;
import java.util.Scanner;

import model.utilisateurs.Client;
import model.utilisateurs.Entreprise;

/**
 * Classe abstraite représentant le menu principal de l'application.
 * Gère l'affichage et les interactions utilisateur pour la connexion et l'inscription.
 *
 * @p1911799 Jounaid Mazni
 */

public class Menu {


    public Menu() {
        this.scanner = new Scanner(System.in);
        this.clientController = new ClientController();
    }

    public void afficherMenu() {
        System.out.println("=== Electron vert ===");
        System.out.println("1. Connexion");
        System.out.println("2. Inscription");
        System.out.println("0. Quitter");
    }


    public void demarrer() {
        boolean continuer = true;
        while (continuer) {
            afficherMenu();
            System.out.println("Veuillez saisir votre choix :\n");
            choix = scanner.nextInt();
            scanner.nextLine();
            if (choix == 1) {
                clear();
                Connexion();
            } else if (choix == 2) {
                clear();
                Inscription();
            } else if (choix == 0) {
                continuer = false;
                System.out.println("fin de service");
            }
            else {
                System.out.println("Choix invalide. Veuillez réessayer.");
            }
        }}

    public void Connexion() {
        System.out.println("=== Connexion ===\n");
        System.out.println("Veuillez entrer votre email : \n");
        String email = scanner.nextLine();
        System.out.println("Veuillez entrer votre mot de passe : \n");
        String motDePasse = scanner.nextLine();
        clear();
        data.authentification(email, motDePasse);
    }

    private void clear() {
        for (int i = 0; i < 15; i++) {
            System.out.println("\n");
        }
    }

    public void Inscription() {
        System.out.println("=== Inscription ===\n");
        System.out.println("Veuillez entrer votre nom : \n");
        String nom = scanner.nextLine();
        System.out.println("Veuillez entrer votre prénom : \n");
        String prenom = scanner.nextLine();
        System.out.println("Veuillez entrer votre email : \n");
        String email = scanner.nextLine();
        System.out.println("Veuillez entrer votre mot de passe : \n");
        String motDePasse = scanner.nextLine();
        System.out.println("Vous êtes client ou administrateur ? : \n");
        System.out.println("1. Client\n2. Administrateur\n");
        int typeUtilisateur = scanner.nextInt();
        this.scanner.nextLine();
        clear();
        if (typeUtilisateur == 1) {
            Client nouveauClient = clientController.ajouterClient(nom, prenom, email, motDePasse);
            System.out.println("Inscription réussie du client :" + nouveauClient );
            Client nouveauClient = new Client(nom, prenom, email, motDePasse.hashCode());
            /*data.ajouterClient(nouveauClient);
            data.sauvegarder();*/
            System.out.println("Inscription réussie en tant que client !");
        } else if (typeUtilisateur == 2) {
            /*Entreprise nouvelleEntreprise = new Entreprise(nom, prenom, email, motDePasse.hashCode());
            data.ajouterAdministrateur(nouvelleEntreprise);
            data.sauvegarder();*/
            System.out.println("Inscription réussie en tant qu'administrateur !");
        } else {
            System.out.println("Type d'utilisateur invalide. Veuillez réessayer.");
        }
    }


    private Scanner scanner;
    private int choix;
    private String email;
    private String motDePasse;
    private ClientController clientController;
}