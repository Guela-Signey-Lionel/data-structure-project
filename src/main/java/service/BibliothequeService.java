package service;

import model.Livre;

public class BibliothequeService {

    private Livre[] livres;
    private int taille;

    public BibliothequeService(int capacite) {
        livres = new Livre[capacite];
        taille = 0;
    }

    public void ajouterLivre(Livre livre) {
        livres[taille++] = livre;
    }

    public void afficherLivres() {
        for (int i = 0; i < taille; i++) {
            System.out.println(livres[i]);
        }
    }

    public Livre[] getLivres() {
        return livres;
    }

    public int getTaille() {
        return taille;
    }
}

