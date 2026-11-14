/*
 * ZAMMIT Douaa — N° étudiant : 82603516
 */

package fr.poa.tp1;

public record Etudiant(String nom, String numeroEtudiant) implements Joueur {

    // Vérifie que le numéro étudiant n'est pas null et contient exactement 8 chiffres.
    public Etudiant {
        if (numeroEtudiant == null || !numeroEtudiant.matches("[0-9]{8}")) {
            throw new IllegalArgumentException("Le numéro étudiant doit contenir exactement 8 chiffres");
        }
    }
}
