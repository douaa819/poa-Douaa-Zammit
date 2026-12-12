/*
   * ZAMMIT Douaa — N° étudiant :  82603516
   */

package fr.poa.tp3;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.time.DateTimeException;

public class LectureTrajets {

    // Constructeur privé : cette classe ne doit pas être instanciée.
    private LectureTrajets() {
    }

    // Lit les lignes CSV et sépare les trajets valides des lignes rejetées.
    public static ResultatLecture lire(List<String> lignes) {

        List<Trajet> trajets = new ArrayList<>();
        List<Integer> lignesRejetees = new ArrayList<>();

        // La première ligne (index 0) est l'en-tête.
        for (int i = 1; i < lignes.size(); i++) {

            String ligne = lignes.get(i);

            // Ignore les lignes vides ou contenant seulement des espaces.
            if (ligne == null || ligne.isBlank()) {
                continue;
            }

            try {
                // Découpe la ligne selon les points-virgules.
                String[] champs = ligne.split(";", -1);

                // Une ligne doit contenir exactement 5 champs.
                if (champs.length != 5) {
                    lignesRejetees.add(i + 1);
                    continue;
                }

                // Récupère les informations de la ligne.
                String usager = champs[0];
                LocalDate jour = LocalDate.parse(champs[1]);
                String depart = champs[2];
                String arrivee = champs[3];
                int minutes = Integer.parseInt(champs[4]);

                // Crée le trajet : son constructeur vérifie sa validité.
                Trajet trajet = new Trajet(
                        usager, jour, depart, arrivee, minutes
                );

                trajets.add(trajet);

            } catch (DateTimeException | IllegalArgumentException e) {
                lignesRejetees.add(i + 1);
}
        }

        return new ResultatLecture(trajets, lignesRejetees);
    }
}