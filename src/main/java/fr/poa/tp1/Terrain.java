
/*
 * ZAMMIT Douaa — N° étudiant : 82603516
 */

package fr.poa.tp1;

import java.util.Objects;

public class Terrain {

    // Code unique permettant d'identifier le terrain
    private final String code;

    // Constructeur : vérifie que le code est obligatoire
    public Terrain(String code) {
        if (code == null) {
            throw new NullPointerException("Le code du terrain est obligatoire");
        }
        this.code = code;
    }

    // Retourne le code du terrain
    public String code() {
        return this.code;
    }

    // Compare deux terrains selon leur code
    @Override
    public boolean equals(Object autre) {
        if (this == autre) {
            return true;
        }

        if (!(autre instanceof Terrain terrain)) {
            return false;
        }

        return this.code.equals(terrain.code);
    }

    // Calcule le hashCode à partir du code du terrain
    @Override
    public int hashCode() {
        return Objects.hash(code);
    }
}