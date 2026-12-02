package Bibliotheques;

import java.util.ArrayList;
import java.util.List;

public class Bibliotheque {
    private ArrayList<Livre> livre = new ArrayList<>();
    private ArrayList<Membre> membre = new ArrayList<>();

    public Bibliotheque(Livre livre, Membre membre){
        this.livre.add(livre);
        this.membre.add(membre);
    }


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


    public void emprunterLivre(int numeroMembre, String isbn)throws LivreIndisponibleException{

        for (Livre l : livre) {
            if (l.getIsbn().equals(isbn) && !l.getDisponible()) {
                throw new LivreIndisponibleException("Livre deja pris");
            }
            else if (!l.getIsbn().equals(isbn)){
                System.out.println("Ce livre n'existe pas");
            }
        }

        for (Membre m : membre){
            if (m.numero == numeroMembre && m.getNombreEmprunts()>3){
                throw new LivreIndisponibleException("Limite d'emprunt atteinte");
            }
            else if (m.numero != numeroMembre) {
                System.out.println("Ce membre n'existe");
            }
        }
        
    }

    public void rendreLivre(int numeroMembre, String isbn){
        for(Livre l : livre){
            if(l.getIsbn().equals(isbn) && l.getDisponible()==false){
                for(Membre m : membre){
                    if(m.numero == numeroMembre){
                        m.retirerEmprunt(l);
                    }
                }
            }
        }
    }

    public void afficherCatalogue(){
        for(Livre l : livre){
            System.out.println("ISBN : "+l.getIsbn()+"Disponible : "+l.getDisponible());
        }
            
    }
}