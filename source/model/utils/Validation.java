/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model.utils;

/**
 *  Une classe où se trouve des méthodes pour s'assurer du bon formatage des String
 * @author Marie Vial
 */
public class Validation {
    
 /**
 * Méthode de trim d'une chaine
 * @param chaine une String
 * @return la chaine trimée
 * @author Marie Vial
 */
    public static String trimerChaine(String chaine)
    {
        return chaine.trim();
    } 
 /**
 * Méthode pour s'assurer qu'une chaine n'est ni null, ni vide, ni ne contient de chiffres
 * @param chaine une String
 * @return un booléen
 * @author Marie Vial
 */   
    public static boolean chaineValide(String chaine){
        return !(chaine==null || chaine.isBlank() || chaine.matches(".*\\d.*"));
    }
/**
 * Méthode pour s'assurer qu'une chaine email n'est pas vide, et correspond au format nom@nom.fr
 * @param chaine une String
 * @return un booléen
 * @author Marie Vial
 */    
    
    public static boolean emailValide(String chaine) {
        return (chaine.matches("^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")) && !(chaine.isBlank());
    }
    
/**
 * Méthode pour s'assurer que les données d'inscription pour un utilisateur sont valides, si non, affiche un message
 * @param email le mail de l'utilisateur
 * @param nom le nom de l'utilisateur
 * @param prenom le prenom de l'utilisateur
 * @return un booléen
 * @author Marie Vial
 */     
    public static boolean verifierDonneesUtilisateur(String email, String nom, String prenom) {
        if (!emailValide(email)){
            System.out.println("L'email n'est pas valide ! Email valide : exemple@nom.fr");
            return false;
        }
        if (!chaineValide(trimerChaine(nom))){
            System.out.println("Le nom n'est pas valide, il est vide ou null ou contient un chiffre !");
            return false;
        }
        if (!chaineValide(trimerChaine(prenom))){
            System.out.println("Le prénom n'est pas valide, il est vide ou null ou contient un chiffre !");
            return false;
        }
        
        return true;
  
    }
}
