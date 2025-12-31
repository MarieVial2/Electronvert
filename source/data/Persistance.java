package data;
import model.utilisateurs.Client;

import java.io.FileWriter;
import java.io.IOException;
import java.util.HashMap;

public class Persistance {


    public Persistance() {
        clients = new HashMap<>();
    }
    public void ajouterClient(Client client) {
        clients.put(client.getEmail(), client);
        this.sauvegarder();
    }
    public void sauvegarder(){
        try {

            FileWriter File = new FileWriter("db/data.txt");
            for (Client client : clients.values()) {
                String ligne = client.getEmail() + "|" +
                        client.getNom() + "|" +
                        client.getPrenom() + "|";
                File.write(ligne);
                File.close();
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    private final HashMap<String, Client> clients;

}
