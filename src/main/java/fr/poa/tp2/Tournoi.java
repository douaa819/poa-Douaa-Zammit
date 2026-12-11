
/*
   * ZAMMIT Douaa — N° étudiant :  82603516
   */

package fr.poa.tp2;

import java.util.ArrayList;
import java.util.Collections;
import java.util.ArrayDeque;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.TreeMap;
import java.util.Iterator;

public class Tournoi {

    // Question 3 : inscriptions
    private List<Equipe> equipes = new ArrayList<>();
    private Set<String> joueursInscrits = new HashSet<>();

    // Question 4 : programmation des matchs
    private Queue<Match> matchsAJouer = new ArrayDeque<>();
    private List<Resultat> resultats = new ArrayList<>();

    public Tournoi() {
    }

    public void inscrire(Equipe equipe) {
        if (equipe == null) {
            throw new NullPointerException("L'équipe est obligatoire");
        }

        if (!equipe.estComplete()) {
            throw new IllegalStateException("L'équipe doit avoir deux joueurs");
        }

        if (equipes.contains(equipe)) {
            throw new IllegalStateException("Cette équipe est déjà inscrite");
        }

        for (String joueur : equipe.joueurs()) {
            if (joueursInscrits.contains(joueur)) {
                throw new IllegalStateException(
                    "Un joueur appartient déjà à une équipe inscrite"
                );
            }
        }

        equipes.add(equipe);
        joueursInscrits.addAll(equipe.joueurs());
    }

    public List<Equipe> equipes() {
        return List.copyOf(equipes);
    }

    // Question 4

    public void programmer(Equipe domicile, Equipe exterieur) {
        if (!equipes.contains(domicile) || !equipes.contains(exterieur)) {
            throw new IllegalArgumentException(
                "Les deux équipes doivent être inscrites"
            );
        }

        Match match = new Match(domicile, exterieur);
        matchsAJouer.add(match);
    }

    public List<Match> matchsAJouer() {
        return List.copyOf(matchsAJouer);
    }

    public Resultat jouerProchainMatch(int butsDomicile, int butsExterieur) {
        if (matchsAJouer.isEmpty()) {
            throw new IllegalStateException("Aucun match à jouer");
        }

        Match match = matchsAJouer.peek();

        
        Resultat resultat = new Resultat(match, butsDomicile, butsExterieur);

        matchsAJouer.poll();
        resultats.add(resultat);

        return resultat;
    }

    public List<Resultat> resultats() {
        return List.copyOf(resultats);
    }

    //Question 5 

    public Map<String, Integer> points() {

        // Les équipes commencent toutes avec 0 point
        Map<String, Integer> classement = new TreeMap<>();

        for (Equipe equipe : equipes) {
            classement.put(equipe.nom(), 0);
        }

        // Ajouter les points obtenus dans chaque match joué
        for (Resultat resultat : resultats) {

            Equipe domicile = resultat.match().domicile();
            Equipe exterieur = resultat.match().exterieur();

            int pointsDomicile = resultat.pointsDe(domicile);
            int pointsExterieur = resultat.pointsDe(exterieur);

            classement.put(domicile.nom(), classement.get(domicile.nom()) + pointsDomicile);

            classement.put(exterieur.nom(), classement.get(exterieur.nom()) + pointsExterieur);
        }

        return classement;
    }

    public List<LigneDeClassement> classement() {

        List<LigneDeClassement> classement = new ArrayList<>();

        // Récupérer les points de chaque équipe
        Map<String, Integer> totalPoints = points();

        // Construire une ligne pour chaque équipe inscrite
        for (Equipe equipe : equipes) {

            int pointsEquipe = totalPoints.get(equipe.nom());
            int differenceEquipe = 0;

            // Calculer la différence totale de buts
            for (Resultat resultat : resultats) {
                if (resultat.match().concerne(equipe)) {
                    differenceEquipe += resultat.differenceDe(equipe);
                }
            }

            classement.add(
                new LigneDeClassement(
                    equipe.nom(),
                    pointsEquipe,
                    differenceEquipe
                )
            );
        }

        // Trier selon le compareTo de LigneDeClassement
        Collections.sort(classement);

        // Retourner une liste non modifiable
        return List.copyOf(classement);
    }



    public int declarerForfait(Equipe equipe) {

        // Vérifier que l'équipe est inscrite.
        if (!equipes.contains(equipe)) {
            throw new IllegalArgumentException(
                "Cette équipe n'est pas inscrite"
            );
        }

        int nombreSupprime = 0;

        // Parcourir la file avec un Iterator
        Iterator<Match> iterator = matchsAJouer.iterator();

        while (iterator.hasNext()) {

            Match match = iterator.next();

            // Vérifier si le match concerne l'équipe.
            if (match.concerne(equipe)) {

                // Supprimer le match en cours.
                iterator.remove();

                nombreSupprime++;
            }
        }

        return nombreSupprime;
    }


}


    



