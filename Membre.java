package Bibliotheques;

import java.util.ArrayList;

public class Membre {
    public String nom;
    public int numero;
    public ArrayList<Livre> livresEmpruntes;
    private int nbreEmprunt;
    
    public Membre(String nom,int numero){
        this.nom = nom;
        this.numero = numero;
        this.nbreEmprunt = 0;
    }

    public void ajouterEmprunt(Livre livreCree) {
        if(nbreEmprunt<3){
            livreCree.emprunter();
            nbreEmprunt +=1;
        }
    }
 
    public void retirerEmprunt(Livre livreCree) {
        livreCree.rendre();
        nbreEmprunt -=1;
    }

    public int getNombreEmprunts(){
        return nbreEmprunt;
    }

    }

    /*public void limiteAtteinte(int nbreEmprunt) throws LivreIndisponibleException{
        if(nbreEmprunt>3){
            throw new LivreIndisponibleException("Limite d'emprunt atteinte");
        }
    }*/
    

}