import java.time.Instant;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Film {
    private int id;
    private String titre;
    private List<Prix> historiquePrix = new ArrayList<>();

    public Film(int id, String titre) {
        this.id = id;
        this.titre = titre;
    }

    public void ajouterPrix(Prix prix) {
        historiquePrix.add(prix);
        historiquePrix.sort(Comparator.comparing(Prix::getDateDebut));
    }

    public double getPrixPourDate(Instant date) {
        return historiquePrix.stream()
                .filter(p -> !p.getDateDebut().isAfter(date))
                .max(Comparator.comparing(Prix::getDateDebut))
                .orElseThrow(() -> new IllegalStateException("Aucun prix défini pour ce film à cette date"))
                .getMontant();
    }

    public String getTitre() {
        return titre;
    }
}
