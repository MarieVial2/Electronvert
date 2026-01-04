package data;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import model.utilisateurs.Client;
import model.utilisateurs.Entreprise;
import view.MenuAdmin;
import view.MenuClient;


import java.io.*;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

import java.util.HashMap;
import model.facture.Facture;
import model.releve.Releve;
import model.releve.ReleveClassique;

/**
 * Classe responsable de la persistance des données.
 *   Gère la sauvegarde et le chargement des clients et administrateurs
 *   depuis des fichiers texte.
 *
 * @author Jounaid Mazni
 */

public class Persistance {

    /**
     * Constructeur de la classe Persistance.
     * Initialise les HashMap et charge automatiquement toutes les données
     * depuis les fichiers texte (clients, administrateurs, relevés).
     * Si les fichiers n'existent pas, les HashMap restent vides.
     *
     * @author Jounaid Mazni
     */
    public Persistance() {
        clients = new HashMap<>();
        administrateur = new HashMap<>();
        this.chargerClients();
        this.chargerAdmins();
        releves = new HashMap<>();
        factures = new HashMap<>();
        this.chargerReleve();
        

    }
    /**Ajoute un client dans la HashMap
     * @author Jounaid Mazni
     */
    public void ajouterClient(Client client) {
        clients.put(client.getEmail(), client);
        this.sauvegarder();
    }
    /**Ajoute un administrateur dans la HashMap
     * @author Jounaid Mazni
     */
    public void ajouterAdministrateur(Entreprise admin){
        administrateur.put(admin.getEmail(), admin);
        this.sauvegarder();
    }

    /**Ajoute une facture dans HashMap
     * @author Jounaid Mazni
     * @author Marie Vial
     */
    public void ajouterFacture(Facture facture){
        factures.put(String.valueOf(facture.getId()), facture);
        this.sauvegarder();
    }

    /**
     * Charge tous les clients depuis le fichier db/clients.txt.
     * Format attendu : email|nom|prenom|motDePasseHash
     * Si le fichier n'existe pas, la méthode ne fait rien.
     * En cas d'erreur de lecture, affiche un message d'erreur.
     *
     * @author Jounaid Mazni
     */
    private void chargerClients() {
        File file = new File("db/clients.txt");

        if (!file.exists()) {
            return;
        }

        try {
            FileReader fr = new FileReader(file);
            BufferedReader reader = new BufferedReader(fr);
            String ligne = reader.readLine();

            while (ligne != null) {
                String[] parts = ligne.split("\\|");

                if (parts.length == 4) {
                    Client client = new Client(parts[1], parts[2], parts[0], Integer.parseInt(parts[3]));
                    clients.put(parts[0], client);
                }

                ligne = reader.readLine();
            }

            reader.close();

        } catch (Exception e) {
            System.out.println("Erreur chargement");
        }
    }

    /**
     * Charge tous les administrateurs depuis le fichier db/admins.txt.
     * Format attendu : email|nom|prenom|motDePasseHash
     * Si le fichier n'existe pas, la méthode ne fait rien.
     * En cas d'erreur de lecture, affiche un message d'erreur.
     *
     * @author Jounaid Mazni
     */
    private void chargerAdmins() {
        File file = new File("db/admins.txt");

        if (file.exists() == false) {
            return ;
        }

        try {

            FileReader fr = new FileReader(file);
            BufferedReader reader = new BufferedReader(fr);
            String ligne = reader.readLine();

            while (ligne != null) {
                String[] parts = ligne.split("\\|");

                if (parts.length >= 4) {
                    String email = parts[0];
                    String nom = parts[1];
                    String prenom = parts[2];
                    int motDePasse = Integer.parseInt(parts[3]);

                    Entreprise admin = new Entreprise(nom, prenom, email, motDePasse);
                    administrateur.put(email, admin);
                }

                ligne = reader.readLine();
            }

            reader.close();

        } catch (Exception e) {
            System.out.println("Erreur lors du chargement des administrateurs");
        }
    }

    /**
     * Authentifie un utilisateur et lance le menu approprié selon son type.
     * Vérifie d'abord dans la HashMap des clients, puis des administrateurs.
     * Compare le hash du mot de passe saisi avec celui stocké.
     * Si l'authentification réussit, crée et lance MenuClient ou MenuAdmin.
     * Affiche un message d'erreur si l'utilisateur n'existe pas ou si le mot de passe est incorrect.
     *
     * @author Jounaid Mazni
     */
    public void authentification(String email, String mdp){
        if(clients.containsKey(email)) {
            Client session = clients.get(email);
            if (session.getmotDePasse() == mdp.hashCode()) {
                System.out.println("Connexion client reussi");
                MenuClient MC = new MenuClient(clients.get(email), this);
                MC.demarrer();
            }
        }

        if (administrateur.containsKey(email)) {
            Entreprise session = administrateur.get(email);
            if(session.getmotDePasse() == mdp.hashCode()) {
                System.out.println("Connexion administrateur reussi");
                MenuAdmin MA = new MenuAdmin(administrateur.get(email),this);
                MA.demarrer();
            }
        }
        if(!administrateur.containsKey(email) && !clients.containsKey(email)) {
            System.out.println("Utilisateur introuvable");
        }
    }
    /** Sauvegarde toutes les données dans les fichiers texte.
     * @author Jounaid Mazni
     */
    public void sauvegarder(){
        try {

            FileWriter ClientFile = new FileWriter("db/clients.txt");
            FileWriter AdminFile = new FileWriter("db/admins.txt");
            FileWriter FactureFile = new FileWriter("db/factures.txt");
            for (Client client : clients.values()) {
                String ligne = client.getEmail() + "|" +
                        client.getNom() + "|" +
                        client.getPrenom() + "|" +
                        client.getmotDePasse() + "\n";
                ClientFile.write(ligne);
            }
            for (Entreprise administrateur : administrateur.values()) {
                String ligne = administrateur.getEmail() + "|" +
                        administrateur.getNom() + "|" +
                        administrateur.getPrenom() + "|" +
                        administrateur.getmotDePasse() + "\n";
                AdminFile.write(ligne);
            }
            for (Facture facture : factures.values()) {
                String ligne = facture.getId()+ "|" +
                        facture.getEmail()+ "|" +
                        facture.getMontantTotal() + "|" +
                        facture.getDateEmission() + "|" +
                        facture.getStatut() + "\n";
                FactureFile.write(ligne);
            }

            ClientFile.close();
            AdminFile.close();
            FactureFile.close();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
    
    
    /**
     * Lit un fichier texte db/releve_plein.txt, transforme chaque ligne en objet Releve et stocke ces objets dans une HashMap releves
     * @author p2510730 Marie Vial
     */
    public void chargerReleve() {
        File file = new File("db/releves_plein.txt");

        if (file.exists() == false) {
            return;
        }

        try {
            BufferedReader reader = new BufferedReader(new FileReader(file));
            String ligne = reader.readLine();

            while (ligne != null) {
                String[] parts = ligne.split("\\|");
                    String email = parts[1];
                    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy/MM/dd");
                    LocalDate date = LocalDate.parse(parts[2], formatter);
                    double indexCumulPlein = Double.parseDouble(parts[3]);
                    

                    Releve releve = new ReleveClassique(email, date, indexCumulPlein);
                    releves.put(parts[0], releve);
                

                ligne = reader.readLine();
            }

            reader.close();

        } catch (IOException e) {
            System.out.println("Erreur lors du chargement des relevés");
        }
    }

    public Client getClient(String email){
        return clients.get(email);
    }

    /**Permet de tester l'unicité d'un nouveau client avant de le crée,
     *Retourne True si le client existe.
     *@author Jounaid Mazni
     */
    public boolean ClientUnique(String email){
        return clients.containsKey(email);
    }
    /**Permet de tester l'unicité d'un nouveau administrateur avant de le crée,
     *Retourne True si le client existe.
     *@author Jounaid Mazni
     */
    public boolean AdminUnique(String email){
        return administrateur.containsKey(email);
    }

    
    public HashMap<String, Client> getClients(){
        return clients;
    }
    public HashMap<String, Releve> getReleves(){
        return releves;
    }
    
    public HashMap<String, Facture> getFactures(){
        return factures;
    }

    private final HashMap<String, Client> clients;

    private final HashMap<String, Entreprise> administrateur;
    private final HashMap<String, Releve> releves;
    private final HashMap<String, Facture> factures;


}
