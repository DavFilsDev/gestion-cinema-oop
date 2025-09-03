import java.time.Instant;

public class Reservation {
    private int id;
    private Instant dateReservation;
    private Seance seance;
    private int nombreBillets;

    public Reservation(int id, Instant dateReservation, Seance seance, int nombreBillets) {
        this.id = id;
        this.dateReservation = dateReservation;
        this.seance = seance;
        this.nombreBillets = nombreBillets;
    }

    public double calculerPrixTotal() {
        double prixUnitaire = seance.getFilm().getPrixPourDate(seance.getDateSeance());
        return prixUnitaire * nombreBillets;
    }
}
