package app;

import model.Livre;
import service.BibliothequeService;
import algorithms.SortUtils;
import structures.ActivityStack;

public class Main {

    public static void main(String[] args) {

        BibliothequeService service = new BibliothequeService(10);
        ActivityStack stack = new ActivityStack();

        Livre l1 = new Livre("Java", "Gosling", "ISBN1", 2021, "Tech");
        Livre l2 = new Livre("Python", "Rossum", "ISBN2", 2020, "Tech");

        service.ajouterLivre(l1);
        service.ajouterLivre(l2);

        stack.push("Ajout de livres");

        SortUtils.triBullesParTitre(service.getLivres(), service.getTaille());
        stack.push("Tri par titre");

        service.afficherLivres();
        stack.afficher();

        l1.getHistorique().ajouterEmprunteur("Alice");
        l1.getHistorique().ajouterEmprunteur("Bob");

        System.out.println("Historique emprunts de Java :");
        l1.getHistorique().afficherHistorique();
    }
}
