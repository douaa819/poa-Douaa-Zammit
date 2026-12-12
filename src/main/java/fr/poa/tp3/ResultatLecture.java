/*
   * ZAMMIT Douaa — N° étudiant :  82603516
   */
package fr.poa.tp3;

import java.util.List;

public record ResultatLecture(
        List<Trajet> trajets,
        List<Integer> lignesRejetees
) {
    // Constructeur compact : copie les deux listes.
    public ResultatLecture {
        trajets = List.copyOf(trajets);
        lignesRejetees = List.copyOf(lignesRejetees);
    }
}