import java.util.ArrayList;

public class Membre {
    public String nom;
    public int numero;
    public ArrayList<Livre> livresEmpruntes;
    public int maxLivre=3;
    private int nbreEmprunt;
    
    public Membre(String nom,int numero){
        this.nom = nom;
        this.numero = numero;
        this.nbreEmprunt = 0;
    }

    public void ajouterEmprunt(Livre livreCree) {
        if(nbreEmprunt<maxLivre){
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