package Bibliotheques;

public class Livre {

    private String titre;
    private String auteur;
    private String isbn;
    private boolean disponible;

    public Livre(String titre,String auteur,String isbn){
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

    public void emprunter(){
        if(disponible==true){
            disponible = false;  
        }
    }

    public void rendre(){
        disponible = true;
    }

    public String toString(){
        return titre+" - "+auteur+" ["+disponible+"]";
    }

    /*public void dejaPris(boolean disponible) throws LivreIndisponibleException{
        if(!disponible){
            throw new LivreIndisponibleException("Livre deja Pris");
        }
    }*/

}