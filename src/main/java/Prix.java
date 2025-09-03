import java.time.Instant;

public class Prix {
    private double montant;
    private Instant dateDebut;

    public Prix(double montant, Instant dateDebut) {
        this.montant = montant;
        this.dateDebut = dateDebut;
    }

    public double getMontant() {
        return montant;
    }

    public Instant getDateDebut() {
        return dateDebut;
    }
}
