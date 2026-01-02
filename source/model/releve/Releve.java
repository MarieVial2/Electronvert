package model.releve;

import java.time.LocalDate;

public abstract class Releve {

    private LocalDate dateReleve;

    protected Releve(LocalDate dateReleve) {
        this.dateReleve = dateReleve;
    }

    public LocalDate getDateReleve() { return dateReleve; }
    public void setDateReleve(LocalDate dateReleve) { this.dateReleve = dateReleve; }

    // consommation cumulée pour la période
    public abstract double getConsommationPleine(Releve relevePrecedent);
    public abstract double getConsommationCreuse(Releve relevePrecedent);

    @Override
    public String toString() {
        return "Releve [date=" + dateReleve + "]";
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Releve autre = (Releve) obj;
        return dateReleve.equals(autre.dateReleve);
    }

    @Override
    public int hashCode() {
        return dateReleve.hashCode();
    }
}
