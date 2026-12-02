package Biblio;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Bibliotheque {
    private ArrayList<Livre> livre = new ArrayList<>();
    private ArrayList<Membre> membre = new ArrayList<>();

    Scanner sc = new Scanner(System.in);

    public void ajouterLivre(Livre l) {
        livre.add(l);
    }


    public void  inscrireMembre(Membre m) {
        membre.add(m);
    }

    public List<Livre> rechercherParTitre(String mot){
        ArrayList<Livre> recherche = new ArrayList<>();
        for(Livre l : livre) {
            if(l.getTitre().toLowerCase().contains(mot.toLowerCase())){
            recherche.add(l);
            }
        }
        return recherche;
    }

    public Livre trouverLivre(String isbn){
        for(Livre l : livre){
            if(l.getIsbn().equals(isbn)){
                return l;
            }
        }
        return null;
    }

    public Membre trouverMembre(int numeroMembre){
        for(Membre m : membre){
            if(m.getNumero() == numeroMembre)
                return m;
            }
        return null;
    }


    public void emprunterLivre(int numeroMembre, String isbn)throws LivreIndisponibleException{
        Membre m = trouverMembre(numeroMembre);
        if (m == null){
            System.out.println("Membre introuvable !");
            return;
        }

        Livre l = trouverLivre(isbn);
        if(l == null){
            System.out.println("Livre introuvable !");
            return;
        }

        if(!l.getDisponible()){
            throw new LivreIndisponibleException("Livre non disponible !");
        }
        
        if(m.getNombreEmprunts() >= 3){
            throw new LivreIndisponibleException("Limite d'emprunts atteinte !");
        }
        m.ajouterEmprunt(l);
        System.out.println("Emprunt reussi !");
    }

    public void rendreLivre(int numeroMembre, String isbn){
        Membre m = trouverMembre(numeroMembre);
        Livre l = trouverLivre(isbn);
        if( m == null || l == null){
            System.out.println("Membre ou livre introuvable !");
            return;
        }
        if (m.retirerEmprunt(l)){
        System.out.println("Livre rendu avec succes !");
        }else{
            System.out.println("Ce membre n'a pas emprunter ce livre !");
        }
    }

    public void afficherCatalogue(){
        for(Livre l : livre){
            System.out.println("ISBN : "+l.getIsbn()+"Disponible : "+ ( l.getDisponible() ? "disponible" : "Emprunté"));
        }
            
    }
}