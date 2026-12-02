package Bibliotheques;

public class Livre{
    private String titre;
    private String auteur;
    private String isbn;
    private boolean disponible; 

    public Livre(String titre, String auteur, String isbn, boolean disponible){
        this.titre = titre;
        this.auteur = auteur;
        this.isbn = isbn;
        this.disponible = true;
    }

    public String getTitre(){
        return titre;
    }
    public String getAuteur(){
        return auteur;
    }
    public String getIsbn(){
        return isbn;
    }
    public boolean getDisponible(){
        return disponible;
    }

    public boolean emprunter(){
        if(disponible){
            disponible = false;
            return true;
        }
        return false;
    }

    public boolean rendre(){
        disponible = true;
    }

    @Override
    public String toString() {
        return titre + " - " + auteur + " [" + disponible + "]";
    }

}