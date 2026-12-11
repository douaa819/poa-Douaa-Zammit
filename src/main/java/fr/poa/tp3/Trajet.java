
/*
   * ZAMMIT Douaa — N° étudiant :  82603516
   */



package fr.poa.tp3;

import java.time.LocalDate;
import java.util.Objects;

public record Trajet(String usager, LocalDate jour, String depart, String arrivee, int minutes) {
     // Constructeur compact : permet de vérifier les valeurs
    public Trajet {

        // 1. Vérifier qu'aucune valeur n'est null
        Objects.requireNonNull(usager);
        Objects.requireNonNull(jour);
        Objects.requireNonNull(depart);
        Objects.requireNonNull(arrivee);

        // 2. Vérifier que l'usager n'est pas vide
        if (usager.isBlank()) {
            throw new IllegalArgumentException(
                "L'usager ne peut pas être vide"
            );
        }

        // 3. Vérifier la station de départ
        if (depart.isBlank()) {
            throw new IllegalArgumentException(
                "La station de départ ne peut pas être vide"
            );
        }

        // 4. Vérifier la station d'arrivée
        if (arrivee.isBlank()) {
            throw new IllegalArgumentException(
                "La station d'arrivée ne peut pas être vide"
            );
        }

        // 5. Vérifier que la durée est au moins d'une minute
        if (minutes < 1) {
            throw new IllegalArgumentException(
                "La durée doit être au minimum de 1 minute"
            );
        }
    }


    
}
