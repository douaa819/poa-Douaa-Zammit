/*
   * ZAMMIT Douaa — N° étudiant :  82603516
   */
  
package fr.poa.tp3;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class Essai {

    public static void main(String[] args) throws IOException {

        // Lit toutes les lignes du fichier CSV.
        List<String> lignes =
                Files.readAllLines(Path.of("tp/tp3/trajets.csv"));

        // Analyse les lignes.
        ResultatLecture resultat = LectureTrajets.lire(lignes);

        // Affiche le nombre de trajets valides et les lignes rejetées.
        System.out.println(
                resultat.trajets().size()
                + " trajets lus, lignes rejetées : "
                + resultat.lignesRejetees()
        );

        // Affiche les factures avec le tarif standard.
        Journal journal = new Journal(resultat.trajets());
        Facturation facturation = new Facturation(new TarifStandard());

        System.out.println(facturation.factures(journal));
    }
}
