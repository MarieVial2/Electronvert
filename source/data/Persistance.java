package data;
import model.utilisateurs.Client;
import model.utilisateurs.Entreprise;

import java.io.*;
import java.util.HashMap;

public class Persistance {


    public Persistance() {
        clients = new HashMap<>();
        administrateur = new HashMap<>();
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

        if (file.exists() == false) {
            return;
        }

        try {
            BufferedReader reader = new BufferedReader(new FileReader(file));
            String ligne = reader.readLine();

            while (ligne != null) {
                String[] parts = ligne.split("\\|");

                if (parts.length >= 4) {
                    String email = parts[0];
                    String nom = parts[1];
                    String prenom = parts[2];
                    int motDePasse = Integer.parseInt(parts[3]);

                    Client client = new Client(nom, prenom, email, motDePasse);
                    clients.put(email, client);
                }

                ligne = reader.readLine();
            }

            reader.close();

        } catch (IOException e) {
            System.out.println("Erreur lors du chargement des clients");
        }
    }


    private void chargerAdmins() {
        File file = new File("db/admins.txt");

        if (file.exists() == false) {
            return ;
        }

        try {
            BufferedReader reader = new BufferedReader(new FileReader(file));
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

        } catch (IOException e) {
            System.out.println("Erreur lors du chargement des administrateurs");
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
