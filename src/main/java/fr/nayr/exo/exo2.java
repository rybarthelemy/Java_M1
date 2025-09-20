package fr.nayr.exo;

import java.util.Scanner;

public class exo2 {
    public static void main(String[] args) {
        Scanner clavier = new Scanner(System.in);

        // Récupère l'heure
        System.out.print("Entrez les heures : ");
        int heure = clavier.nextInt();

        // Récupère les minutes
        System.out.print("Entrez les minutes : ");
        int min = clavier.nextInt();

        // Récupère les secondes

        System.out.print("Entrez les secondes : ");
        int secondes = clavier.nextInt();

        clavier.close();

        int totalsecondes = heure * 3600 + min * 60 + secondes;

        System.out.println("Il est " + heure + " h " + min + " min " + secondes + " s.");

        System.out.println("Il s'est écoulé " + totalsecondes + " secondes depuis miniuit.");

    }
}