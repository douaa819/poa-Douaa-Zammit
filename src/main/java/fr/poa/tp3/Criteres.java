
/*
   * ZAMMIT Douaa — N° étudiant :  82603516
   */

package fr.poa.tp3;


import java.time.LocalDate;
import java.util.Objects;
import java.util.function.Predicate;

public class Criteres {

    // Constructeur privé : on ne peut pas créer un objet Criteres.
    private Criteres() {
    }

    // Vérifie si le trajet appartient à un usager précis.
    public static Predicate<Trajet> deLUsager(String usager) {
        Objects.requireNonNull(usager);

        return trajet -> trajet.usager().equals(usager);
    }

    // Vérifie si le trajet commence dans une station précise.
    public static Predicate<Trajet> partantDe(String station) {
        Objects.requireNonNull(station);

        return trajet -> trajet.depart().equals(station);
    }

    // Vérifie si le trajet arrive dans une station précise.
    public static Predicate<Trajet> arrivantA(String station) {
        Objects.requireNonNull(station);

        return trajet -> trajet.arrivee().equals(station);
    }

    // Vérifie si la durée est supérieure ou égale au nombre indiqué.
    public static Predicate<Trajet> dureeAuMoins(int minutes) {
        return trajet -> trajet.minutes() >= minutes;
    }

    // Vérifie si le jour du trajet est compris entre debut et fin inclus.
    public static Predicate<Trajet> entre(LocalDate debut, LocalDate fin) {
        Objects.requireNonNull(debut);
        Objects.requireNonNull(fin);

        if (debut.isAfter(fin)) {
            throw new IllegalArgumentException("Le début doit précéder la fin");
        }

        return trajet ->
                !trajet.jour().isBefore(debut)
                && !trajet.jour().isAfter(fin);
    }
}
