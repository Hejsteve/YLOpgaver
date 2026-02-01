package YLOpgaver;

public class YL223 {
    public static void main(String[] args) {
        double distanceinmiles = 900.5;
        double MILESPERGALLON = 25.5;
        double PRICEPERGALLON = 3.55;

     // System.out.println("Distance in miles: " + distanceinmiles + " miles per gallon: " + MILESPERGALLON + " price per gallon: " + PRICEPERGALLON);
        System.out.println("Total cost of fuel for the trip: $" + (distanceinmiles / MILESPERGALLON * PRICEPERGALLON));
    }
}