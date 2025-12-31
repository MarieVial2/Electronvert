package sae;

import java.time.LocalDate;

public abstract class Releve {

    // Compteur automatique pour les relevés
    private static int cpt = 1;

    private final int idReleve;
    private LocalDate dateReleve;

    protected Releve(LocalDate dateReleve) {
        this.idReleve = cpt++;
        this.dateReleve = dateReleve;
    }

    public final int getIdReleve() {
        return idReleve;
    }

    public LocalDate getDateReleve() {
        return dateReleve;
    }

    public void setDateReleve(LocalDate dateReleve) {
        this.dateReleve = dateReleve;
    }

    // Méthodes utilisées par les contrats
    public abstract double getConsommationPleine();
    public abstract double getConsommationCreuse();
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Releve autre = (Releve) obj;
        return this.idReleve == autre.idReleve;
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(idReleve);
    }
}
