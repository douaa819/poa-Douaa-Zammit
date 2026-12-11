/*
   * ZAMMIT Douaa — N° étudiant :  82603516
   */

package fr.poa.tp3;

import java.util.List;
import java.util.function.Predicate;
import java.util.Comparator;
import java.util.Optional;
import java.util.Map;
import java.util.TreeMap;
import java.util.stream.Collectors;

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

    // Question 4

    // Renvoie le trajet ayant la durée maximale.
    // Si plusieurs trajets ont la même durée, max() garde le premier.
    public Optional<Trajet> plusLong() {
        return trajets.stream()
                .max(Comparator.comparingInt(Trajet::minutes));
    }

    // Calcule la durée moyenne des trajets.
    // Si le journal est vide, renvoie 0.
    public double dureeMoyenne() {
        return trajets.stream()
                .mapToInt(Trajet::minutes)
                .average()
                .orElse(0.0);
    }

    // Renvoie les n trajets les plus longs, du plus long au plus court.
    public List<Trajet> lesPlusLongs(int n) {

        // Refuse une valeur négative.
        if (n < 0) {
            throw new IllegalArgumentException("n ne peut pas être négatif");
        }

        return trajets.stream()
                // Trie les durées dans l'ordre décroissant.
                .sorted(Comparator.comparingInt(Trajet::minutes).reversed())

                // Garde seulement les n premiers trajets.
                .limit(n)

                // Transforme le résultat en liste non modifiable.
                .toList();
    }


    // Compte le nombre de départs pour chaque station.
    public Map<String, Long> departsParStation() {
        return trajets.stream()
                .collect(Collectors.groupingBy(
                        Trajet::depart,       // Clé : station de départ
                        TreeMap::new,         // Trie les stations alphabétiquement
                        Collectors.counting() // Compte les trajets
                ));
    }

    // Question 5

    // Additionne les minutes de chaque usager
    public Map<String, Integer> minutesParUsager() {
        return trajets.stream()
                .collect(Collectors.groupingBy(
                        Trajet::usager,                    // Clé : usager
                        TreeMap::new,                      // Trie les usagers
                        Collectors.summingInt(Trajet::minutes) // Additionne les durées
                ));
    }

    // Renvoie la station qui possède le plus de départs
    public Optional<String> stationLaPlusFrequentee() {
        return departsParStation().entrySet().stream()
                .max(Map.Entry.comparingByValue())
                .map(Map.Entry::getKey);
    }


}
