package Biblio;

import java.util.List;
import java.util.Scanner;
public class Main{
    public static void main(String[] args) {
        Bibliotheque biblio = new Bibliotheque();
        biblio.ajouterLivre(new Livre("Le Petit Prince", "Saint-Exupery", "111"));
        biblio.ajouterLivre(new Livre("Java pour debutants", "M. Martin", "222"));
        biblio.ajouterLivre(new Livre("Algorithmes", "A. Durand", "333"));
        biblio.ajouterLivre(new Livre("Les Miserables", "V. Hugo", "444"));
        biblio.inscrireMembre(new Membre("Sara", 1));
        int choix;
        Scanner sc = new Scanner(System.in);
        
        do{
            System.out.println("===== BIBLIOTHEQUE =====");
            System.out.println("1. Afficher le catalogue");
            System.out.println("2. Rechercher un livre");
            System.out.println("3. Emprunter un livre");
            System.out.println("4. Rendre un livre");
            System.out.println("5. Inscrire un membre");
            System.out.println("0. Quitter");
            System.out.println("Votre choix :");
            choix = sc.nextInt();
            sc.nextLine();
            switch (choix) {
                case 1:
                    biblio.afficherCatalogue();
                break;
                case 2:
                    System.out.print("Mot : ");
                    List<Livre> res = biblio.rechercherParTitre(sc.nextLine());
                    if (res.isEmpty()) System.out.println("Aucun résultat");
                    for (Livre l : res) System.out.println(l);
                    break;
                case 3:
                     try{
                        System.out.print("Entrez le numero du membre:");
                        int numeroMembre = Integer.parseInt(sc.nextLine());
                        System.out.print("Donnez le numero de l'isbn:");
                        String isbn = sc.nextLine();
                        biblio.emprunterLivre(numeroMembre,isbn);
                    }catch(LivreIndisponibleException li){
                        System.out.println(li.getMessage());
                    }catch(NumberFormatException e){
                        System.out.println("nombre invalide!");
                    }
                break;
                case 4:
                    try{
                        System.out.print("Entrez le numero du membre:");
                        int numeroMembre = Integer.parseInt(sc.nextLine());
                        System.out.print("Donnez le numero de l'isbn:");
                        String isbn = sc.nextLine();
                        biblio.rendreLivre(numeroMembre, isbn);
                    }catch(NumberFormatException e){
                        System.out.println("nombre invalide!");
                    }
                    
                break;
                case 5:
                    try{
                        System.out.print("Entrez le nom du membre:");
                        String nom = sc.nextLine();
                        System.out.print("Donnez le numero du membre:");
                        int numero = Integer.parseInt(sc.nextLine());
                        biblio.inscrireMembre(new Membre(nom,numero));
                    }catch(NumberFormatException e){
                        System.out.println("nombre invalide!");
                    }
                break;
                case 0:
                    System.out.println("Au revoir !");
                break;
                default:
                    System.out.println("Choix invalide !");
                    break;
            }
        }while(choix != 0);
        sc.close();
    }
}