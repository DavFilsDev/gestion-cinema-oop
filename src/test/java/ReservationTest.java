import org.junit.jupiter.api.*;

import java.time.Instant;
import java.time.temporal.ChronoUnit;

import static org.junit.jupiter.api.Assertions.*;

// On peut ordonner les tests pour l’apprentissage
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class ReservationTest {

    private Film film;
    private Instant maintenant;

    @BeforeEach
    void setUp() {
        maintenant = Instant.now();
        film = new Film(1, "Inception");

        // Historique des prix
        film.ajouterPrix(new Prix(8000, maintenant.minus(10, ChronoUnit.DAYS))); // ancien prix
        film.ajouterPrix(new Prix(10000, maintenant.plus(5, ChronoUnit.DAYS))); // nouveau prix
    }

    @Test
    @Order(1)
    @DisplayName("✅ Calcul prix total avant changement de prix")
    void testPrixAvantChangement() {
        Seance seance = new Seance(1, maintenant, film);
        Reservation reservation = new Reservation(1, maintenant, seance, 2);

        assertEquals(16000, reservation.calculerPrixTotal(),
                "Le prix devrait être basé sur l'ancien tarif (8000 * 2)");
    }

    @Test
    @Order(2)
    @DisplayName("✅ Calcul prix total après changement de prix")
    void testPrixApresChangement() {
        Seance seance = new Seance(2, maintenant.plus(6, ChronoUnit.DAYS), film);
        Reservation reservation = new Reservation(2, maintenant, seance, 3);

        assertEquals(30000, reservation.calculerPrixTotal(),
                "Le prix devrait être basé sur le nouveau tarif (10000 * 3)");
    }

    @Test
    @Order(3)
    @DisplayName("⚠️ Erreur si aucun prix défini avant la séance")
    void testErreurSansPrix() {
        Film filmSansPrix = new Film(2, "Matrix");
        Seance seance = new Seance(3, maintenant, filmSansPrix);
        Reservation reservation = new Reservation(3, maintenant, seance, 1);

        assertThrows(IllegalStateException.class, reservation::calculerPrixTotal,
                "Un film sans prix doit lever une exception");
    }

    @Test
    @Order(4)
    @DisplayName("🔎 Vérifier que la réservation stocke bien le nombre de billets")
    void testNombreBillets() {
        Seance seance = new Seance(4, maintenant, film);
        Reservation reservation = new Reservation(4, maintenant, seance, 5);

        assertTrue(reservation.calculerPrixTotal() > 0,
                "Le prix total doit être positif si le nombre de billets > 0");
        assertEquals(5 * film.getPrixPourDate(seance.getDateSeance()), reservation.calculerPrixTotal(),
                "Le prix total doit être proportionnel au nombre de billets");
    }
}
