import controller.FactureController;
import controller.ReleveController;
import data.Persistance;
import view.Menu;


/**Porte d'entrée du code
 * @author Jounaid Mazni
 */

public class Main {
    public static void main(String[] args) {        
        System.out.println("Bienvenue dans l'application ElectronVert !");
        Menu menu = new Menu();
        menu.demarrer();

    }
}