package YLOpgaver;

import java.util.Scanner;

public class Test223 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Prompt for driving distance
        System.out.print("Enter the driving distance: ");
        double distance = input.nextDouble();

        // Prompt for miles per gallon
        System.out.print("Enter miles per gallon: ");
        double mpg = input.nextDouble();

        // Prompt for price per gallon
        System.out.print("Enter price per gallon: ");
        double pricePerGallon = input.nextDouble();

        // Calculate cost
        double cost = (distance / mpg) * pricePerGallon;

        // Display result
        System.out.printf("The cost of driving is $%.2f\n", cost);
    }
}
