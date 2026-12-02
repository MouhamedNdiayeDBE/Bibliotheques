package Bibliotheques;

import java.util.Scanner;
public class Main{
    public static void main(String[] args) {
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
                    
                break;
            
                default:
                    break;
            }
        }while(choix != 0);
    }
}