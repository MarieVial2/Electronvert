package model.releve;

import java.time.LocalDate;

/**
 * @author Changmei KE
 * 
 * Classe abstraite représentant un relevé de compteur électrique.
 * <p>
 * Un relevé correspond à un index cumulatif du compteur Linky
 * à une date donnée.
 * </p>
 */

    public abstract class Releve {
    /** Date du relevé */
    private LocalDate dateReleve;
    private String email;


    /**
     * Constructeur d'un relevé.
     *
     * @param dateReleve date du relevé
     */
    protected Releve(String email, LocalDate dateReleve) {
        this.dateReleve = dateReleve;
        this.email = email;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    
    /**
     * Retourne la date du relevé.
     *
     * @return date du relevé
     */
    public LocalDate getDateReleve() { return dateReleve; }
    
    /**
     * Modifie la date du relevé.
     *
     * @param dateReleve nouvelle date
     */
    public void setDateReleve(LocalDate dateReleve) { this.dateReleve = dateReleve; }

    /**
     * Calcule la consommation en heures pleines
     * entre ce relevé et le relevé précédent.
     *
     * @param relevePrecedent relevé précédent
     * @return consommation en heures pleines
     */
    public abstract double getConsommationPleine(Releve relevePrecedent);
    
    /**
     * Calcule la consommation en heures creuses
     * entre ce relevé et le relevé précédent.
     *
     * @param relevePrecedent relevé précédent
     * @return consommation en heures creuses
     */
    public abstract double getConsommationCreuse(Releve relevePrecedent);

     /**
     * Affichage simple du relevé.
     *
     * @return représentation textuelle du relevé
     */
    @Override
    public String toString() {
        return "Releve [client="+email+"date=" + dateReleve + "]";
    }

        
    /**
     * Deux relevés sont considérés égaux s'ils ont la même date.
     *
     * @param obj objet à comparer
     * @return true si les relevés sont égaux
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Releve autre = (Releve) obj;
        return dateReleve.equals(autre.dateReleve) && (email.equals(autre.email));
    }

    /**
     * Code de hachage basé sur la date du relevé.
     *
     * @return hashCode du relevé
     */
    @Override
    public int hashCode() {
        return dateReleve.hashCode();
    }
}
