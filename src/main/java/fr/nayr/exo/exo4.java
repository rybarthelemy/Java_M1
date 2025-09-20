package fr.nayr.exo;
public class exo4 {
    public static void main(String[] args) {
        // Heure maintenant
        int heures = 15;
        int minutes = 27;
        int secondes = 12;

        // Heure de tout à l'heure
        int heuresPrecedent = 12;
        int minutesPrecedent = 34;
        int secondesPrecedent = 56;

        int secondesTotalHeureMnt = heures * 3600 + minutes * 60 + secondes;
        int secondesTotalHeurePrecedent = heuresPrecedent * 3600 + minutesPrecedent * 60 + secondesPrecedent;



        int Difference = secondesTotalHeureMnt - secondesTotalHeurePrecedent;
        int secondeEnUneJourne = 24 * 3600;


        double pourcentageTempsEcoule = ((double) Difference / secondeEnUneJourne) * 100;

        System.out.println("Le pourcentage de temps écoulé depuis tout à l'heure par rapport aux 24 heures d'une journée est de " + pourcentageTempsEcoule + " %" );

    }
}
