package algorithms;

import model.Livre;

public class SortUtils {

    public static void triBullesParTitre(Livre[] livres, int taille) {
        for (int i = 0; i < taille - 1; i++) {
            for (int j = 0; j < taille - i - 1; j++) {
                if (livres[j].getTitre()
                        .compareToIgnoreCase(livres[j + 1].getTitre()) > 0) {

                    Livre temp = livres[j];
                    livres[j] = livres[j + 1];
                    livres[j + 1] = temp;
                }
            }
        }
    }
}

