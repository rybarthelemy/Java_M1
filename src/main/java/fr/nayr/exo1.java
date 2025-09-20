package fr.nayr;

import java.util.Scanner;

public class exo1 {
    public static void main(String[] args) {

        // Récupérer le premier nom commun
        // Initialisation du Scanner pour le clavier
        Scanner clavier = new Scanner(System.in);
        // nextInt attend une entrée au clavier
        System.out.print("Entrez un nom commun : ");
        String nomCommun = clavier.next();

        // Récupérer un nombre
        System.out.print("Entrez nombre : ");
        int nombre = clavier.nextInt();

        // Récupérer un deuxième nom commun
        System.out.print("Entrez un deuxième nom commun : ");
        String nomCommun2 = clavier.next();

        // Récupérer un adjectif
        System.out.print("Entrez un adjectif : ");
        String adjectif = clavier.next();

        // On "ferme" la ressource clavier
        clavier.close();

        // Afficher le résultat
        System.out.println("Il était un fois un " + nomCommun + " qui avait " + nombre + " " + nomCommun2 + ". "  + "Cela le rendait très " + adjectif );
    }
}
