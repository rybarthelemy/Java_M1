package fr.nayr.exo;
import java.util.Scanner;


public class exo3 {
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

        int secondeEnUneJourne = 24 * 3600;
        int secondesPassees = heure * 3600 + min * 60 + secondes;
        int totalsecondes = secondeEnUneJourne - secondesPassees;

        System.out.println("Il est " + heure + " h " + min + " min " + secondes + " s.");

        System.out.println("Il y a encore " + totalsecondes + " secondes avant miniuit.");

    }
}