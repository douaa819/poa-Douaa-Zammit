/*
   * ZAMMIT Douaa — N° étudiant :  82603516
   */
package fr.poa.tp2;

public record LigneDeClassement(String equipe,int points, int difference ) implements Comparable<LigneDeClassement> {

@Override 
public int compareTo(LigneDeClassement autre){

    // 1. Comparer les points : ordre décroissant.
        int comparaison = Integer.compare(autre.points(), this.points());

        if (comparaison != 0) {
            return comparaison;
        }

        // 2. Si les points sont égaux, comparer les différences de buts
        comparaison = Integer.compare(autre.difference(), this.difference());

        if (comparaison != 0) {
            return comparaison;
        }

        // 3. Si tout est égal, comparer les noms par ordre alphabétique
        return this.equipe().compareTo(autre.equipe());

}
    
}
