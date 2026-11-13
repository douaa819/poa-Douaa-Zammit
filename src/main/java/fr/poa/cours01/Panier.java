
package fr.poa.cours01;

import java.util.ArrayList;
import java.util.List;

public class Panier {

    private final List<Vendable> articles = new ArrayList<>();

    public void ajouter(Vendable article) {
        articles.add(article);
    }

    public int total() {
        int total = 0;

        for (Vendable article : articles) {
            total += article.prix();
        }

        return total;
    }
}
