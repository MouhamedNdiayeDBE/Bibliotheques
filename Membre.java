package Bibliotheques;

import java.util.ArrayList;
public class Membre{
    public String nom;
    public int numero;
    public ArrayList<Livres> livresEmpruntes;

    public Membre(String nom, int numero){
        this.nom = nom;
        this.numero = numero;
        this.livresEmpruntes = new ArrayList<>();
    }
}