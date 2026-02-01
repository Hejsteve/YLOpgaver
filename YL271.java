package YLOpgaver;

import java.util.Scanner;

public class YL271 {
    public static void main(String[] args) {
        // Opgave 2.7.1 Jeg deklarerer en konstant SIZE
        final int SIZE = 20;

        // Opgave 2.7.2
        // Jeg bruger double pga af decimaler
        double miles = 100.0;
        // Jeg konvertere fra miles til kilometer
        double KILOMETERS_PER_MILE = 1.609;
        // Beregner kilometer ud fra miles
        double kilometers = KILOMETERS_PER_MILE * miles;
        // Udskriver resultatet
        System.out.println(kilometers + " kilometers.");
    }
}
