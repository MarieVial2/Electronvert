
package sae;

import java.time.LocalDate;

public class ReleveClassique extends Releve {

    private final double consommationPleine;

    public ReleveClassique(LocalDate dateReleve, double consommationPleine) {
        super(dateReleve);
        this.consommationPleine = consommationPleine;
    }

    @Override
    public double getConsommationPleine() {
        return consommationPleine;
    }

    @Override
    public double getConsommationCreuse() {
        return 0;
    }
    
    @Override
    public String toString() {
        return "ReleveClassique [id=" + getIdReleve() +
               ", date=" + getDateReleve() +
               ", consommationPleine=" + consommationPleine + "]";
    }
}
