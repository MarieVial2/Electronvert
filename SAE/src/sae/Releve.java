package sae;

import java.time.LocalDate;

public class Releve {
    private int idReleve;
    private LocalDate dateReleve;
    private double consommationPleine; // pour contrat classique ou HP
    private double consommationCreuse; // pour HP/HC
    private boolean valide;

    // Constructeur pour plein tarif (classique)
    public Releve(int idReleve, LocalDate dateReleve, double consommationPleine) {
        this.idReleve = idReleve;
        this.dateReleve = dateReleve;
        this.consommationPleine = consommationPleine;
        this.consommationCreuse = 0;
        this.valide = true;
    }

    // Constructeur pour HP/HC
    public Releve(int idReleve, LocalDate dateReleve, double consommationPleine, double consommationCreuse) {
        this.idReleve = idReleve;
        this.dateReleve = dateReleve;
        this.consommationPleine = consommationPleine;
        this.consommationCreuse = consommationCreuse;
        this.valide = true;
    }

    public int getIdReleve() { return idReleve; }
    public void setIdReleve(int idReleve) { this.idReleve = idReleve; }

    public LocalDate getDateReleve() { return dateReleve; }
    public void setDateReleve(LocalDate dateReleve) { this.dateReleve = dateReleve; }

    public double getConsommationPleine() { return consommationPleine; }
    public void setConsommationPleine(double consommationPleine) { this.consommationPleine = consommationPleine; }

    public double getConsommationCreuse() { return consommationCreuse; }
    public void setConsommationCreuse(double consommationCreuse) { this.consommationCreuse = consommationCreuse; }

    public boolean isValide() { return valide; }
    public void setValide(boolean valide) { this.valide = valide; }

    @Override
    public String toString() {
        if (consommationCreuse > 0) {
            return "Releve [id=" + idReleve + ", date=" + dateReleve +
                   ", HP=" + consommationPleine + " kWh, HC=" + consommationCreuse + " kWh, valide=" + valide + "]";
        } else {
            return "Releve [id=" + idReleve + ", date=" + dateReleve +
                   ", consommation=" + consommationPleine + " kWh, valide=" + valide + "]";
        }
    }
}


