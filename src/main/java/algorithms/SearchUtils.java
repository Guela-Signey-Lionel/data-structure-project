package algorithms;

import model.Livre;

public class SearchUtils {

    public static Livre rechercheLineaireParTitre(Livre[] livres, int taille, String titre) {
        for (int i = 0; i < taille; i++) {
            if (livres[i].getTitre().equalsIgnoreCase(titre)) {
                return livres[i];
            }
        }
        return null;
    }

    public static Livre rechercheBinaireParIsbn(Livre[] livres, int taille, String isbn) {
        int debut = 0, fin = taille - 1;

        while (debut <= fin) {
            int milieu = (debut + fin) / 2;
            int cmp = livres[milieu].getIsbn().compareToIgnoreCase(isbn);

            if (cmp == 0) return livres[milieu];
            if (cmp < 0) debut = milieu + 1;
            else fin = milieu - 1;
        }
        return null;
    }
}

