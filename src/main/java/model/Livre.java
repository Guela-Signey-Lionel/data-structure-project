package model;

import structures.BorrowingHistory;

public class Livre {

    private String titre;
    private String auteur;
    private String isbn;
    private int anneePublication;
    private String genre;

    private BorrowingHistory historique = new BorrowingHistory();

    public Livre(String titre, String auteur, String isbn, int anneePublication, String genre) {
        this.titre = titre;
        this.auteur = auteur;
        this.isbn = isbn;
        this.anneePublication = anneePublication;
        this.genre = genre;
    }

    public String getTitre() {
        return titre;
    }

    public void setTitre(String titre) {
        this.titre = titre;
    }

    public String getAuteur() {
        return auteur;
    }

    public void setAuteur(String auteur) {
        this.auteur = auteur;
    }

    public String getIsbn() {
        return isbn;
    }

    public int getAnneePublication() {
        return anneePublication;
    }

    public void setAnneePublication(int anneePublication) {
        this.anneePublication = anneePublication;
    }

    public String getGenre() {
        return genre;
    }

    public BorrowingHistory getHistorique() {
        return historique;
    }

    @Override
    public String toString() {
        return "Livre{" +
                "Titre='" + titre + '\'' +
                ", Auteur='" + auteur + '\'' +
                ", ISBN='" + isbn + '\'' +
                ", Année=" + anneePublication +
                ", Genre='" + genre + '\'' +
                '}';
    }
}

