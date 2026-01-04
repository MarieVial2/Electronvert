package view;

import java.util.Scanner;

import controller.ClientController;
import controller.AdminController;
import controller.FactureController;
import controller.ReleveController;
import data.Persistance;
import model.utilisateurs.Client;
import model.utilisateurs.Entreprise;

/**
 * Menu principal de l'application ElectronVert.
 * Gère l'affichage et les interactions utilisateur pour la connexion et l'inscription.
 * Point d'entrée de l'interface utilisateur, permet de naviguer vers les espaces
 * client ou administrateur après authentification.
 * @author  Jounaid Mazni
 */

public class Menu {

    /**
     * Constructeur du menu principal.
     * Initialise le scanner pour les entrées utilisateur, charge les données
     * depuis les fichiers via Persistance, et instancie tous les contrôleurs
     * nécessaires au fonctionnement de l'application.
     *
     * @author Jounaid Mazni
     */
    public Menu() {
        this.scanner = new Scanner(System.in);
        this.data = new Persistance();
        this.adminData = new AdminController(data);
        this.clientData = new ClientController(data);
        this.factureData = new FactureController(data);
        this.releveData = new ReleveController(data);
    }

    /**
     * Affiche le menu principal de l'application.
     * Présente les options disponibles : connexion, inscription et quitter.
     *
     * @author Jounaid Mazni
     */
    public void afficherMenu() {
        System.out.println("=== Electron vert ===");
        System.out.println("1. Connexion");
        System.out.println("2. Inscription");
        System.out.println("0. Quitter");
    }

    /**
     * Démarre la boucle principale du menu.
     * Affiche le menu et traite les choix de l'utilisateur jusqu'à ce qu'il
     * décide de quitter l'application.
     * @author Jounaid Mazni
     */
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
    /**
     * Gère le processus de connexion d'un utilisateur.
     * Demande l'email et le mot de passe, puis délègue l'authentification
     * à la classe Persistance qui redirigera vers MenuClient ou MenuAdmin
     * selon le type d'utilisateur.
     * @author Jounaid Mazni
     */
    public void Connexion() {
        System.out.println("=== Connexion ===\n");
        System.out.println("Veuillez entrer votre email : \n");
        String email = scanner.nextLine();
        System.out.println("Veuillez entrer votre mot de passe : \n");
        String motDePasse = scanner.nextLine();
        clear();
        data.authentification(email, motDePasse);
    }
    /**
     * Efface la console en affichant plusieurs lignes vides.
     * Améliore la lisibilité de l'interface utilisateur en séparant
     * visuellement les différentes étapes de navigation.
     * @author Jounaid Mazni
     */
    private void clear() {
        for (int i = 0; i < 15; i++) {
            System.out.println("\n");
        }
    }

    /**
     * Gère le processus d'inscription d'un nouvel utilisateur.
     * Demande les informations nécessaires (nom, prénom, email, mot de passe)
     * et le type d'utilisateur (client ou administrateur).
     * Délègue la création du compte au contrôleur approprié selon le type choisi.
     * @author Jounaid Mazni
     */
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
            clientData.ajouterClient(nom, prenom, email, motDePasse.hashCode());
        } else if (typeUtilisateur == 2) {
            adminData.ajouterAdministrateur(nom, prenom, email, motDePasse.hashCode());

        } else {
            System.out.println("Type d'utilisateur invalide. Veuillez réessayer.");
        }
    }


    private Scanner scanner;
    private int choix;
    private String email;
    private String motDePasse;
    private Persistance data;
    private ClientController clientData;
    private AdminController adminData;
    private FactureController factureData;
    private ReleveController releveData;
}