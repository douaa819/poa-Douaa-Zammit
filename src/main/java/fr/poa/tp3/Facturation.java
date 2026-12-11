/*
   * ZAMMIT Douaa — N° étudiant :  82603516
   */

package fr.poa.tp3;

import java.util.Map;
import java.util.TreeMap;
import java.util.Objects;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Facturation {

    // On utilise l'interface Tarif pas la classe TarifStandard
    private final Tarif tarif;

    // Le constructeur reçoit le tarif à appliquer
    public Facturation(Tarif tarif) {
        this.tarif = Objects.requireNonNull(tarif);
    }

    // Calcule le montant total dû par un usager
    public int montantDu(Journal journal, String usager) {
        return journal.selectionner(Criteres.deLUsager(usager))
                .stream()
                .mapToInt(tarif::prix)
                .sum();
    }

    // Calcule la facture de chaque usager, par ordre alphabétique.
    public Map<String, Integer> factures(Journal journal) {
        return journal.usagers().stream()
                .collect(Collectors.toMap(
                        Function.identity(),       // Clé : nom de l'usager
                        usager -> montantDu(journal, usager), // Valeur : montant
                        (a, b) -> a,               // Fusion en cas de doublon
                        TreeMap::new               // Map triée alphabétiquement
                ));
    }
}
