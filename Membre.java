package Biblio;

import java.util.ArrayList;

public class Membre {
    private String nom;
    private int numero;
    public ArrayList<Livre> livresEmpruntes = new ArrayList<>();
    
    
    public Membre(String nom,int numero){
        this.nom = nom;
        this.numero = numero;
        
    }

    public String getNom(){
        return nom;
    }

    public int getNumero(){
        return numero;
    }

    public int getNombreEmprunts(){
        return livresEmpruntes.size();
    }

    public void ajouterEmprunt(Livre l) {
        if(livresEmpruntes.size() < 3){
        }
        l.emprunter();
        livresEmpruntes.add(l);
    }
 
    public boolean retirerEmprunt(Livre l) {
        if (livresEmpruntes.remove(l)){
        l.rendre();
        return true;
        }
        return false;
    }

    }

    
