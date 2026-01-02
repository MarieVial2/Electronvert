/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model.utils;

/**
 *
 * @author vialm
 */
public class Validation {
    public static String validerChaine(String chaine)
    {
        return chaine.trim().toUpperCase();
    } 
    
    public static boolean chaineValide(String chaine){
        return !(chaine==null || chaine.isBlank() || chaine.matches(".*\\d.*"));
    }
    
    
    public static boolean emailValide(String chaine) {
        return (chaine.matches("^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")) && !(chaine.isBlank());
    }
}
