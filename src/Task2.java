import java.util.Scanner;

public class Task2 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        double fuelEfficiency = 0;
        double gals;
        double priceGasPerGal;
        int miles = 0;
        boolean validMiles = false;



        do {
            System.out.println("Enter current number of Gallons of Gasoline in Vehicle: ");
            if (scan.hasNextDouble()) {
                gals = scan.nextDouble();
                if (gals >= 0) {;
                    validMiles = true;
                }
                System.out.println("You have entered an invalid value for gallons of gas. Try again.");
            }
            else {
                System.out.println("You entered an invalid input. Try again: ");
                scan.nextLine();
            }
        } while (!validMiles);


        do {
            System.out.println("What is your price of price of gas per gal $: ");
            if (scan.hasNextDouble()) {
                priceGasPerGal = scan.nextDouble();
                if (priceGasPerGal >= 0) {;
                    validMiles = true;
                }
                System.out.println("You have entered an invalid value for gallons of gas. Try again.");
            }
            else {
                System.out.println("You entered an invalid input. Try again: ");
                scan.nextLine();
            }
        } while (!validMiles);

        System.out.println("Cost per 100 miles is $: " + miles);
        System.out.println("Distance left in Miles: " + fuelEfficiency);

    }
}
