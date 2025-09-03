# Gestion d'un cinéma

**Contexte :**
Un cinéma souhaite gérer les films, les séances et les réservations. Le prix d’un billet peut changer selon la date de la séance.

**Classes :**

1. `Film` : `int id`, `String titre`

    * Historiser le prix du billet selon la date.

2. `Seance` : `int id`, `Instant dateSeance`, `Film film`

3. `Reservation` : `int id`, `Instant dateReservation`, `Seance seance`, `int nombreBillets`

    * Méthode pour calculer le prix total selon le prix du film à la date de la séance.

**Question :**

* Implémente les classes et teste le calcul du prix total pour une réservation.
