package structures;

import java.util.ArrayList;
import java.util.List;

public class BorrowingHistory {

    private class Node {
        String emprunteur;
        Node suivant;

        Node(String emprunteur) {
            this.emprunteur = emprunteur;
            this.suivant = null;
        }
    }

    private Node tete;

    public void ajouterEmprunteur(String emprunteur) {
        Node nouveau = new Node(emprunteur);

        if (tete == null) {
            tete = nouveau;
        } else {
            Node courant = tete;
            while (courant.suivant != null) {
                courant = courant.suivant;
            }
            courant.suivant = nouveau;
        }
    }

    public List<String> getHistorique() {
        List<String> liste = new ArrayList<>();
        Node courant = tete;

        while (courant != null) {
            liste.add(courant.emprunteur);
            courant = courant.suivant;
        }
        return liste;
    }

    public void afficherHistorique() {
        if (tete == null) {
            System.out.println("Aucun emprunt.");
            return;
        }

        Node courant = tete;
        while (courant != null) {
            System.out.print(courant.emprunteur + " -> ");
            courant = courant.suivant;
        }
        System.out.println("NULL");
    }
}

