
package sae;

import java.time.LocalDate;

public class ReleveHPHC extends Releve {

    private final double consommationPleine;
    private final double consommationCreuse;

    public ReleveHPHC(LocalDate dateReleve,
                      double consommationPleine,
                      double consommationCreuse) {

        super(dateReleve);
        this.consommationPleine = consommationPleine;
        this.consommationCreuse = consommationCreuse;
    }

    @Override
    public double getConsommationPleine() {
        return consommationPleine;
    }

    @Override
    public double getConsommationCreuse() {
        return consommationCreuse;
    }
    
    @Override
    public String toString() {
    return "ReleveHPHC [id=" + getIdReleve() +
           ", date=" + getDateReleve() +
           ", pleine=" + consommationPleine +
           ", creuse=" + consommationCreuse + "]";
    }
}

