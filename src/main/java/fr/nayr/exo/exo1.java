package fr.nayr.exo;

public class exo1 {
    public static void main(String[] args) {

        //Variables en dur
        int heure = 12;
        int min = 34;
        int seconds = 56;

        //Affiche l'heure
        System.out.println("Il est " + heure + " h " + min + " min " + seconds + " s.");

        int heureEnSeconde = heure * 3600; // 1h= 3600 s
        int minEnSeconde = min * 60; // 1min = 60 s

        int totalSeconds = heureEnSeconde + minEnSeconde + seconds;

        //Affiche le nombre de seconde écoulé depuis minuits
        System.out.println("Il est écoulé " + totalSeconds + " secondes depuis minuit");
    }
}