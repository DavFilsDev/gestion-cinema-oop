import java.time.Instant;

public class Seance {
    private int id;
    private Instant dateSeance;
    private Film film;

    public Seance(int id, Instant dateSeance, Film film) {
        this.id = id;
        this.dateSeance = dateSeance;
        this.film = film;
    }

    public Instant getDateSeance() {
        return dateSeance;
    }

    public Film getFilm() {
        return film;
    }
}
