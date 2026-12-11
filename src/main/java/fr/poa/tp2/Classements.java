/*
   * ZAMMIT Douaa — N° étudiant :  82603516
   */

package fr.poa.tp2;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Classements {

    public static <T extends Comparable<T>> List<T> premiers(
            List<T> elements, int n) {

        if (n < 0) {
            throw new IllegalArgumentException("n ne peut pas être négatif");
        }

        // Copier la liste reçue dans une ArrayList
        List<T> copie = new ArrayList<>(elements);

        // Trier la copie selon l'ordre naturel
        Collections.sort(copie);

        // Déterminer le nombre d'éléments à récupérer
        int limite = Math.min(n, copie.size());

        // Prendre les n premiers éléments avec subList
        List<T> premiers = copie.subList(0, limite);

        // Retourner une liste indépendante et non modifiable
        return List.copyOf(premiers);
    }
}
