package Bibliotheques;

import java.util.Scanner;
public class Main{
    public static void main(String[] args) {
        Bibliotheque b = new Bibliotheque(null, null);
        Membre m = new Membre("Mouhamed", 56);
        int choix;
        Scanner sc = new Scanner(System.in);

        System.out.println("===== BIBLIOTHEQUE =====");
        System.out.println("1. Afficher le catalogue");
        System.out.println("2. Rechercher un livre");
        System.out.println("3. Emprunter un livre");
        System.out.println("4. Rendre un livre");
        System.out.println("5. Inscrire un membre");
        System.out.println("0. Quitter");
        System.out.println("Votre choix :");
        choix = sc.nextInt();
        do{
            switch (choix) {
                case 1:
                    b.afficherCatalogue();
                break;
                case 2:
                    b.rechercherParTitre("java");
                break;
                case 3:
                     try{
                        b.emprunterLivre(45,"G09");
                    }catch(LivreIndisponibleException li){
                        System.out.println(li.getMessage());
                    }
                break;
                case 4:
                    b.rendreLivre(98,"D64");
                break;
                case 5:
                    b.inscrireMembre(m);
                break;
                default:
                    System.out.println("Choix invalide !");
                    break;
            }
        }while(choix != 0);
        sc.close();
    }
}