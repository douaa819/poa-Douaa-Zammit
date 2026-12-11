/*
   * ZAMMIT Douaa — N° étudiant :  82603516
   */

package fr.poa.tp3;

import java.util.List;
import java.util.function.Predicate;

public class Journal {

    // Liste privée contenant les trajets du journal.
    private final List<Trajet> trajets;

    // Le constructeur crée une copie non modifiable de la liste.
    public Journal(List<Trajet> trajets) {
        this.trajets = List.copyOf(trajets);
    }

    // Renvoie tous les trajets dans leur ordre d'origine.
    public List<Trajet> trajets() {
        return trajets;
    }

    // Renvoie uniquement les trajets qui respectent le critère.
    public List<Trajet> selectionner(Predicate<Trajet> critere) {
        return trajets.stream()
                .filter(critere)
                .toList();
    }

    // Additionne les minutes des trajets qui respectent le critère.
    public int dureeTotale(Predicate<Trajet> critere) {
        return trajets.stream()
                .filter(critere)
                .mapToInt(Trajet::minutes)
                .sum();
    }

    // Renvoie les usagers sans doublons, par ordre alphabétique.
    public List<String> usagers() {
        return trajets.stream()
                .map(Trajet::usager)
                .distinct()
                .sorted()
                .toList();
    }
}
