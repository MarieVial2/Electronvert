package data;
import model.utilisateurs.Client;
import model.utilisateurs.Entreprise;
import view.MenuAdmin;
import view.MenuClient;

import java.io.*;
import java.util.HashMap;

/**
 * Classe responsable de la persistance des données.
 *   Gère la sauvegarde et le chargement des clients et administrateurs
 *   depuis des fichiers texte.
 *
 * @p1911799 Jounaid Mazni
 */

public class Persistance {


    public Persistance() {
        clients = new HashMap<>();
        administrateur = new HashMap<>();
        this.chargerClients();
        this.chargerAdmins();
    }
    public void ajouterClient(Client client) {
        clients.put(client.getEmail(), client);
        this.sauvegarder();
    }
    public void ajouterAdministrateur(Entreprise admin){
        administrateur.put(admin.getEmail(), admin);
        this.sauvegarder();
    }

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


    public void authentification(String email, String mdp){
        if(clients.containsKey(email)) {
            Client session = clients.get(email);
            if (session.getmotDePasse() == mdp.hashCode()) {
                System.out.println("Connexion client reussi");
                MenuClient MC = new MenuClient(clients.get(email));
                MC.demarrer();
            }
        }

        if (administrateur.containsKey(email)) {
            Entreprise session = administrateur.get(email);
            if(session.getmotDePasse() == mdp.hashCode()) {
                System.out.println("Connexion administrateur reussi");
                MenuAdmin MA = new MenuAdmin(administrateur.get(email));
                MA.demarrer();
            }
        }
        if(!administrateur.containsKey(email) && !clients.containsKey(email)) {
            System.out.println("Utilisateur introuvable");
        }
    }

    public void sauvegarder(){
        try {

            FileWriter ClientFile = new FileWriter("db/clients.txt");
            FileWriter AdminFile = new FileWriter("db/admins.txt");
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

            ClientFile.close();
            AdminFile.close();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    private final HashMap<String, Client> clients;
    private final HashMap<String, Entreprise> administrateur;
}
